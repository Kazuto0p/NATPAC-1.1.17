package com.natpac.myapp;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.FirebaseStorage;

import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import org.osmdroid.views.overlay.ScaleBarOverlay;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Global_Track extends AppCompatActivity implements LocationListener {
    private static final int REQUEST_LOCATION_PERMISSION = 1;

    private MapView mapView;
    private Context ctx;
    private LocationManager locationManager;
    private FirebaseFirestore db;
    private List<String> approvedKmlFiles;
    private Marker currentLocationMarker;

    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        org.osmdroid.config.IConfigurationProvider osmConf = Configuration.getInstance();
        File basePath = new File(getCacheDir().getAbsolutePath(), "osmdroid");
        osmConf.setOsmdroidBasePath(basePath);
        File tileCache = new File(osmConf.getOsmdroidBasePath().getAbsolutePath(), "tile");
        osmConf.setOsmdroidTileCache(tileCache);
        //Configuration.getInstance().setUserAgentValue(userAgent);

        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View v = inflater.inflate(R.layout.activity_global_track, null);
        setContentView(v);

        mapView = findViewById(R.id.mapview);
        setupMap();

        fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(Global_Track.this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(Global_Track.this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_LOCATION_PERMISSION);
                } else {
                    getCurrentLocation();
                }
            }
        });

        db = FirebaseFirestore.getInstance();
        approvedKmlFiles = new ArrayList<>();
        fetchApprovedKmlFiles();

        String username = getSharedPreferences("myKey", MODE_PRIVATE).getString("value", "");
//        Toast.makeText(Global_Track.this, "Welcome " + username, Toast.LENGTH_LONG).show();

        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.getBackground().setAlpha(140);
    }

    private void setupMap() {
        ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE));

        mapView.setUseDataConnection(true);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(true);
        mapView.setTilesScaledToDpi(true);
        mapView.setMinZoomLevel(1.0);
        mapView.setMaxZoomLevel(19.0);

        ScaleBarOverlay myScaleBarOverlay = new ScaleBarOverlay(mapView);
        mapView.getOverlays().add(myScaleBarOverlay);
    }

    private void getCurrentLocation() {
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, this);
        }
    }

    @Override
    public void onLocationChanged(@NonNull Location location) {
        GeoPoint currentLocation = new GeoPoint(location.getLatitude(), location.getLongitude());
        mapView.getController().setZoom(19.0);
        mapView.getController().setCenter(currentLocation);

        if (currentLocationMarker == null) {
            currentLocationMarker = new Marker(mapView);
//            currentLocationMarker.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_location));
            currentLocationMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

            mapView.getOverlays().add(currentLocationMarker);
        }
        currentLocationMarker.setPosition(currentLocation);
        mapView.invalidate();
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {}

    @Override
    public void onProviderEnabled(@NonNull String provider) {}

    @Override
    public void onProviderDisabled(@NonNull String provider) {}

    private void fetchApprovedKmlFiles() {
        db.collection("file_paths")
                .whereEqualTo("status", "approved")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String fileName = document.getString("fileName");
                            approvedKmlFiles.add(fileName);
                        }
                        for (String fileName : approvedKmlFiles) {
                            downloadFile(fileName);
                        }
                    } else {
                        Toast.makeText(this, "Error getting documents.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void downloadFile(String fileName) {
        db.collection("file_paths")
                .whereEqualTo("fileName", fileName)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        DocumentSnapshot document = task.getResult().getDocuments().get(0);
                        String userId = document.getString("userId");
                        if (userId != null) {
                            String fileNameWithoutExtension = fileName.replace(".kml", "");
                            String storagePath = "gs://reflecting-poet-381606.appspot.com/" + userId + "/" + fileNameWithoutExtension + "/" + fileName;
                            startFileDownload(storagePath, fileName);
                        }
                    }
                });
    }

    private void startFileDownload(String storagePath, String fileName) {
        StorageReference storageReference = FirebaseStorage.getInstance().getReferenceFromUrl(storagePath);
        File localFile = new File(getExternalFilesDir(null), "Documents/kml/GlobalTrack/" + fileName);

        if (!localFile.getParentFile().exists()) {
            localFile.getParentFile().mkdirs();
        }

        storageReference.getFile(localFile).addOnSuccessListener(taskSnapshot -> {
            processKmlFiles();
        }).addOnFailureListener(exception -> {
            Toast.makeText(Global_Track.this, "Failed to download file: " + fileName, Toast.LENGTH_SHORT).show();
        });
    }

    private void processKmlFiles() {
        File downloadDir = new File(getExternalFilesDir(null), "Documents/kml/GlobalTrack");
        List<Integer> colors = Arrays.asList(Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.CYAN, Color.MAGENTA);
        int colorIndex = 0;

        for (String fileName : approvedKmlFiles) {
            File file = new File(downloadDir, fileName);
            if (file.exists()) {
                try (FileInputStream inputStream = new FileInputStream(file)) {
                    List<GeoPoint> geoPoints = parseKmlFile(inputStream);
                    drawTrackLine(geoPoints, colors.get(colorIndex % colors.size()));
                    colorIndex++;
                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(this, "Error processing file: " + fileName, Toast.LENGTH_SHORT).show();
                }
            } else {
                Log.e("Global_Track", "File not found: " + fileName);
                Toast.makeText(this, "File not found: " + fileName, Toast.LENGTH_SHORT).show();
            }
        }
    }

    private List<GeoPoint> parseKmlFile(InputStream inputStream) {
        List<GeoPoint> geoPoints = new ArrayList<>();
        List<PlacemarkData> placemarkDataList = new ArrayList<>();

        try {
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            XmlPullParser parser = factory.newPullParser();
            parser.setInput(inputStream, null);
            int eventType = parser.getEventType();
            boolean inTrack = false;
            boolean inPlacemark = false;
            PlacemarkData placemarkData = null;

            while (eventType != XmlPullParser.END_DOCUMENT) {
                String name = null;
                switch (eventType) {
                    case XmlPullParser.START_TAG:
                        name = parser.getName();
                        if (name.equalsIgnoreCase("gx:Track")) {
                            inTrack = true;
                        } else if (inTrack && name.equalsIgnoreCase("gx:coord")) {
                            String[] coord = parser.nextText().split(" ");
                            double lon = Double.parseDouble(coord[0]);
                            double lat = Double.parseDouble(coord[1]);
                            geoPoints.add(new GeoPoint(lat, lon));
                        } else if (name.equalsIgnoreCase("Placemark")) {
                            inPlacemark = true;
                            placemarkData = new PlacemarkData();
                        } else if (inPlacemark && name.equalsIgnoreCase("name")) {
                            if (placemarkData != null) {
                                placemarkData.setName(parser.nextText());
                            }
                        } else if (inPlacemark && name.equalsIgnoreCase("description")) {
                            if (placemarkData != null) {
                                placemarkData.setDescription(parser.nextText());
                            }
                        } else if (inPlacemark && name.equalsIgnoreCase("coordinates")) {
                            if (placemarkData != null) {
                                String[] coord = parser.nextText().split(",");
                                double lon = Double.parseDouble(coord[0]);
                                double lat = Double.parseDouble(coord[1]);
                                placemarkData.setGeoPoint(new GeoPoint(lat, lon));
                            }
                        }
                        break;

                    case XmlPullParser.END_TAG:
                        name = parser.getName();
                        if (name.equalsIgnoreCase("gx:Track")) {
                            inTrack = false;
                        } else if (name.equalsIgnoreCase("Placemark")) {
                            inPlacemark = false;
                            if (placemarkData != null) {
                                placemarkDataList.add(placemarkData);
                            }
                        }
                        break;
                }
                eventType = parser.next();
            }
        } catch (XmlPullParserException | IOException e) {
            e.printStackTrace();
        }

        drawPoints(placemarkDataList);

        return geoPoints;
    }

    private void drawTrackLine(List<GeoPoint> geoPoints, int color) {
        if (geoPoints.size() > 0) {
            Polyline polyline = new Polyline();
            polyline.setPoints(geoPoints);
            polyline.setWidth(5f);
            polyline.setColor(color);
            mapView.getOverlays().add(polyline);
            mapView.invalidate();
        } else {
            Log.e("Global_Track", "No geoPoints to draw track line.");
        }
    }

    private void drawPoints(List<PlacemarkData> placemarkDataList) {
        for (PlacemarkData placemarkData : placemarkDataList) {
            if (placemarkData.getGeoPoint() != null) {
                Marker marker = new Marker(mapView);
                marker.setPosition(placemarkData.getGeoPoint());
                marker.setTitle(placemarkData.getName());
                marker.setSnippet(placemarkData.getDescription());
                mapView.getOverlays().add(marker);
            } else {
                Log.e("Global_Track", "GeoPoint is null for placemark: " + placemarkData.getName());
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Clear all overlays from the map
        mapView.getOverlays().clear();
        mapView.invalidate();

        // Delete all downloaded KML files
        File downloadDir = new File(getExternalFilesDir(null), "Documents/kml/GlobalTrack");
        if (downloadDir.exists() && downloadDir.isDirectory()) {
            for (File file : downloadDir.listFiles()) {
                file.delete();
            }
        }
    }

    class PlacemarkData {
        private String name;
        private String description;
        private GeoPoint geoPoint;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public GeoPoint getGeoPoint() {
            return geoPoint;
        }

        public void setGeoPoint(GeoPoint geoPoint) {
            this.geoPoint = geoPoint;
        }
    }
}
