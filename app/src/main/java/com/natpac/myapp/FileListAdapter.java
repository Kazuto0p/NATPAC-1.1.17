package com.natpac.myapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FileListAdapter extends ArrayAdapter<String> {

    private Context context;
    private ArrayList<String> fileNames;
    private ArrayList<String> selectedFileNames;

    public FileListAdapter(@NonNull Context context, ArrayList<String> fileNames) {
        super(context, 0, fileNames);
        this.context = context;
        this.fileNames = fileNames;
        this.selectedFileNames = new ArrayList<>();
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_with_button, parent, false);
        }

        TextView fileNameTextView = convertView.findViewById(R.id.file_name_text_view);
        CheckBox checkBox = convertView.findViewById(R.id.file_checkbox);
        ImageButton requestButton = convertView.findViewById(R.id.request_button);
        ImageButton downloadButton = convertView.findViewById(R.id.download_button);

        String fileName = fileNames.get(position);
        fileNameTextView.setText(fileName);

        checkBox.setOnCheckedChangeListener(null); // Clear previous listener to avoid conflicts
        checkBox.setChecked(selectedFileNames.contains(fileName));

        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                selectedFileNames.add(fileName);
            } else {
                selectedFileNames.remove(fileName);
            }
        });

        requestButton.setOnClickListener(v -> {
            sendRequestToAdmin(fileName, requestButton, downloadButton);
        });

        checkRequestStatus(fileName, requestButton, downloadButton, checkBox);

        downloadButton.setOnClickListener(v -> {
            if (!downloadButton.isEnabled()) {
                Toast.makeText(context, "File not approved by admin", Toast.LENGTH_SHORT).show();
            } else {
                downloadFile(fileName);
            }
        });

        return convertView;
    }
//
//    private void sendRequestToAdmin(String fileName, ImageButton requestButton, ImageButton downloadButton) {
//        SharedPreferences sharedPreferences = context.getSharedPreferences("myKey", Context.MODE_PRIVATE);
//        String userId = sharedPreferences.getString("valueuid", null);
//        String username = sharedPreferences.getString("value", null);
//
//        if (userId != null && username != null) {
//            FirebaseFirestore db = FirebaseFirestore.getInstance();
//            db.collection("requests").add(new Request(fileName, "pending", userId, username))
//                    .addOnSuccessListener(documentReference -> {
//                        Toast.makeText(context, "Request sent to admin", Toast.LENGTH_SHORT).show();
//                        requestButton.setImageResource(R.drawable.request2_round2);
//                        requestButton.setEnabled(false);
//                    })
//                    .addOnFailureListener(e -> {
//                        Toast.makeText(context, "Failed to send request", Toast.LENGTH_SHORT).show();
//                        requestButton.setEnabled(true);
//                    });
//        } else {
//            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show();
//        }
//    }

    private void sendRequestToAdmin(String filename, ImageButton requestButton, ImageButton downloadButton) {  //abhi
        SharedPreferences sharedPreferences = context.getSharedPreferences("myKey", Context.MODE_PRIVATE);
        String userId = sharedPreferences.getString("valueuid", null);
        String username = sharedPreferences.getString("value", null);

        if (userId != null && username != null) {
            FirebaseFirestore db = FirebaseFirestore.getInstance();

            // Create a request object and include the timestamp
            Map<String, Object> request = new HashMap<>();
            request.put("filename", filename);
            request.put("status", "pending");
            request.put("userId", userId);
            request.put("username", username);
            request.put("timestamp", FieldValue.serverTimestamp());  // Add the server timestamp


            db.collection("requests").add(request)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(context, "Request sent to admin", Toast.LENGTH_SHORT).show();
                        requestButton.setImageResource(R.drawable.request2_round2);
                        requestButton.setEnabled(false);
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(context, "Failed to send request", Toast.LENGTH_SHORT).show();
                        requestButton.setEnabled(true);
                    });
        } else {
            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show();
        }
    }

    private void checkRequestStatus(String filename, ImageButton requestButton, ImageButton downloadButton, CheckBox checkBox) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        SharedPreferences sharedPreferences = context.getSharedPreferences("myKey", Context.MODE_PRIVATE);
        String userId = sharedPreferences.getString("valueuid", null);

        if (userId != null) {
            db.collection("requests")
                    .whereEqualTo("filename", filename)
                    .whereEqualTo("userId", userId)
                    .get()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && !task.getResult().isEmpty()) {
                            DocumentSnapshot document = task.getResult().getDocuments().get(0);
                            String status = document.getString("status");
                            if ("approved".equals(status)) {
                                downloadButton.setEnabled(true);
                                requestButton.setImageResource(R.drawable.request1_round2);//approved
                                requestButton.setEnabled(false);
                                downloadButton.setImageResource(R.drawable.download1_round2);//enabled
                                //aadhi
                                downloadButton.setVisibility(View.VISIBLE);
                                checkBox.setVisibility(View.VISIBLE);
                            } else {
                                requestButton.setImageResource(R.drawable.request2_round2);//pending
                                requestButton.setEnabled(false);
                                checkBox.setVisibility(View.GONE);
                                //aadhi
                                downloadButton.setVisibility(View.GONE);
                            }
                        } else {
                            requestButton.setImageResource(R.drawable.request2_round2);//default
                            requestButton.setEnabled(true);
                            checkBox.setVisibility(View.GONE);
                            //aadhi
                            downloadButton.setVisibility(View.GONE);
                        }
                    });
        }
    }

    private void downloadFile(String filename) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("tracks")
                .whereEqualTo("filename", filename)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        DocumentSnapshot document = task.getResult().getDocuments().get(0);
                        String userId = document.getString("userId");
                        if (userId != null) {
                            String fileNameWithoutExtension = filename.replace(".kml", "");
                            String storagePath = "gs://reflecting-poet-381606.appspot.com/" + userId + "/" + fileNameWithoutExtension + "/" + filename;
                            startFileDownload(storagePath, filename);
                        }
                    }
                });
    }

    private void startFileDownload(String storagePath, String fileName) {
        FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
        StorageReference storageFileRef = firebaseStorage.getReferenceFromUrl(storagePath);

        File localFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileName);

        storageFileRef.getFile(localFile)
                .addOnSuccessListener(taskSnapshot -> {
                    Log.d("FileListAdapter", "File downloaded: " + fileName);
                    ((TrackingDetails) context).runOnUiThread(() ->
                            Toast.makeText(context, "File downloaded: " + fileName, Toast.LENGTH_SHORT).show()
                    );
                })
                .addOnFailureListener(exception -> {
                    Log.e("FileListAdapter", "File download failed", exception);
                    ((TrackingDetails) context).runOnUiThread(() ->
                            Toast.makeText(context, "File download failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show()
                    );
                });
    }

    public ArrayList<String> getSelectedFileNames() {
        return selectedFileNames;
    }

    private static class Request {
        public String filename;
        public String status;
        public String userId;
        public String username;

        public Request() {
        }

        public Request(String filename, String status, String userId, String username) {
            this.filename = filename;
            this.status = status;
            this.userId = userId;
            this.username = username;
        }
    }
}












//package com.natpac.myapp;
//
//import android.content.Context;
//import android.content.SharedPreferences;
//import android.os.Environment;
//import android.util.Log;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ArrayAdapter;
//import android.widget.CheckBox;
//import android.widget.ImageButton;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//
//import com.google.firebase.firestore.DocumentSnapshot;
//import com.google.firebase.firestore.FirebaseFirestore;
//import com.google.firebase.storage.FirebaseStorage;
//import com.google.firebase.storage.StorageReference;
//
//import java.io.File;
//import java.util.ArrayList;
//
//public class FileListAdapter extends ArrayAdapter<String> {
//
//    private Context context;
//    private ArrayList<String> fileNames;
//    private ArrayList<String> selectedFileNames;
//
//    public FileListAdapter(@NonNull Context context, ArrayList<String> fileNames) {
//        super(context, 0, fileNames);
//        this.context = context;
//        this.fileNames = fileNames;
//        this.selectedFileNames = new ArrayList<>();
//    }
//
//    @NonNull
//    @Override
//    public View getView(int position, View convertView, ViewGroup parent) {
//        if (convertView == null) {
//            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_with_button, parent, false);
//        }
//
//        TextView fileNameTextView = convertView.findViewById(R.id.file_name_text_view);
//        CheckBox checkBox = convertView.findViewById(R.id.file_checkbox);
//        ImageButton requestButton = convertView.findViewById(R.id.request_button);
//        ImageButton downloadButton = convertView.findViewById(R.id.download_button);
//
//        String fileName = fileNames.get(position);
//        fileNameTextView.setText(fileName);
//
//        checkBox.setOnCheckedChangeListener(null); // Clear previous listener to avoid conflicts
//        checkBox.setChecked(selectedFileNames.contains(fileName));
//
//        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
//            if (isChecked) {
//                selectedFileNames.add(fileName);
//            } else {
//                selectedFileNames.remove(fileName);
//            }
//        });
//
//        requestButton.setOnClickListener(v -> {
//            sendRequestToAdmin(fileName, requestButton, downloadButton);
//        });
//
//        checkRequestStatus(fileName, requestButton, downloadButton, checkBox);
//
//        downloadButton.setOnClickListener(v -> {
//            if (!downloadButton.isEnabled()) {
//                Toast.makeText(context, "File not approved by admin", Toast.LENGTH_SHORT).show();
//            } else {
//                downloadFile(fileName);
//            }
//        });
//
//        return convertView;
//    }
//
//    private void sendRequestToAdmin(String fileName, ImageButton requestButton, ImageButton downloadButton) {
//        SharedPreferences sharedPreferences = context.getSharedPreferences("myKey", Context.MODE_PRIVATE);
//        String userId = sharedPreferences.getString("valueuid", null);
//        String username = sharedPreferences.getString("value", null);
//
//        if (userId != null && username != null) {
//            FirebaseFirestore db = FirebaseFirestore.getInstance();
//            db.collection("requests").add(new Request(fileName, "pending", userId, username))
//                    .addOnSuccessListener(documentReference -> {
//                        Toast.makeText(context, "Request sent to admin", Toast.LENGTH_SHORT).show();
//                        requestButton.setImageResource(R.drawable.request1_round1);
//                        requestButton.setEnabled(false);
//                    })
//                    .addOnFailureListener(e -> {
//                        Toast.makeText(context, "Failed to send request", Toast.LENGTH_SHORT).show();
//                        requestButton.setEnabled(true);
//                    });
//        } else {
//            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//    private void checkRequestStatus(String fileName, ImageButton requestButton, ImageButton downloadButton, CheckBox checkBox) {
//        FirebaseFirestore db = FirebaseFirestore.getInstance();
//        SharedPreferences sharedPreferences = context.getSharedPreferences("myKey", Context.MODE_PRIVATE);
//        String userId = sharedPreferences.getString("valueuid", null);
//
//        if (userId != null) {
//            db.collection("requests")
//                    .whereEqualTo("fileName", fileName)
//                    .whereEqualTo("userId", userId)
//                    .get()
//                    .addOnCompleteListener(task -> {
//                        if (task.isSuccessful() && !task.getResult().isEmpty()) {
//                            DocumentSnapshot document = task.getResult().getDocuments().get(0);
//                            String status = document.getString("status");
//                            if ("approved".equals(status)) {
//                                downloadButton.setEnabled(true);
//                                requestButton.setImageResource(R.drawable.request2_round1);//approved
//                                requestButton.setEnabled(false);
//                                downloadButton.setImageResource(R.drawable.download2_round1);//enabled
//                                checkBox.setVisibility(View.VISIBLE);
//                            } else {
//                                requestButton.setImageResource(R.drawable.request1_round1);//pending
//                                requestButton.setEnabled(false);
//                                checkBox.setVisibility(View.GONE);
//                            }
//                        } else {
//                            requestButton.setImageResource(R.drawable.request1_round1);//default
//                            requestButton.setEnabled(true);
//                            checkBox.setVisibility(View.GONE);
//                        }
//                    });
//        }
//    }
//
//    private void downloadFile(String fileName) {
//        FirebaseFirestore db = FirebaseFirestore.getInstance();
//        db.collection("file_paths")
//                .whereEqualTo("fileName", fileName)
//                .get()
//                .addOnCompleteListener(task -> {
//                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
//                        DocumentSnapshot document = task.getResult().getDocuments().get(0);
//                        String userId = document.getString("userId");
//                        if (userId != null) {
//                            String fileNameWithoutExtension = fileName.replace(".kml", "");
//                            String storagePath = "gs://reflecting-poet-381606.appspot.com/" + userId + "/" + fileNameWithoutExtension + "/" + fileName;
//                            startFileDownload(storagePath, fileName);
//                        }
//                    }
//                });
//    }
//
//    private void startFileDownload(String storagePath, String fileName) {
//        FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//        StorageReference storageFileRef = firebaseStorage.getReferenceFromUrl(storagePath);
//
//        File localFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileName);
//
//        storageFileRef.getFile(localFile)
//                .addOnSuccessListener(taskSnapshot -> {
//                    Log.d("FileListAdapter", "File downloaded: " + fileName);
//                    ((TrackingDetails) context).runOnUiThread(() ->
//                            Toast.makeText(context, "File downloaded: " + fileName, Toast.LENGTH_SHORT).show()
//                    );
//                })
//                .addOnFailureListener(exception -> {
//                    Log.e("FileListAdapter", "File download failed", exception);
//                    ((TrackingDetails) context).runOnUiThread(() ->
//                            Toast.makeText(context, "File download failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show()
//                    );
//                });
//    }
//
//    public ArrayList<String> getSelectedFileNames() {
//        return selectedFileNames;
//    }
//
//    private static class Request {
//        public String fileName;
//        public String status;
//        public String userId;
//        public String username;
//
//        public Request() {
//        }
//
//        public Request(String fileName, String status, String userId, String username) {
//            this.fileName = fileName;
//            this.status = status;
//            this.userId = userId;
//            this.username = username;
//        }
//    }
//}
