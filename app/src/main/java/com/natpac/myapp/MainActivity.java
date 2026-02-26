////Class for start splash screen activity
package com.natpac.myapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.scottyab.rootbeer.RootBeer;

import java.util.UUID;

//public class MainActivity extends Activity {
//    private Handler mWaitHandler = new Handler();
//    private static final String TAG = "my app msg";
//    private static Context _context;
//    private boolean connected = false;
//    private static MainActivity instance = new MainActivity();
//    final private int REQUEST_CODE_ASK_PERMISSIONS = 1;
//    final private int REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS = 124;
//    final private int REQUEST_CODE_FULL_ACCESS = 1;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//        Log.i(Constants.TAG, "onCreate");
//        _context  = this;
//
//
//
//            List<String> permissionsNeeded = new ArrayList<String>();
//
//            final List<String> permissionsList = new ArrayList<String>();
//            if (!addPermission(permissionsList, Manifest.permission.ACCESS_FINE_LOCATION))
//                permissionsNeeded.add("GPS");
//            if (!addPermission(permissionsList, Manifest.permission.ACCESS_COARSE_LOCATION))
//                permissionsNeeded.add("GPS");
//            if (!addPermission(permissionsList, Manifest.permission.WRITE_EXTERNAL_STORAGE))
//                permissionsNeeded.add("Storage");
//
//            if (permissionsList.size() > 0) {
//                if (Build.VERSION.SDK_INT >= 23) {
//                    if (permissionsNeeded.size() > 0) {
//                        requestPermissions(permissionsList.toArray(new String[permissionsList.size()]),
//                                REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS);
//                    }
//                }
//
//
///*                if (permissionsNeeded.size() > 0) {
//                    // Need Rationale
//                    String message = "You need to grant access to " + permissionsNeeded.get(0);
//                    for (int i = 1; i < permissionsNeeded.size(); i++)
//                        message = message + ", " + permissionsNeeded.get(i);
//                    Log.i(Constants.TAG, "message");
//                    Log.i(Constants.TAG, message);
//                    //Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
//                    showMessageOKCancel(message,
//                            new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialog, int which) {
//                                    if (Build.VERSION.SDK_INT >= 23) {
//                                        requestPermissions(permissionsList.toArray(new String[permissionsList.size()]),
//                                                REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS);
//                                    }
//                                }
//                            });
//                    return;
//                }
//*/
//                return;
//            }
//
//            if (MainActivity.getInstance(_context).isOnline()) {
//                //while(locationEnabled()) {
//                    Log.i(Constants.TAG, "You are online");
//                    mWaitHandler.postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            //The following code will execute after the 5 seconds.
//                            try {
//
//                                if (Build.VERSION.SDK_INT >= 30){
//                                    if (!Environment.isExternalStorageManager()){
//                                        Intent getpermission = new Intent();
//                                        getpermission.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//                                        startActivityForResult(getpermission, REQUEST_CODE_FULL_ACCESS);
//                                        //startActivity(getpermission);
//                                        return;
//                                    }
//                                }
//                                //Go to next page i.e, start the next activity.
//                                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
//                                startActivity(intent);
//                                //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                                finish();
//                            } catch (Exception ignored) {
//                                ignored.printStackTrace();
//                            }
//                        }
//                    }, 5000);  // Give a 5 seconds delay.
//                //}
//        }else {
//
//            Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//            //Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//            //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                openLocalFileDialogOff();
//
//
//            Log.i(Constants.TAG, "You are offline");
//
//        }
//
//
///*
//        if (MainActivity.getInstance(_context).isOnline()) {
//            Log.i(Constants.TAG, "You are online");
//
//            if (Build.VERSION.SDK_INT >= 23) {
//                if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
//                    Log.i(Constants.TAG, "Storage permission is granted");
//                    if ((checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) && (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)) {
//                        Log.i(Constants.TAG, "Location permission is granted");
//
//
//                        mWaitHandler.postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            //The following code will execute after the 5 seconds.
//                            try {
//                                //Go to next page i.e, start the next activity.
//                                Intent intent = new Intent(getApplicationContext(), Home.class);
//                                startActivity(intent);
//                                //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                                finish();
//                            } catch (Exception ignored) {
//                                ignored.printStackTrace();
//                            }
//                        }
//                    }, 5000);  // Give a 5 seconds delay.
//                    } else {
//                        Log.i(Constants.TAG, "Location permission is revoked");
//                        //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_CODE_ASK_PERMISSIONS);
//                        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE_ASK_PERMISSIONS);
//
//                    }
//
//
//                } else {
//                    Log.i(Constants.TAG, "Storage permission is revoked");
//                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE_ASK_PERMISSIONS);
//                }
//            }
//
//
//            } else {
//
//                Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                Log.i(Constants.TAG, "You are offline");
//
//            }
//
//
// */
//
//    }
//
//    //function to check internet connection availability
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
//        switch(requestCode) {
//            case REQUEST_CODE_FULL_ACCESS:
//                if (Build.VERSION.SDK_INT >= 30) {
//                    if (Environment.isExternalStorageManager()){
//                        //permission granted as per settings
//                        //Go to next page i.e, start the next activity: Login activity
//                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
//                        startActivity(intent);
//                        //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                        finish();
//                    }
//                    else{
//                        // show permission required message
//                        Toast.makeText(MainActivity.this, "Please grant required permissions to continue..", Toast.LENGTH_LONG).show();
//                        finish();
//                    }
//                }
//                break;
//        }
//        super.onActivityResult(requestCode, resultCode, data);
//    }
//        void openLocalFileDialogOff() {
//        new AlertDialog.Builder(MainActivity.this)
//                .setMessage("You are offline!!!!\nCheck your internet connection..")
//                .setPositiveButton("Retry",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                // get user input and set it to result
//                                // edit text
//                                if (MainActivity.getInstance(_context).isOnline()) {
//                                    //while(locationEnabled()) {
//                                    Log.i(Constants.TAG, "You are online");
//                                    mWaitHandler.postDelayed(new Runnable() {
//                                        @Override
//                                        public void run() {
//                                            //The following code will execute after the 5 seconds.
//                                            try {
//                                                if (Build.VERSION.SDK_INT >= 30){
//                                                    if (!Environment.isExternalStorageManager()){
//                                                        Intent getpermission = new Intent();
//                                                        getpermission.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//                                                        //startActivity(getpermission);
//                                                        startActivityForResult(getpermission, REQUEST_CODE_FULL_ACCESS);
//                                                        return;
//                                                    }
//                                                }
//                                                //Go to next page i.e, start the next activity: Login activity
//                                                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
//                                                startActivity(intent);
//                                                //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                                                finish();
//                                            } catch (Exception ignored) {
//                                                ignored.printStackTrace();
//                                            }
//                                        }
//                                    }, 2000);  // Give a 2 seconds delay.
//                                    //}
//                                }else {
//
//                                    Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                                    //Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                                    //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                                    openLocalFileDialogOff();
//
//
//                                    Log.i(Constants.TAG, "You are offline");
//
//                                }
//
//
//                            }
//                        })
//                .setNegativeButton("Cancel",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                finish();
//                            }
//                        })
//
//                .create()
//                .show();
//    }
//
//    private boolean locationEnabled () {
//        Log.i(Constants.TAG, "locationEnabled");
//        //final boolean[] le = {false};
//        LocationManager lm = (LocationManager)
//                getSystemService(Context. LOCATION_SERVICE ) ;
//        boolean gps_enabled = false;
//        boolean network_enabled = false;
//        try {
//            gps_enabled = lm.isProviderEnabled(LocationManager. GPS_PROVIDER ) ;
//        } catch (Exception e) {
//            e.printStackTrace() ;
//        }
//        try {
//            network_enabled = lm.isProviderEnabled(LocationManager. NETWORK_PROVIDER ) ;
//        } catch (Exception e) {
//            e.printStackTrace() ;
//        }
//        if (!gps_enabled && !network_enabled) {
//            Log.i(Constants.TAG, "!gps_enabled && !network_enabled");
//            new AlertDialog.Builder(MainActivity. this )
//                    .setTitle("Location services disabled")
//                    .setMessage("GetMap needs access to your location. Please turn on location access.")
//                    .setPositiveButton( "Settings" , new
//                            DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick (DialogInterface paramDialogInterface , int paramInt) {
//                                    startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                    //le[0] =true;
//                                }
//                            })
//                    .setNegativeButton( "Cancel" , null )
//                    .show() ;
//
//        }else{
//            return true;
//        }
//        return false;
//    }
//
//
//    private void showMessageOKCancel(String message, DialogInterface.OnClickListener okListener) {
//        Log.i(Constants.TAG, "showMessageOKCancel");
//        new AlertDialog.Builder(MainActivity.this)
//                .setMessage(message)
//                .setPositiveButton("OK", okListener)
//                //.setNegativeButton("Cancel", null)
//                .setCancelable(false)
//                .create()
//                .show();
//    }
//
//
//    private boolean addPermission(List<String> permissionsList, String permission) {
//        Log.i(Constants.TAG, "addPermission");
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            if (checkSelfPermission(permission) != PackageManager.PERMISSION_GRANTED) {
//                permissionsList.add(permission);
//                // Check for Rationale Option
//                return shouldShowRequestPermissionRationale(permission);
//            }
//        }
//        return true;
//    }
//
//    private static MainActivity getInstance(Context ctx) {
//        _context = ctx.getApplicationContext();
//        return instance;
//    }
//
//    private boolean isOnline(){
//        Log.i(Constants.TAG, "isOnline");
//        ConnectivityManager connectivity = (ConnectivityManager) _context.getSystemService(Context.CONNECTIVITY_SERVICE);
//        try {
//            NetworkInfo info = connectivity.getActiveNetworkInfo();
//            connected = info != null && info.isAvailable() &&
//                    info.isConnected();
//            return connected;
//        } catch (Exception e) {
//            e.printStackTrace();
//            Log.i(Constants.TAG, e.toString());
//
//        }
//        return connected;
//    }
//
//    @Override
//    public void onDestroy() {
//        super.onDestroy();
//
//        //Remove all the callbacks otherwise navigation will execute even after activity is killed or closed.
//        mWaitHandler.removeCallbacksAndMessages(null);
//    }
//
///*
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
//        switch (requestCode) {
//            case REQUEST_CODE_ASK_PERMISSIONS:
//                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    // Permission Granted
//
//                    if (MainActivity.getInstance(_context).isOnline()) {
//                        Log.i(Constants.TAG, "You are online");
//
//                        if (Build.VERSION.SDK_INT >= 23) {
//                            if ((checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) && (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)) {
//                                Log.i(Constants.TAG, "Location permission is granted");
//
//
//                                mWaitHandler.postDelayed(new Runnable() {
//                                    @Override
//                                    public void run() {
//                                        //The following code will execute after the 5 seconds.
//                                        try {
//                                            //Go to next page i.e, start the next activity.
//                                            Intent intent = new Intent(getApplicationContext(), Home.class);
//                                            startActivity(intent);
//                                            //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                                            finish();
//                                        } catch (Exception ignored) {
//                                            ignored.printStackTrace();
//                                        }
//                                    }
//                                }, 5000);  // Give a 5 seconds delay.
//                            } else {
//                                Log.i(Constants.TAG, "Location permission is revoked");
//                                //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_CODE_ASK_PERMISSIONS);
//                                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE_ASK_PERMISSIONS);
//
//                            }
//                        }
//
//
//                        } else {
//
//                        Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                        Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                        //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                        Log.i(Constants.TAG, "You are offline");
//
//                    }
//
//
//                    //insertDummyContact();
//                } else {
//                    // Permission Denied
//                    Toast.makeText(MainActivity.this, "Allow GetMap to access your storage and location!!!", Toast.LENGTH_SHORT)
//                            .show();
//                }
//                break;
//            default:
//                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        }
//    }
//*/
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
//        Log.i(Constants.TAG, "onRequestPermissionsResult");
//        switch (requestCode) {
//            case REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS:
//            {
//                Map<String, Integer> perms = new HashMap<String, Integer>();
//                // Initial
//                perms.put(Manifest.permission.ACCESS_FINE_LOCATION, PackageManager.PERMISSION_GRANTED);
//                perms.put(Manifest.permission.ACCESS_COARSE_LOCATION, PackageManager.PERMISSION_GRANTED);
//                perms.put(Manifest.permission.WRITE_EXTERNAL_STORAGE, PackageManager.PERMISSION_GRANTED);
//                // Fill with results
//                for (int i = 0; i < permissions.length; i++)
//                    perms.put(permissions[i], grantResults[i]);
//                // Check for ACCESS_FINE_LOCATION
//                if (perms.get(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
//                        && perms.get(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
//                        && perms.get(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
//                    // All Permissions Granted
//
//                    if (MainActivity.getInstance(_context).isOnline()) {
//
//                        //if(locationEnabled()) {
//                        Log.i(Constants.TAG, "onRequest online");
//                        mWaitHandler.postDelayed(new Runnable() {
//                            @Override
//                            public void run() {
//                                //The following code will execute after the 5 seconds.
//                                try {
//
//                                    if (Build.VERSION.SDK_INT >= 30){
//                                        if (!Environment.isExternalStorageManager()){
//                                            Intent getpermission = new Intent();
//                                            getpermission.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//                                            //startActivity(getpermission);
//                                            startActivityForResult(getpermission, REQUEST_CODE_FULL_ACCESS);
//                                            return;
//                                        }
//                                    }
//
//                                    //Go to next page i.e, start the next activity.
//                                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
//                                    startActivity(intent);
//                                    //Let's Finish Splash Activity since we don't want to show this when user press back button.
//                                    finish();
//                                } catch (Exception ignored) {
//                                    ignored.printStackTrace();
//                                }
//                            }
//                        }, 5000);  // Give a 5 seconds delay.
//                    //}
//                    }else {
//
//                        Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                        //Toast.makeText(MainActivity.this, "You are offline!!!!\nCheck your internet connection..", Toast.LENGTH_LONG).show();
//                        //ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                        new AlertDialog.Builder(MainActivity.this)
//                                .setMessage("You are offline!!!!\nCheck your internet connection..")
//                                .setPositiveButton("OK", null)
//                                .setNegativeButton("Cancel", null)
//                                .create()
//                                .show();
//                        Log.i(Constants.TAG, "You are offline");
//
//                    }
//
//
//
//
//                } else {
//                    // Permission Denied
//                    Toast.makeText(MainActivity.this, "Please Allow all permissions required..", Toast.LENGTH_SHORT)
//                            .show();
//                    new AlertDialog.Builder(MainActivity.this)
//                            .setMessage("Please Allow all permissions required..")
//                            .setPositiveButton("OK", null)
//                            .setNegativeButton("Cancel", null)
//                            .create()
//                            .show();
//
//
//                }
//            }
//            break;
//            default:
//                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        }
//    }
//
//
//}
//
//
//


//14/3/25

//
//public class MainActivity extends Activity {
//
//    // Constants for permission requests
//    private static final int PERMISSION_REQUEST_CODE = 124;
//    private static final int REQUEST_CODE_FULL_ACCESS = 1;
//    private static final int REQUEST_CODE_BACKGROUND_LOCATION = 2;
//
//    // Context and Handler for managing app flow
//    private static Context _context;
//    private Handler mWaitHandler = new Handler();
//    private static final String TAG = "MainActivity";
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//        _context = this;
//
//        Log.i(TAG, "App started. Checking permissions and internet connection.");
//
//        // Check permissions and internet connection
//        if (!checkAllPermissions()) {
//            Log.i(TAG, "Permissions not granted. Requesting permissions.");
//            requestAllPermissions();
//        } else if (isOnline()) {
//            Log.i(TAG, "All permissions granted and device is online. Starting splash screen.");
//            startSplashScreen();
//        } else {
//            Log.i(TAG, "Device is offline. Showing error message.");
//            openLocalFileDialogOff();
//        }
//    }
//
//    // Check if all required permissions are granted
//    private boolean checkAllPermissions() {
//        Log.i(TAG, "Checking permissions.");
//
//        // Check location permissions
//        int accessFineLocation = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_FINE_LOCATION);
//        int accessCoarseLocation = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_COARSE_LOCATION);
//
//        // Check camera permission
//        int accessCamera = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.CAMERA);
//
//        // Check storage permissions
//        int accessWriteStorage = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE);
//        boolean isStorageGranted;
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
//            Log.i(TAG, "Android 13+ detected. Checking media permissions.");
//            int accessImages = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.READ_MEDIA_IMAGES);
//            int accessVideos = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.READ_MEDIA_VIDEO);
//            int accessAudio = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.READ_MEDIA_AUDIO);
//            isStorageGranted = (accessImages == PackageManager.PERMISSION_GRANTED ||
//                    accessVideos == PackageManager.PERMISSION_GRANTED ||
//                    accessAudio == PackageManager.PERMISSION_GRANTED);
//        } else { // Android 12 and below
//            Log.i(TAG, "Android 12 or below detected. Checking storage permission.");
//            int accessStorage = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.READ_EXTERNAL_STORAGE);
//            isStorageGranted = (accessStorage == PackageManager.PERMISSION_GRANTED);
//        }
//
//        // Check background location permission (Android 10+)
//        boolean isBackgroundLocationGranted = true;
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
//            int accessBackgroundLocation = ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_BACKGROUND_LOCATION);
//            isBackgroundLocationGranted = (accessBackgroundLocation == PackageManager.PERMISSION_GRANTED);
//        }
//
//        // Check if all permissions are granted
//        boolean allPermissionsGranted = accessFineLocation == PackageManager.PERMISSION_GRANTED &&
//                accessCoarseLocation == PackageManager.PERMISSION_GRANTED &&
//                accessCamera == PackageManager.PERMISSION_GRANTED &&
//                accessWriteStorage == PackageManager.PERMISSION_GRANTED &&
//                isStorageGranted &&
//                isBackgroundLocationGranted;
//
//        Log.i(TAG, "All permissions granted: " + allPermissionsGranted);
//        return allPermissionsGranted;
//    }
//
//    // Request all required permissions
//    private void requestAllPermissions() {
//        Log.i(TAG, "Requesting permissions.");
//
//        List<String> permissionsList = new ArrayList<>();
//
//        // Add location permissions
//        permissionsList.add(Manifest.permission.ACCESS_FINE_LOCATION);
//        permissionsList.add(Manifest.permission.ACCESS_COARSE_LOCATION);
//
//        // Add camera permission
//        permissionsList.add(Manifest.permission.CAMERA);
//
//        // Add storage permissions
//        permissionsList.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
//            Log.i(TAG, "Adding media permissions for Android 13+.");
//            permissionsList.add(Manifest.permission.READ_MEDIA_IMAGES);
//            permissionsList.add(Manifest.permission.READ_MEDIA_VIDEO);
//            permissionsList.add(Manifest.permission.READ_MEDIA_AUDIO);
//        } else { // Android 12 and below
//            Log.i(TAG, "Adding storage permission for Android 12 and below.");
//            permissionsList.add(Manifest.permission.READ_EXTERNAL_STORAGE);
//        }
//
//        // Add background location permission (Android 10+)
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
//            permissionsList.add(Manifest.permission.ACCESS_BACKGROUND_LOCATION);
//        }
//
//        // Request permissions
//        ActivityCompat.requestPermissions(this, permissionsList.toArray(new String[0]), PERMISSION_REQUEST_CODE);
//    }
//
//    // Check internet connectivity
//    private boolean isOnline() {
//        Log.i(TAG, "Checking internet connectivity.");
//        ConnectivityManager connectivity = (ConnectivityManager) _context.getSystemService(Context.CONNECTIVITY_SERVICE);
//        NetworkInfo info = connectivity.getActiveNetworkInfo();
//        boolean isOnline = info != null && info.isAvailable() && info.isConnected();
//
//        Log.i(TAG, "Device is online: " + isOnline);
//        return isOnline;
//    }
//
//    // Start splash screen and navigate to login after delay
//    private void startSplashScreen() {
//        Log.i(TAG, "Starting splash screen with 5-second delay.");
//
//        mWaitHandler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    Log.i(TAG, "Splash screen delay completed. Navigating to login screen.");
//                    navigateToLogin();
//                } catch (Exception e) {
//                    Log.e(TAG, "Error in splash screen: " + e.getMessage());
//                }
//            }
//        }, 5000); // 5-second delay
//    }
//
//    // Navigate to the login screen
//    private void navigateToLogin() {
//        Log.i(TAG, "Navigating to login screen.");
//        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
//        startActivity(intent);
//        finish();
//    }
//
//    // Handle permission results
////    @Override
////    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
////        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
////
////        if (requestCode == PERMISSION_REQUEST_CODE) {
////            Log.i(TAG, "Permission request result received.");
////
////            Map<String, Integer> permissionResults = getPermissionResults(permissions, grantResults);
////
////            boolean allPermissionsGranted = true;
////            for (int value : permissionResults.values()) {
////                if (value != PackageManager.PERMISSION_GRANTED) {
////                    allPermissionsGranted = false;
////                    break;
////                }
////            }
////
////            if (allPermissionsGranted) {
////                Log.i(TAG, "All permissions granted.");
////                Toast.makeText(this, "All Permissions Granted", Toast.LENGTH_LONG).show();
////
////                if (isOnline()) {
////                    Log.i(TAG, "Device is online. Starting splash screen.");
////                    startSplashScreen();
////                } else {
////                    Log.i(TAG, "Device is offline. Showing error message.");
////                    openLocalFileDialogOff();
////                }
////            } else {
////                Log.i(TAG, "Some permissions not granted.");
////                Toast.makeText(this, "Some Permissions Not Granted", Toast.LENGTH_LONG).show();
////                // Optionally, request denied permissions again or show a rationale.
////            }
////        }
////    }
//
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//
//        if (requestCode == PERMISSION_REQUEST_CODE) {
//            Log.i(TAG, "Permission request result received.");
//
//            // Map to store permission results
//            Map<String, Integer> permissionResults = new HashMap<>();
//
//            // Populate the map with permission results
//            for (int i = 0; i < permissions.length; i++) {
//                permissionResults.put(permissions[i], grantResults[i]);
//            }
//
//            // Check if all permissions are granted
//            boolean allPermissionsGranted = true;
//            for (int value : permissionResults.values()) {
//                if (value != PackageManager.PERMISSION_GRANTED) {
//                    allPermissionsGranted = false;
//                    break;
//                }
//            }
//
//            if (allPermissionsGranted) {
//                Log.i(TAG, "All permissions granted.");
//                Toast.makeText(this, "All Permissions Granted", Toast.LENGTH_LONG).show();
//
//                if (isOnline()) {
//                    Log.i(TAG, "Device is online. Starting splash screen.");
//                    startSplashScreen();
//                } else {
//                    Log.i(TAG, "Device is offline. Showing error message.");
//                    openLocalFileDialogOff();
//                }
//            } else {
//                Log.i(TAG, "Some permissions not granted.");
//
//                // Identify which permissions were denied
//                StringBuilder deniedPermissions = new StringBuilder("Denied Permissions:\n");
//                for (Map.Entry<String, Integer> entry : permissionResults.entrySet()) {
//                    if (entry.getValue() == PackageManager.PERMISSION_DENIED) {
//                        deniedPermissions.append(entry.getKey()).append("\n");
//                    }
//                }
//
//                // Show a message with the denied permissions
//                Toast.makeText(this, deniedPermissions.toString(), Toast.LENGTH_LONG).show();
//
//                // Optionally, request denied permissions again or show a rationale
//                new AlertDialog.Builder(this)
//                        .setMessage("The following permissions are required:\n" + deniedPermissions.toString())
//                        .setPositiveButton("Retry", new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialog, int which) {
//                                requestAllPermissions(); // Retry requesting permissions
//                            }
//                        })
//                        .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialog, int which) {
//                                finish(); // Close the app if the user cancels
//                            }
//                        })
//                        .create()
//                        .show();
//            }
//        }
//    }
//
//    // Helper method to get permission results
//    private Map<String, Integer> getPermissionResults(@NonNull String[] permissions, @NonNull int[] grantResults) {
//        Log.i(TAG, "Mapping permission results.");
//
//        Map<String, Integer> permissionResults = new HashMap<>();
//
//        // Initialize all permissions as denied
//        permissionResults.put(Manifest.permission.ACCESS_FINE_LOCATION, PackageManager.PERMISSION_DENIED);
//        permissionResults.put(Manifest.permission.ACCESS_COARSE_LOCATION, PackageManager.PERMISSION_DENIED);
//        permissionResults.put(Manifest.permission.CAMERA, PackageManager.PERMISSION_DENIED);
//        permissionResults.put(Manifest.permission.WRITE_EXTERNAL_STORAGE, PackageManager.PERMISSION_DENIED);
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
//            permissionResults.put(Manifest.permission.READ_MEDIA_IMAGES, PackageManager.PERMISSION_DENIED);
//            permissionResults.put(Manifest.permission.READ_MEDIA_VIDEO, PackageManager.PERMISSION_DENIED);
//            permissionResults.put(Manifest.permission.READ_MEDIA_AUDIO, PackageManager.PERMISSION_DENIED);
//        } else { // Android 12 and below
//            permissionResults.put(Manifest.permission.READ_EXTERNAL_STORAGE, PackageManager.PERMISSION_DENIED);
//        }
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) { // Android 10+
//            permissionResults.put(Manifest.permission.ACCESS_BACKGROUND_LOCATION, PackageManager.PERMISSION_DENIED);
//        }
//
//        // Populate results
//        for (int i = 0; i < permissions.length; i++) {
//            permissionResults.put(permissions[i], grantResults[i]);
//        }
//
//        return permissionResults;
//    }
//
//    // Handle offline scenario with retry option
//    private void openLocalFileDialogOff() {
//        new AlertDialog.Builder(MainActivity.this)
//                .setMessage("You are offline!!!!\nCheck your internet connection..")
//                .setPositiveButton("Retry", new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog, int id) {
//                        if (isOnline()) {
//                            startSplashScreen();
//                        } else {
//                            openLocalFileDialogOff();
//                        }
//                    }
//                })
//                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog, int id) {
//                        finish();
//                    }
//                })
//                .create()
//                .show();
//    }
//
//    @Override
//    protected void onDestroy() {
//        super.onDestroy();
//        Log.i(TAG, "Activity destroyed. Removing callbacks.");
//        mWaitHandler.removeCallbacksAndMessages(null);
//    }
//}





//new 14/3/25



public class MainActivity extends Activity {

    private static final int PERMISSION_REQUEST_CODE = 124;
    private static final String TAG = "MainActivity";

    // List of permissions to request (order matters)
    private final String[] REQUIRED_PERMISSIONS = {
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.CAMERA,
            Manifest.permission.WRITE_EXTERNAL_STORAGE, // For Android 12 and below
    };

    // Additional permissions for Android 10+ (API 29+) and Android 13+ (API 33+)
    private final String[] OPTIONAL_PERMISSIONS = {
            Manifest.permission.ACCESS_BACKGROUND_LOCATION, // Android 10+
            Manifest.permission.READ_MEDIA_IMAGES, // Android 13+
            Manifest.permission.READ_MEDIA_VIDEO, // Android 13+
            Manifest.permission.READ_MEDIA_AUDIO  // Android 13+
    };

    private int currentPermissionIndex = 0; // Track permission request index

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Utils.initStorageDir(getApplicationContext());


        //  Add root detection here
        if (RootCheckUtil.isDeviceRooted(this)) {
            Toast.makeText(this, " This device is rooted or unsafe. App will exit.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        Log.i(TAG, "App started. Checking permissions.");


        //root check
        if (isDeviceRooted()) {
            // Step 3: Show warning and stop app
            Toast.makeText(this, " Rooted device detected. App cannot run.", Toast.LENGTH_LONG).show();
            finish(); // Close the app
            return;
        }

        // Play Integrity check
        checkPlayIntegrity();

        // Start permission check
        requestNextPermission();
    }
    // check if the device is rooted
    private boolean isDeviceRooted() {
        RootBeer rootBeer = new RootBeer(this);
        return rootBeer.isRooted(); // true if rooted
    }
    @Override
    protected void onResume() {
        super.onResume();

        if (RootCheckUtil.isDeviceRooted(this)) {
            Toast.makeText(this, " Rooted or unsafe device detected. App closing.", Toast.LENGTH_LONG).show();
            finish();
        }
    }


    private void checkPlayIntegrity() {
        IntegrityManager integrityManager = IntegrityManagerFactory.create(this);
        String nonce = UUID.randomUUID().toString(); // Secure random string
        long cloudProjectNumber = 802590188226L; // Replace with your GCP project number

        IntegrityTokenRequest request = IntegrityTokenRequest.builder()
                .setNonce(nonce)
                .setCloudProjectNumber(cloudProjectNumber)
                .build();

        integrityManager.requestIntegrityToken(request)
                .addOnSuccessListener(response -> {
                    String integrityToken = response.token();
                    Log.i(TAG, "Play Integrity token received successfully.");
                    // You can verify token on your backend server
                })
                .addOnFailureListener(e -> {
                    Log.e(TAG, "Failed to get Play Integrity token: " + e.getMessage());
                    Toast.makeText(this, "Device integrity check failed.", Toast.LENGTH_LONG).show();
                    finish();
                });
    }

    //  Check & Request each permission one by one
    private void requestNextPermission() {
        String[] permissionsToCheck = REQUIRED_PERMISSIONS;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) { // Android 10+
            permissionsToCheck = concatArrays(REQUIRED_PERMISSIONS, OPTIONAL_PERMISSIONS);
        }

        if (currentPermissionIndex < permissionsToCheck.length) {
            String permission = permissionsToCheck[currentPermissionIndex];
            if (ActivityCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                Log.i(TAG, "Requesting permission: " + permission);
                ActivityCompat.requestPermissions(this, new String[]{permission}, PERMISSION_REQUEST_CODE);
            } else {
                // Permission already granted, move to the next
                currentPermissionIndex++;
                requestNextPermission();
            }
        } else {
            Log.i(TAG, "All permissions granted. Proceeding...");
            startSplashScreen();
        }
    }

    //  Handle permission results & move to next permission
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.i(TAG, "Permission granted: " + permissions[0]);
            } else {
                Log.w(TAG, "Permission denied: " + permissions[0]);
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, permissions[0])) {
                    // Show rationale if needed
                    showPermissionRationale(permissions[0]);
                }
            }
            // Move to the next permission
            currentPermissionIndex++;
            requestNextPermission();
        }
    }

    //  Explain why permission is needed
    private void showPermissionRationale(final String permission) {
        new AlertDialog.Builder(this)
                .setTitle("Permission Required")
                .setMessage("This app needs " + permission + " to function correctly.")
                .setPositiveButton("Allow", (dialog, which) -> ActivityCompat.requestPermissions(MainActivity.this, new String[]{permission}, PERMISSION_REQUEST_CODE))
                .setNegativeButton("Deny", (dialog, which) -> {
                    Log.w(TAG, "User denied permission: " + permission);
                })
                .create()
                .show();
    }

    //  Merge required & optional permissions
    private String[] concatArrays(String[] arr1, String[] arr2) {
        String[] result = new String[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, result, 0, arr1.length);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);
        return result;
    }

    //  Start splash screen if all permissions granted
    private void startSplashScreen() {
        Log.i(TAG, "Starting splash screen.");
        startActivity(new Intent(MainActivity.this, LoginActivity.class));
        finish();
    }
}
