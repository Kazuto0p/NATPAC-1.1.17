//Class for login screen activity
package com.natpac.myapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Patterns;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class LoginActivity extends AppCompatActivity {
    private EditText user_name, pass_word;
    FirebaseAuth mAuth;
    FirebaseFirestore firebaseFirestore;
    private TextView forgotPassword;
    DocumentReference ref;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //for changing status bar icon colors
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        setContentView(R.layout.activity_login);

        // Initialize UI elements
        user_name = findViewById(R.id.editTextEmail);
        pass_word = findViewById(R.id.editTextPassword);
        forgotPassword = findViewById(R.id.textForgotPassword);  // Forgot password TextView


        // Disable clipboard for password  to prevent hijacking
        pass_word.setLongClickable(false);
        pass_word.setTextIsSelectable(false);

        pass_word.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        pass_word.setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI | EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING);

        pass_word.setCustomInsertionActionModeCallback(new ActionMode.Callback() {
            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                return false;
            }

            @Override
            public void onDestroyActionMode(ActionMode mode) {
            }
        });

        pass_word.setCustomSelectionActionModeCallback(new ActionMode.Callback() {
            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                return false;
            }

            @Override
            public void onDestroyActionMode(ActionMode mode) {
            }
        });


        // 20/jun/25
        //  Completely block long-press to disable paste
        pass_word.setOnLongClickListener(v -> true);

        //  Prevent long pasted text using input filter (optional security)
        pass_word.setFilters(new InputFilter[]{
                (source, start, end, dest, dstart, dend) -> {
                    //  block pasted strings longer than 50 characters
                    if ((end - start) > 50) return "";
                    return null;
                }
        });


        // Detect and block pasted text via keyboard (like Gboard)
//        pass_word.addTextChangedListener(new TextWatcher() {
//            private String lastText = "";
//
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//                lastText = s.toString();
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                // Detect paste: sudden insert of more than 1 character
//                if (count > 1) {
//                    pass_word.setText(lastText);  // Undo the paste
//                    pass_word.setSelection(lastText.length()); // Move cursor to end
//                }
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {}
//        });

        pass_word.addTextChangedListener(new TextWatcher() {
            private String lastText = "";
            private boolean isRestoring = false;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (!isRestoring) {
                    lastText = s.toString();
                }
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isRestoring) return;

                if (Math.abs(s.length() - lastText.length()) > 1) {
                    isRestoring = true;
                    try {
                        pass_word.setText(lastText);
                        pass_word.setSelection(lastText.length());
                    } catch (Exception e) {
                        Log.e("TextRestore", "MIUI Paste Crash Prevented: " + e.getMessage());
                    }
                    isRestoring = false;
                } else {
                    lastText = s.toString();
                }
            }
        });

        mAuth = FirebaseAuth.getInstance();
        firebaseFirestore = FirebaseFirestore.getInstance();
        // Check if User is Already Logged In
        if (SaveSharedPreference.getLoggedStatus(getApplicationContext())) {
            Intent intent = new Intent(getApplicationContext(), Home.class);
            startActivity(intent);
                        } else {
            //loginForm.setVisibility(View.VISIBLE);
        }
        // Forgot Password functionality with dialog box
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showForgotPasswordDialog();  // Method to show the dialog
            }
        });
    }

    // Method for showing the Forgot Password dialog
    private void showForgotPasswordDialog() {
        // Create an AlertDialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Forgot Password");

        // Set up the input field
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        input.setHint("Enter your email");
        builder.setView(input);

        // Create the dialog but don't dismiss on button click
        builder.setPositiveButton("Ok", null);
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        // Show the dialog
        AlertDialog dialog = builder.create();
        dialog.show();

        // Handle positive button click manually to control when the dialog closes
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = input.getText().toString().trim();

                // If email is empty, show a toast and keep the dialog open
                if (email.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Email is required", Toast.LENGTH_SHORT).show();
                    return;  // Keep the dialog open
                }

                // Check if email is in a valid format
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(LoginActivity.this, "Enter a valid email address for reset password", Toast.LENGTH_SHORT).show();
                    return;  // Keep the dialog open
                }

                // Send password reset email using Firebase Auth
                mAuth.sendPasswordResetEmail(email).addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            // Show toast message and dismiss the dialog afterward
                            Toast.makeText(LoginActivity.this, "Password reset email sent!", Toast.LENGTH_SHORT).show();
                        } else {
                            // Show error toast message and dismiss the dialog afterward
                            Toast.makeText(LoginActivity.this, "Error in sending password reset email", Toast.LENGTH_SHORT).show();
                        }
//
                        // Finally, dismiss the dialog after showing the toast
                        dialog.dismiss();
                    }
                });
                // Finally, dismiss the dialog after showing the toast
                // dialog.dismiss();
            }
        });
    }


    public void onRegClick(View View) {
        startActivity(new Intent(this, RegisterActivity.class));
        overridePendingTransition(R.anim.slide_in_right, R.anim.stay);

    }

    public void onLoginClick(View View) {
        String email = user_name.getText().toString().trim();
        String password = pass_word.getText().toString().trim();

        if (email.isEmpty()) {
            user_name.setError("Email is empty");
            user_name.requestFocus();
            return;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            user_name.setError("Enter a valid email");
            user_name.requestFocus();
            return;
        } else if (password.isEmpty()) {
            pass_word.setError("Password is empty");
            pass_word.requestFocus();
            return;
        } else if (password.length() < 6) {
            pass_word.setError("Password should be more than 6 characters");
            pass_word.requestFocus();
            return;
        } else {
            mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    firebaseFirestore.collection("users").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<QuerySnapshot> task) {
                            if (task.isSuccessful()) {
                                for (QueryDocumentSnapshot doc : task.getResult()) {
                                    String a = doc.getString("email");
                                    String a1 = user_name.getText().toString().trim();

                                    if (a != null && !a.isEmpty() && a.equalsIgnoreCase(a1)) {
                                        String uname = doc.getString("name");
                                        String uid = "";

                                        FirebaseUser user = mAuth.getCurrentUser();
                                        if (user != null) {
                                            uid = user.getUid();
                                        }

                                        SharedPreferences sharedPref = getSharedPreferences("myKey", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = sharedPref.edit();
                                        editor.putString("value", uname);
                                        editor.putString("valueuid", uid);
                                        editor.apply();

                                        break;
                                    }
                                }
                            }
                        }
                    });

                    // Set Logged In status to 'true'
                    SaveSharedPreference.setLoggedIn(getApplicationContext(), true);
                    startActivity(new Intent(this, Home.class));
//                    startActivity(new Intent(this, Global_Track.class));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.stay);
                } else {
                    Toast.makeText(LoginActivity.this, "Please check your login credentials", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // Override the back button functionality
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Log.d("LoginActivity", "onBackPressed Called");
        Intent setIntent = new Intent(Intent.ACTION_MAIN);
        setIntent.addCategory(Intent.CATEGORY_HOME);
        setIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(setIntent);
    }
}



