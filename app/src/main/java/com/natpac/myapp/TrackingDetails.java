package com.natpac.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashSet;

public class TrackingDetails extends AppCompatActivity {

    private FirebaseFirestore db;
    private ListView listView;
    private ArrayList<String> fileNames;
    private FileListAdapter adapter;
    private SwipeRefreshLayout swipeRefreshLayout;
    private Button generateButton;

    private double currentLatitude;  // abhi
    private double currentLongitude;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracking_details);


        String locationStatus = getIntent().getStringExtra("location_status");   // abhi 22/8/24

        listView = findViewById(R.id.tracking_details_list_view);
        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout);
        generateButton = findViewById(R.id.generate_button);
        fileNames = new ArrayList<>();
        adapter = new FileListAdapter(this, fileNames);
        listView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        // Check if location is valid
        if ("invalid".equals(locationStatus)) {          // abhi 22/8/24
            // If the location is invalid, show a message to the user
            Toast.makeText(this, "Location not retrieved. Listing is not possible.", Toast.LENGTH_LONG).show();
        } else {
            // Retrieve the latitude and longitude from the Intent
            currentLatitude = getIntent().getDoubleExtra("latitude", 0.0);
            currentLongitude = getIntent().getDoubleExtra("longitude", 0.0);

            // Fetch file names based on valid location
            fetchFileNames();
        }


        // fetchFileNames();

        swipeRefreshLayout.setOnRefreshListener(this::fetchFileNames);

        generateButton.setOnClickListener(v -> {
            ArrayList<String> selectedFileNames = adapter.getSelectedFileNames();
            ArrayList<String> downloadedFileNames = selectedFileNames;

            if (selectedFileNames.size() == 1) {
                Intent intent = new Intent(TrackingDetails.this, Home.class);
//                Intent intent = new Intent(TrackingDetails.this, Global_Track.class);
//                intent.putStringArrayListExtra("selectedFileNames", selectedFileNames);
                intent.putStringArrayListExtra("downloadedFileNames", downloadedFileNames);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please select only one file to preview", Toast.LENGTH_SHORT).show();
            }
        });
    }

//    private void fetchFileNames() {
//        //actually need approval in both file_paths and tracks.for temporary using here tracks instead of file_paths .
//        db.collection("tracks")
//                .whereEqualTo("status", "approved")
//                .get()
//                .addOnCompleteListener(task -> {
//                    if (task.isSuccessful()) {
//                        fileNames.clear();
//                        for (QueryDocumentSnapshot document : task.getResult()) {
//                            String fileName = document.getString("filename");
//                            if (fileName != null) {
//                                fileNames.add(fileName);
//                            }
//                        }
//                        adapter.notifyDataSetChanged();
//                    } else {
//                        // Handle the error
//                    }
//                    swipeRefreshLayout.setRefreshing(false);
//                });
//    }



    private double getRadiusFromSharedPreferences() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPreferences", MODE_PRIVATE);
        String radiusString = sharedPreferences.getString("radius", "5.0"); // Replace "0.0" with a default value if needed
        return Double.parseDouble(radiusString);
    }

    private double[] calculateBoundingBox(double latitude, double longitude, double radiusInKm) {
        double latRadian = Math.toRadians(latitude);
        double degLatKm = 110.574235;
        double degLongKm = 110.572833 * Math.cos(latRadian);
        double deltaLat = radiusInKm / degLatKm;
        double deltaLong = radiusInKm / degLongKm;

        double minLat = latitude - deltaLat;
        double maxLat = latitude + deltaLat;
        double minLong = longitude - deltaLong;
        double maxLong = longitude + deltaLong;

        return new double[]{minLat, minLong, maxLat, maxLong};
    }


//    private void fetchFileNames() {
//        double searchRadius = getRadiusFromSharedPreferences();
//        double[] boundingBox = calculateBoundingBox(currentLatitude, currentLongitude, searchRadius);
//
//        // Clear the list of filenames before fetching new ones
//        fileNames.clear();
//
//        // Fetch filenames within the specified radius based on midpoint
//        db.collection("tracks")
//                .whereGreaterThanOrEqualTo("midpoint", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
//                .whereLessThanOrEqualTo("midpoint", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
//                .whereEqualTo("status", "approved")
//                .get()
//                .addOnCompleteListener(task -> {
//                    if (task.isSuccessful()) {
//                        for (QueryDocumentSnapshot document : task.getResult()) {
//                            String filename = document.getString("filename");
//                            if (filename != null) {
//                                fileNames.add(filename);
//                            }
//                        }
//                        adapter.notifyDataSetChanged();
//                    } else {
//                        // Handle the error
//                    }
//                    swipeRefreshLayout.setRefreshing(false);
//                });
//
//        // Fetch filenames within the specified radius based on start_location
//        db.collection("tracks")
//                .whereGreaterThanOrEqualTo("start_location", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
//                .whereLessThanOrEqualTo("start_location", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
//                .whereEqualTo("status", "approved")
//                .get()
//                .addOnCompleteListener(task -> {
//                    if (task.isSuccessful()) {
//                        for (QueryDocumentSnapshot document : task.getResult()) {
//                            String filename = document.getString("filename");
//                            if (filename != null) {
//                                fileNames.add(filename);
//                            }
//                        }
//                        adapter.notifyDataSetChanged();
//                    } else {
//                        // Handle the error
//                    }
//                    swipeRefreshLayout.setRefreshing(false);
//                });
//
//        // Fetch filenames within the specified radius based on stop_location
//        db.collection("tracks")
//                .whereGreaterThanOrEqualTo("stop_location", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
//                .whereLessThanOrEqualTo("stop_location", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
//                .whereEqualTo("status", "approved")
//                .get()
//                .addOnCompleteListener(task -> {
//                    if (task.isSuccessful()) {
//                        for (QueryDocumentSnapshot document : task.getResult()) {
//                            String filename = document.getString("filename");
//                            if (filename != null) {
//                                fileNames.add(filename);
//                            }
//                        }
//                        adapter.notifyDataSetChanged();
//                    } else {
//                        // Handle the error
//                    }
//                    swipeRefreshLayout.setRefreshing(false);
//                });
//    }


    private void fetchFileNames() {
        double searchRadius = getRadiusFromSharedPreferences();
        double[] boundingBox = calculateBoundingBox(currentLatitude, currentLongitude, searchRadius);

        // Use a HashSet to store filenames without duplicates
        HashSet<String> uniqueFileNames = new HashSet<>();

        // Fetch filenames within the specified radius based on midpoint
        db.collection("tracks")
                .whereGreaterThanOrEqualTo("midpoint", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
                .whereLessThanOrEqualTo("midpoint", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
                .whereEqualTo("status", "approved")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String filename = document.getString("filename");
                            if (filename != null) {
                                uniqueFileNames.add(filename); // Add to HashSet
                            }
                        }
                        fetchFromStartLocation(uniqueFileNames, boundingBox); // Call next query
                    } else {
                        // Handle the error
                        swipeRefreshLayout.setRefreshing(false);
                    }
                });
    }

    private void fetchFromStartLocation(HashSet<String> uniqueFileNames, double[] boundingBox) {
        db.collection("tracks")
                .whereGreaterThanOrEqualTo("start_location", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
                .whereLessThanOrEqualTo("start_location", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
                .whereEqualTo("status", "approved")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String filename = document.getString("filename");
                            if (filename != null) {
                                uniqueFileNames.add(filename); // Add to HashSet
                            }
                        }
                        fetchFromStopLocation(uniqueFileNames, boundingBox); // Call next query
                    } else {
                        // Handle the error
                        swipeRefreshLayout.setRefreshing(false);
                    }
                });
    }

    private void fetchFromStopLocation(HashSet<String> uniqueFileNames, double[] boundingBox) {
        db.collection("tracks")
                .whereGreaterThanOrEqualTo("stop_location", new com.google.firebase.firestore.GeoPoint(boundingBox[0], boundingBox[1]))
                .whereLessThanOrEqualTo("stop_location", new com.google.firebase.firestore.GeoPoint(boundingBox[2], boundingBox[3]))
                .whereEqualTo("status", "approved")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String filename = document.getString("filename");
                            if (filename != null) {
                                uniqueFileNames.add(filename); // Add to HashSet
                            }
                        }
                        // Convert HashSet to List and update the adapter
                        fileNames.clear();
                        fileNames.addAll(uniqueFileNames);
                         adapter.notifyDataSetChanged();
                    } else {
                        // Handle the error
                    }
                    swipeRefreshLayout.setRefreshing(false);
                });
    }

}
