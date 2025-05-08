//Class for new user registration activity
//Cloud Firestore Collection Name "users" is used to store the details of users such as email, name, mobno
//Firebase Email/Password Authentication method is used for user authentication
package com.natpac.myapp;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {
    EditText email, password, mobno, name;
    FirebaseAuth mAuth;
    FirebaseFirestore firebaseFirestore;
    DocumentReference ref;
    private boolean isProcessing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        changeStatusBarColor();
        email = findViewById(R.id.editTextEmail);
        password = findViewById(R.id.editTextPassword);
        name = findViewById(R.id.editTextName);
        mobno = findViewById(R.id.editTextMobile);
        mAuth = FirebaseAuth.getInstance();
        firebaseFirestore = FirebaseFirestore.getInstance();


    }

    private void changeStatusBarColor() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
//            window.setStatusBarColor(Color.TRANSPARENT);
            window.setStatusBarColor(getResources().getColor(R.color.register_bk_color));
        }
    }

    public void onLoginClick(View view) {
        startActivity(new Intent(this, LoginActivity.class));
        overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);

    }


    public void onRegClick(View view) {
        // Check if already processing
        if (isProcessing) return;

        // Mark as processing
        isProcessing = true;

        // Get references to the ProgressBar and Button
        ProgressBar progressBar = findViewById(R.id.progressBar);
        Button registerButton = (Button) view;

        // Show ProgressBar and disable button
        progressBar.setVisibility(View.VISIBLE);
        registerButton.setEnabled(false);

        String username = name.getText().toString().trim();
        String mob_no = mobno.getText().toString().trim();
        String e_mail = email.getText().toString().trim();
        String pass_word = password.getText().toString().trim();

        // Validation checks
        if (username.isEmpty()) {
            name.setError("Name is empty");
            name.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (e_mail.isEmpty()) {
            email.setError("Email is empty");
            email.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(e_mail).matches()) {
            email.setError("Enter a valid email address");
            email.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (mob_no.isEmpty()) {
            mobno.setError("Mobile number is empty");
            mobno.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (!mob_no.matches("\\d{10}")) {
            mobno.setError("Enter a valid 10-digit mobile number");
            mobno.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (pass_word.isEmpty()) {
            password.setError("Enter the password");
            password.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else if (password.length() < 6) {
            password.setError("Length of the password should be more than 6");
            password.requestFocus();
            resetUI(registerButton, progressBar);
            return;
        } else {
            ref = firebaseFirestore.collection("users").document(e_mail);
            ref.get().addOnSuccessListener(documentSnapshot -> {
                if (documentSnapshot.exists()) {
                    Toast.makeText(RegisterActivity.this, "Sorry, this user exists", Toast.LENGTH_SHORT).show();
                    resetUI(registerButton, progressBar);
                } else {
                    firebaseFirestore.collection("users")
                            .whereEqualTo("mobno", mob_no)
                            .get()
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful() && !task.getResult().isEmpty()) {
                                    Toast.makeText(RegisterActivity.this, "This mobile number is already registered.", Toast.LENGTH_SHORT).show();
                                    resetUI(registerButton, progressBar);
                                } else {
                                    Map<String, Object> reg_entry = new HashMap<>();
                                    reg_entry.put("email", e_mail);
                                    reg_entry.put("mobno", mob_no);
                                    reg_entry.put("name", username);

                                    firebaseFirestore.collection("users").document(e_mail)
                                            .set(reg_entry)
                                            .addOnSuccessListener(aVoid -> {
                                                mAuth.createUserWithEmailAndPassword(e_mail, pass_word)
                                                        .addOnCompleteListener(task1 -> {
                                                            if (task1.isSuccessful()) {
                                                                Toast.makeText(RegisterActivity.this, "You are successfully Registered", Toast.LENGTH_SHORT).show();
                                                                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                                                                overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);
                                                            } else {
                                                                Toast.makeText(RegisterActivity.this, "Registration failed! Try again", Toast.LENGTH_SHORT).show();
                                                            }
                                                            resetUI(registerButton, progressBar);
                                                        });
                                            })
                                            .addOnFailureListener(e -> {
                                                Toast.makeText(RegisterActivity.this, "Registration failed! Try again", Toast.LENGTH_SHORT).show();
                                                Log.d("RegisterActivity", e.getMessage());
                                                resetUI(registerButton, progressBar);
                                            });
                                }
                            });
                }
            });
        }
    }

    private void resetUI(Button registerButton, ProgressBar progressBar) {
        // Reset UI and flag
        isProcessing = false;
        progressBar.setVisibility(View.GONE);
        registerButton.setEnabled(true);
    }


    ///*
//            mAuth.createUserWithEmailAndPassword(e_mail, pass_word).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
//                @Override
//                public void onComplete(@NonNull Task<AuthResult> task) {
//                    if (task.isSuccessful()) {
//                        Toast.makeText(RegisterActivity.this, "You are successfully Registered", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
//                        overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);
//                    } else {
//                        Toast.makeText(RegisterActivity.this, "You are not Registered! Try again", Toast.LENGTH_SHORT).show();
//                    }
//                }
//            });
//
//
//        }
//
//
//}
//*/
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Log.d("RegisterActivity", "onBackPressed Called");
        Intent setIntent = new Intent(Intent.ACTION_MAIN);
        setIntent.addCategory(Intent.CATEGORY_HOME);
        setIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(setIntent);
    }
}
