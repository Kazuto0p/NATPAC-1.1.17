package com.natpac.myapp;////Class for map screen activity
//package com.natpac.myapp;
//
//import android.Manifest;
//import android.app.Activity;
//import android.app.AlertDialog;
//import android.app.Dialog;
//import android.app.ProgressDialog;
//import android.content.Context;
//import android.content.DialogInterface;
//import android.content.Intent;
//import android.content.IntentFilter;
//import android.content.SharedPreferences;
//import android.content.pm.PackageManager;
//import android.graphics.Bitmap;
//import android.graphics.BitmapFactory;
//import android.graphics.Color;
//import android.graphics.Rect;
//import android.graphics.drawable.BitmapDrawable;
//import android.graphics.drawable.Drawable;
//import android.location.Address;
//import android.location.Geocoder;
//import android.location.GnssStatus;
//import android.location.Location;
//import android.location.LocationListener;
//import android.location.LocationManager;
//import android.net.ConnectivityManager;
//import android.net.NetworkInfo;
//import android.net.Uri;
//import android.os.AsyncTask;
//import android.os.Build;
//import android.os.Bundle;
//import android.os.Environment;
//import android.preference.PreferenceManager;
//import android.provider.MediaStore;
//import android.provider.Settings;
//import android.text.InputType;
//import android.util.Log;
//import android.util.SparseBooleanArray;
//import android.util.Xml;
//import android.view.Gravity;
//import android.view.LayoutInflater;
//import android.view.Menu;
//import android.view.MenuItem;
//import android.view.MotionEvent;
//import android.view.View;
//import android.view.WindowManager;
//import android.widget.AdapterView;
//import android.widget.ArrayAdapter;
//import android.widget.Button;
//import android.widget.CheckBox;
//import android.widget.CompoundButton;
//import android.widget.EditText;
//import android.widget.ImageView;
//import android.widget.ListView;
//import android.widget.ProgressBar;
//import android.widget.RadioButton;
//import android.widget.RadioGroup;
//import android.widget.Spinner;
//import android.widget.TableLayout;
//import android.widget.TableRow;
//import android.widget.TextView;
//import android.widget.Toast;
//
////import androidx.annotation.NonNull;
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.ActionBar;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.widget.Toolbar;
//import androidx.core.app.ActivityCompat;
//import androidx.core.content.ContextCompat;
//import androidx.core.content.FileProvider;
//import androidx.core.content.res.ResourcesCompat;
//import androidx.core.view.GravityCompat;
//import androidx.drawerlayout.widget.DrawerLayout;
//
//import com.google.android.gms.tasks.OnFailureListener;
//import com.google.android.gms.tasks.OnSuccessListener;
//import com.google.android.gms.tasks.Task;
//import com.google.android.gms.tasks.TaskCompletionSource;
//import com.google.android.gms.tasks.Tasks;
//import com.google.android.material.floatingactionbutton.FloatingActionButton;
//import com.google.android.material.snackbar.Snackbar;
//import com.google.android.material.navigation.NavigationView;
//
//import org.osmdroid.api.IMapController;
//import org.osmdroid.bonuspack.kml.KmlDocument;
//import org.osmdroid.bonuspack.kml.KmlFeature;
//import org.osmdroid.bonuspack.kml.KmlFolder;
//import org.osmdroid.bonuspack.kml.KmlGeometry;
//import org.osmdroid.bonuspack.kml.KmlPlacemark;
//import org.osmdroid.bonuspack.kml.KmlTrack;
//import org.osmdroid.bonuspack.kml.LineStyle;
//import org.osmdroid.bonuspack.kml.Style;
//import org.osmdroid.bonuspack.location.OverpassAPIProvider;
//import org.osmdroid.bonuspack.routing.OSRMRoadManager;
//import org.osmdroid.bonuspack.routing.Road;
//import org.osmdroid.bonuspack.routing.RoadManager;
//import org.osmdroid.config.Configuration;
//import org.osmdroid.events.DelayedMapListener;
//import org.osmdroid.events.MapEventsReceiver;
//import org.osmdroid.events.MapListener;
//import org.osmdroid.events.ScrollEvent;
//import org.osmdroid.events.ZoomEvent;
//import org.osmdroid.tileprovider.MapTileProviderBase;
//import org.osmdroid.tileprovider.tilesource.MapBoxTileSource;
//import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase;
//import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
//import org.osmdroid.util.BoundingBox;
//import org.osmdroid.util.GeoPoint;
//import org.osmdroid.util.NetworkLocationIgnorer;
//import org.osmdroid.util.TileSystem;
//import org.osmdroid.views.MapView;
//import org.osmdroid.views.overlay.FolderOverlay;
//import org.osmdroid.views.overlay.MapEventsOverlay;
//import org.osmdroid.views.overlay.Marker;
//import org.osmdroid.views.overlay.Overlay;
//import org.osmdroid.views.overlay.Polyline;
//import org.osmdroid.views.overlay.ScaleBarOverlay;
//import org.osmdroid.views.overlay.compass.CompassOverlay;
//import org.osmdroid.views.overlay.infowindow.BasicInfoWindow;
//import org.osmdroid.views.overlay.infowindow.MarkerInfoWindow;
//import org.osmdroid.views.overlay.mylocation.DirectedLocationOverlay;
//
//import java.io.BufferedReader;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.io.InputStreamReader;
//import java.io.StringWriter;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Locale;
//import java.util.Stack;
//
//import org.osmdroid.mapsforge.MapsForgeTileSource;
//
//import com.google.firebase.database.DatabaseReference;
//import com.google.firebase.database.FirebaseDatabase;
//import com.google.firebase.storage.FileDownloadTask;
//import com.google.firebase.storage.FirebaseStorage;
//import com.google.firebase.storage.ListResult;
//import com.google.firebase.storage.StorageException;
//import com.google.firebase.storage.StorageReference;
//import com.google.firebase.storage.UploadTask;
//
//import androidx.navigation.NavController;
//import androidx.navigation.Navigation;
//import androidx.navigation.ui.AppBarConfiguration;
//import androidx.navigation.ui.NavigationUI;
//
//import jxl.Cell;
//import jxl.Workbook;
//import jxl.WorkbookSettings;
//import jxl.write.Label;
//import jxl.write.WritableCellFormat;
//import jxl.write.WritableFont;
//import jxl.write.WritableSheet;
//import jxl.write.WritableWorkbook;
//import jxl.write.WriteException;
//import org.xmlpull.v1.XmlPullParser;
//import org.xmlpull.v1.XmlPullParserException;
//import org.xmlpull.v1.XmlPullParserFactory;
//import org.xmlpull.v1.XmlSerializer;
//
////aadhi new
////import org.osmdroid.util.GeoPoint;
////import org.osmdroid.views.MapView;
////import org.osmdroid.views.overlay.kml.KmlDocument;
////import org.osmdroid.views.overlay.kml.KmlOverlay;
////import org.osmdroid.config.Configuration;
//
//
//
//public class Home extends AppCompatActivity implements MapEventsReceiver, LocationListener, MapView.OnFirstLayoutListener, DrawerLayout.DrawerListener {
//    private AppBarConfiguration mAppBarConfiguration;
//    private Activity activity = Home.this;
//    private RadioGroup radioGroup, radioGroup1, radioGroupsh;
//    private CheckBox chSD, chFP;
//    private RadioButton radioButton, radioButton1, radioButtonsh, radioButtond, radioButtonud, radioButtonsh1, radioButtonsh2;
//    private final NetworkStateReceiver stateReceiver = new NetworkStateReceiver();
//    private static final int MULTIPLE_PERMISSION_REQUEST_CODE = 4;
//    private static final int MY_CAMERA_REQUEST_CODE = 100;
//    private MapView mapView;
//    private Location mLastLocation;
//    private static final String TAG = "my app msg";
//    private static Context _context;
//    private boolean connected = false;
//    private static Home instance = new Home();
//    //protected MyLocationNewOverlay mLocationOverlay;
//    protected DirectedLocationOverlay myLocationOverlay;
//    protected LocationManager locationManager;
//    private static float MINIMUM_DISTANCE_CHANGE_FOR_UPDATES = 2.0f; // in Meters (0.10km)
//    private static long MINIMUM_TIME_BETWEEN_UPDATES = 5 * 1000; // in Milliseconds (5 sec)
//    //private static final float MINIMUM_DISTANCE_CHANGE_FOR_UPDATES = 0.0f; // in Meters
//    //private static final long MINIMUM_TIME_BETWEEN_UPDATES = 2 * 1000; // in Milliseconds
//    Context ctx;
//    private GeoPoint startPoint = null;
//    private GeoPoint destinationPoint = null;
//    boolean mIsRecordingTrack;
//    Polyline roadOverlay = null;
//    public static KmlDocument mKmlDocument; //made static to pass between activities
//    protected FolderOverlay mKmlOverlay; //root container of overlays from KML reading
//    public static Stack<KmlFeature> mKmlStack; //passed between activities, top is the current KmlFeature to edit.
//    public static KmlFolder mKmlClipboard; //passed between activities. Folder for multiple items selection.
//    protected ArrayList<GeoPoint> viaPoints;
//    Polyline line = null;
//    static final String userAgent = "OsmNavigator/2.2";
//    OnlineTileSourceBase MAPBOXSATELLITELABELLED;
//    boolean mNightMode;
//    float mAzimuthAngleSpeed = 0.0f;
//    private int st = 0, stsave = 0;
//    private int ct = 1, cp = 1;
//    public final String[] result1 = new String[1];
//    public final String[] resultc = new String[1];
//    public static final int PICKFILE_RESULT_CODE = 1;
//    String roadcat = "", laneName = "0", laned, lanet, roadnamet = "", nol, ld, lt, fsw = "0", cww = "0", cwwlhs = "0", cwwrhs = "0", mdw = "0", ssw = "0", rww = "0", l1, l4, pavt = "", shlt = "", shltr = "", fpt = "", fptr = "", sdt = "", sdtr = "", speed, ats = "", txs = "", bsr, nbs, lu = "", lur = "", sc = "", enc = "", slp = "", slt = "", sb = "", rm = "", rmks, trackname, ridp = "", ridpoint;
//    String fullName = "", noden = "";
//    GeoPoint center;
//    public int i, colorst = -1, nxtc = 0;
//    public GeoPoint loc1, loc2 = null, loc3 = null, loc4, locm = null, locm2 = null;
//    public float distance1 = 0, distance2 = 0, distance3 = 0, distance4 = 0, distancem1 = 0, distancem2 = 0, distancerw = 0;
//    TextView msg, fs, cw, ss, rw, mw, cwlhs, cwrhs, sdlhsw, sdrhsw, fplhsw, fprhsw;
//    Spinner spinner, spinnerrc;
//    EditText edittextroadname;
//    EditText nn;
//    String paveType, shlType, ftpType, sdType, shstatus, sdlhs, sdrhs, fplhs, fprhs;
//    DrawerLayout drawer;
//    private View mLeftDrawerView;
//    private View mRightDrawerView;
//    Location locationst = null;
//    TextView trackTxt, satcount, excelgen;
//    TextView speedtxt, lstspeedtxt;
//    double distance = 0.0; // km
//    GnssStatus.Callback mGnssStatusCallback;
//    int count = 0;
//    FloatingActionButton start, stop, camb;
//    Button btn_add_photo;
//    Location currlocation;
//    final List<GeoPoint> geoPointsm = new ArrayList<>();
//    //private static final String TAG = "CapturePicture";
//    static final int REQUEST_PICTURE_CAPTURE = 10;
//    private ImageView image, image1, image2, image3, image4, image5;
//    List<String> imglist = new ArrayList<String>();
//    List<String> imglistnew = new ArrayList<String>();
//    private String pictureFilePath = "";
//    private FirebaseStorage firebaseStorage;
//    private String deviceIdentifier;
//    View promptsViewc, promptsViewrcs;
//    String sppt = "", pn = "", imgname = "", spptnew = "", pnnew = "";
//    AlertDialog alertDialogF, alertDialogst, alertDialogsto, alertDialogFlist;
//    String filename = "";
//    int mc = 0, photo_status = 0;
//    int dc = 0, previd = 0;
//    DatabaseReference m_dbReference;
//    private StorageReference mStorageRef;
//    WritableWorkbook workbook = null;
//    Workbook workbook1 = null;
//    WritableSheet sheet1, sheet2, sheet3;
//    int crsh1 = 0, crsh2 = 0, crsh3 = 0;
//    List<Bean> listdata = new ArrayList<>();
//    List<Bean_RID> listdatarid = new ArrayList<>();
//    List<Bean_RCS> listdatarcs = new ArrayList<>();
//    ArrayList<String> projectArrayList;
//    ArrayList<String> projectFileList;
//    ArrayList<String> pidList = new ArrayList<>();
//    ArrayList<String> RCSidList = new ArrayList<>();
//    ArrayList<String> RIDidList = new ArrayList<>();
//    Toolbar toolbar;
//    private int checklist = 0;
//    private ListView projectListView;
//    private ProgressBar progressBar;
//    private List<String> selectedProjects;
//    private ArrayAdapter<String> adapter;
//
//    private boolean isDeleteMode = false;
//    private Button deleteButton;
//
//    //aadhi new check
//
//    private MapView map;
//    //    private Dialog dialogCreateOpen;
////    private Dialog dialogButtonInfo;
//    private AlertDialog dialogCreateOpen;
//    private AlertDialog dialogButtonInfo;
//    ArrayList<String> downloadedFileNames = new ArrayList<>();
//
//
//    //private static Home instance = new Home();
//    //private GoogleApiClient mGoogleApiClient;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        Log.i(Constants.TAG, "onCreate");
//        result1[0] = "";
//        resultc[0] = "";
//
//
//        org.osmdroid.config.IConfigurationProvider osmConf = org.osmdroid.config.Configuration.getInstance();
//        File basePath = new File(getCacheDir().getAbsolutePath(), "osmdroid");
//        osmConf.setOsmdroidBasePath(basePath);
//        File tileCache = new File(osmConf.getOsmdroidBasePath().getAbsolutePath(), "tile");
//        osmConf.setOsmdroidTileCache(tileCache);
//
//// san commented
////        Configuration.getInstance().setOsmdroidBasePath(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "osmdroid"));
////        Configuration.getInstance().setOsmdroidTileCache(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "osmdroid/tiles"));
//
//        Configuration.getInstance().setUserAgentValue(userAgent);
//
//        MapsForgeTileSource.createInstance(getApplication());
//
//
//        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        View v = inflater.inflate(R.layout.activity_home, null);
//        setContentView(v);
//        mapView = findViewById(R.id.mapview);
//
//        //aadhi old method
////        // Get the list of downloaded file names from the intent
////        ArrayList<String> downloadedFileNames = getIntent().getStringArrayListExtra("downloadedFileNames");
////
////        if (downloadedFileNames != null) {
////            for (String fileName : downloadedFileNames) {
////                handleFileSelection(fileName);
////            }
////        }
//
//        //aadhi new method check
//
//        // Initialize OSMDroid configuration
////        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));
////
////        // Find the map view and set its properties
////        map = findViewById(R.id.map);
////        map.setMultiTouchControls(true);
////
////        ArrayList<String> downloadedFileNames = getIntent().getStringArrayListExtra("downloadedFileNames");
////
////
//
//        // Display each KML file on the map
//        // Display each KML file on the map
////        if (downloadedFileNames != null) {
////            for (String fileName : downloadedFileNames) {
////                try {
////                    // Load the KML file from the Downloads directory
////                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileName);
////                    KmlDocument kmlDocument = new KmlDocument();
////                    if (kmlDocument.parseKMLFile(file)) {
////                        KmlOverlay kmlOverlay = (KmlOverlay) kmlDocument.mKmlRoot.buildOverlay(map, null, null, kmlDocument);
////                        map.getOverlays().add(kmlOverlay);
////                        map.invalidate(); // Refresh the map to display the KML layer
////                    }
////                } catch (Exception e) {
////                    e.printStackTrace();
////                }
////            }
////        }
//
//        //till here
//
//
//        //aadhi new
//        // Initialize the dialogs
////        dialogCreateOpen = new Dialog(this);
////        dialogButtonInfo = new Dialog(this);
//
//        // Set up your dialogs here
////        setupDialogs();
//
//
//
//        trackTxt = findViewById(R.id.textViewt);
//        satcount = findViewById(R.id.textViewsat);
//        speedtxt = findViewById(R.id.textView);
//        excelgen = findViewById(R.id.textViewExc);
//
//        lstspeedtxt = findViewById(R.id.textViewlst);
//        drawer = findViewById(R.id.drawer_layout);
//        drawer.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
//        //mLeftDrawerView = findViewById(R.id.nav_view);
//        //mRightDrawerView = findViewById(R.id.nav_view2);
//        NavigationView navigationView = findViewById(R.id.nav_view);
//        navigationView.getBackground().setAlpha(140);
//
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        prefs.edit().putString("KML_TRACK_NAME", "").apply();
//        String username = getSharedPreferences("myKey", MODE_PRIVATE).getString("value", "");
//        String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//        Toast.makeText(Home.this, "Welcome " + username, Toast.LENGTH_LONG).show();
//        //Toast.makeText(Home.this, "UID: "+uid, Toast.LENGTH_LONG).show();
//        // Create an object of Firebase Database Reference
//
//
//        m_dbReference = FirebaseDatabase.getInstance().getReference();
//        mStorageRef = FirebaseStorage.getInstance().getReference();
//
//        //LinearLayout details = findViewById(R.id.layout_root2);
//        //details.getBackground().setAlpha(122);
//        // Passing each menu ID as a set of Ids because each
//        // menu should be considered as top level destinations.
//        /*mAppBarConfiguration = new AppBarConfiguration.Builder(
//                R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow,
//                R.id.nav_tools, R.id.nav_share, R.id.nav_send)
//                .setDrawerLayout(drawer)
//                .build();
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
//        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
//        NavigationUI.setupWithNavController(navigationView, navController);
//*/
//        //getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//
//        //setContentView(R.layout.activity_home);
//
//        _context = this;
//
//
//        MAPBOXSATELLITELABELLED = new MapBoxTileSource("MapBoxSatelliteLabelled", 1, 19, 256, ".png");
//        ((MapBoxTileSource) MAPBOXSATELLITELABELLED).retrieveAccessToken(this);
//        ((MapBoxTileSource) MAPBOXSATELLITELABELLED).retrieveMapBoxMapId(this);
//        TileSourceFactory.addTileSource(MAPBOXSATELLITELABELLED);
//
//
//        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
//                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//            return;
//        }
//
//        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MINIMUM_TIME_BETWEEN_UPDATES,
//                MINIMUM_DISTANCE_CHANGE_FOR_UPDATES, this);
//
///*
//        if (Build.VERSION.SDK_INT >= 23) {
//            if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
//                Log.i(Constants.TAG, "Permission is granted");
//            } else {
//                Log.i(Constants.TAG, "Permission is revoked");
//                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
//            }
//        }
//
//
//*/
//
//
//        //Context ctx = getApplicationContext();
//        //Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
//
//        int internetPermissionCheck = ContextCompat.checkSelfPermission(this,
//                Manifest.permission.INTERNET);
//
//        int networkStatePermissionCheck = ContextCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_NETWORK_STATE);
//
//        int writeExternalStoragePermissionCheck = ContextCompat.checkSelfPermission(this,
//                Manifest.permission.WRITE_EXTERNAL_STORAGE);
//
//        int coarseLocationPermissionCheck = ContextCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_COARSE_LOCATION);
//
//        int fineLocationPermissionCheck = ContextCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_FINE_LOCATION);
//
//        //int wifiStatePermissionCheck = ContextCompat.checkSelfPermission(this,
//        //      Manifest.permission.ACCESS_WIFI_STATE);
//        String s1 = Integer.toString(internetPermissionCheck);
//        String s2 = Integer.toString(networkStatePermissionCheck);
//        String s3 = Integer.toString(writeExternalStoragePermissionCheck);
//        String s4 = Integer.toString(coarseLocationPermissionCheck);
//        String s5 = Integer.toString(fineLocationPermissionCheck);
//        //String s6=Integer.toString(wifiStatePermissionCheck);
//        //Toast.makeText(this, s1, Toast.LENGTH_SHORT).show();
//        //Toast.makeText(this,s2 , Toast.LENGTH_SHORT).show();
//        //Toast.makeText(this,s3 , Toast.LENGTH_SHORT).show();
//        //Toast.makeText(this, s4, Toast.LENGTH_SHORT).show();
//        //Toast.makeText(this, s5, Toast.LENGTH_SHORT).show();
//        //Toast.makeText(this, s6, Toast.LENGTH_SHORT).show();
//        //Log.i(Constants.TAG, s1);
//        //Log.i(Constants.TAG, s2);
//        Log.i(Constants.TAG, s3);
//        //Log.i(Constants.TAG, s4);
//        Log.i(Constants.TAG, s5);
//        //Log.i(Constants.TAG, s6);
//        if (internetPermissionCheck == PackageManager.PERMISSION_GRANTED &&
//                networkStatePermissionCheck == PackageManager.PERMISSION_GRANTED &&
//                writeExternalStoragePermissionCheck == PackageManager.PERMISSION_GRANTED &&
//                coarseLocationPermissionCheck == PackageManager.PERMISSION_GRANTED &&
//                fineLocationPermissionCheck == PackageManager.PERMISSION_GRANTED) {
//
//
//            Log.i(Constants.TAG, "if permission");
//
//            if (Home.getInstance(_context).isOnline()) {
//                Log.i(Constants.TAG, "You are online");
//                setupMap(savedInstanceState);
//
//
//            } else {
//
//                Toast.makeText(Home.this, "You are offline!!!!\nCheck your internet connection.", Toast.LENGTH_LONG).show();
//                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.INTERNET}, 1);
//                Log.i(Constants.TAG, "You are offline");
//
//            }
//
//        } else {
//            Log.i(Constants.TAG, "else permission");
//            ActivityCompat.requestPermissions(this,
//                    new String[]{
//                            Manifest.permission.INTERNET,
//                            Manifest.permission.ACCESS_NETWORK_STATE,
//                            Manifest.permission.WRITE_EXTERNAL_STORAGE,
//                            Manifest.permission.ACCESS_COARSE_LOCATION,
//                            Manifest.permission.ACCESS_FINE_LOCATION},
//                    MULTIPLE_PERMISSION_REQUEST_CODE);
//        }
//
//        //mMapView = (MapView) findViewById(R.id.mapview);
//        //mMapView.setTileSource(TileSourceFactory.MAPNIK);
//        //mMapView.setBuiltInZoomControls(true);
//        //mMapController = (MapController) mMapView.getController();
//        //mMapController.setZoom(13);
//        //GeoPoint gPt = new GeoPoint(51500000, -150000);
//        //mMapController.setCenter(gPt);
//
///*
//        Intent intent=getIntent();
//        if (intent.hasExtra("road_name")) {
//            roadname= intent.getStringExtra("road_name");
//            Log.i(Constants.TAG, roadname);
//            nol= intent.getStringExtra("no_of_lane");
//            Log.i(Constants.TAG, nol);
//            ld= intent.getStringExtra("divided");
//            Log.i(Constants.TAG, ld);
//            lt= intent.getStringExtra("way");
//            Log.i(Constants.TAG, lt);
//
//            fsw= intent.getStringExtra("first_shoulder_width");
//            Log.i(Constants.TAG, fsw);
//            cww= intent.getStringExtra("carriage_way_width");
//            Log.i(Constants.TAG, cww);
//            ssw= intent.getStringExtra("second_shoulder_width");
//            Log.i(Constants.TAG, ssw);
//            rww= intent.getStringExtra("road_way_width");
//            Log.i(Constants.TAG, rww);
//            l1= intent.getStringExtra("loc1");
//            Log.i(Constants.TAG, l1);
//            l4= intent.getStringExtra("loc4");
//            Log.i(Constants.TAG, l4);
//
//            pavt= intent.getStringExtra("pavementtype");
//            Log.i(Constants.TAG, pavt);
//            shlt= intent.getStringExtra("shouldertype");
//            Log.i(Constants.TAG, shlt);
//            fpt= intent.getStringExtra("footpathtype");
//            Log.i(Constants.TAG, fpt);
//            sdt= intent.getStringExtra("sidedraintype");
//            Log.i(Constants.TAG, sdt);
//            speed= intent.getStringExtra("speedlimit");
//            Log.i(Constants.TAG, speed);
//            ats= intent.getStringExtra("autostand");
//            Log.i(Constants.TAG, ats);
//            txs= intent.getStringExtra("taxistand");
//            Log.i(Constants.TAG, txs);
//            bsr= intent.getStringExtra("busroute");
//            Log.i(Constants.TAG, bsr);
//            nbs= intent.getStringExtra("no_of_bus_stop");
//            Log.i(Constants.TAG, nbs);
//            lu= intent.getStringExtra("landuse");
//            Log.i(Constants.TAG, lu);
//            sc= intent.getStringExtra("surfacecondition");
//            Log.i(Constants.TAG, sc);
//            enc= intent.getStringExtra("encroachment");
//            Log.i(Constants.TAG, enc);
//            slp= intent.getStringExtra("street_lighting_position");
//            Log.i(Constants.TAG, slp);
//            slt= intent.getStringExtra("street_light_type");
//            Log.i(Constants.TAG, slt);
//            sb= intent.getStringExtra("signboard");
//            Log.i(Constants.TAG, sb);
//            rm= intent.getStringExtra("roadmarking");
//            Log.i(Constants.TAG, rm);
//            rmks= intent.getStringExtra("remarks");
//            Log.i(Constants.TAG, rmks);
//
//
//            String[] separated = l1.split(",");
//            // this will contain latitude
//            double  latitudeE6 = Double.parseDouble(separated[0]);
//            // this will contain longitude
//            double  longitudeE6 = Double.parseDouble(separated[1]);
//            GeoPoint gp1 = new GeoPoint(latitudeE6, longitudeE6);
//            //recordCurrentLocationInTrack(roadname, roadname, gp1);
//            String[] separated2 = l4.split(",");
//            // this will contain latitude
//            double  latitudeE62 = Double.parseDouble(separated2[0]);
//            // this will contain longitude
//            double  longitudeE62 = Double.parseDouble(separated2[1]);
//            GeoPoint gp2 = new GeoPoint(latitudeE62, longitudeE62);
//            //recordCurrentLocationInTrack(roadname, roadname, gp2);
//            //addRcsKmlPoint(gp2, roadname,nol+fsw+cww+ssw+rww);
//            String pp=gp2.toString();
//            Log.i(Constants.TAG, pp);
//            //InfoWindow inf=new
//            List<GeoPoint> geoPoints = new ArrayList<>();
//            geoPoints.add(gp1);
//            geoPoints.add(gp2);
//            //add your points here
//            Polyline line = new Polyline();   //see note below!
//            line.setPoints(geoPoints);
//            line.setColor(getResources().getColor(R.color.colormsg0));
//            line.setWidth(20);
//            line.setOnClickListener(new Polyline.OnClickListener() {
//                @Override
//                public boolean onClick(Polyline polyline, MapView mapView, GeoPoint eventPos) {
//                    //Toast.makeText(mapView.getContext(), "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks, Toast.LENGTH_LONG).show();
//                    Toast.makeText(mapView.getContext(), "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww, Toast.LENGTH_LONG).show();
//                    return false;
//                }
//            });
//            mapView.getOverlayManager().add(line);
//            //Toast.makeText(Home.this, "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks, Toast.LENGTH_LONG).show();
//            Toast.makeText(Home.this, "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww, Toast.LENGTH_LONG).show();
//            //openLocalFileDialog(false);
//        } else {
//            // Do something else
//        }
//
//        if (intent.hasExtra("track_name")) {
//            trackname= intent.getStringExtra("track_name");
//            Log.i(Constants.TAG, trackname);
//            ridpoint = intent.getStringExtra("rid_point");
//            Log.i(Constants.TAG, ridpoint);
//            pavt= intent.getStringExtra("pavementtype");
//            Log.i(Constants.TAG, pavt);
//            shlt= intent.getStringExtra("shouldertype");
//            Log.i(Constants.TAG, shlt);
//            fpt= intent.getStringExtra("footpathtype");
//            Log.i(Constants.TAG, fpt);
//            sdt= intent.getStringExtra("sidedraintype");
//            Log.i(Constants.TAG, sdt);
//            speed= intent.getStringExtra("speedlimit");
//            Log.i(Constants.TAG, speed);
//            ats= intent.getStringExtra("autostand");
//            Log.i(Constants.TAG, ats);
//            txs= intent.getStringExtra("taxistand");
//            Log.i(Constants.TAG, txs);
//            bsr= intent.getStringExtra("busroute");
//            Log.i(Constants.TAG, bsr);
//            nbs= intent.getStringExtra("no_of_bus_stop");
//            Log.i(Constants.TAG, nbs);
//            lu= intent.getStringExtra("landuse");
//            Log.i(Constants.TAG, lu);
//            sc= intent.getStringExtra("surfacecondition");
//            Log.i(Constants.TAG, sc);
//            enc= intent.getStringExtra("encroachment");
//            Log.i(Constants.TAG, enc);
//            slp= intent.getStringExtra("street_lighting_position");
//            Log.i(Constants.TAG, slp);
//            slt= intent.getStringExtra("street_light_type");
//            Log.i(Constants.TAG, slt);
//            sb= intent.getStringExtra("signboard");
//            Log.i(Constants.TAG, sb);
//            rm= intent.getStringExtra("roadmarking");
//            Log.i(Constants.TAG, rm);
//            rmks= intent.getStringExtra("remarks");
//            Log.i(Constants.TAG, rmks);
//            if(!ridpoint.isEmpty()) {
//                String[] separated = ridpoint.split(",");
//                // this will contain latitude
//                double latitudeE6 = Double.parseDouble(separated[0]);
//                // this will contain longitude
//                double longitudeE6 = Double.parseDouble(separated[1]);
//                GeoPoint ridgp = new GeoPoint(latitudeE6, longitudeE6);
//                String riddesc = "Track Name: " + trackname + "\nPavement Type: " + pavt + "\nShoulder Type: " + shlt + "\nFootpath Type: " + fpt + "\nSide Drain Type: " + sdt + "\nPosted Speed Limit: " + speed + "\nAuto Stand: " + ats + "\nTaxi Stand: " + txs + "\nBus Route: " + bsr + "\nNo. of Bus stops: " + nbs + "\nLand Use: " + lu + "\nSurface Condition: " + sc + "\nEncroachment: " + enc + "\nStreet lighting position: " + slp + "\nStreet light type: " + slt + "\nSign boards: " + sb + "\nRoad markings: " + rm + "\nRemarks: " + rmks;
//                addKmlPoint(ridgp, riddesc);
//            }else{
//                Log.i(Constants.TAG, "ridpoint = null");
//                Toast.makeText(Home.this, "Road inventory data cannot be added!!",
//                        Toast.LENGTH_LONG).show();
//            }
//        } else {
//            // Do something else
//        }
//
//*/
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            mGnssStatusCallback = new GnssStatus.Callback() {
//                // TODO: add your code here!
//                @Override
//                public void onSatelliteStatusChanged(GnssStatus status) {
//                    Log.i(Constants.TAG, "onSatelliteStatusChanged");
//                    int satelliteCount = status.getSatelliteCount();
//
//                    int usedSatellites = 0;
//                    float totalSnr = 0;
//                    for (int i = 0; i < satelliteCount; i++) {
//                        if (status.usedInFix(i)) {
//                            usedSatellites++;
//                            totalSnr += status.getCn0DbHz(i); //this method obtains the signal from each satellite
//                        }
//                    }
//                    // we calculate the average of the power of the GPS signal
//                    float avgSnr = (usedSatellites > 0) ? totalSnr / usedSatellites : 0.0f;
//
//
//                    Log.d(Constants.TAG, "Number of satellites: " + usedSatellites + " SNR: " + totalSnr + "avg SNR: " + avgSnr);
//                    satcount.setText("Number of Satellites: " + usedSatellites);
//                    //Toast.makeText(Home.this, "Number used satelites: " + usedSatellites + " SNR: " + totalSnr+"avg SNR: "+avgSnr, Toast.LENGTH_LONG).show();
//                }
//            };
////            try {
////                locationManager.registerGnssStatusCallback(mGnssStatusCallback);
////            } catch (SecurityException e) {
////                Log.e(Constants.TAG,"Error "+e);
////            }
//        }
//
//
//        LayoutInflater li = LayoutInflater.from(this);
//        View promptsView = li.inflate(R.layout.dialog_button_info, null);
//        View promptsViewst = li.inflate(R.layout.dialog_create_open, null);
//        View promptsViewsto = li.inflate(R.layout.dialog_open_from, null);
//        //promptsViewc = li.inflate(R.layout.dialog_add_point, null);
//        //image=promptsViewc.findViewById(R.id.picture);
//        //image1=promptsViewc.findViewById(R.id.picture1);
//        //image2=promptsViewc.findViewById(R.id.picture2);
//        //image3=promptsViewc.findViewById(R.id.picture3);
//        //image4=promptsViewc.findViewById(R.id.picture4);
//        //image5=promptsViewc.findViewById(R.id.picture5);
//
//        //aadhi new
//        // Build the dialogs
//        AlertDialog.Builder builderButtonInfo = new AlertDialog.Builder(this);
//        builderButtonInfo.setView(promptsView);
//        dialogButtonInfo = builderButtonInfo.create();
//
//        AlertDialog.Builder builderCreateOpen = new AlertDialog.Builder(this);
//        builderCreateOpen.setView(promptsViewst);
//        dialogCreateOpen = builderCreateOpen.create();
//
//        //Alert Dialog to display description of action buttons
//        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
//                this);
//
//        // set prompts.xml to alertdialog builder
//        alertDialogBuilder.setView(promptsView);
//
//        //final EditText userInput = promptsView
//        //.findViewById(R.id.editTextDialogUserInput);
//
//        // set dialog message
//        alertDialogBuilder
//                .setTitle("GetMap: Instructions")
//                .setCancelable(false)
//                .setIcon(R.mipmap.ic_launcher);
//
//
//        // create alert dialog
//
//        alertDialogF = alertDialogBuilder.create();
//
//        // show it
//        alertDialogF.show();
//
//        //aadhi new
////        if (downloadedFileNames != null) {
//////            alertDialogst.dismiss();
////            alertDialogF.dismiss();
////        }
//
//        //Alert Dialog to display menu to create or open projects
//        AlertDialog.Builder alertDialogBuilderst = new AlertDialog.Builder(
//                this);
//        alertDialogBuilderst.setView(promptsViewst);
//        // set dialog message
//        alertDialogBuilderst
//                .setTitle("GetMap")
//                .setCancelable(false)
//                .setIcon(R.mipmap.ic_launcher);
//
//        // create alert dialog
//
//        alertDialogst = alertDialogBuilderst.create();
//
//        //Alert Dialog to display menu to open projects from phone or server
//        AlertDialog.Builder alertDialogBuildersto = new AlertDialog.Builder(
//                this);
//        alertDialogBuildersto.setView(promptsViewsto);
//        // set dialog message
//        alertDialogBuildersto
//                .setTitle("GetMap: Open File")
//                .setCancelable(true)
//                .setIcon(R.mipmap.ic_launcher);
//
//        // create alert dialog
//
//        alertDialogsto = alertDialogBuildersto.create();
//
//
//        //Button to close description of action buttons
//        Button stButton = promptsView.findViewById(R.id.buttonstc);
//        stButton.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//
//                alertDialogF.dismiss();
//                alertDialogst.show();
//
//                //aadhi new
//                if (downloadedFileNames != null) {
//                    alertDialogst.dismiss();
//                    alertDialogF.dismiss();
////                    dialogCreateOpen.dismiss();
////                    dialogButtonInfo.dismiss();
//                }
//            }
//        });
//
//        //Button to logout
//        Button stlButton = promptsView.findViewById(R.id.buttonstl);
//        stlButton.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//                startActivity(new Intent(Home.this, LoginActivity.class));
//                overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);
//                // Set LoggedIn status to false
//                SaveSharedPreference.setLoggedIn(getApplicationContext(), false);
//                SharedPreferences sharedPref = getSharedPreferences("myKey", MODE_PRIVATE);
//                SharedPreferences.Editor editor = sharedPref.edit();
//                editor.putString("value", "");
//                editor.putString("valueuid", "");
//                editor.apply();
//                alertDialogF.dismiss();
//                //alertDialogst.show();
//            }
//        });
//
//
//        //Button to Create new project
//        Button stnButton = promptsViewst.findViewById(R.id.buttoncn);
//        stnButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                //stnButton.setBackgroundColor(getResources().getColor(R.color.gray));
//                //alertDialogF.dismiss();
//                crsh1 = 0;
//                crsh2 = 0;
//                crsh3 = 0;
//                Log.i(Constants.TAG, "Create new project");
//                openLocalFileDialog(false);
//            }
//        });
//
//        //Button to open project
//        Button stoButton = promptsViewst.findViewById(R.id.buttonop);
//        stoButton.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//
//                //alertDialogst.dismiss();
//                alertDialogsto.show();
//            }
//        });
//
//        //Button to open project from phone memory
//        Button stopmButton = promptsViewsto.findViewById(R.id.buttonopm);
//        stopmButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (st == 0) {
//                    //disablelocup();
//                    alertDialogsto.dismiss();
//                    if (workbook == null) {
//                        Toast.makeText(Home.this, "Select file name to open your project!!!", Toast.LENGTH_LONG).show();
//                        Log.i(Constants.TAG, "Opening your tracks");
//                        //getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//                        //openLocalFileDialog(true);
//
//                        //Browsing throgh the files in phone memory
//                        Intent chooseFile = new Intent(Intent.ACTION_GET_CONTENT);
//                        chooseFile.setType("*/*");
//                        chooseFile = Intent.createChooser(chooseFile, "Choose a file");
//                        startActivityForResult(chooseFile, PICKFILE_RESULT_CODE);
//                        //onActivityResult() function will be invoked
//                    } else {
//
//
//                        //Snackbar.make(view, "Select file name to open your project!!!", Snackbar.LENGTH_LONG)
//                        //        .setAction("Action", null).show();
//                        Toast.makeText(Home.this, "Opening your project..", Toast.LENGTH_LONG).show();
//                        Log.i(Constants.TAG, "Opening your tracks");
//                        //getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//                        //openLocalFileDialog(true);
//                        Intent chooseFile = new Intent(Intent.ACTION_GET_CONTENT);
//                        chooseFile.setType("*/*");
//                        chooseFile = Intent.createChooser(chooseFile, "Choose a file");
//                        startActivityForResult(chooseFile, PICKFILE_RESULT_CODE);
//                        //alertDialogst.show();
//                    }
//
//                } else {
//
//                    Toast.makeText(Home.this, "Please stop tracking..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Please stop tracking");
//                }
//                //alertDialogF.dismiss();
//            }
//        });
//
//        //Button to open project from cloud server
//        Button stopsButton = promptsViewsto.findViewById(R.id.buttonops);
//        stopsButton.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//                //serverProjectList();
//                showProjectListForDeletion();
//                //alertDialogst.dismiss();
//                alertDialogsto.dismiss();
//            }
//        });
//
//        toolbar = findViewById(R.id.toolbar);
//        setSupportActionBar(toolbar);
//
//        //getSupportActionBar().setTitle("Title");
//        /*
//        excelgen.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//                    if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
//                        Log.i(Constants.TAG, "Permission is granted");
//                        createExcelSheet();
//                    } else {
//                        Log.i(Constants.TAG, "Permission is revoked");
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
//                    }
//                }
//            }
//        });
//
//         */
//
//
//        //Button to display the current location of the user
//        FloatingActionButton fab = findViewById(R.id.fab);
//        fab.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//                Snackbar.make(view, "Your Location!!!", Snackbar.LENGTH_LONG)
//                        .setAction("Action", null).show();
//                Toast.makeText(Home.this, "Your location", Toast.LENGTH_LONG).show();
//                Log.i(Constants.TAG, "Your location");
//                ScaleBarOverlay myScaleBarOverlay = new ScaleBarOverlay(mapView);
//                mapView.getOverlays().add(myScaleBarOverlay);
//                //ctx = getApplicationContext();
//                //Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
//
//                //mLocationOverlay = new MyLocationNewOverlay(new GpsMyLocationProvider(ctx), mapView);
//                //mLocationOverlay.enableMyLocation();
//                //mLocationOverlay.enableFollowLocation();
//                //mLocationOverlay.setPersonIcon(BitmapFactory.decodeResource(resources, com.app.base.R.drawable.ic_menu_compass));
//                //mapView.getOverlays().add(mLocationOverlay);
//
//                //mLocationOverlay.runOnFirstFix();
//                if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                        != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                        Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                    return;
//                }
//                //locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//                //locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MINIMUM_TIME_BETWEEN_UPDATES,
//                //      MINIMUM_DISTANCE_CHANGE_FOR_UPDATES,);
//                boolean isOneProviderEnabled = startLocationUpdates();
//                //myLocationOverlay.setEnabled(isOneProviderEnabled);
//                if (isOneProviderEnabled) {
//                    currlocation = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//                }
//
//
//                if (currlocation != null) {
//                    //String msg = String.format("http://google.com/maps/place/%1$.6f,%2$.6f",
//                    //  location.getLatitude(), location.getLongitude());
//                    Log.i(Constants.TAG, "location1 != null");
//                    GeoPoint loc = new GeoPoint(currlocation.getLatitude(), currlocation.getLongitude());
//                    //mapView.getOverlays().clear();
//                    //addMarker(loc);
//                    // mapView.getOverlays().add(mLocationOverlay);
//                    // mapView.getController().setZoom(16);
//                    mapView.getController().animateTo(loc);
//                    double lat = currlocation.getLatitude();
//                    double lon = currlocation.getLongitude();
//                    Geocoder geocoder;
//                    List<Address> addresses = null;
//                    geocoder = new Geocoder(Home.this, Locale.getDefault());
//                    try {
//                        addresses = geocoder.getFromLocation(lat, lon, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//                        if (addresses != null && addresses.size() > 0) {
//                            String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                            String city = addresses.get(0).getLocality();
//                            String state = addresses.get(0).getAdminArea();
//                            String country = addresses.get(0).getCountryName();
//                            //String strlat = Double.toString(lat);
//                            //String postalCode = addresses.get(0).getPostalCode();
//                            //String knownName = addresses.get(0).getFeatureName(); // Only if available else return NULL
//                            String currentDateTimeString = DateFormat.getDateTimeInstance().format(new Date());
//                            //String msg = String.format("http://14.139.171.170/eis/Home.php?lat=%1$.6f&lng=%2$.6f\n" + "Time: %3$s\n" ,lat, lon,currentDateTimeString);
//                            String msg2 = String.format("Now you are at: %1$s\n" + "%2$s " + "%3$s " + "%4$s",
//                                    address, city, state, country);
//                            Toast.makeText(Home.this, msg2, Toast.LENGTH_LONG).show();
//                        } else {
//                            Toast.makeText(Home.this, "Your location", Toast.LENGTH_LONG).show();
//                        }
//                    } catch (IOException e) {
//                        //e.printStackTrace();
//                    }
//
//                } else {
//                    Log.i(Constants.TAG, "location = null");
//                    Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                            Toast.LENGTH_LONG).show();
//
//                }
//                //mapView.getController().setZoom(16);
//                //);
//                //GpsMyLocationProvider mGpsMyLocationProvider = null;
//                //mLocationOverlay = MyLocationNewOverlay(mGpsMyLocationProvider, mapView);
//                CompassOverlay compassOverlay = new CompassOverlay(ctx, mapView);
//                compassOverlay.enableCompass();
//                mapView.getOverlays().add(compassOverlay);
//
//
//            }
//        });
//
//
//        //Button to start recording new track
//        start = findViewById(R.id.start);
//        start.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Log.i(Constants.TAG, "start button clicked");
//
//                openLocalFileDialog1();
//
//
//            }
//        });
//
//        //Button to stop recording new track
//        stop = findViewById(R.id.stop);
//        stop.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//
//                updateUIWithKml(1);
//                //Intent intent=getIntent();
//
///*                    roadname= intent.getStringExtra("road_name");
//                    Log.i(Constants.TAG, roadname);
//                    if(!roadnamet.equals(roadname)) {
//                        roadnamet = roadname;
//                        nol = intent.getStringExtra("no_of_lane");
//                        Log.i(Constants.TAG, nol);
//                        ld = intent.getStringExtra("divided");
//                        Log.i(Constants.TAG, ld);
//                        lt = intent.getStringExtra("way");
//                        Log.i(Constants.TAG, lt);
//
//                        fsw = intent.getStringExtra("first_shoulder_width");
//                        Log.i(Constants.TAG, fsw);
//                        cww = intent.getStringExtra("carriage_way_width");
//                        Log.i(Constants.TAG, cww);
//                        ssw = intent.getStringExtra("second_shoulder_width");
//                        Log.i(Constants.TAG, ssw);
//                        rww = intent.getStringExtra("road_way_width");
//                        Log.i(Constants.TAG, rww);
//                        l1 = intent.getStringExtra("loc1");
//                        Log.i(Constants.TAG, l1);
//                        l4 = intent.getStringExtra("loc4");
//                        Log.i(Constants.TAG, l4);
//
// */
///*
//                        pavt= intent.getStringExtra("pavementtype");
//                        Log.i(Constants.TAG, pavt);
//                        shlt= intent.getStringExtra("shouldertype");
//                        Log.i(Constants.TAG, shlt);
//                        fpt= intent.getStringExtra("footpathtype");
//                        Log.i(Constants.TAG, fpt);
//                        sdt= intent.getStringExtra("sidedraintype");
//                        Log.i(Constants.TAG, sdt);
//                        speed= intent.getStringExtra("speedlimit");
//                        Log.i(Constants.TAG, speed);
//                        ats= intent.getStringExtra("autostand");
//                        Log.i(Constants.TAG, ats);
//                        txs= intent.getStringExtra("taxistand");
//                        Log.i(Constants.TAG, txs);
//                        bsr= intent.getStringExtra("busroute");
//                        Log.i(Constants.TAG, bsr);
//                        nbs= intent.getStringExtra("no_of_bus_stop");
//                        Log.i(Constants.TAG, nbs);
//                        lu= intent.getStringExtra("landuse");
//                        Log.i(Constants.TAG, lu);
//                        sc= intent.getStringExtra("surfacecondition");
//                        Log.i(Constants.TAG, sc);
//                        enc= intent.getStringExtra("encroachment");
//                        Log.i(Constants.TAG, enc);
//                        slp= intent.getStringExtra("street_lighting_position");
//                        Log.i(Constants.TAG, slp);
//                        slt= intent.getStringExtra("street_light_type");
//                        Log.i(Constants.TAG, slt);
//                        sb= intent.getStringExtra("signboard");
//                        Log.i(Constants.TAG, sb);
//                        rm= intent.getStringExtra("roadmarking");
//                        Log.i(Constants.TAG, rm);
//                        rmks= intent.getStringExtra("remarks");
//                        Log.i(Constants.TAG, rmks);
//
// */
//                //String[] separated = l1.split(",");
//                // this will contain latitude
//                //double latitudeE6 = Double.parseDouble(separated[0]);
//                // this will contain longitude
//                //double longitudeE6 = Double.parseDouble(separated[1]);
//                //GeoPoint gp1 = new GeoPoint(latitudeE6, longitudeE6);
//
///*
//                if (intent.hasExtra("track_name")) {
//                    trackname= intent.getStringExtra("track_name");
//                    Log.i(Constants.TAG, trackname);
//                    ridpoint = intent.getStringExtra("rid_point");
//                    Log.i(Constants.TAG, ridpoint);
//                    pavt= intent.getStringExtra("pavementtype");
//                    Log.i(Constants.TAG, pavt);
//                    shlt= intent.getStringExtra("shouldertype");
//                    Log.i(Constants.TAG, shlt);
//                    fpt= intent.getStringExtra("footpathtype");
//                    Log.i(Constants.TAG, fpt);
//                    sdt= intent.getStringExtra("sidedraintype");
//                    Log.i(Constants.TAG, sdt);
//                    speed= intent.getStringExtra("speedlimit");
//                    Log.i(Constants.TAG, speed);
//                    ats= intent.getStringExtra("autostand");
//                    Log.i(Constants.TAG, ats);
//                    txs= intent.getStringExtra("taxistand");
//                    Log.i(Constants.TAG, txs);
//                    bsr= intent.getStringExtra("busroute");
//                    Log.i(Constants.TAG, bsr);
//                    nbs= intent.getStringExtra("no_of_bus_stop");
//                    Log.i(Constants.TAG, nbs);
//                    lu= intent.getStringExtra("landuse");
//                    Log.i(Constants.TAG, lu);
//                    sc= intent.getStringExtra("surfacecondition");
//                    Log.i(Constants.TAG, sc);
//                    enc= intent.getStringExtra("encroachment");
//                    Log.i(Constants.TAG, enc);
//                    slp= intent.getStringExtra("street_lighting_position");
//                    Log.i(Constants.TAG, slp);
//                    slt= intent.getStringExtra("street_light_type");
//                    Log.i(Constants.TAG, slt);
//                    sb= intent.getStringExtra("signboard");
//                    Log.i(Constants.TAG, sb);
//                    rm= intent.getStringExtra("roadmarking");
//                    Log.i(Constants.TAG, rm);
//                    rmks= intent.getStringExtra("remarks");
//                    Log.i(Constants.TAG, rmks);
//                    if(!ridpoint.isEmpty()) {
//                        String[] separated = ridpoint.split(",");
//                        // this will contain latitude
//                        double latitudeE6 = Double.parseDouble(separated[0]);
//                        // this will contain longitude
//                        double longitudeE6 = Double.parseDouble(separated[1]);
//                        GeoPoint ridgp = new GeoPoint(latitudeE6, longitudeE6);
//                        String riddesc = "Track Name: " + trackname + "\nPavement Type: " + pavt + "\nShoulder Type: " + shlt + "\nFootpath Type: " + fpt + "\nSide Drain Type: " + sdt + "\nPosted Speed Limit: " + speed + "\nAuto Stand: " + ats + "\nTaxi Stand: " + txs + "\nBus Route: " + bsr + "\nNo. of Bus stops: " + nbs + "\nLand Use: " + lu + "\nSurface Condition: " + sc + "\nEncroachment: " + enc + "\nStreet lighting position: " + slp + "\nStreet light type: " + slt + "\nSign boards: " + sb + "\nRoad markings: " + rm + "\nRemarks: " + rmks;
//                        addKmlPoint(ridgp, riddesc);
//                    }else{
//                        Log.i(Constants.TAG, "ridpoint = null");
//                        Toast.makeText(Home.this, "Road inventory data cannot be added!!",
//                                Toast.LENGTH_LONG).show();
//                    }
//                } else {
//                    // Do something else
//                }
//*/
//                noden = "";
//                if (st == 1) {
//                    st = 0;
//                    start.show();
//                    //Snackbar.make(view, "Tracking stopped!!!", Snackbar.LENGTH_LONG)
//                    //        .setAction("Action", null).show();
//
//                    //Toast.makeText(Home.this, "Tracking stopped..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Tracking stopped");
//                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//
//
//                    String speedtxtcontent = speedtxt.getText().toString();
//                    lstspeedtxt.setText("Last " + speedtxtcontent);
//                    lstspeedtxt.setVisibility(View.VISIBLE);
//                    //satcount.setVisibility(View.INVISIBLE);
//                    speedtxt.setVisibility(View.INVISIBLE);
//                    //ridp = center.toString();
//
//                    //incrementing minimum distance and time between updates
//                    MINIMUM_DISTANCE_CHANGE_FOR_UPDATES = 100.0f;
//                    MINIMUM_TIME_BETWEEN_UPDATES = 50 * 100;
//                    mIsRecordingTrack = false;
//
//                    //Snackbar.make(view, "Confirm measure road cross section!!!", Snackbar.LENGTH_LONG)
//                    //        .setAction("Action", null).show();
//                    //Toast.makeText(Home.this, "Start measuring road cross section..", Toast.LENGTH_LONG).show();
//
//                    //To capture road inventory details of the ending point of the track
//                    Log.i(Constants.TAG, "measuring road inventory data");
//                    new AlertDialog.Builder(Home.this)
//                            .setTitle("Road inventory data")
//                            .setMessage("Do you want to add road inventory details to this track?")
//                            .setPositiveButton("YES", new
//                                    DialogInterface.OnClickListener() {
//                                        @Override
//                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//
//                                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                                return;
//                                            }
//
//                                            Location locationrcs = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                                            if (locationrcs != null) {
//                                                Log.i(Constants.TAG, "location1 != null");
//
//                                                loc1 = new GeoPoint(locationrcs.getLatitude(), locationrcs.getLongitude());
//                                                openLocalFileDialogRid(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                                //String result = String.valueOf(loc1);
//                                                //Log.i(Constants.TAG, result);
//                                                //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                                //       .setAction("Action", null).show();
//                                            } else {
//                                                Log.i(Constants.TAG, "location = null");
//                                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                                        Toast.LENGTH_LONG).show();
//
//                                            }
//
//                                            //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                            //le[0] =true;
//                                        }
//                                    })
//                            .setNegativeButton("NO", new
//                                    DialogInterface.OnClickListener() {
//
//
//                                        @Override
//                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//
//                                            noden = "";
//                                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                                return;
//                                            }
//
//                                            Location locationrcs = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                                            if (locationrcs != null) {
//                                                Log.i(Constants.TAG, "location1 != null");
//
//                                                loc1 = new GeoPoint(locationrcs.getLatitude(), locationrcs.getLongitude());
//                                                //openLocalFileDialogRcs();
//                                                //String result = String.valueOf(loc1);
//                                                //Log.i(Constants.TAG, result);
//                                                //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                                //       .setAction("Action", null).show();
//
//                                                //To capture road cross section details of the ending point of the track
//                                                new AlertDialog.Builder(Home.this)
//                                                        .setTitle("Road cross section")
//                                                        .setMessage("Do you want to add road cross section details?")
//                                                        .setPositiveButton("YES", new
//                                                                DialogInterface.OnClickListener() {
//                                                                    @Override
//                                                                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                                                        //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//                                                                        //String trackname=trackTxt.getText().toString();
//
//                                                                        openLocalFileDialogRcs(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                                                        //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                                                        //le[0] =true;
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("NO", null)
//                                                        .show();
//                                            } else {
//                                                Log.i(Constants.TAG, "location = null");
//                                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                                        Toast.LENGTH_LONG).show();
//
//                                            }
//
//                                        }
//                                    })
//                            .show();
//
//                    SimpleDateFormat sdf = new SimpleDateFormat("dd_MM_yyyy");
//                    String currentDateandTime = sdf.format(new Date());
//                    SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                    //prefs.edit().putString("KML_LOCAL_FILE", "Track_" + currentDateandTime + ".kml").apply();
//                } else {
//                    //ridp = center.toString();
//                    Snackbar.make(view, "Saving..!!!", Snackbar.LENGTH_LONG)
//                            .setAction("Action", null).show();
//                    Toast.makeText(Home.this, "Saving..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Saving");
//                }
//
//                //saving the details
//                //openLocalFileDialog(true); //san change save only as below
//
//                saveFile(filename, 1);
//
//                /* //FOR CREATING GLOBAL KML TRACK FILE
//                try {
//                    Log.i(Constants.TAG, "XmlPullParser");
//                    XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
//                    factory.setNamespaceAware(true);
//                    XmlPullParser xpp = factory.newPullParser();
//                    InputStream istream = getAssets().open("22_05_2023.kml");
//                    //String filecontent=istream.toString();
//
//                    //creating an InputStreamReader object
//                    InputStreamReader isReader = new InputStreamReader(istream);
//                    //Creating a BufferedReader object
//                    BufferedReader reader = new BufferedReader(isReader);
//                    StringBuilder sb = new StringBuilder(10000);
//                    String str;
//                    System.out.println("Initial Capacity of sb: " + sb.capacity());
//                    while((str = reader.readLine())!= null){
//                        sb.append(str);
//                    }
//                    Log.i(Constants.TAG, "file content: "+sb);
//                    System.out.println("Capacity of sb: " + sb.capacity());
//
//                 */
//                    /*xpp.setInput(istream,null);
//                    int eventType = xpp.getEventType();
//                    while (eventType != XmlPullParser.END_DOCUMENT) {
//                        if(eventType == XmlPullParser.START_DOCUMENT) {
//                            System.out.println("Start document");
//                        } else if(eventType == XmlPullParser.START_TAG) {
//                            System.out.println("Start tag "+xpp.getName());
//                        } else if(eventType == XmlPullParser.END_TAG) {
//                            System.out.println("End tag "+xpp.getName());
//                        } else if(eventType == XmlPullParser.TEXT) {
//                            System.out.println("Text "+xpp.getText());
//                        }
//                        eventType = xpp.next();
//                    }
//                    ArrayList<HashMap<String, String>> userList = new ArrayList<HashMap<String, String>>();
//                    HashMap<String, String> user = new HashMap<>();
//                    Log.i(Constants.TAG, filename);
//                    //File file =Utils.getDefaultPathForAndroid("userdetails.xml");
//                    InputStream istream = getAssets().open("userdetails.xml");
//                    XmlPullParserFactory parserFactory = XmlPullParserFactory.newInstance();
//                    XmlPullParser parser = parserFactory.newPullParser();
//                    parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false);
//                    parser.setInput(istream, null);
//                    String tag = "";
//                    String text = "";
//                    int event = parser.getEventType();
//                    Log.i(Constants.TAG, String.valueOf(event));
//                    while (event != XmlPullParser.END_DOCUMENT) {
//                        tag = parser.getName();
//                        Log.i(Constants.TAG, tag);
//                        switch (event) {
//                            case XmlPullParser.START_TAG:
//                                if (Constants.TAG == "user")
//                                    user = new HashMap();
//                            case XmlPullParser.TEXT:
//                                text = parser.getText();
//                                Log.i(Constants.TAG, text);
//                            case XmlPullParser.END_TAG:
//                                switch (Constants.TAG) {
//                                    case "name":
//                                        user.put("name",text);
//                                    case "designation":
//                                        user.put("designation", text);
//                                    case "user":
//                                        userList.add(user);
//                            }
//                        }
//                        event = parser.next();
//                    }
//
//                     */
//                /* //GLOBAL TRACK FILE
//                } catch (IOException e) {
//                    e.printStackTrace();
//                } catch (XmlPullParserException e) {
//                    e.printStackTrace();
//                }
//
//                final String xmlFile = "userData";
//                String userNAme = "username";
//                String password = "password";
//                try {
//                    //FileOutputStream fos = new  FileOutputStream("userData.xml");
//                    //FileOutputStream fileos= getApplicationContext().openFileOutput(xmlFile, Context.MODE_PRIVATE);
//                    //FileOutputStream fileos = new FileOutputStream (new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + "GetMap/userData.xml"));
//                    FileOutputStream fileos = new FileOutputStream (new File("/storage/emulated/0/kml/userdetails.kml"));
//                    XmlSerializer xmlSerializer = Xml.newSerializer();
//                    StringWriter writer = new StringWriter();
//                    xmlSerializer.setOutput(writer);
//                    xmlSerializer.startDocument("UTF-8", true);
//                    xmlSerializer.startTag(null, "userData");
//                    xmlSerializer.startTag(null, "userName");
//                    xmlSerializer.text("Vishnu");
//                    xmlSerializer.endTag(null, "userName");
//                    xmlSerializer.startTag(null,"password");
//                    xmlSerializer.text("hello");
//                    xmlSerializer.endTag(null, "password");
//                    xmlSerializer.endTag(null, "userData");
//                    xmlSerializer.endDocument();
//                    xmlSerializer.flush();
//                    String dataWrite = writer.toString();
//                    fileos.write(dataWrite.getBytes());
//                    fileos.close();
//                }
//                catch (FileNotFoundException e) {
//                    // TODO Auto-generated catch block
//                    e.printStackTrace();
//                }
//                catch (IllegalArgumentException e) {
//                    // TODO Auto-generated catch block
//                    e.printStackTrace();
//                }
//                catch (IllegalStateException e) {
//                    // TODO Auto-generated catch block
//                    e.printStackTrace();
//                }
//                catch (IOException e) {
//                    // TODO Auto-generated catch block
//                    e.printStackTrace();
//                }
//*/
//                //try {
//                //workbook.write();
//                //workbook.close();
//                //} catch (IOException e) {
//                //e.printStackTrace();
//                //} //catch (WriteException e) {
//                // e.printStackTrace();
//                //}
//
//                //to retreive the road between two points
//                //RoadManager roadManager = new OSRMRoadManager(this);
//                //ArrayList<OverlayItem> overlayItemArray;
//                //overlayItemArray = new ArrayList<>();
//
//                //startPoint = new GeoPoint(8.522202, 76.909992);
//                //waypoints.add(startPoint);
//                //destinationPoint = new GeoPoint(8.520772, 76.906595);
//                //waypoints.add(endPoint);
//                //Road road = roadManager.getRoad(waypoints);
//                //Polyline roadOverlay = RoadManager.buildRoadOverlay(road);
//                //mapView.getOverlays().add(roadOverlay);
//                //mapView.invalidate();
//                //overlayItemArray.add(new OverlayItem("Starting Point", "This is the starting point", startPoint));
//                //overlayItemArray.add(new OverlayItem("Destination", "This is the detination point", destinationPoint));
//                //getRoadAsync();
//             /*   if(line!=null) {
//                    Log.i(Constants.TAG, "roadPolyline!=null");
//                    KmlDocument kmlDocument1 = new KmlDocument();
//                    kmlDocument1.mKmlRoot.addOverlay(mapView.getOverlayManager().get(0), kmlDocument1);
//                    File localFile = kmlDocument1.getDefaultPathForAndroid("GetMaP_route.kml");
//                    kmlDocument1.saveAsKML(localFile);
//                    Log.i(Constants.TAG, "saved GetMaP_route");
//                }
//                else{
//                    Log.i(Constants.TAG, "not saved GetMaP_route");
//                }
//
//              */
//
//
//            }
//        });
//
//        //Button to open project
//        FloatingActionButton openb = findViewById(R.id.open);
//        openb.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (st == 0) {
//
//                    //Display menu to open project from phone or cloud
//                    alertDialogsto.show();
//
//                } else {
//                    Snackbar.make(view, "Please stop tracking to view your projects..!!!", Snackbar.LENGTH_LONG)
//                            .setAction("Action", null).show();
//                    Toast.makeText(Home.this, "Please stop tracking..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Please stop tracking");
//                }
//
//
//            }
//
//
//        });
//
//
//        //KML handling:
//        mKmlOverlay = null;
//        if (savedInstanceState != null) {
//            //STATIC - mKmlDocument = savedInstanceState.getParcelable("kml");
//            updateUIWithKml(1);
//        } else { //first launch:
//            mKmlDocument = new KmlDocument();
//            mKmlStack = new Stack<KmlFeature>();
//            mKmlClipboard = new KmlFolder();
//            //check if intent has been passed with a kml URI to load (url or file)
//            //Intent onCreateIntent = getIntent();
//            //if (onCreateIntent.getAction().equals(Intent.ACTION_VIEW)){
//            //     String uri = onCreateIntent.getDataString();
//            //    openFile(uri, true, false);
//            //}
//        }
//
//        //Button to add road inventory details
//        FloatingActionButton rcs = findViewById(R.id.rcs);
//        rcs.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//                //if (st == 0) {
//                //disablelocup();
//                //ridp = center.toString();
//
//
//                //Snackbar.make(view, "Confirm measure road cross section!!!", Snackbar.LENGTH_LONG)
//                //        .setAction("Action", null).show();
//                //Toast.makeText(Home.this, "Start measuring road cross section..", Toast.LENGTH_LONG).show();
//                Log.i(Constants.TAG, "measuring road inventory data");
//                new AlertDialog.Builder(Home.this)
//                        .setTitle("Road inventory data")
//                        .setMessage("Do you want to add road inventory details to this track?")
//                        .setPositiveButton("YES", new
//                                DialogInterface.OnClickListener() {
//                                    @Override
//                                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//
//                                        if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                            return;
//                                        }
//
//                                        Location locationrcs = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                                        if (locationrcs != null) {
//                                            Log.i(Constants.TAG, "location1 != null");
//
//                                            loc1 = new GeoPoint(locationrcs.getLatitude(), locationrcs.getLongitude());
//                                            openLocalFileDialogRid(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                            //String result = String.valueOf(loc1);
//                                            //Log.i(Constants.TAG, result);
//                                            //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                            //       .setAction("Action", null).show();
//                                        } else {
//                                            Log.i(Constants.TAG, "location = null");
//                                            Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                                    Toast.LENGTH_LONG).show();
//
//                                        }
//
//                                        //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                        //le[0] =true;
//                                    }
//                                })
//                        .setNegativeButton("NO", new
//                                DialogInterface.OnClickListener() {
//
//
//                                    @Override
//                                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//
//                                        noden = "";
//                                        if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                            return;
//                                        }
//
//                                        Location locationrcs = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                                        if (locationrcs != null) {
//                                            Log.i(Constants.TAG, "location1 != null");
//
//                                            loc1 = new GeoPoint(locationrcs.getLatitude(), locationrcs.getLongitude());
//                                            //openLocalFileDialogRcs();
//                                            //String result = String.valueOf(loc1);
//                                            //Log.i(Constants.TAG, result);
//                                            //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                            //       .setAction("Action", null).show();
//
//                                            //To add road cross section details
//                                            new AlertDialog.Builder(Home.this)
//                                                    .setTitle("Road cross section")
//                                                    .setMessage("Do you want to add road cross section details?")
//                                                    .setPositiveButton("YES", new
//                                                            DialogInterface.OnClickListener() {
//                                                                @Override
//                                                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                                                    //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//                                                                    //String trackname=trackTxt.getText().toString();
//
//                                                                    openLocalFileDialogRcs(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                                                    //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                                                    //le[0] =true;
//                                                                }
//                                                            })
//                                                    .setNegativeButton("NO", null)
//                                                    .show();
//                                        } else {
//                                            Log.i(Constants.TAG, "location = null");
//                                            Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                                    Toast.LENGTH_LONG).show();
//
//                                        }
//
//                                    }
//                                })
//                        .show();
//                //getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//                //openLocalFileDialog(true);
//                //Intent chooseFile = new Intent(Intent.ACTION_GET_CONTENT);
//                //chooseFile.setType("*/*");
//                //chooseFile = Intent.createChooser(chooseFile, "Choose a file");
//                //startActivityForResult(chooseFile, PICKFILE_RESULT_CODE);
//
///*                } else {
//                    Snackbar.make(view, "Please stop tracking to measure road cross section..!!!", Snackbar.LENGTH_LONG)
//                            .setAction("Action", null).show();
//                    Toast.makeText(Home.this, "Please stop tracking..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Please stop tracking for rcs");
//                }
//
// */
//            }
//
//
//        });
//
//        //kml handling
//
//
//        //aadhi try new
//        // Get the list of downloaded file names from the intent
//        downloadedFileNames = getIntent().getStringArrayListExtra("downloadedFileNames");
//
//        //og
////        if (downloadedFileNames != null) {
////            for (String fileName : downloadedFileNames) {
////                handleFileSelection(fileName);
////            }
////
////        }
//
////
//
//        // Process the downloaded files
//        if (downloadedFileNames != null) {
//            for (String fileName : downloadedFileNames) {
//                handleFileSelection(fileName);
//            }
//            dialogCreateOpen.dismiss();
//            dialogButtonInfo.dismiss();
//            alertDialogst.dismiss();
//
//            // Dismiss or hide the dialogs
////            if (dialogCreateOpen != null && dialogCreateOpen.isShowing()) {
////                dialogCreateOpen.dismiss();
////            }
//
////            if (dialogButtonInfo != null && dialogButtonInfo.isShowing()) {
////                dialogButtonInfo.dismiss();
////            }
//        }
//
//
//    }
//
//    //aadhi new
////    private void setupDialogs() {
////        // Example setup code
////        dialogCreateOpen.setContentView(R.layout.dialog_create_open);
////        dialogButtonInfo.setContentView(R.layout.dialog_button_info);
////    }
//
//    //Function to generate Excel file
//    void createExcelSheet() {
//        //File excelFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileName);
//        Log.i(Constants.TAG, "createExcelSheet");
//        Log.i(Constants.TAG, filename);
//        String username = getSharedPreferences("myKey", MODE_PRIVATE).getString("value", "");
//        //Toast.makeText(Home.this, "User: "+username, Toast.LENGTH_LONG).show();
//        HashMap<String, String> student = new HashMap<>();
//        student.put("Project", filename);
//        //student.put("Name","Jayesh");
//        m_dbReference.child(username).setValue(student);
//        String[] split = filename.split(".kml");
//        String strFileName1 = split[0];
//        String csvFile = strFileName1 + "_excel.xls";
//        //java.io.File excelFile = new java.io.File(Environment
//        //       .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
//        //        + "/" + csvFile);
//        //mKmlDocument.getDefaultPathForAndroid("")
//        java.io.File excelFile = new java.io.File(Utils.getDefaultPathForAndroid("") + "/" + csvFile);
//        WorkbookSettings wbSettings = new WorkbookSettings();
//        wbSettings.setLocale(new Locale("en", "EN"));
//        try {
//            workbook = Workbook.createWorkbook(excelFile, wbSettings);
//            Log.i(Constants.TAG, csvFile + " ExcelSheet created");
//            createFirstSheet();
//            createSecondSheet();
//            createThirdSheet();
//            //closing cursor
//            //workbook.write();
//            //workbook.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    //Function to generate Excel worksheet to store point details
//    void createFirstSheet() {
//        Log.i(Constants.TAG, "createFirstSheet");
//        try {
//
//            //Excel sheet name. 0 (number)represents first sheet
//
//            sheet1 = workbook.createSheet("Points", 0);
//            // Create cell font and format
//            WritableFont cellFont = new WritableFont(WritableFont.ARIAL, 10);
//            cellFont.setBoldStyle(WritableFont.BOLD);
//
//            WritableCellFormat cellFormat = new WritableCellFormat(cellFont);
//            cellFormat.setAlignment(jxl.format.Alignment.CENTRE);
//            cellFormat.setVerticalAlignment(jxl.format.VerticalAlignment.CENTRE);
//            // column and row title
//            sheet1.addCell(new Label(0, 0, "PID", cellFormat));
//            sheet1.addCell(new Label(1, 0, "Lat, Lng", cellFormat));
//            sheet1.addCell(new Label(2, 0, "Type", cellFormat));
//            sheet1.addCell(new Label(3, 0, "Details", cellFormat));
//
//            sheet1.addCell(new Label(4, 0, "Timestamp", cellFormat));
//            sheet1.addCell(new Label(5, 0, "Photos", cellFormat));
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    //Function to generate Excel worksheet to store Road Inventory details
//    void createSecondSheet() {
//        Log.i(Constants.TAG, "createSecondSheet");
//        try {
//
//            //Excel sheet name. 0 (number)represents first sheet
//
//            sheet2 = workbook.createSheet("Road Inventory", 1);
//
//            // Create cell font and format
//            WritableFont cellFont = new WritableFont(WritableFont.ARIAL, 10);
//            cellFont.setBoldStyle(WritableFont.BOLD);
//
//            WritableCellFormat cellFormat = new WritableCellFormat(cellFont);
//            cellFormat.setAlignment(jxl.format.Alignment.CENTRE);
//            cellFormat.setVerticalAlignment(jxl.format.VerticalAlignment.CENTRE);
//            cellFormat.setWrap(true);
//            // column and row title
//            sheet2.addCell(new Label(0, 0, "PID", cellFormat));
//            sheet2.addCell(new Label(1, 0, "Lat, Lng", cellFormat));
//            sheet2.addCell(new Label(2, 0, "Track Name", cellFormat));
//            sheet2.addCell(new Label(3, 0, "Pavement Type", cellFormat));
//            sheet2.addCell(new Label(4, 0, "Shoulder Type (LHS)", cellFormat));
//            sheet2.addCell(new Label(5, 0, "Shoulder Type (RHS)", cellFormat));
//            sheet2.addCell(new Label(6, 0, "Footpath Type (LHS)", cellFormat));
//            sheet2.addCell(new Label(7, 0, "Footpath Type (RHS)", cellFormat));
//            sheet2.addCell(new Label(8, 0, "Side Drain Type (LHS)", cellFormat));
//            sheet2.addCell(new Label(9, 0, "Side Drain Type (RHS)", cellFormat));
//            sheet2.addCell(new Label(10, 0, "Land Use (LHS)", cellFormat));
//            sheet2.addCell(new Label(11, 0, "Land Use (RHS)", cellFormat));
//            sheet2.addCell(new Label(12, 0, "Posted Speed Limit (Kmph)", cellFormat));
//            sheet2.addCell(new Label(13, 0, "Auto Stand", cellFormat));
//            sheet2.addCell(new Label(14, 0, "Taxi Stand", cellFormat));
//            sheet2.addCell(new Label(15, 0, "Bus Route", cellFormat));
//            sheet2.addCell(new Label(16, 0, "No. of Bus stops", cellFormat));
//            sheet2.addCell(new Label(17, 0, "Surface Condition", cellFormat));
//            sheet2.addCell(new Label(18, 0, "Encroachment", cellFormat));
//            sheet2.addCell(new Label(19, 0, "Street light position", cellFormat));
//            sheet2.addCell(new Label(20, 0, "Street light type", cellFormat));
//            sheet2.addCell(new Label(21, 0, "Sign boards", cellFormat));
//            sheet2.addCell(new Label(22, 0, "Road markings", cellFormat));
//            sheet2.addCell(new Label(23, 0, "Remarks", cellFormat));
//            sheet2.addCell(new Label(24, 0, "Timestamp", cellFormat));
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    //Function to generate Excel worksheet to store Road Cross Section details
//    void createThirdSheet() {
//        Log.i(Constants.TAG, "createThirdSheet");
//        try {
//
//            //Excel sheet name. 0 (number)represents first sheet
//
//            sheet3 = workbook.createSheet("Road Cross Section", 2);
//            // Create cell font and format
//            WritableFont cellFont = new WritableFont(WritableFont.ARIAL, 10);
//            cellFont.setBoldStyle(WritableFont.BOLD);
//
//            WritableCellFormat cellFormat = new WritableCellFormat(cellFont);
//            cellFormat.setAlignment(jxl.format.Alignment.CENTRE);
//            cellFormat.setVerticalAlignment(jxl.format.VerticalAlignment.CENTRE);
//            cellFormat.setWrap(true);
//            // column and row title
//            sheet3.addCell(new Label(0, 0, "PID", cellFormat));
//            sheet3.addCell(new Label(1, 0, "Lat, Lng", cellFormat));
//            sheet3.addCell(new Label(2, 0, "Road category", cellFormat));
//            sheet3.addCell(new Label(3, 0, "No. of lanes", cellFormat));
//            sheet3.addCell(new Label(4, 0, "Divided", cellFormat));
//            sheet3.addCell(new Label(5, 0, "Lane type", cellFormat));
//            sheet3.addCell(new Label(6, 0, "Side Drain (LHS)", cellFormat));
//            sheet3.addCell(new Label(7, 0, "Side Drain (RHS)", cellFormat));
//            sheet3.addCell(new Label(8, 0, "Footpath (LHS)", cellFormat));
//            sheet3.addCell(new Label(9, 0, "Footpath (RHS)", cellFormat));
//            sheet3.addCell(new Label(10, 0, "Shoulder (LHS)", cellFormat));
//            sheet3.addCell(new Label(11, 0, "Carriageway (LHS)", cellFormat));
//            sheet3.addCell(new Label(12, 0, "Median", cellFormat));
//            sheet3.addCell(new Label(13, 0, "Carriageway (RHS)", cellFormat));
//            sheet3.addCell(new Label(14, 0, "Shoulder (RHS)", cellFormat));
//            sheet3.addCell(new Label(15, 0, "Roadway width", cellFormat));
//
//            sheet3.addCell(new Label(16, 0, "Timestamp", cellFormat));
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    @Override
//    public boolean dispatchTouchEvent(MotionEvent event) {
//        boolean isOutSideClicked = false;
//        //drawer = findViewById(R.id.drawer_layout);
//        if (event.getAction() == MotionEvent.ACTION_UP) {
//            if (drawer.isDrawerOpen(GravityCompat.START)) { //Your code here to check whether drawer is open or not.
//                Log.i(Constants.TAG, "isDrawerOpen");
//                View content = findViewById(R.id.nav_view); //drawer view id
//                int[] contentLocation = new int[2];
//                content.getLocationOnScreen(contentLocation);
//                Rect rect = new Rect(contentLocation[0],
//                        contentLocation[1],
//                        contentLocation[0] + content.getWidth(),
//                        contentLocation[1] + content.getHeight());
//
//                if (!(rect.contains((int) event.getX(), (int) event.getY()))) {
//                    isOutSideClicked = true;
//                } else {
//                    isOutSideClicked = false;
//                }
//
//            } else if (drawer.isDrawerOpen(GravityCompat.END)) { //Your code here to check whether drawer is open or not.
//                Log.i(Constants.TAG, "isDrawerOpen");
//                View content = findViewById(R.id.nav_view2); //drawer view id
//                int[] contentLocation = new int[2];
//                content.getLocationOnScreen(contentLocation);
//                Rect rect = new Rect(contentLocation[0],
//                        contentLocation[1],
//                        contentLocation[0] + content.getWidth(),
//                        contentLocation[1] + content.getHeight());
//
//                if (!(rect.contains((int) event.getX(), (int) event.getY()))) {
//                    isOutSideClicked = true;
//                } else {
//                    isOutSideClicked = false;
//                }
//
//            } else {
//                return super.dispatchTouchEvent(event);
//            }
//        } else if (event.getAction() == MotionEvent.ACTION_DOWN && isOutSideClicked) {
//            isOutSideClicked = false;
//            return super.dispatchTouchEvent(event);
//        } else if (event.getAction() == MotionEvent.ACTION_MOVE && isOutSideClicked) {
//            return super.dispatchTouchEvent(event);
//        }
//
//        if (isOutSideClicked) {
//            return true; //restrict the touch event here
//        } else {
//            return super.dispatchTouchEvent(event);
//        }
//    }
//
//    void disablelocup() {
//        Log.i(Constants.TAG, "disablelocup");
//        locationManager.removeUpdates(this);
//    }
//
//    //startActivityForResult() will invoke this function after capturing photo and browsing file
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
//        //for PICTURE CAPTURE
//        if (requestCode == REQUEST_PICTURE_CAPTURE && resultCode == RESULT_OK) {
//            Log.i(Constants.TAG, "REQUEST_PICTURE_CAPTURE");
//            Log.i(Constants.TAG, pictureFilePath);
//            camb.hide();
//            btn_add_photo.setVisibility(View.VISIBLE);
//            imglist.add(pictureFilePath);
//            File imgFile = new File(pictureFilePath);
//            if (imgFile.exists()) {
//                if (photo_status == 0) {
//                    image.setVisibility(View.VISIBLE);
//                    image.setImageURI(Uri.fromFile(imgFile));
//                } else if (photo_status == 1) {
//                    image.setVisibility(View.GONE);
//                    File imgFile0 = new File(imglist.get(0));
//                    image1.setVisibility(View.VISIBLE);
//                    image1.setImageURI(Uri.fromFile(imgFile0));
//                    image2.setVisibility(View.VISIBLE);
//                    image2.setImageURI(Uri.fromFile(imgFile));
//
//                } else if (photo_status == 2) {
//                    image.setVisibility(View.GONE);
//                    File imgFile0 = new File(imglist.get(0));
//                    image1.setVisibility(View.VISIBLE);
//                    image1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = new File(imglist.get(1));
//                    image2.setVisibility(View.VISIBLE);
//                    image2.setImageURI(Uri.fromFile(imgFile1));
//                    image3.setVisibility(View.VISIBLE);
//                    image3.setImageURI(Uri.fromFile(imgFile));
//                } else if (photo_status == 3) {
//                    image.setVisibility(View.GONE);
//                    File imgFile0 = new File(imglist.get(0));
//                    image1.setVisibility(View.VISIBLE);
//                    image1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = new File(imglist.get(1));
//                    image2.setVisibility(View.VISIBLE);
//                    image2.setImageURI(Uri.fromFile(imgFile1));
//                    File imgFile2 = new File(imglist.get(2));
//                    image3.setVisibility(View.VISIBLE);
//                    image3.setImageURI(Uri.fromFile(imgFile2));
//                    image4.setVisibility(View.VISIBLE);
//                    image4.setImageURI(Uri.fromFile(imgFile));
//                } else if (photo_status == 4) {
//                    image.setVisibility(View.GONE);
//                    File imgFile0 = new File(imglist.get(0));
//                    image1.setVisibility(View.VISIBLE);
//                    image1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = new File(imglist.get(1));
//                    image2.setVisibility(View.VISIBLE);
//                    image2.setImageURI(Uri.fromFile(imgFile1));
//                    File imgFile2 = new File(imglist.get(2));
//                    image3.setVisibility(View.VISIBLE);
//                    image3.setImageURI(Uri.fromFile(imgFile2));
//                    File imgFile3 = new File(imglist.get(3));
//                    image4.setVisibility(View.VISIBLE);
//                    image4.setImageURI(Uri.fromFile(imgFile3));
//                    image5.setVisibility(View.VISIBLE);
//                    image5.setImageURI(Uri.fromFile(imgFile));
//                    btn_add_photo.setVisibility(View.GONE);
//                } else {
//                    btn_add_photo.setVisibility(View.GONE);
//                }
//                ++photo_status;
//
//            }
//        }
//
//        //og code
////        //for opening file from phone memory
////        else if (requestCode == PICKFILE_RESULT_CODE && data != null) {
////            Log.i(Constants.TAG, "PICKFILE_RESULT_CODE");
////
////            //To get the UID of the current user
////            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
////            //StorageReference listRef = mStorageRef.child(uid);
////            if (workbook != null) {
////                uploadExcelWorkbook();
////                pidList.clear();
////                listdata.clear();
////                listdatarcs.clear();
////                listdatarid.clear();
////                noden = "";
////                //disablelocup();
////                result1[0] = "";
////                resultc[0] = "";
////                ct = 1;
////                cp = 1;
////                dc = 0;
////                mIsRecordingTrack = false;
////                openLocalFileDialog(true);
////                //setupMap(null);
////                mapView.getOverlays().clear();
////                MapEventsOverlay overlay = new MapEventsOverlay(Home.this);
////                mapView.getOverlays().add(overlay);
////                myLocationOverlay = new DirectedLocationOverlay(Home.this);
////                mapView.getOverlays().add(myLocationOverlay);
////                mKmlDocument = new KmlDocument();
////            }
////
////
////            String Fpath = data.getDataString();
////            File file1 = new File(Fpath);
////            if (file1.getPath().endsWith(".kml")) {
////                String strFileName = file1.getName();
////                String[] split = strFileName.split("kml%2F");
////                String strFileName1 = split[1];
////                String strFileName2 = strFileName1.replaceAll("%20", " ");
////                //String strFileName1=strFileName.substring(strFileName.lastIndexOf("%F") + 1);
////                Log.i(Constants.TAG, strFileName2);
////                filename = strFileName2;
////
////                //To copy worksheets from existing excel file
////                String[] splitnew = filename.split(".kml");
////                String strFileNamenew = splitnew[0];
////                String csvFile = strFileNamenew + "_excel.xls";
////                //java.io.File excelFile = new java.io.File(Environment
////                //       .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
////                //        + "/" + csvFile);
////                java.io.File excelFile = new java.io.File(Utils.getDefaultPathForAndroid("") + "/" + csvFile);
////                WorkbookSettings wbSettings = new WorkbookSettings();
////                wbSettings.setLocale(new Locale("en", "EN"));
////                try {
////                    if (excelFile.exists()) {
////                        loadExcelDatafromFile(excelFile, strFileNamenew);
////
////                    } else {
////                        //workbook = Workbook.createWorkbook(excelFile);
////                        Log.i(Constants.TAG, " ExcelSheet not available");
////                        // san test message
////                        Toast.makeText(Home.this, "excel not found..", Toast.LENGTH_LONG).show();
////                        downloadExcelFromServer(excelFile, strFileNamenew);
////                    }
////                    //workbook1.getSheet(0);
////                    //createFirstSheet();
////                    //createSecondSheet();
////                    //createThirdSheet();
////                    //closing cursor
////                    //workbook.write();
////                    //workbook.close();
////                } catch (Exception e) {
////                    e.printStackTrace();
////                }
////
////
////                SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
////                prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
////                getSupportActionBar().setSubtitle(strFileName2);
////
////                Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
////                File file = Utils.getDefaultPathForAndroid(strFileName2);
////                openFile("file:/" + file.toString(), false, false);
////                //File filen =Utils.getDefaultPathForAndroid("globaltrack.kml");
////                //openFile("file:/" + filen.toString(), false, false);
////                trackTxt.setText(R.string.current_track);
////                lstspeedtxt.setVisibility(View.GONE);
////                speedtxt.setVisibility(View.VISIBLE);
////                speedtxt.setText(R.string.your_location);
////                //saveFile(strFileName2,1);
////                alertDialogst.dismiss();
////            } else if (file1.getPath().endsWith(".kmz")) {
////                String strFileName = file1.getName();
////                String[] split = strFileName.split("kml%2F");
////                String strFileName1 = split[1];
////                String strFileName2 = strFileName1.replaceAll("%20", " ");
////                //String strFileName1=strFileName.substring(strFileName.lastIndexOf("%F") + 1);
////                Log.i(Constants.TAG, strFileName2);
////                filename = strFileName2;
////                SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
////                prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
////                getSupportActionBar().setSubtitle(strFileName2);
////                Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
////                File file = Utils.getDefaultPathForAndroid(strFileName2);
////                openFile("file:/" + file.toString(), false, false);
////                trackTxt.setText(R.string.current_track);
////                lstspeedtxt.setVisibility(View.GONE);
////                speedtxt.setVisibility(View.VISIBLE);
////                speedtxt.setText(R.string.your_location);
////                alertDialogst.dismiss();
////            } else if (file1.getPath().endsWith(".json")) {
////                String strFileName = file1.getName();
////                String[] split = strFileName.split("kml%2F");
////                String strFileName1 = split[1];
////                String strFileName2 = strFileName1.replaceAll("%20", " ");
////                //String strFileName1=strFileName.substring(strFileName.lastIndexOf("%F") + 1);
////                Log.i(Constants.TAG, strFileName2);
////                filename = strFileName2;
////                SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
////                prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
////                getSupportActionBar().setSubtitle(strFileName2);
////                Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
////                File file = Utils.getDefaultPathForAndroid(strFileName2);
////                openFile("file:/" + file.toString(), false, false);
////                trackTxt.setText(R.string.current_track);
////                lstspeedtxt.setVisibility(View.GONE);
////                speedtxt.setVisibility(View.VISIBLE);
////                speedtxt.setText(R.string.your_location);
////                alertDialogst.dismiss();
////            } else {
////                Toast.makeText(Home.this, "Invalid file name..", Toast.LENGTH_LONG).show();
////                alertDialogst.show();
////            }
////
////        }
////        super.onActivityResult(requestCode, resultCode, data);
//
//        //till here
//
//        //aadhi
//        //for opening file from phone memory
//        //open file from phone storage
//        else if (requestCode == PICKFILE_RESULT_CODE && resultCode == RESULT_OK && data != null) {
//            Log.i(Constants.TAG, "PICKFILE_RESULT_CODE");
//
//            // Reset state
//            if (workbook != null) {
//                uploadExcelWorkbook();
//                pidList.clear();
//                listdata.clear();
//                listdatarcs.clear();
//                listdatarid.clear();
//                noden = "";
//                result1[0] = "";
//                resultc[0] = "";
//                ct = 1;
//                cp = 1;
//                dc = 0;
//                mIsRecordingTrack = false;
//                openLocalFileDialog(true);
//                mapView.getOverlays().clear();
//                MapEventsOverlay overlay = new MapEventsOverlay(Home.this);
//                mapView.getOverlays().add(overlay);
//                myLocationOverlay = new DirectedLocationOverlay(Home.this);
//                mapView.getOverlays().add(myLocationOverlay);
//                mKmlDocument = new KmlDocument();
//            }
//
//            String Fpath = data.getData().getPath(); // Get the file path from the intent
//            if (Fpath != null) {
//                File file1 = new File(Fpath);
//                if (file1.getPath().endsWith(".kml") || file1.getPath().endsWith(".kmz") || file1.getPath().endsWith(".json")) {
//                    String strFileName = file1.getName();
//                    String strFileName2 = strFileName.replaceAll("%20", " "); // Replace URL encoding spaces
//
//                    Log.i(Constants.TAG, strFileName2);
//                    filename = strFileName2;
//
//                    if (file1.getPath().endsWith(".kml")) {
//                        handleKmlFile(file1, strFileName2);
//                    } else if (file1.getPath().endsWith(".kmz")) {
//                        handleKmzFile(file1, strFileName2);
//                    } else if (file1.getPath().endsWith(".json")) {
//                        handleJsonFile(file1, strFileName2);
//                    }
//                } else {
//                    Toast.makeText(Home.this, "Invalid file name..", Toast.LENGTH_LONG).show();
//                    alertDialogst.show();
//                }
//            }
//        }
//    }
//
//    private void handleKmlFile(File file1, String strFileName2) {
//        String[] splitnew = strFileName2.split(".kml");
//        String strFileNamenew = splitnew[0];
//        String csvFile = strFileNamenew + "_excel.xls";
//        File excelFile = new File(Utils.getDefaultPathForAndroid("") + "/" + csvFile);
//        WorkbookSettings wbSettings = new WorkbookSettings();
//        wbSettings.setLocale(new Locale("en", "EN"));
//        try {
//            if (excelFile.exists()) {
//                loadExcelDatafromFile(excelFile, strFileNamenew);
//            } else {
//                Log.i(Constants.TAG, "ExcelSheet not available");
//                Toast.makeText(Home.this, "Excel not found..", Toast.LENGTH_LONG).show();
//                downloadExcelFromServer(excelFile, strFileNamenew);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        updatePreferencesAndUI(strFileName2, file1);
//    }
//
//    private void handleKmzFile(File file1, String strFileName2) {
//        updatePreferencesAndUI(strFileName2, file1);
//    }
//
//    private void handleJsonFile(File file1, String strFileName2) {
//        updatePreferencesAndUI(strFileName2, file1);
//    }
////og code
////    private void updatePreferencesAndUI(String strFileName2, File file1) {
////        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
////        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
////        getSupportActionBar().setSubtitle(strFileName2);
////
////        Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
////        File file = Utils.getDefaultPathForAndroid(strFileName2);
////        openFile("file:/" + file.toString(), false, false);
////
////        trackTxt.setText(R.string.current_track);
////        lstspeedtxt.setVisibility(View.GONE);
////        speedtxt.setVisibility(View.VISIBLE);
////        speedtxt.setText(R.string.your_location);
////        alertDialogst.dismiss();
////    }
////    }        super.onActivityResult(requestCode, resultCode, data);
//
//    private void updatePreferencesAndUI(String strFileName2, File file1) {
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//
//        ActionBar actionBar = getSupportActionBar();
//        if (actionBar != null) {
//            actionBar.setSubtitle(strFileName2);
//        } else {
//            Log.e("Home", "ActionBar is null");
//        }
//
//        Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
//        File file = Utils.getDefaultPathForAndroid(strFileName2);
//        openFile("file:/" + file.toString(), false, false);
//
//        trackTxt.setText(R.string.current_track);
//        lstspeedtxt.setVisibility(View.GONE);
//        speedtxt.setVisibility(View.VISIBLE);
//        speedtxt.setText(R.string.your_location);
//        alertDialogst.dismiss();
//    }
//
//
//
//
//    //function to check whether location services are enabled or not
//    private void locationEnabled() {
//        Log.i(Constants.TAG, "locationEnabled");
//        Toast.makeText(Home.this, "Location services disabled..", Toast.LENGTH_LONG).show();
//        //final boolean[] le = {false};
//        LocationManager lm = (LocationManager)
//                getSystemService(Context.LOCATION_SERVICE);
//        boolean gps_enabled = false;
//        boolean network_enabled = false;
//        try {
//            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        try {
//            network_enabled = lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        if (!gps_enabled && !network_enabled) {
//            Log.i(Constants.TAG, "!gps_enabled && !network_enabled");
//            new AlertDialog.Builder(Home.this)
//                    .setTitle("Location services disabled")
//                    .setMessage("GetMap needs access to your location. Please turn on location access.")
//                    .setPositiveButton("Settings", new
//                            DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                    startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
//                                    //le[0] =true;
//                                }
//                            })
//                    .setNegativeButton("Cancel", null)
//                    .show();
//
//        }//else{
//        //return true;
//        //}
//        //return false;
//    }
//
//    private static Home getInstance(Context ctx) {
//        _context = ctx.getApplicationContext();
//        return instance;
//    }
//
//    private boolean isOnline() {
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
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        Log.i(Constants.TAG, "onRequestPermissionsResult");
//        switch (requestCode) {
//
//            case MY_CAMERA_REQUEST_CODE: {
//
//                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//
//                    Toast.makeText(this, "camera permission granted, Please retake photo", Toast.LENGTH_LONG).show();
//
//                } else {
//
//                    Toast.makeText(this, "camera permission denied, Cannot take photo", Toast.LENGTH_LONG).show();
//
//                }
//
//            }
//            case MULTIPLE_PERMISSION_REQUEST_CODE: {
//                if (grantResults.length > 0) {
//                    boolean somePermissionWasDenied = false;
//                    for (int result : grantResults) {
//                        if (result == PackageManager.PERMISSION_DENIED) {
//                            somePermissionWasDenied = true;
//                        }
//                    }
//                    if (somePermissionWasDenied) {
//                        Log.i(Constants.TAG, "somePermissionWasDenied");
//                        Toast.makeText(this, "Cant load maps without all the permissions granted", Toast.LENGTH_SHORT).show();
//                    } else {
//                        //setupMap(savedInstanceState);
//                    }
//                } else {
//                    Toast.makeText(this, "Cant load maps without all the permissions granted", Toast.LENGTH_SHORT).show();
//                }
//                return;
//            }
//
//        }
//    }
//
//
//    void setViewOn(BoundingBox bb) {
//        if (bb != null) {
//            mapView.zoomToBoundingBox(bb, true);
//        }
//    }
//
//    //--- Stuff for setting the mapview on a box at startup:
//    BoundingBox mInitialBoundingBox = null;
//
//    void setInitialViewOn(BoundingBox bb) {
//        if (mapView.getScreenRect(null).height() == 0) {
//            mInitialBoundingBox = bb;
//            mapView.addOnFirstLayoutListener(this);
//        } else
//            mapView.zoomToBoundingBox(bb, false);
//    }
//
//    @Override
//    public void onFirstLayout(View v, int left, int top, int right, int bottom) {
//        if (mInitialBoundingBox != null)
//            mapView.zoomToBoundingBox(mInitialBoundingBox, false);
//    }
//    //---
//
//
//    //------------ KML handling
//    // Create KML file
//    boolean mDialogForOpen;
//
//    void openLocalFileDialog(boolean open) {
//        mDialogForOpen = open;
//        AlertDialog.Builder builder = new AlertDialog.Builder(this);
//        builder.setTitle(getString(R.string.file_kml_open));
//        builder.setCancelable(false);
//        builder.setMessage("" + Utils.getDefaultPathForAndroid(""));
//        final EditText input = new EditText(this);
//        input.setInputType(InputType.TYPE_CLASS_TEXT);
//
//        filename = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "Project.kml");
//        input.setText(filename);
//        builder.setView(input);
//        builder.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//
//            }
//        });
//        builder.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//                Toast.makeText(Home.this, "Project not created..", Toast.LENGTH_LONG).show();
//                dialog.cancel();
//                alertDialogst.show();
//            }
//        });
//        final AlertDialog dialog = builder.create();
//        if (mDialogForOpen) {
//            //saveFile(filename, 1); // san commented for ensuring the file not overwritten
//        } else {
//            dialog.show();
//            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Boolean wantToCloseDialog = false;
//                    filename = input.getText().toString();
//
//                    if ((filename.equals("")) || (filename.equals(".kml")) || (filename.equals(".json"))) {
//                        Toast.makeText(getApplicationContext(), "Unable to save\nEnter valid project name.. ", Toast.LENGTH_SHORT).show();
//
//                    } else {
//                        // san added validations
//                        if (filename.endsWith(".json") || filename.endsWith(".kml") || filename.endsWith(".kmz")) {
//                            // good file name else
//                        } else {
//                            Toast.makeText(getApplicationContext(), "Invalid Filename\n kml kmz json extension must be specified.. ", Toast.LENGTH_SHORT).show();
//                            return;
//                        }
//                        if (filename.contains(" ")) {
//                            Toast.makeText(getApplicationContext(), "Invalid Filename\nSpaces are not allowed.. ", Toast.LENGTH_SHORT).show();
//                            return;
//                        }
//
//                        wantToCloseDialog = true;
//                        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//                        //dialog.cancel();
//
//                        if (mDialogForOpen) {
//                            File file = Utils.getDefaultPathForAndroid(filename);
//                            openFile("file:/" + file.toString(), false, false);
//                        } else {
//                            saveFile(filename, 0);
//                            //createExcelSheet(); //san added test
//                        }
//                    }
//                    //Do stuff, possibly set wantToCloseDialog to true then...
//                    if (wantToCloseDialog)
//                        dialog.dismiss();
//
//                    //else dialog stays open. Make sure you have an obvious way to close the dialog especially if you set cancellable to false.
//                }
//            });
//        }
//        //builder.show();
//
//    }
//
//    //Create Track
//    //boolean mDialogForOpen1;
//    void openLocalFileDialog1() {
//
//        TextView speedtxt = findViewById(R.id.textView);
//        LayoutInflater li = LayoutInflater.from(this);
//        View promptsView = li.inflate(R.layout.dialog_enter_track, null);
//        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
//                this);
//
//        // set prompts.xml to alertdialog builder
//        alertDialogBuilder.setView(promptsView);
//
//        final EditText userInput = promptsView
//                .findViewById(R.id.editTextDialogUserInputTrack);
//
//        final EditText userInputChainage = promptsView
//                .findViewById(R.id.editTextDialogUserInputChainage);
//
//        String curtrack = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_TRACK_NAME", "");
//        userInput.setText(curtrack);
//        // set dialog message
//        alertDialogBuilder
//                .setCancelable(false)
//                .setPositiveButton("OK",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                // get user input and set it to result
//                                // edit text
//
//                            }
//                        })
//                .setNegativeButton("Cancel",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                Toast.makeText(Home.this, "Tracking cancelled..", Toast.LENGTH_LONG).show();
//                                st = 0;
//                                dialog.cancel();
//                            }
//                        });
//
//        // create alert dialog
//        AlertDialog alertDialog = alertDialogBuilder.create();
//
//        // show it
//        alertDialog.show();
//
//        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                result1[0] = userInput.getText().toString();
//                resultc[0] = userInputChainage.getText().toString();
//                if (!result1[0].trim().isEmpty()) {
//                    alertDialog.dismiss();
//                    SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                    prefs.edit().putString("KML_TRACK_NAME", result1[0]).apply();
//                    if (st == 0) {
//                        //Snackbar.make(view, "Tracking started!!!", Snackbar.LENGTH_LONG)
//                        //.setAction("Action", null).show();
//                        //Toast.makeText(Home.this, "Tracking started..", Toast.LENGTH_LONG).show();
//
//
//                        //satcount.setVisibility(View.VISIBLE);
//                        //mIsRecordingTrack=true;
//                        ScaleBarOverlay myScaleBarOverlay = new ScaleBarOverlay(mapView);
//                        mapView.getOverlays().add(myScaleBarOverlay);
//
//                        viaPoints = new ArrayList<GeoPoint>();
//                        if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                            return;
//                        }
//                        //locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//                        //locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MINIMUM_TIME_BETWEEN_UPDATES,
//                        //    MINIMUM_DISTANCE_CHANGE_FOR_UPDATES,new MyLocationListener());
//                        boolean isOneProviderEnabled = startLocationUpdates();
//                        //myLocationOverlay.setEnabled(isOneProviderEnabled);
//                        if (isOneProviderEnabled) {
//                            locationst = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//                        }
//
//                        if (locationst != null) {
//                            Toast.makeText(Home.this, result1[0] + ": Tracking started..", Toast.LENGTH_LONG).show();
//                            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//                            st = 1;
//                            start.hide();
//                            //String msg = String.format("http://google.com/maps/place/%1$.6f,%2$.6f",
//                            //  location.getLatitude(), location.getLongitude());
//                            Log.i(Constants.TAG, "location2 != null");
//                            GeoPoint loc = new GeoPoint(locationst.getLatitude(), locationst.getLongitude());
//                            //mapView.getOverlays().clear();
//                            //      addMarker(loc);
//                            // mapView.getOverlays().add(mLocationOverlay);
//                            mapView.getController().animateTo(loc);
//
//                            //To display the starting address information of the Track
//                            double lat = locationst.getLatitude();
//                            double lon = locationst.getLongitude();
//                            Geocoder geocoder;
//                            List<Address> addresses = null;
//                            geocoder = new Geocoder(Home.this, Locale.getDefault());
//                            try {
//                                addresses = geocoder.getFromLocation(lat, lon, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//                                if (addresses != null && addresses.size() > 0) {
//                                    Log.i(Constants.TAG, "addresses != null");
//                                    String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                                    String city = addresses.get(0).getLocality();
//                                    String state = addresses.get(0).getAdminArea();
//                                    String country = addresses.get(0).getCountryName();
//                                    //String strlat = Double.toString(lat);
//                                    //String postalCode = addresses.get(0).getPostalCode();
//                                    //String knownName = addresses.get(0).getFeatureName(); // Only if available else return NULL
//                                    String currentDateTimeString = DateFormat.getDateTimeInstance().format(new Date());
//                                    //String msg = String.format("http://14.139.171.170/eis/Home.php?lat=%1$.6f&lng=%2$.6f\n" + "Time: %3$s\n" ,lat, lon,currentDateTimeString);
//                                    String msg2 = String.format("You are starting at: %1$s\n" + "%2$s " + "%3$s " + "%4$s",
//                                            address, city, state, country);
//                                    Toast.makeText(Home.this, msg2, Toast.LENGTH_LONG).show();
//                                    trackTxt.setText("  Current track: " + result1[0] + " | Chainage: " + resultc[0] + " km");
//                                    TextView lstspeedtxt = findViewById(R.id.textViewlst);
//                                    lstspeedtxt.setVisibility(View.INVISIBLE);
//                                    speedtxt.setVisibility(View.VISIBLE);
//                                    if (colorst > 5)
//                                        colorst = 0;
//                                    else
//                                        colorst++;
//                                    distance = 0.0;
//                                    MINIMUM_DISTANCE_CHANGE_FOR_UPDATES = 2.0f;
//                                    MINIMUM_TIME_BETWEEN_UPDATES = 2 * 1000;
//                                    mIsRecordingTrack = true;
//
//                                    onLocationChanged(locationst);
//                                } else {
//                                    Log.i(Constants.TAG, "addresses = null");
//                                    Toast.makeText(Home.this, "Your location", Toast.LENGTH_LONG).show();
//                                    trackTxt.setText("  Current track: " + result1[0] + " | Chainage: " + resultc[0] + " km");
//                                    TextView lstspeedtxt = findViewById(R.id.textViewlst);
//                                    lstspeedtxt.setVisibility(View.INVISIBLE);
//                                    speedtxt.setVisibility(View.VISIBLE);
//                                    if (colorst > 5)
//                                        colorst = 0;
//                                    else
//                                        colorst++;
//                                    distance = 0.0;
//
//                                    MINIMUM_DISTANCE_CHANGE_FOR_UPDATES = 2.0f;
//                                    MINIMUM_TIME_BETWEEN_UPDATES = 2 * 1000;
//
//                                    mIsRecordingTrack = true;
//                                    onLocationChanged(locationst);
//                                }
//                            } catch (IOException e) {
//                                Log.i(Constants.TAG, "printStackTrace");
//                                //e.printStackTrace();
//                            }
//
//                            String strlat = Double.toString(lat);
//                            String strlng = Double.toString(lon);
//                            String ts = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.MEDIUM).format(new Date());
//                            //Toast.makeText(c, ts, Toast.LENGTH_LONG).show();
//                            // Toast.makeText(c, strlng, Toast.LENGTH_LONG).show();
//                            //Toast.makeText(c, strbus, Toast.LENGTH_LONG).show();
//                            //String urlAddress1="http://14.139.171.170/api/insertBus.php";
//                            //Sender1 s1=new Sender1(c,urlAddress1,strlat,strlng,strbus,ts);
//                            //s1.execute();
//
//                        } else {
//                            Log.i(Constants.TAG, "location = null");
//                            Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                    Toast.LENGTH_LONG).show();
//
//                        }
//                        //mapView.getController().setZoom(16);
//                        //);
//                        //GpsMyLocationProvider mGpsMyLocationProvider = null;
//                        //mLocationOverlay = MyLocationNewOverlay(mGpsMyLocationProvider, mapView);
//                        CompassOverlay compassOverlay = new CompassOverlay(ctx, mapView);
//                        compassOverlay.enableCompass();
//                        mapView.getOverlays().add(compassOverlay);
//                    } else {
//                        //Snackbar.make(view, "Please stop current tracking..!!!", Snackbar.LENGTH_LONG)
//                        //       .setAction("Action", null).show();
//                        Toast.makeText(Home.this, "Please stop current tracking..", Toast.LENGTH_LONG).show();
//                        Log.i(Constants.TAG, "Please stop current tracking");
//                    }
//
//
//                } else {
//                    //Snackbar.make(view, "Your Location!!!", Snackbar.LENGTH_LONG)
//                    //.setAction("Action", null).show();
//                    Toast.makeText(Home.this, "Enter valid Track name..", Toast.LENGTH_LONG).show();
//                    alertDialog.show();
//                }
//            }
//        });
//
//    }
//
//    //To enter road cross section details
//    void openLocalFileDialogRcs(int edst, String ts, GeoPoint pos, String rcsid, String rcat, String nol, String dud, String otw, String sdl, String sdr, String fpl, String fpr, String strslhs, String strcw, String strsrhs, String strrw, String strcwlhs, String strcwrhs, String strm, int edstop) {
//        //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//        drawer.openDrawer(GravityCompat.START);
//        distance1 = 0;
//        distance2 = 0;
//        distance3 = 0;
//        distance4 = 0;
//        distancerw = 0;
//        distancem1 = 0;
//        distancem2 = 0;
//        edittextroadname = drawer.findViewById(R.id.nameofroad);
//        edittextroadname.requestFocus();
//        radioGroup = drawer.findViewById(R.id.radio);
//        radioButtond = drawer.findViewById(R.id.radioButton2);
//        radioButtonud = drawer.findViewById(R.id.radioButton);
//        radioButtonsh1 = drawer.findViewById(R.id.radioButtonsh1);
//        radioButtonsh2 = drawer.findViewById(R.id.radioButtonsh2);
//        TableRow trowslhs = drawer.findViewById(R.id.trowslhs);
//        TableRow trowsrhs = drawer.findViewById(R.id.trowsrhs);
//        TableRow trowcw = drawer.findViewById(R.id.trowcw);
//        TableRow trowcwlhs = drawer.findViewById(R.id.trowcwlhs);
//        TableRow trowcwrhs = drawer.findViewById(R.id.trowcwrhs);
//        TableRow trowm = drawer.findViewById(R.id.trowm);
//        TableRow TrSD = drawer.findViewById(R.id.TrSD);
//        TableRow TrFP = drawer.findViewById(R.id.TrFP);
//        chSD = drawer.findViewById(R.id.checkBox3);
//        chFP = drawer.findViewById(R.id.checkBox4);
//        sdlhsw = drawer.findViewById(R.id.editTextSDLHS);
//        sdrhsw = drawer.findViewById(R.id.editTextSDRHS);
//        fplhsw = drawer.findViewById(R.id.editTextFPLHS);
//        fprhsw = drawer.findViewById(R.id.editTextFPRHS);
//        msg = drawer.findViewById(R.id.textView2);
//        fs = drawer.findViewById(R.id.textView5);
//        cw = drawer.findViewById(R.id.textView7);
//        ss = drawer.findViewById(R.id.textView9);
//        rw = drawer.findViewById(R.id.textView11);
//        mw = drawer.findViewById(R.id.textViewmw);
//        cwlhs = drawer.findViewById(R.id.textViewcwlhs2);
//        cwrhs = drawer.findViewById(R.id.textViewcwrhs2);
//
//
//        //edittextroadname.setText(result1[0]+" " + resultc[0]);
//        radioGroup1 = drawer.findViewById(R.id.radio1);
//
//        if (edst == 1) {
//            if (dud.equals("Undivided")) {
//                radioButtonud.setChecked(true);
//                cw.setText(strcw);
//            } else {
//                radioButtond.setChecked(true);
//                mw.setText(strm);
//                cwlhs.setText(strcwlhs);
//                cwrhs.setText(strcwrhs);
//            }
//            if (otw.equals("Two-way")) {
//                radioGroup1.check(R.id.radioButton3);
//            } else {
//                radioGroup1.check(R.id.radioButton4);
//            }
//            float sdlf = Float.parseFloat(sdl);
//            float sdrf = Float.parseFloat(sdr);
//            if (sdlf > 0 || sdrf > 0) {
//                chSD.setChecked(true);
//                sdlhsw.setText(sdl);
//                sdrhsw.setText(sdr);
//            }
//            float fplf = Float.parseFloat(fpl);
//            float fprf = Float.parseFloat(fpr);
//            if (fplf > 0 || fprf > 0) {
//                chFP.setChecked(true);
//                fplhsw.setText(fpl);
//                fprhsw.setText(fpr);
//            }
//            if (strslhs.equals("0.0") && strsrhs.equals("0.0")) {
//                radioButtonsh2.setChecked(true);
//            } else {
//                fs.setText(strslhs);
//                ss.setText(strsrhs);
//            }
//
//            rw.setText(strrw);
//
//
//        }
//
//        chSD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//
//                                            @Override
//                                            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                                                Log.i(Constants.TAG, "onCheckedChangedSD");
//                                                if (chSD.isChecked()) {
//                                                    TrSD.setVisibility(View.VISIBLE);
//                                                    TrSD.requestFocus();
//                                                } else {
//
//                                                    TrSD.setVisibility(View.GONE);
//                                                    sdlhsw.setText("");
//                                                    sdrhsw.setText("");
//                                                }
//                                            }
//                                        }
//        );
//        chFP.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//
//                                            @Override
//                                            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                                                Log.i(Constants.TAG, "onCheckedChangedSD");
//                                                if (chFP.isChecked()) {
//                                                    TrFP.setVisibility(View.VISIBLE);
//                                                    TrFP.requestFocus();
//                                                } else {
//                                                    TrFP.setVisibility(View.GONE);
//                                                    fplhsw.setText("");
//                                                    fprhsw.setText("");
//                                                }
//                                            }
//                                        }
//        );
//        //TableRow trowslhs = drawer.findViewById(R.id.trowslhs);
//        radioGroupsh = drawer.findViewById(R.id.radiosh);
//
//
//        radioGroupsh.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                Log.i(Constants.TAG, "onCheckedChangedSh");
//                // checkedId is the RadioButton selected
//                checkedId = radioGroupsh.getCheckedRadioButtonId();
//
//                Log.i(Constants.TAG, String.valueOf(checkedId));
//                RadioButton rb = drawer.findViewById(checkedId);
//                //TableRow tbr = drawer.findViewById(R.id.tbrow);
//                if (rb.getId() == R.id.radioButtonsh1) {
//                    Log.i(Constants.TAG, "onCheckedChanged Yes");
//                    trowslhs.setVisibility(View.VISIBLE);
//                    trowsrhs.setVisibility(View.VISIBLE);
//                } else {
//                    trowslhs.setVisibility(View.GONE);
//                    trowsrhs.setVisibility(View.GONE);
//
//                }
//            }
//        });
//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                Log.i(Constants.TAG, "onCheckedChangedDd");
//                // checkedId is the RadioButton selected
//                checkedId = radioGroup.getCheckedRadioButtonId();
//
//                Log.i(Constants.TAG, String.valueOf(checkedId));
//                RadioButton rb = drawer.findViewById(checkedId);
//                //TableRow tbr = drawer.findViewById(R.id.tbrow);
//                if (rb.getId() == R.id.radioButton2) {
//                    Log.i(Constants.TAG, "onCheckedChangedDd Yes");
//                    trowcw.setVisibility(View.GONE);
//                    trowcwlhs.setVisibility(View.VISIBLE);
//                    trowm.setVisibility(View.VISIBLE);
//                    trowcwrhs.setVisibility(View.VISIBLE);
//                } else {
//                    trowcw.setVisibility(View.VISIBLE);
//                    trowcwlhs.setVisibility(View.GONE);
//                    trowm.setVisibility(View.GONE);
//                    trowcwrhs.setVisibility(View.GONE);
//
//                }
//            }
//        });
//
//
//        LayoutInflater li = LayoutInflater.from(this);
//        View promptsView = li.inflate(R.layout.layout_rcs_drawer, null);
//
//
//        ArrayList<String> arrayList = new ArrayList<>();
//        if (edst == 1) {
//            laneName = nol;
//            arrayList.add(nol);
//        } else {
//            arrayList.add("Select");
//        }
//        arrayList.add("1");
//        arrayList.add("2");
//        //arrayList.add("3");
//        arrayList.add("4");
//
//        //arrayList.add("5");
//        //arrayList.add("6");
//        spinner = drawer.findViewById(R.id.spinner);
//        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, android.R.layout.simple_spinner_item, arrayList);
//        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        spinner.setAdapter(arrayAdapter);
//        spinner.setSelection(0, false);
//        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                laneName = parent.getItemAtPosition(position).toString();
//                if (laneName.equals("1")) {
//                    radioButtonud.setChecked(true);
//                    radioButtond.setEnabled(false);
//                    //trowslhs.setVisibility(View.INVISIBLE);
//                    radioButtonsh2.setEnabled(true);
//                    radioButtonud.setEnabled(true);
//
//                } else if (laneName.equals("4")) {
//                    radioButtond.setChecked(true);
//                    radioButtonud.setEnabled(false);
//                    radioButtonsh1.setChecked(true);
//                    radioButtonsh2.setEnabled(false);
//                    //trowslhs.setVisibility(View.INVISIBLE);
//
//                } else {
//                    radioButtonud.setEnabled(true);
//                    radioButtond.setEnabled(true);
//                    radioButtonsh2.setEnabled(true);
//                }
//                Toast.makeText(parent.getContext(), "No. of Lanes: " + laneName, Toast.LENGTH_LONG).show();
//                i = 0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//            }
//        });
//
//        ArrayList<String> arrayListrc = new ArrayList<>();
//        if (edst == 1) {
//            arrayListrc.add(rcat);
//            roadcat = rcat;
//        } else {
//            arrayListrc.add("Select");
//        }
//        arrayListrc.add("NH");
//        arrayListrc.add("SH");
//        arrayListrc.add("MDR");
//        arrayListrc.add("Others");
//
//        //arrayList.add("5");
//        //arrayList.add("6");
//        spinnerrc = drawer.findViewById(R.id.spinner31);
//        ArrayAdapter<String> arrayAdapterrc = new ArrayAdapter<String>(Home.this, android.R.layout.simple_spinner_item, arrayListrc);
//        arrayAdapterrc.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        spinnerrc.setAdapter(arrayAdapterrc);
//        spinnerrc.setSelection(0, false);
//        spinnerrc.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                roadcat = parent.getItemAtPosition(position).toString();
//
//                //Toast.makeText(parent.getContext(), "Road category: " + roadcat, Toast.LENGTH_LONG).show();
//                //i = 0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                roadcat = "";
//            }
//        });
//        //AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(this);
//
//        // set prompts.xml to alertdialog builder
//        //alertDialogBuilder.setView(spinner);
//        //alertDialogBuilder.setView(promptsView);
//        //alertDialogBuilder.setCancelable(false);
//        //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//        //final AlertDialog show = alertDialogBuilder.show();
//
//
//        if (edst == 1) {
//            noden = rcsid;
//            loc1 = pos;
//        }
//        edittextroadname.setText(noden);
//        Log.i(Constants.TAG, "Node:" + noden);
//
//
//        Button savercsButton = drawer.findViewById(R.id.btn_savercs);
//        savercsButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                Log.i(Constants.TAG, "savercsButton clicked");
//                int selectedId2 = radioGroupsh.getCheckedRadioButtonId();
//                radioButtonsh = drawer.findViewById(selectedId2);
//
//
//                // get selected radio button from radioGroup
//                int selectedId = radioGroup.getCheckedRadioButtonId();
//                int selectedId1 = radioGroup1.getCheckedRadioButtonId();
//
//                // find the radiobutton by returned id
//                radioButton = drawer.findViewById(selectedId);
//                radioButton1 = drawer.findViewById(selectedId1);
//
//
//                laned = radioButton.getText().toString();
//                lanet = radioButton1.getText().toString();
//
//                shstatus = radioButtonsh.getText().toString();
//
//                Snackbar.make(v, "No. of Lanes: " + laneName + " " + laned + " " + lanet, Snackbar.LENGTH_LONG)
//                        .setAction("Action", null).show();
//                //If shoulder line is available
//                if (shstatus.equals("Yes")) {
//                    if (laneName.equals("1") || laneName.equals("2") || laneName.equals("4")) {
//                        if (i == 0) {
///*                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//
//                                loc1 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String result = String.valueOf(loc1);
//                                Log.i(Constants.TAG, result);
//                                //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                 //       .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//
// */
///*                            msg.setText(R.string.m0);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                        } else if (i == 1) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//
//                                loc1 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String result = String.valueOf(loc1);
//                                Log.i(Constants.TAG, result);
//                                Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//                            msg.setText(R.string.m1);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg1));
//                        } else if (i == 2) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//                                loc2 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(loc2);
//                                Log.i(Constants.TAG, resultl);
//
// */
//
///*                                List<GeoPoint> geoPointsSh = new ArrayList<>();
//                                geoPointsSh.add(loc1);
//                                geoPointsSh.add(loc2);
//                                //add your points here
//                                Polyline lineSh = new Polyline();   //see note below!
//                                lineSh.setPoints(geoPointsSh);
//                                lineSh.setColor(getResources().getColor(R.color.colormsg1));
//                                lineSh.setWidth(20);
//                                mapView.getOverlayManager().add(lineSh);
//
//                                Location locationA = new Location("point A");
//
//                                locationA.setLatitude(loc1.getLatitude());
//                                locationA.setLongitude(loc1.getLongitude());
//
//                                Location locationB = new Location("point B");
//
//                                locationB.setLatitude(loc2.getLatitude());
//                                locationB.setLongitude(loc2.getLongitude());
//
//
//*/                              //distance1 = calcdistance(loc1,loc2,R.color.colormsg2);
//                            //String result = String.valueOf(distance1);
//                            //Log.i(Constants.TAG, result);
//                            //fs.setText("\n" + result + "m");
///*                                Snackbar.make(v, "Enter Shoulder(LHS)" , Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//                            if(laned.equals("Divided")){
//                                msg.setText(R.string.mm);
//                                msg.setTextColor(getResources().getColor(R.color.colormsg2));
//                            }else {
//                                i=4;
//                                msg.setText(R.string.m2);
//                                msg.setTextColor(getResources().getColor(R.color.colormsg2));
//                            }
//
//                        } else if (i == 3) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//                                locm2 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(locm2);
//                                Log.i(Constants.TAG, resultl);
//                                //distancem1 = calcdistance(loc2,locm2,R.color.colormsg3);
//                                //String result = String.valueOf(distancem1);
//                                //String result = calcdistance(loc2,loc3);
//                                //Log.i(Constants.TAG, result);
//
//                                //cwlhs.setText("\n" + result + "m");
//                                Snackbar.make(v, "Enter Carriageway(LHS)" , Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//
//
//                            msg.setText(R.string.mm2);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg3));
//                        } else if (i == 4) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//                                locm = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(locm);
//                                Log.i(Constants.TAG, resultl);
//                                //distancem2 = calcdistance(locm2,locm,R.color.colormsg5);
//                                //String result = String.valueOf(distancem1);
//                                //String result = calcdistance(loc2,loc3);
//                                //Log.i(Constants.TAG, result);
//                                //mw.setText("\n" + result + "m");
//                                Snackbar.make(v, "Enter Median: " , Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//
//
//                            msg.setText(R.string.m2);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg5));
//                        } else if (i == 5) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//                                loc3 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(loc3);
//                                Log.i(Constants.TAG, resultl);
//
// */
///*
//                                List<GeoPoint> geoPointsCw = new ArrayList<>();
//                                geoPointsCw.add(loc2);
//                                geoPointsCw.add(loc3);
//                                //add your points here
//                                Polyline lineCw = new Polyline();   //see note below!
//                                lineCw.setPoints(geoPointsCw);
//                                lineCw.setColor(getResources().getColor(R.color.colormsg2));
//                                lineCw.setWidth(20);
//                                mapView.getOverlayManager().add(lineCw);
//
//
//                                Location locationA = new Location("point A");
//
//                                locationA.setLatitude(loc2.getLatitude());
//                                locationA.setLongitude(loc2.getLongitude());
//
//                                Location locationB = new Location("point B");
//
//                                locationB.setLatitude(loc3.getLatitude());
//                                locationB.setLongitude(loc3.getLongitude());
//
//*/
// /*                               if(laned.equals("Divided")){
//                                    //distancem2 = calcdistance(locm,loc3,R.color.colormsg3);
//                                    //String result = String.valueOf(distancem2);
//                                    //String result = calcdistance(loc2,loc3);
//                                    //Log.i(Constants.TAG, result);
//                                    //cwrhs.setText("\n" + result + "m");
//                                    Snackbar.make(v, "Enter Carriageway(RHS) ", Snackbar.LENGTH_LONG)
//                                            .setAction("Action", null).show();
//                                }else {
//                                    //distance2 = calcdistance(loc2,loc3,R.color.colormsg3);
//                                    //String result = String.valueOf(distance2);
//                                    //String result = calcdistance(loc2,loc3);
//                                    //Log.i(Constants.TAG, result);
//                                    //cw.setText("\n" + result + "m");
//                                    Snackbar.make(v, "Enter Carriageway ", Snackbar.LENGTH_LONG)
//                                            .setAction("Action", null).show();
//                                }
//
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//
//
//                            msg.setText(R.string.m3);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg3));
//                        } else if (i == 6) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//
//                                loc4 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(loc4);
//                                Log.i(Constants.TAG, resultl);
//
//  */
//
///*                                List<GeoPoint> geoPointsSs = new ArrayList<>();
//                                geoPointsSs.add(loc3);
//                                geoPointsSs.add(loc4);
//                                //add your points here
//                                Polyline lineSs = new Polyline();   //see note below!
//                                lineSs.setPoints(geoPointsSs);
//                                lineSs.setColor(getResources().getColor(R.color.colormsg3));
//                                lineSs.setWidth(20);
//                                mapView.getOverlayManager().add(lineSs);
//
//                                Location locationA = new Location("point A");
//
//                                locationA.setLatitude(loc3.getLatitude());
//                                locationA.setLongitude(loc3.getLongitude());
//
//                                Location locationB = new Location("point B");
//
//                                locationB.setLatitude(loc4.getLatitude());
//                                locationB.setLongitude(loc4.getLongitude());
//
//*/                                //distance3 = calcdistance(loc3,loc4,R.color.colormsg4);
//                            //String result = String.valueOf(distance3);
//                            //Log.i(Constants.TAG, result);
//                            //ss.setText("\n" + result + "m");
//
///*                                Snackbar.make(v, "Enter Shoulder(RHS) " , Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//                            msg.setText(R.string.mn);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg4));
//                        } else if (i == 7) {
//
// */
//                            // To calculate roadway distance
//                            distance1 = 0;
//                            distance2 = 0;
//                            distance3 = 0;
//                            distance4 = 0;
//                            distancerw = 0;
//                            distancem1 = 0;
//                            distancem2 = 0;
//                            if (!(fs.getText().toString().isEmpty())) {
//                                distance1 = Float.valueOf(fs.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distance1));
//                            }
//                            if (!(cw.getText().toString().isEmpty())) {
//                                distance2 = Float.valueOf(cw.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distance2));
//                            }
//                            if (!(ss.getText().toString().isEmpty())) {
//                                distance3 = Float.valueOf(ss.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distance3));
//                            }
//                            if (!(mw.getText().toString().isEmpty())) {
//                                distance4 = Float.valueOf(mw.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distance4));
//                            }
//                            if (!(cwlhs.getText().toString().isEmpty())) {
//                                distancem1 = Float.valueOf(cwlhs.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distancem1));
//                            }
//                            if (!(cwrhs.getText().toString().isEmpty())) {
//                                distancem2 = Float.valueOf(cwrhs.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distancem2));
//                            }
//                            distancerw = distance1 + distance2 + distance3 + distance4 + distancem1 + distancem2;
//                            String rwresult = String.valueOf(distancerw);
//                            Log.i(Constants.TAG, rwresult);
//                            rw.setText(rwresult + " m");
//                            Snackbar.make(v, "Roadway: " + rwresult, Snackbar.LENGTH_LONG)
//                                    .setAction("Action", null).show();
//                            msg.setText(R.string.mnn);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg5));
//
//                        } else {
//                            if (roadcat.equals("Select"))
//                                roadcat = "";
//                            fullName = edittextroadname.getText().toString();
//                            noden = fullName;
//                            Log.i(Constants.TAG, fullName);
//
//                            if (!fullName.equals("")) {
//                                String nol = spinner.getSelectedItem().toString();
//                                if (sdlhsw.getText().toString().isEmpty())
//                                    sdlhs = "0.0 m";
//                                else
//                                    sdlhs = sdlhsw.getText().toString() + " m";
//                                if (sdrhsw.getText().toString().isEmpty())
//                                    sdrhs = "0.0 m";
//                                else
//                                    sdrhs = sdrhsw.getText().toString() + " m";
//                                if (fplhsw.getText().toString().isEmpty())
//                                    fplhs = "0.0 m";
//                                else
//                                    fplhs = fplhsw.getText().toString() + " m";
//                                if (fprhsw.getText().toString().isEmpty())
//                                    fprhs = "0.0 m";
//                                else
//                                    fprhs = fprhsw.getText().toString() + " m";
//
//                                if (!(fs.getText().toString().isEmpty())) {
//                                    distance1 = Float.valueOf(fs.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distance1));
//                                }
//                                if (!(cw.getText().toString().isEmpty())) {
//                                    distance2 = Float.valueOf(cw.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distance2));
//                                }
//                                if (!(ss.getText().toString().isEmpty())) {
//                                    distance3 = Float.valueOf(ss.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distance3));
//                                }
//                                if (!(mw.getText().toString().isEmpty())) {
//                                    distance4 = Float.valueOf(mw.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distance4));
//                                }
//                                if (!(cwlhs.getText().toString().isEmpty())) {
//                                    distancem1 = Float.valueOf(cwlhs.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distancem1));
//                                }
//                                if (!(cwrhs.getText().toString().isEmpty())) {
//                                    distancem2 = Float.valueOf(cwrhs.getText().toString());
//                                    Log.i(Constants.TAG, String.valueOf(distancem2));
//                                }
//                                distancerw = distance1 + distance2 + distance3 + distance4 + distancem1 + distancem2;
//                                String rwresult = String.valueOf(distancerw);
//                                Log.i(Constants.TAG, rwresult);
//                                rw.setText(rwresult + " m");
//                                Snackbar.make(v, "Roadway: " + rwresult, Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                                fsw = distance1 + " m";
//                                cww = (distance2) + " m";
//                                ssw = (distance3) + " m";
//                                rww = rw.getText().toString();
//                                cwwlhs = (distancem1) + " m";
//                                cwwrhs = (distancem2) + " m";
//                                mdw = (distance4) + " m";
//                                //l1 = loc1.toString();
//                                //l4 = loc4.toString();
//
//
//                                //String[] separated = l1.split(",");
//                                // this will contain latitude
//                                //double  latitudeE6 = Double.parseDouble(separated[0]);
//                                // this will contain longitude
//                                //double  longitudeE6 = Double.parseDouble(separated[1]);
//                                //GeoPoint gp1 = new GeoPoint(latitudeE6, longitudeE6);
//                                //recordCurrentLocationInTrack(roadname, roadname, gp1);
//                                //String[] separated2 = l4.split(",");
//                                // this will contain latitude
//                                //double  latitudeE62 = Double.parseDouble(separated2[0]);
//                                // this will contain longitude
//                                //double  longitudeE62 = Double.parseDouble(separated2[1]);
//                                //GeoPoint gp2 = new GeoPoint(latitudeE62, longitudeE62);
//                                //recordCurrentLocationInTrack(roadname, roadname, gp2);
//                                //addRcsKmlPoint(gp2, roadname,nol+fsw+cww+ssw+rww);
//                                //String pp=gp2.toString();
//                                //Log.i(Constants.TAG, pp);
//                                //InfoWindow inf=new
//                                //List<GeoPoint> geoPoints = new ArrayList<>();
//                                //geoPoints.add(loc1);
//                                //geoPoints.add(loc4);
//                                //add your points here
//                                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//                                String currentDateandTime = sdf.format(new Date());
//                                //Double lt=loc1.getLatitude();
//                                //Double lng=loc1.getLongitude();
///*
//                                Polyline line = new Polyline();   //see note below!
//                                line.setPoints(geoPoints);
//                                line.setColor(getResources().getColor(R.color.colormsg0));
//                                line.setWidth(20);
//                                line.setOnClickListener(new Polyline.OnClickListener() {
//                                    @Override
//                                    public boolean onClick(Polyline polyline, MapView mapView, GeoPoint eventPos) {
//                                        //Toast.makeText(mapView.getContext(), "Name of road: " + fullName + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nFirst shoulder width: " + fsw + "\nCarriage way width: " + cww + "\nSecond shoulder width: " + ssw + "\nRoad way width: " + rww, Toast.LENGTH_LONG).show();
//
//                                        LayoutInflater li = LayoutInflater.from(Home.this);
//                                        View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                        TableLayout p_table=promptsView.findViewById(R.id.p_table);
//                                        TableLayout rid_table=promptsView.findViewById(R.id.rid_table);
//                                        TextView p_title = promptsView.findViewById(R.id.p_title);
//                                        TextView p_description = promptsView.findViewById(R.id.p_description);
//                                        TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                        TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                        TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                        //int index= pdes.lastIndexOf("\n");
//                                        fullName = edittextroadname.getText().toString();
//                                        Log.i(Constants.TAG, "line onClick");
//                                        p_title.setText(fullName);
//                                        Log.i(Constants.TAG, fullName);
//                                        //p_desc.setText(pdes.substring(0, index));
//                                        p_ptype.setText("Road cross section");
//                                        p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                        //String strlst[] = pdes.split("\n");
//                                        p_subdescription.setText(currentDateandTime);
//                                        //TextView bubble_title=promptsView.findViewById(R.id.bubble_title);
//                                        //TextView bubble_description=promptsView.findViewById(R.id.bubble_description);
//                                        //bubble_title.setText(fullName);
//                                        if(laned.equals("Divided")){
//                                            p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww);
//
//                                        }else {
//                                            p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww);
//
//                                        }
//                                        //bubble_description.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nFirst shoulder width: " + fsw + "\nCarriage way width: " + cww + "\nSecond shoulder width: " + ssw + "\nRoad way width: " + rww);
//                                        // set prompts.xml to alertdialog builder
//                                        //alertDialogBuilder.setView(spinner);
//                                        p_table.setVisibility(View.VISIBLE);
//                                        rid_table.setVisibility(View.GONE);
//                                        alertDialogBuilder.setView(promptsView);
//                                        alertDialogBuilder.setCancelable(false);
//                                        //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                        alertDialogBuilder
//                                                .setTitle("Details")
//                                                .setCancelable(false)
//
//                                                .setNegativeButton("OK",
//                                                        new DialogInterface.OnClickListener() {
//                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                dialog.cancel();
//                                                            }
//                                                        });
//
//                                        // create alert dialog
//                                        AlertDialog alertDialog = alertDialogBuilder.create();
//
//                                        // show it
//                                        alertDialog.show();
//
//                                        return true;
//                                    }
//                                });
//*/
//                                //mapView.getOverlayManager().add(line);
//                                //Toast.makeText(Home.this, "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks, Toast.LENGTH_LONG).show();
//                                if (laned.equals("Divided")) {
//                                    Toast.makeText(Home.this, "Node number: " + fullName + "\nRoad category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs + "\nMedian: " + mdw + "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoadway width: " + rww, Toast.LENGTH_LONG).show();
//
//                                } else {
//                                    Toast.makeText(Home.this, "Node number: " + fullName + "\nRoad category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoadway width: " + rww, Toast.LENGTH_LONG).show();
//
//                                }
//
//                                if (!fullName.equals("")) {
//                                    SimpleDateFormat sdf1 = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//                                    String currentDateandTime1 = sdf1.format(new Date());
//                                    //recordCurrentLocationInTrack(roadname, roadname,"No. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, gp1);
//                                    if (colorst > 5)
//                                        colorst = 0;
//                                    else
//                                        colorst++;
//
//                                    //To edit road cross section details
//                                    if (edst == 1) {
//                                        ArrayList<KmlFeature> RCSList = mKmlDocument.mKmlRoot.mItems;
//                                        for (KmlFeature eachPoint : RCSList) {
//                                            if (eachPoint.mName.equals(rcsid)) {
//
//                                                mKmlDocument.mKmlRoot.removeItem(RCSList.indexOf(eachPoint));
//                                                Log.i(Constants.TAG, "RCS ID: " + rcsid + " Deleted..");
//                                                //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                                for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                    Overlay overlay = mapView.getOverlays().get(i);
//                                                    if (overlay instanceof Marker && ((Marker) overlay).getId().equals(rcsid)) {
//                                                        mapView.getOverlays().remove(overlay);
//                                                    }
//                                                }
//                                                if (sheet3 != null) {
//                                                    int cr = sheet3.getRows();
//                                                    //crsh1=sheet1.getRows();
//                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                    for (int j = 1; j < cr; j++) {
//                                                        Cell[] cells = sheet3.getRow(j);
//                                                        if (cells.length > 0) {
//                                                            if (cells[0].getContents().equals(rcsid)) {
//                                                                sheet3.removeRow(j);
//
//
//                                                                Log.i(Constants.TAG, "Removed RCS Row: " + j);
//                                                                //break;
//                                                            }
//                                                        }
//                                                    }
//                                                    cr = sheet3.getRows();
//                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//
//                                                }
//
//                                                mapView.invalidate();
//
//                                                //alertDialog.dismiss();
//                                                //openLocalFileDialog(true);
//                                                break;
//                                            }
//
//                                        }
//                                        for (int z = 0; z < listdatarcs.size(); z++) {
//                                            if (listdatarcs.get(z).getpid().equals(rcsid)) {
//                                                listdatarcs.remove(z);
//                                                break;
//                                            }
//                                        }
//                                        if (sheet3 != null) {
//                                            int cr = sheet3.getRows();
//                                            for (int j = 1; j < cr; j++) {
//                                                Cell[] cells = sheet3.getRow(j);
//                                                if (cells.length > 0) {
//                                                    if (cells[0].getContents().length() == 0) {
//                                                        sheet3.removeRow(j);
//                                                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                        //break;
//                                                    }
//                                                } else {
//                                                    sheet3.removeRow(j);
//                                                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                }
//                                            }
//                                            cr = sheet3.getRows();
//                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                            Log.i(Constants.TAG, "No. of rows in listdatarcs: " + listdatarcs.size());
//                                        }
//
//                                    }
//
//                                    if (laned.equals("Divided")) {
//
//                                        String rcsdesc = "Road category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs + "\nMedian: " + mdw + "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoadway width: " + rww;
//                                        addKmlPointRcs(loc1, rcsdesc, fullName, roadcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs, ssw, rww, ts, cww, edstop);
//                                        //Save File
//                                        openLocalFileDialog(true);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc1,0);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, locm2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, locm);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc3);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc4,0);
//
//                                    } else {
//                                        String rcsdesc = "Road category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoadway width: " + rww;
//                                        cwwlhs = (distance2 / 2) + " m";
//                                        cwwrhs = (distance2 / 2) + " m";
//                                        addKmlPointRcs(loc1, rcsdesc, fullName, roadcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs, ssw, rww, ts, cww, edstop);
//                                        openLocalFileDialog(true);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc1,0);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc3);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc4,0);
//
//                                    }
//
//                                    //String[] separated2 = l4.split(",");
//                                    // this will contain latitude
//                                    //double latitudeE62 = Double.parseDouble(separated2[0]);
//                                    // this will contain longitude
//                                    //double longitudeE62 = Double.parseDouble(separated2[1]);
//                                    //GeoPoint gp2 = new GeoPoint(latitudeE62, longitudeE62);
//                                    //recordCurrentLocationInTrack(roadname, roadname,"No. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, gp2);
//
//                                    //addRcsKmlPoint(gp2, roadname, "No. of lanes: "+nol+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww);
//                                    //String pp = gp2.toString();
//                                    //Log.i(Constants.TAG, pp);
//                                    //InfoWindow inf=new
//                                    //List<GeoPoint> geoPoints = new ArrayList<>();
//                                    //geoPoints.add(gp1);
//                                    //geoPoints.add(gp2);
//                                    //add your points here
//                   /*     Polyline line = new Polyline();   //see note below!
//                        line.setPoints(geoPoints);
//                        line.setColor(getResources().getColor(R.color.colormsg0));
//                        line.setWidth(20);
//                        line.setOnClickListener(new Polyline.OnClickListener() {
//                            @Override
//                            public boolean onClick(Polyline polyline, MapView mapView, GeoPoint eventPos) {
//                                //Toast.makeText(mapView.getContext(), "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, Toast.LENGTH_LONG).show();
//                                Toast.makeText(mapView.getContext(), "Name of road: "+fullName+"\nNo. of lanes: "+laneName+" "+laned+" "+lanet+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\n"+currentDateandTime, Toast.LENGTH_LONG).show();
//                                return false;
//                            }
//                        });
//
//                    */
//                                    //SimpleDateFormat sdf1 = new SimpleDateFormat("dd_MM_yyyy");
//                                    //String currentDateandTime1 = sdf1.format(new Date());
//                                    SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                                    //prefs.edit().putString("KML_LOCAL_FILE", "RCS_" + currentDateandTime1 + ".kml").apply();
//                                    fullName = "";
//                                    //mapView.getOverlayManager().add(line);
//                                    //Toast.makeText(Home.this, roadname+nol+fsw+cww+ssw+rww, Toast.LENGTH_LONG).show();
//                                } else {
//                                    // Do something else
//                                }
//
//
//                                openLocalFileDialog(true);
//                                //show.dismiss();
//
//                                drawer.closeDrawer(Gravity.LEFT);
//                                //Clear all fields in the RCS drawer
//                                edittextroadname.getText().clear();
//                                fs.setText("");
//                                cw.setText("");
//                                ss.setText("");
//                                rw.setText("");
//                                mw.setText("");
//                                cwlhs.setText("");
//                                cwrhs.setText("");
//                                sdlhsw.setText("");
//                                sdrhsw.setText("");
//                                fplhsw.setText("");
//                                fprhsw.setText("");
//                                msg.setText(R.string.rcs);
//                                radioButtond.setEnabled(true);
//                                //radioGroup.clearCheck();
//                                radioGroup.check(R.id.radioButton);
//                                //radioGroup1.clearCheck();
//                                radioGroup1.check(R.id.radioButton3);
//                                //radioGroupsh.clearCheck();
//                                radioGroupsh.check(R.id.radioButtonsh1);
//                                trowslhs.setVisibility(View.VISIBLE);
//                                trowsrhs.setVisibility(View.VISIBLE);
//                                trowcw.setVisibility(View.VISIBLE);
//                                trowcwlhs.setVisibility(View.GONE);
//                                trowm.setVisibility(View.GONE);
//                                trowcwrhs.setVisibility(View.GONE);
//                                chSD.setChecked(false);
//                                chFP.setChecked(false);
//
//
//                            } else {
//                                Snackbar.make(v, "Please enter Node number!!", Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                                msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                                msg.setText("Enter Node number & Press the button again to add details to the map");
//                                Toast.makeText(Home.this, "Please enter Node number!!",
//                                        Toast.LENGTH_LONG).show();
//                            }
//                        }
//                        i++;
//                    } else {
//                        Snackbar.make(v, "Please select No. of lanes!!", Snackbar.LENGTH_LONG)
//                                .setAction("Action", null).show();
//                        msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                        msg.setText("Please select No. of lanes & Press the button again");
//                        Toast.makeText(Home.this, "Please select No. of lanes!!",
//                                Toast.LENGTH_LONG).show();
//                    }
//                }
//                //If shoulder line is not available
//                else {
//
//                    if (laneName.equals("1") || laneName.equals("2")) {
//                        if (i == 0) {
///*                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//
//                                loc1 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String result = String.valueOf(loc1);
//                                Log.i(Constants.TAG, result);
//                                //Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                       // .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//
// */
///*                            msg.setText(R.string.m0);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                        } else if (i == 1) {
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//
//                                loc1 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String result = String.valueOf(loc1);
//                                Log.i(Constants.TAG, result);
//                                Snackbar.make(v, "Start moving", Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//                            msg.setText(R.string.m3);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg1));
//                        } else if (i == 2) {
//
//                            if (ActivityCompat.checkSelfPermission(Home.this, Manifest.permission.ACCESS_FINE_LOCATION)
//                                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(Home.this,
//                                    Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//                                return;
//                            }
//                            Location location1 = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//
//                            if (location1 != null) {
//                                Log.i(Constants.TAG, "location1 != null");
//                                loc2 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                loc3 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                loc4 = new GeoPoint(location1.getLatitude(), location1.getLongitude());
//                                String resultl = String.valueOf(loc4);
//                                Log.i(Constants.TAG, resultl);
//
//                                List<GeoPoint> geoPointsSs = new ArrayList<>();
//                                geoPointsSs.add(loc1);
//                                geoPointsSs.add(loc4);
//                                //add your points here
//                                Polyline lineSs = new Polyline();   //see note below!
//                                lineSs.setPoints(geoPointsSs);
//                                lineSs.setColor(getResources().getColor(R.color.colormsg3));
//                                lineSs.setWidth(20);
//                                //mapView.getOverlayManager().add(lineSs);
//
//                                Location locationA = new Location("point A");
//
//                                locationA.setLatitude(loc1.getLatitude());
//                                locationA.setLongitude(loc1.getLongitude());
//
//                                Location locationB = new Location("point B");
//
//                                locationB.setLatitude(loc4.getLatitude());
//                                locationB.setLongitude(loc4.getLongitude());
//
//                                //distance3 = locationA.distanceTo(locationB);
//                                //String result = String.valueOf(distance3);
//                                //Log.i(Constants.TAG, result);
//                                //cw.setText("\n" + result + "m");
//
//                                Snackbar.make(v, "Enter Carriageway width ", Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//
//                            } else {
//                                Log.i(Constants.TAG, "location = null");
//                                Toast.makeText(Home.this, "We can't track you due to invalid location!!",
//                                        Toast.LENGTH_LONG).show();
//
//                            }
//                            msg.setText(R.string.mn);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg4));
//                        } else if (i == 3) {
//*/
//                            distance1 = 0;
//                            distance2 = 0;
//                            distance3 = 0;
//                            distance4 = 0;
//                            distancerw = 0;
//                            distancem1 = 0;
//                            distancem2 = 0;
//                            if (!(cw.getText().toString().isEmpty()))
//                                distance1 = Float.valueOf(cw.getText().toString());
//                            if (!(cwlhs.getText().toString().isEmpty()))
//                                distance2 = Float.valueOf(cwlhs.getText().toString());
//                            Log.i(Constants.TAG, String.valueOf(distance2));
//                            if (!(cwrhs.getText().toString().isEmpty()))
//                                distance3 = Float.valueOf(cwrhs.getText().toString());
//                            if (!(mw.getText().toString().isEmpty()))
//                                distancem1 = Float.valueOf(mw.getText().toString());
//                            Log.i(Constants.TAG, String.valueOf(distancem1));
//                            Log.i(Constants.TAG, String.valueOf(distance1));
//                            distance4 = distance1 + distance2 + distance3 + distancem1;
//                            String rwresult = String.valueOf(distance4);
//                            Log.i(Constants.TAG, rwresult);
//                            rw.setText(rwresult + "m");
//                            Snackbar.make(v, "Roadway width: " + rwresult, Snackbar.LENGTH_LONG)
//                                    .setAction("Action", null).show();
//                            msg.setText(R.string.mnn);
//                            msg.setTextColor(getResources().getColor(R.color.colormsg5));
//
//                        } else {
//
//                            fullName = edittextroadname.getText().toString();
//                            noden = fullName;
//                            if (!fullName.equals("")) {
//                                String nol = spinner.getSelectedItem().toString();
//
//                                //fsw = fs.getText().toString();
//                                fsw = "0.0 m";
//                                cww = cw.getText().toString();
//                                //ssw = ss.getText().toString();
//                                ssw = "0.0 m";
//                                rww = rw.getText().toString();
//                                if (sdlhsw.getText().toString().isEmpty())
//                                    sdlhs = "0.0 m";
//                                else
//                                    sdlhs = sdlhsw.getText().toString() + " m";
//                                if (sdrhsw.getText().toString().isEmpty())
//                                    sdrhs = "0.0 m";
//                                else
//                                    sdrhs = sdrhsw.getText().toString() + " m";
//                                if (fplhsw.getText().toString().isEmpty())
//                                    fplhs = "0.0 m";
//                                else
//                                    fplhs = fplhsw.getText().toString() + " m";
//                                if (fprhsw.getText().toString().isEmpty())
//                                    fprhs = "0.0 m";
//                                else
//                                    fprhs = fprhsw.getText().toString() + " m";
//                                if (!(cw.getText().toString().isEmpty()))
//                                    distance1 = Float.valueOf(cw.getText().toString());
//                                if (!(cwlhs.getText().toString().isEmpty()))
//                                    distance2 = Float.valueOf(cwlhs.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distance2));
//                                if (!(cwrhs.getText().toString().isEmpty()))
//                                    distance3 = Float.valueOf(cwrhs.getText().toString());
//                                if (!(mw.getText().toString().isEmpty()))
//                                    distancem1 = Float.valueOf(mw.getText().toString());
//                                Log.i(Constants.TAG, String.valueOf(distancem1));
//                                Log.i(Constants.TAG, String.valueOf(distance3));
//                                Log.i(Constants.TAG, String.valueOf(distance1));
//                                distance4 = distance1 + distance2 + distance3 + distancem1;
//                                String rwresult = String.valueOf(distance4);
//                                Log.i(Constants.TAG, rwresult);
//                                rw.setText(rwresult + "m");
//                                cww = distance1 + " m";
//                                cwwlhs = (distance2) + " m";
//                                cwwrhs = (distance3) + " m";
//                                mdw = distancem1 + " m";
//                                rww = distance4 + " m";
//                                //l1 = loc1.toString();
//                                //l4 = loc4.toString();
//
//
//                                //String[] separated = l1.split(",");
//                                // this will contain latitude
//                                //double  latitudeE6 = Double.parseDouble(separated[0]);
//                                // this will contain longitude
//                                //double  longitudeE6 = Double.parseDouble(separated[1]);
//                                //GeoPoint gp1 = new GeoPoint(latitudeE6, longitudeE6);
//                                //recordCurrentLocationInTrack(roadname, roadname, gp1);
//                                //String[] separated2 = l4.split(",");
//                                // this will contain latitude
//                                //double  latitudeE62 = Double.parseDouble(separated2[0]);
//                                // this will contain longitude
//                                //double  longitudeE62 = Double.parseDouble(separated2[1]);
//                                //GeoPoint gp2 = new GeoPoint(latitudeE62, longitudeE62);
//                                //recordCurrentLocationInTrack(roadname, roadname, gp2);
//                                //addRcsKmlPoint(gp2, roadname,nol+fsw+cww+ssw+rww);
//                                //String pp=gp2.toString();
//                                //Log.i(Constants.TAG, pp);
//                                //InfoWindow inf=new
//                                //List<GeoPoint> geoPoints = new ArrayList<>();
//                                //geoPoints.add(loc1);
//                                //geoPoints.add(loc4);
//                                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//                                String currentDateandTime = sdf.format(new Date());
//                                //Double lt=loc1.getLatitude();
//                                //Double lng=loc1.getLongitude();
//                                //add your points here
///*                                Polyline line = new Polyline();   //see note below!
//                                line.setPoints(geoPoints);
//                                line.setColor(getResources().getColor(R.color.colormsg0));
//                                line.setWidth(20);
//                                line.setOnClickListener(new Polyline.OnClickListener() {
//                                    @Override
//                                    public boolean onClick(Polyline polyline, MapView mapView, GeoPoint eventPos) {
//                                        LayoutInflater li = LayoutInflater.from(Home.this);
//                                        View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                        TableLayout p_table=promptsView.findViewById(R.id.p_table);
//                                        TableLayout rid_table=promptsView.findViewById(R.id.rid_table);
//                                        TextView p_title = promptsView.findViewById(R.id.p_title);
//                                        TextView p_description = promptsView.findViewById(R.id.p_description);
//                                        TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                        TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                        TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                        //int index= pdes.lastIndexOf("\n");
//                                        p_title.setText(fullName);
//                                        Log.i(Constants.TAG, fullName);
//                                        //p_desc.setText(pdes.substring(0, index));
//                                        p_ptype.setText("Road cross section");
//                                        p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                        //String strlst[] = pdes.split("\n");
//                                        p_subdescription.setText(currentDateandTime);
//                                        TextView bubble_title=promptsView.findViewById(R.id.bubble_title);
//                                        TextView bubble_description=promptsView.findViewById(R.id.bubble_description);
//                                        bubble_title.setText(fullName);
//                                        //if(laned.equals("Divided")){
//                                            //p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww);
//
//                                        //}else {
//                                            p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nCarriageway width: " + cww + "\nRoad way width: " + rww);
//
//                                        //}
//                                        //bubble_description.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nFirst shoulder width: " + fsw + "\nCarriage way width: " + cww + "\nSecond shoulder width: " + ssw + "\nRoad way width: " + rww);
//                                        // set prompts.xml to alertdialog builder
//                                        //alertDialogBuilder.setView(spinner);
//                                        p_table.setVisibility(View.VISIBLE);
//                                        rid_table.setVisibility(View.GONE);
//                                        alertDialogBuilder.setView(promptsView);
//                                        alertDialogBuilder.setCancelable(false);
//                                        //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                        alertDialogBuilder
//                                                .setTitle("Details")
//                                                .setCancelable(false)
//
//                                                .setNegativeButton("OK",
//                                                        new DialogInterface.OnClickListener() {
//                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                dialog.cancel();
//                                                            }
//                                                        });
//
//                                        // create alert dialog
//                                        AlertDialog alertDialog = alertDialogBuilder.create();
//
//                                        // show it
//                                        alertDialog.show();
//
//                                        return true;
//                                    }
//                                });
//
// */
//                                //mapView.getOverlayManager().add(line);
//                                //Toast.makeText(Home.this, "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks, Toast.LENGTH_LONG).show();
//
//                                if (!fullName.equals("")) {
//                                    SimpleDateFormat sdf1 = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//                                    String currentDateandTime1 = sdf1.format(new Date());
//                                    //recordCurrentLocationInTrack(roadname, roadname,"No. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, gp1);
//                                    if (colorst > 5)
//                                        colorst = 0;
//                                    else
//                                        colorst++;
//                                    //Edit road cross section
//                                    if (edst == 1) {
//                                        ArrayList<KmlFeature> RCSList = mKmlDocument.mKmlRoot.mItems;
//                                        for (KmlFeature eachPoint : RCSList) {
//                                            if (eachPoint.mId.equals(rcsid)) {
//
//                                                mKmlDocument.mKmlRoot.removeItem(RCSList.indexOf(eachPoint));
//                                                Log.i(Constants.TAG, "RCS ID: " + rcsid + " Deleted..");
//                                                //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                                for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                    Overlay overlay = mapView.getOverlays().get(i);
//                                                    if (overlay instanceof Marker && ((Marker) overlay).getId().equals(rcsid)) {
//                                                        mapView.getOverlays().remove(overlay);
//                                                    }
//                                                }
//                                                if (sheet3 != null) {
//                                                    int cr = sheet3.getRows();
//                                                    //crsh1=sheet1.getRows();
//                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                    for (int j = 1; j < cr; j++) {
//                                                        Cell[] cells = sheet3.getRow(j);
//                                                        if (cells.length > 0) {
//                                                            if (cells[0].getContents().equals(rcsid)) {
//                                                                sheet3.removeRow(j);
//
//
//                                                                Log.i(Constants.TAG, "Removed RCS Row: " + j);
//                                                                //break;
//                                                            }
//                                                        }
//                                                    }
//                                                    cr = sheet3.getRows();
//                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                }
//
//
//                                                mapView.invalidate();
//
//                                                //alertDialog.dismiss();
//                                                //openLocalFileDialog(true);
//                                                break;
//                                            }
//
//                                        }
//                                        for (int z = 0; z < listdatarcs.size(); z++) {
//                                            if (listdatarcs.get(z).getpid().equals(rcsid)) {
//                                                listdatarcs.remove(z);
//                                                break;
//                                            }
//                                        }
//                                        if (sheet3 != null) {
//                                            int cr = sheet3.getRows();
//                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                            for (int j = 1; j < cr; j++) {
//                                                Cell[] cells = sheet3.getRow(j);
//                                                if (cells.length > 0) {
//                                                    if (cells[0].getContents().length() == 0) {
//                                                        sheet3.removeRow(j);
//                                                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                        //break;
//                                                    }
//                                                } else {
//                                                    sheet3.removeRow(j);
//                                                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                }
//                                            }
//                                            cr = sheet3.getRows();
//                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                            Log.i(Constants.TAG, "No. of rows in listdatarcs: " + listdatarcs.size());
//                                        }
//
//                                    }
//
//                                    if (laned.equals("Divided")) {
//                                        Toast.makeText(Home.this, "Node number: " + fullName + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nCarriageway(LHS): " + cwwlhs + "\nMedian: " + mdw + "\nCarriageway(RHS): " + cwwrhs + "\nRoadway width: " + rww, Toast.LENGTH_LONG).show();
//                                        String rcsdesc = "Road category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nCarriageway(LHS): " + cwwlhs + "\nMedian: " + mdw + "\nCarriageway(RHS): " + cwwrhs + "\nRoadway width: " + rww;
//                                        addKmlPointRcs(loc1, rcsdesc, fullName, roadcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs, ssw, rww, ts, cww, edstop);
//
//                                        openLocalFileDialog(true);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc1,0);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, locm2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, locm);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriage way(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc3);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc4,0);
//
//                                    } else {
//                                        Toast.makeText(Home.this, "Node number: " + fullName + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nCarriageway: " + cww + "\nRoadway width: " + rww, Toast.LENGTH_LONG).show();
//                                        String rcsdesc = "Road category: " + roadcat + "\nNo. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs + "\nSide Drain(RHS): " + sdrhs + "\nFootpath(LHS): " + fplhs + "\nFootpath(RHS): " + fprhs + "\nCarriageway: " + cww + "\nRoadway width: " + rww;
//                                        cwwlhs = (distance1 / 2) + " m";
//                                        cwwrhs = (distance1 / 2) + " m";
//                                        addKmlPointRcs(loc1, rcsdesc, fullName, roadcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs, ssw, rww, ts, cww, edstop);
//
//                                        openLocalFileDialog(true);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc1,0);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc2);
//                                        // recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriage way: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime, loc3);
//                                        //recordCurrentLocationInTrack(fullName, "No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww + "\n" + currentDateandTime1, loc4,0);
//
//                                    }
//
//                                    //String[] separated2 = l4.split(",");
//                                    // this will contain latitude
//                                    //double latitudeE62 = Double.parseDouble(separated2[0]);
//                                    // this will contain longitude
//                                    //double longitudeE62 = Double.parseDouble(separated2[1]);
//                                    //GeoPoint gp2 = new GeoPoint(latitudeE62, longitudeE62);
//                                    //recordCurrentLocationInTrack(roadname, roadname,"No. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, gp2);
//
//                                    //addRcsKmlPoint(gp2, roadname, "No. of lanes: "+nol+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww);
//                                    //String pp = gp2.toString();
//                                    //Log.i(Constants.TAG, pp);
//                                    //InfoWindow inf=new
//                                    //List<GeoPoint> geoPoints = new ArrayList<>();
//                                    //geoPoints.add(gp1);
//                                    //geoPoints.add(gp2);
//                                    //add your points here
//                   /*     Polyline line = new Polyline();   //see note below!
//                        line.setPoints(geoPoints);
//                        line.setColor(getResources().getColor(R.color.colormsg0));
//                        line.setWidth(20);
//                        line.setOnClickListener(new Polyline.OnClickListener() {
//                            @Override
//                            public boolean onClick(Polyline polyline, MapView mapView, GeoPoint eventPos) {
//                                //Toast.makeText(mapView.getContext(), "Name of road: "+roadname+"\nNo. of lanes: "+nol+" "+ld+" "+lt+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\nPavement Type: "+pavt+"\nShoulder Type: "+shlt+"\nFootpath Type: "+fpt+"\nSide Drain Type: "+sdt+"\nPosted Speed Limit: "+speed+"\nAuto Stand: "+ats+"\nTaxi Stand: "+txs+"\nBus Route: "+bsr+"\nNo. of Bus stops: "+nbs+"\nLand Use: "+lu+"\nSurface Condition: "+sc+"\nEncroachment: "+enc+"\nStreet lighting position: "+slp+"\nStreet light type: "+slt+"\nSign boards: "+sb+"\nRoad markings: "+rm+"\nRemarks: "+rmks+"\n"+currentDateandTime, Toast.LENGTH_LONG).show();
//                                Toast.makeText(mapView.getContext(), "Name of road: "+fullName+"\nNo. of lanes: "+laneName+" "+laned+" "+lanet+"\nFirst shoulder width: "+fsw+"\nCarriage way width: "+cww+"\nSecond shoulder width: "+ssw+"\nRoad way width: "+rww+"\n"+currentDateandTime, Toast.LENGTH_LONG).show();
//                                return false;
//                            }
//                        });
//
//                    */
//                                    //SimpleDateFormat sdf1 = new SimpleDateFormat("dd_MM_yyyy");
//                                    //String currentDateandTime1 = sdf1.format(new Date());
//                                    SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                                    //prefs.edit().putString("KML_LOCAL_FILE", "RCS_" + currentDateandTime1 + ".kml").apply();
//                                    fullName = "";
//                                    //mapView.getOverlayManager().add(line);
//                                    //Toast.makeText(Home.this, roadname+nol+fsw+cww+ssw+rww, Toast.LENGTH_LONG).show();
//                                } else {
//                                    // Do something else
//                                }
//
//                                openLocalFileDialog(true);
//                                //show.dismiss();
//                                drawer.closeDrawer(Gravity.LEFT);
//                                //Clear all fields in the RCS drawer
//                                edittextroadname.getText().clear();
//                                fs.setText("");
//                                cw.setText("");
//                                ss.setText("");
//                                rw.setText("");
//                                mw.setText("");
//                                cwlhs.setText("");
//                                cwrhs.setText("");
//                                sdlhsw.setText("");
//                                sdrhsw.setText("");
//                                fplhsw.setText("");
//                                fprhsw.setText("");
//                                msg.setText(R.string.rcs);
//                                //radioGroup.clearCheck();
//                                radioButtond.setEnabled(true);
//                                radioGroup.check(R.id.radioButton);
//                                //radioGroup1.clearCheck();
//                                radioGroup1.check(R.id.radioButton3);
//                                //radioGroupsh.clearCheck();
//                                radioGroupsh.check(R.id.radioButtonsh1);
//                                trowslhs.setVisibility(View.VISIBLE);
//                                trowsrhs.setVisibility(View.VISIBLE);
//                                trowcw.setVisibility(View.VISIBLE);
//                                trowcwlhs.setVisibility(View.GONE);
//                                trowm.setVisibility(View.GONE);
//                                trowcwrhs.setVisibility(View.GONE);
//
//
//                            } else {
//                                Snackbar.make(v, "Please enter Node number!!", Snackbar.LENGTH_LONG)
//                                        .setAction("Action", null).show();
//                                msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                                msg.setText("Enter Node number & Press the button again to add details to the map");
//                                Toast.makeText(Home.this, "Please enter Node number!!",
//                                        Toast.LENGTH_LONG).show();
//                            }
//                        }
//                        i++;
//                    } else {
//                        Snackbar.make(v, "Please select No. of lanes!!", Snackbar.LENGTH_LONG)
//                                .setAction("Action", null).show();
//                        msg.setTextColor(getResources().getColor(R.color.colormsg0));
//                        msg.setText("Please select No. of lanes & Press the button again");
//                        Toast.makeText(Home.this, "Please select No. of lanes!!",
//                                Toast.LENGTH_LONG).show();
//                    }
//
//
//                }
//
//
//            }
//        });
//
//        Button cancelButton = drawer.findViewById(R.id.btn_cancelrcs);
//        cancelButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(Home.this, "Road cross section data cancelled!!",
//                        Toast.LENGTH_LONG).show();
//                //show.dismiss();
//                drawer.closeDrawer(Gravity.LEFT);
//                //Clear all fields in the RCS drawer
//                edittextroadname.getText().clear();
//                fs.setText("");
//                cw.setText("");
//                ss.setText("");
//                rw.setText("");
//                mw.setText("");
//                cwlhs.setText("");
//                cwrhs.setText("");
//                sdlhsw.setText("");
//                sdrhsw.setText("");
//                fplhsw.setText("");
//                fprhsw.setText("");
//                msg.setText(R.string.rcs);
//                radioButtond.setEnabled(true);
//                //radioGroup.clearCheck();
//                radioGroup.check(R.id.radioButton);
//                //radioGroup1.clearCheck();
//                radioGroup1.check(R.id.radioButton3);
//                //radioGroupsh.clearCheck();
//                radioGroupsh.check(R.id.radioButtonsh1);
//                trowslhs.setVisibility(View.VISIBLE);
//                trowsrhs.setVisibility(View.VISIBLE);
//                trowcw.setVisibility(View.VISIBLE);
//                trowcwlhs.setVisibility(View.GONE);
//                trowm.setVisibility(View.GONE);
//                trowcwrhs.setVisibility(View.GONE);
//                chSD.setChecked(false);
//                chFP.setChecked(false);
//
//
//            }
//        });
//
//        //final EditText userInput = (EditText) promptsView
//        //        .findViewById(R.id.editTextDialogUserInputTrack);
///*
//        // set dialog message
//        alertDialogBuilder
//                .setCancelable(false)
//                .setPositiveButton("OK",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog,int id) {
//                                // get user input and set it to result
//                                // edit text
//                               result1[0] =userInput.getText().toString();
//                                if(!result1[0].trim().isEmpty())
//                                {
//                                    Toast.makeText(Home.this, result1[0]+": Tracking started..", Toast.LENGTH_LONG).show();
//                                    trackTxt.setText("  Current track: "+result1[0]);
//                                    mIsRecordingTrack=true;
//                                }else{
//                                    //Snackbar.make(view, "Your Location!!!", Snackbar.LENGTH_LONG)
//                                    //.setAction("Action", null).show();
//                                    Toast.makeText(Home.this, "Enter valid Track name..", Toast.LENGTH_LONG).show();
//                                }
//
//
//                            }
//                        })
//                .setNegativeButton("Cancel",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog,int id) {
//                                //Toast.makeText(Home.this, "Tracking cancelled..", Toast.LENGTH_LONG).show();
//                                //st=0;
//                                dialog.cancel();
//                            }
//                        });
//
//        // create alert dialog
//        AlertDialog alertDialog = alertDialogBuilder.create();
//
//        // show it
//        alertDialog.show();
//  */
//    }
//
//    float calcdistance(GeoPoint prevloc, GeoPoint loc2, int color) {
//        //String result="";
//        float distance;
//        String resultl = String.valueOf(loc2);
//        Log.i(Constants.TAG, resultl);
//
//        List<GeoPoint> geoPointsSh = new ArrayList<>();
//        geoPointsSh.add(prevloc);
//        geoPointsSh.add(loc2);
//        //add your points here
//        Polyline lineSh = new Polyline();   //see note below!
//        lineSh.setPoints(geoPointsSh);
//        lineSh.setColor(getResources().getColor(color));
//        lineSh.setWidth(20);
//        mapView.getOverlayManager().add(lineSh);
//
//        Location locationA = new Location("point A");
//
//        locationA.setLatitude(prevloc.getLatitude());
//        locationA.setLongitude(prevloc.getLongitude());
//
//        Location locationB = new Location("point B");
//
//        locationB.setLatitude(loc2.getLatitude());
//        locationB.setLongitude(loc2.getLongitude());
//
//
//        distance = locationA.distanceTo(locationB);
//
//        String result = String.valueOf(distance);
//        //return result;
//        Log.i(Constants.TAG, result);
//        //fs.setText("\n" + result + "m");
//        //Snackbar.make(v, "First Shoulder width: " + result, Snackbar.LENGTH_LONG)
//        //       .setAction("Action", null).show();
//
//        return distance;
//    }
//
//    //to enter road inventory data
//    void openLocalFileDialogRid(int ridst, String ts, GeoPoint pos, String ridid, String result2, String result3, String result4, String result5, String result6, String result7, String result8, String result9, String result10, String result11, String result12, String result13, String result14, String result15, String result16, String result17, String result18, String result19, String result20, String result21, String result22, int ridstop) {
//        Log.i(Constants.TAG, "openLocalFileDialogRid");
//        //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//
//        drawer.openDrawer(GravityCompat.END);
//        //LayoutInflater li = LayoutInflater.from(this);
//        //View promptsView = li.inflate(R.layout.layout_rid_drawer, null);
//        DrawerLayout promptsView = drawer;
//        nn = promptsView.findViewById(R.id.editTextn);
//        nn.requestFocus();
//        if (ridst == 1) {
//            nn.setText(ridid);
//        }
///*
//        ArrayList<String> arrayList = new ArrayList<>();
//        arrayList.add("Select");
//        arrayList.add("1");
//        arrayList.add("2");
//        arrayList.add("3");
//        arrayList.add("4");
//        spinner = promptsView.findViewById(R.id.spinner);
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, android.R.layout.simple_spinner_item, arrayList);
//        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        spinner.setAdapter(arrayAdapter);
//        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                laneName = parent.getItemAtPosition(position).toString();
//                Toast.makeText(parent.getContext(), "No. of Lanes: " + laneName, Toast.LENGTH_LONG).show();
//                i=0;
//            }
//            @Override
//            public void onNothingSelected(AdapterView <?> parent) {
//            }
//        });
//
// */
//
//
//        Spinner spinner2 = drawer.findViewById(R.id.spinner2);
//        ArrayList<String> arrayList2 = new ArrayList<>();
//        if (ridst == 1) {
//            if (result2.equals("")) {
//                arrayList2.add("Select");
//                pavt = result2;
//            } else {
//                arrayList2.add(result2);
//                pavt = result2;
//            }
//        } else {
//            arrayList2.add("Select");
//        }
//        arrayList2.add("Flexible");
//        arrayList2.add("Rigid");
//        arrayList2.add("Unpaved");
//        arrayList2.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter2 = new ArrayAdapter<String>(Home.this, R.layout.spinner_item, arrayList2);
//        arrayAdapter2.setDropDownViewResource(R.layout.spinner_item);
//        spinner2.setAdapter(arrayAdapter2);
//        spinner2.setSelection(0, false);
//        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                pavt = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Pavement Type: " + paveType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                pavt = "";
//            }
//        });
//
//        Spinner spinner3 = promptsView.findViewById(R.id.spinner3);
//        ArrayList<String> arrayList3 = new ArrayList<>();
//        if (ridst == 1) {
//            if (result3.equals("")) {
//                arrayList3.add("LHS");
//                shlt = result3;
//            } else {
//                arrayList3.add(result3);
//                shlt = result3;
//            }
//        } else {
//            arrayList3.add("LHS");
//        }
//        //arrayList3.add("LHS");
//        arrayList3.add("Paved(P)");
//        arrayList3.add("Unpaved(UP)");
//        arrayList3.add("P+UP");
//        arrayList3.add("Nil");
//        ArrayAdapter<String> arrayAdapter3 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList3);
//        arrayAdapter3.setDropDownViewResource(R.layout.spinner_item);
//        spinner3.setAdapter(arrayAdapter3);
//        spinner3.setSelection(0, false);
//        spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                shlt = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Shoulder Type: " + shlType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                shlt = "";
//            }
//        });
//
//        Spinner spinner31 = promptsView.findViewById(R.id.spinner313);
//        ArrayList<String> arrayList31 = new ArrayList<>();
//        if (ridst == 1) {
//            if (result4.equals("")) {
//                arrayList31.add("RHS");
//                shltr = result4;
//            } else {
//                arrayList31.add(result4);
//                shltr = result4;
//            }
//        } else {
//            arrayList31.add("RHS");
//        }
//        //arrayList31.add("RHS");
//        arrayList31.add("Paved(P)");
//        arrayList31.add("Unpaved(UP)");
//        arrayList31.add("P+UP");
//        arrayList31.add("Nil");
//        ArrayAdapter<String> arrayAdapter31 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList31);
//        arrayAdapter31.setDropDownViewResource(R.layout.spinner_item);
//        spinner31.setAdapter(arrayAdapter31);
//        spinner31.setSelection(0, false);
//        spinner31.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                shltr = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Shoulder Type: " + shlType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                shltr = "";
//            }
//        });
//
//        Spinner spinner4 = promptsView.findViewById(R.id.spinner4);
//        ArrayList<String> arrayList4 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result5.equals("")) {
//                arrayList4.add("LHS");
//                fpt = result5;
//            } else {
//                arrayList4.add(result5);
//                fpt = result5;
//            }
//        } else {
//            arrayList4.add("LHS");
//        }
//        //arrayList4.add("LHS");
//        arrayList4.add("Paved(P)");
//        arrayList4.add("Unpaved(UP)");
//        arrayList4.add("P+UP");
//        arrayList4.add("Nil");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter4 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList4);
//        arrayAdapter4.setDropDownViewResource(R.layout.spinner_item);
//        spinner4.setAdapter(arrayAdapter4);
//        spinner4.setSelection(0, false);
//        spinner4.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                fpt = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Footpath Type: " + ftpType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                fpt = "";
//            }
//        });
//
//        Spinner spinner41 = promptsView.findViewById(R.id.spinner41);
//        ArrayList<String> arrayList41 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result6.equals("")) {
//                arrayList41.add("RHS");
//                fptr = result6;
//            } else {
//                arrayList41.add(result6);
//                fptr = result6;
//            }
//        } else {
//            arrayList41.add("RHS");
//        }
//        arrayList41.add("Paved(P)");
//        arrayList41.add("Unpaved(UP)");
//        arrayList41.add("P+UP");
//        arrayList41.add("Nil");
//        ArrayAdapter<String> arrayAdapter41 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList41);
//        arrayAdapter41.setDropDownViewResource(R.layout.spinner_item);
//        spinner41.setAdapter(arrayAdapter41);
//        spinner41.setSelection(0, false);
//        spinner41.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                fptr = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Footpath Type: " + ftpType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                fptr = "";
//            }
//        });
//
//        Spinner spinner5 = promptsView.findViewById(R.id.spinner5);
//        ArrayList<String> arrayList5 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result7.equals("")) {
//                arrayList5.add("LHS");
//                sdt = result7;
//            } else {
//                arrayList5.add(result7);
//                sdt = result7;
//            }
//        } else {
//            arrayList5.add("LHS");
//        }
//        arrayList5.add("Open");
//        arrayList5.add("Closed");
//        arrayList5.add("Nil");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter5 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList5);
//        arrayAdapter5.setDropDownViewResource(R.layout.spinner_item);
//        spinner5.setAdapter(arrayAdapter5);
//        spinner5.setSelection(0, false);
//        spinner5.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                sdt = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Side Drain Type: " + sdType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                sdt = "";
//            }
//        });
//
//        Spinner spinner51 = promptsView.findViewById(R.id.spinner51);
//        ArrayList<String> arrayList51 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result8.equals("")) {
//                arrayList51.add("RHS");
//                sdtr = result8;
//            } else {
//                arrayList51.add(result8);
//                sdtr = result8;
//            }
//        } else {
//            arrayList51.add("RHS");
//        }
//        arrayList51.add("Open");
//        arrayList51.add("Closed");
//        arrayList51.add("Nil");
//        ArrayAdapter<String> arrayAdapter51 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList51);
//        arrayAdapter51.setDropDownViewResource(R.layout.spinner_item);
//        spinner51.setAdapter(arrayAdapter51);
//        spinner51.setSelection(0, false);
//        spinner51.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                sdtr = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Side Drain Type: " + sdType, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                sdtr = "";
//            }
//        });
//
//
//        Log.i(Constants.TAG, "Auto: " + result12);
//        Spinner spinner6 = promptsView.findViewById(R.id.spinner6);
//        ArrayList<String> arrayList6 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result12.equals("")) {
//                arrayList6.add("Select");
//                ats = result12;
//            } else {
//                arrayList6.add(result12);
//                ats = result12;
//            }
//        } else {
//            arrayList6.add("Select");
//        }
//
//        arrayList6.add("Nil");
//        arrayList6.add("on-street");
//        arrayList6.add("off-street");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter6 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList6);
//        arrayAdapter6.setDropDownViewResource(R.layout.spinner_item);
//        spinner6.setAdapter(arrayAdapter6);
//        spinner6.setSelection(0, false);
//        spinner6.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                ats = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Auto stand: " + ats, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                ats = "";
//            }
//        });
//        Log.i(Constants.TAG, "Taxi: " + result13);
//        Spinner spinner7 = promptsView.findViewById(R.id.spinner7);
//        ArrayList<String> arrayList7 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result13.equals("")) {
//                arrayList7.add("Select");
//                txs = result13;
//            } else {
//                arrayList7.add(result13);
//                txs = result13;
//            }
//        } else {
//            arrayList7.add("Select");
//        }
//
//        arrayList7.add("Nil");
//        arrayList7.add("on-street");
//        arrayList7.add("off-street");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter7 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList7);
//        arrayAdapter7.setDropDownViewResource(R.layout.spinner_item);
//        spinner7.setAdapter(arrayAdapter7);
//        spinner7.setSelection(0, false);
//        spinner7.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                txs = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Taxi stand: " + txs, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                txs = "";
//            }
//        });
//        EditText luo = promptsView.findViewById(R.id.otherlanduse);
//        EditText luor = promptsView.findViewById(R.id.otherlanduser);
//        TableRow tr = promptsView.findViewById(R.id.trow);
//
//        Spinner spinner8 = promptsView.findViewById(R.id.spinner8);
//        Log.i(Constants.TAG, "LU: " + result9);
//        ArrayList<String> arrayList8 = new ArrayList<>();
//        if (ridst == 1) {
//
//            lu = result9;
//            if (!lu.equals("Residential(R)") && !lu.equals("Commercial(C)") && !lu.equals("Both R and C") && !lu.equals("Institutional(I)") && !lu.equals("Agricultural(A)") && !lu.equals("Waste Land(W)") && !lu.equals("Others")) {
//                if (lu.equals("")) {
//                    arrayList8.add("LHS");
//                } else {
//                    arrayList8.add("Others");
//                    tr.setVisibility(View.VISIBLE);
//                    luo.setVisibility(View.VISIBLE);
//                    luo.setText(result9);
//                    //luo.requestFocus();
//                }
//            } else {
//                arrayList8.add(result9);
//                luo.getText().clear();
//                luo.setVisibility(View.INVISIBLE);
//
//            }
//        } else {
//            arrayList8.add("LHS");
//        }
//
//        arrayList8.add("Residential(R)");
//        arrayList8.add("Commercial(C)");
//        arrayList8.add("Both R and C");
//        arrayList8.add("Institutional(I)");
//        arrayList8.add("Agricultural(A)");
//
//        arrayList8.add("Waste Land(W)");
//        arrayList8.add("Others");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter8 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList8);
//        arrayAdapter8.setDropDownViewResource(R.layout.spinner_item);
//        spinner8.setAdapter(arrayAdapter8);
//        spinner8.setSelection(0, false);
//        spinner8.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                lu = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Land Use: " + lu, Toast.LENGTH_LONG).show();
//                if (lu.equals("Others")) {
//
//                    tr.setVisibility(View.VISIBLE);
//                    luo.setVisibility(View.VISIBLE);
//                    luo.requestFocus();
//                } else {
//                    luo.getText().clear();
//                    luo.setVisibility(View.INVISIBLE);
//
//                }
//                if (!(lu.equals("Others")) && !(lur.equals("Others"))) {
//                    tr.setVisibility(View.GONE);
//                }
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                lu = "";
//            }
//        });
//
//        Log.i(Constants.TAG, "LUR: " + result10);
//        Spinner spinner81 = promptsView.findViewById(R.id.spinner81);
//        ArrayList<String> arrayList81 = new ArrayList<>();
//        if (ridst == 1) {
//
//            lur = result10;
//            if (!lur.equals("Residential(R)") && !lur.equals("Commercial(C)") && !lur.equals("Both R and C") && !lur.equals("Institutional(I)") && !lur.equals("Agricultural(A)") && !lur.equals("Waste Land(W)") && !lur.equals("Others")) {
//                if (lur.equals("")) {
//                    arrayList81.add("RHS");
//                } else {
//                    arrayList81.add("Others");
//                    tr.setVisibility(View.VISIBLE);
//                    luor.setVisibility(View.VISIBLE);
//                    luor.setText(result10);
//                }
//                //luo.requestFocus();
//            } else {
//                arrayList81.add(result10);
//                luor.getText().clear();
//                luor.setVisibility(View.INVISIBLE);
//
//            }
//        } else {
//            arrayList81.add("RHS");
//        }
//
//        arrayList81.add("Residential(R)");
//        arrayList81.add("Commercial(C)");
//        arrayList81.add("Both R and C");
//        arrayList81.add("Institutional(I)");
//        arrayList81.add("Agricultural(A)");
//
//        arrayList81.add("Waste Land(W)");
//        arrayList81.add("Others");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter81 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList81);
//        arrayAdapter81.setDropDownViewResource(R.layout.spinner_item);
//        spinner81.setAdapter(arrayAdapter81);
//        spinner81.setSelection(0, false);
//        spinner81.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                lur = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Land Use: " + lu, Toast.LENGTH_LONG).show();
//                if (lur.equals("Others")) {
//
//                    tr.setVisibility(View.VISIBLE);
//                    luor.setVisibility(View.VISIBLE);
//                    luor.requestFocus();
//                } else {
//                    luor.getText().clear();
//                    luor.setVisibility(View.INVISIBLE);
//                    //tr.setVisibility(View.GONE);
//                }
//                if (!(lu.equals("Others")) && !(lur.equals("Others"))) {
//                    tr.setVisibility(View.GONE);
//                }
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                lur = "";
//            }
//        });
//
//        Spinner spinner9 = promptsView.findViewById(R.id.spinner9);
//        ArrayList<String> arrayList9 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result16.equals("")) {
//                arrayList9.add("Select");
//                sc = result16;
//            } else {
//                arrayList9.add(result16);
//                sc = result16;
//            }
//        } else {
//            arrayList9.add("Select");
//        }
//
//        arrayList9.add("Fair");
//        arrayList9.add("Good");
//        arrayList9.add("Poor");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter9 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList9);
//        arrayAdapter9.setDropDownViewResource(R.layout.spinner_item);
//        spinner9.setAdapter(arrayAdapter9);
//        spinner9.setSelection(0, false);
//        spinner9.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                sc = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Surface Condition : " + sc, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                sc = "";
//            }
//        });
//
//        Spinner spinner10 = promptsView.findViewById(R.id.spinner10);
//        ArrayList<String> arrayList10 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result16.equals("")) {
//                arrayList10.add("Select");
//                enc = result17;
//            } else {
//                arrayList10.add(result17);
//                enc = result17;
//            }
//        } else {
//            arrayList10.add("Select");
//        }
//
//        arrayList10.add("Heavy");
//        arrayList10.add("Moderate");
//        arrayList10.add("Nil");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter10 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList10);
//        arrayAdapter10.setDropDownViewResource(R.layout.spinner_item);
//        spinner10.setAdapter(arrayAdapter10);
//        spinner10.setSelection(0, false);
//        spinner10.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                enc = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Encroachment: " + enc, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                enc = "";
//            }
//        });
//
//        Spinner spinner11 = promptsView.findViewById(R.id.spinner11);
//        ArrayList<String> arrayList11 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result18.equals("")) {
//                arrayList11.add("Select");
//                slp = result18;
//            } else {
//                arrayList11.add(result18);
//                slp = result18;
//            }
//        } else {
//            arrayList11.add("Select");
//        }
//
//        arrayList11.add("Central");
//        arrayList11.add("Side");
//        arrayList11.add("Nil");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter11 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList11);
//        arrayAdapter11.setDropDownViewResource(R.layout.spinner_item);
//        spinner11.setAdapter(arrayAdapter11);
//        spinner11.setSelection(0, false);
//        spinner11.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                slp = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Steet lighting position: " + slp, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                slp = "";
//            }
//        });
//
//        Spinner spinner12 = promptsView.findViewById(R.id.spinner12);
//        ArrayList<String> arrayList12 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result19.equals("")) {
//                arrayList12.add("Select");
//                slt = result19;
//            } else {
//                arrayList12.add(result19);
//                slt = result19;
//            }
//        } else {
//            arrayList12.add("Select");
//        }
//
//        arrayList12.add("Solar");
//        arrayList12.add("Tube light");
//        arrayList12.add("CFL");
//        arrayList12.add("LED");
//        arrayList12.add("High mast light");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter12 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList12);
//        arrayAdapter12.setDropDownViewResource(R.layout.spinner_item);
//        spinner12.setAdapter(arrayAdapter12);
//        spinner12.setSelection(0, false);
//        spinner12.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                slt = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Street light type: " + slt, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                slt = "";
//            }
//        });
//
//        Spinner spinner13 = promptsView.findViewById(R.id.spinner13);
//        ArrayList<String> arrayList13 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result20.equals("")) {
//                arrayList13.add("Select");
//                sb = result20;
//            } else {
//                arrayList13.add(result20);
//                sb = result20;
//            }
//        } else {
//            arrayList13.add("Select");
//        }
//
//        arrayList13.add("Fair");
//        arrayList13.add("Good");
//        arrayList13.add("Poor");
//        arrayList13.add("NA");
//        //arrayList3.add("Unpaved");
//        //arrayList3.add("Interlocked");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter13 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList13);
//        arrayAdapter13.setDropDownViewResource(R.layout.spinner_item);
//        spinner13.setAdapter(arrayAdapter13);
//        spinner13.setSelection(0, false);
//        spinner13.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                sb = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Sign boards: " + sb, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                sb = "";
//            }
//        });
//
//        Spinner spinner14 = promptsView.findViewById(R.id.spinner14);
//        ArrayList<String> arrayList14 = new ArrayList<>();
//        if (ridst == 1) {
//
//            if (result21.equals("")) {
//                arrayList14.add("Select");
//                rm = result21;
//            } else {
//                arrayList14.add(result21);
//                rm = result21;
//            }
//        } else {
//            arrayList14.add("Select");
//        }
//
//        arrayList14.add("Fair");
//        arrayList14.add("Good");
//        arrayList14.add("Poor");
//        arrayList14.add("NA");
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter14 = new ArrayAdapter<String>(this, R.layout.spinner_item, arrayList14);
//        arrayAdapter14.setDropDownViewResource(R.layout.spinner_item);
//        spinner14.setAdapter(arrayAdapter14);
//        spinner14.setSelection(0, false);
//        spinner14.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                rm = parent.getItemAtPosition(position).toString();
//                //Toast.makeText(parent.getContext(), "Road markings: " + rm, Toast.LENGTH_LONG).show();
//                //i=0;
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                //Toast.makeText(parent.getContext(), "Road markings not selected ", Toast.LENGTH_LONG).show();
//                rm = "";
//            }
//        });
//
//
//        EditText speedtext = promptsView.findViewById(R.id.speedlimit);
//        EditText nobs = promptsView.findViewById(R.id.busstop);
//        EditText rms = promptsView.findViewById(R.id.remarks);
//        RadioButton rbbrs = promptsView.findViewById(R.id.radioButton5);
//        TableRow tbr = promptsView.findViewById(R.id.tbrow);
//        Log.i(Constants.TAG, "Speed: " + result11);
//        if (ridst == 1) {
//            if (result11.contains("kmph")) {
//                String[] sptxt = result11.split(" ");
//                result11 = sptxt[0];
//            }
//            speedtext.setText(result11);
//            Log.i(Constants.TAG, "Bus status: " + result14);
//            if (result14.equals("Yes")) {
//                rbbrs.setChecked(true);
//                tbr.setVisibility(View.VISIBLE);
//                nobs.setText(result15);
//            }
//            rms.setText(result22);
//        }
//
//        //AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(this);
//
//        // set prompts.xml to alertdialog builder
//        //alertDialogBuilder.setView(spinner);
//        //alertDialogBuilder.setView(promptsView);
//        //alertDialogBuilder.setCancelable(false);
//        //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//        //final AlertDialog show = alertDialogBuilder.show();
//        radioGroup = promptsView.findViewById(R.id.radio2);
//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                Log.i(Constants.TAG, "onCheckedChanged");
//                // checkedId is the RadioButton selected
//                checkedId = radioGroup.getCheckedRadioButtonId();
//
//                Log.i(Constants.TAG, String.valueOf(checkedId));
//                RadioButton rb = promptsView.findViewById(checkedId);
//
//                if (rb.getId() == R.id.radioButton5) {
//                    Log.i(Constants.TAG, "onCheckedChanged Yes");
//                    tbr.setVisibility(View.VISIBLE);
//                    tbr.requestFocus();
//                } else {
//                    nobs.getText().clear();
//                    tbr.setVisibility(View.GONE);
//                }
//            }
//        });
//
//
//        Button btn_ridsave = promptsView.findViewById(R.id.btn_rid);
//        btn_ridsave.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                //String pavt = spinner2.getSelectedItem().toString();
//                //String shlt = spinner3.getSelectedItem().toString();
//                //String shltr = spinner31.getSelectedItem().toString();
//                //String fpt = spinner4.getSelectedItem().toString();
//                //String fptr = spinner41.getSelectedItem().toString();
//                //String sdt = spinner5.getSelectedItem().toString();
//                //String sdtr = spinner51.getSelectedItem().toString();
//                if (pavt.equals("Select"))
//                    pavt = "";
//                if (shlt.equals("LHS"))
//                    shlt = "";
//                if (shltr.equals("RHS"))
//                    shltr = "";
//                if (fpt.equals("LHS"))
//                    fpt = "";
//                if (fptr.equals("RHS"))
//                    fptr = "";
//                if (sdt.equals("LHS"))
//                    sdt = "";
//                if (sdtr.equals("RHS"))
//                    sdtr = "";
//                if (ats.equals("Select"))
//                    ats = "";
//                if (txs.equals("Select"))
//                    txs = "";
//                if (sc.equals("Select"))
//                    sc = "";
//                if (enc.equals("Select"))
//                    enc = "";
//                if (slp.equals("Select"))
//                    slp = "";
//                if (slt.equals("Select"))
//                    slt = "";
//                if (sb.equals("Select"))
//                    sb = "";
//                if (rm.equals("Select"))
//                    rm = "";
//                if (lu.equals("LHS"))
//                    lu = "";
//                if (lur.equals("RHS"))
//                    lur = "";
//
//
//                String speed = speedtext.getText().toString();
//                if (speed.isEmpty()) {
//                    speed = "";
//                } else {
//                    speed = speed + " kmph";
//                }
//                //String ats = spinner6.getSelectedItem().toString();
//                //String txs = spinner7.getSelectedItem().toString();
//
//                int selectedId = radioGroup.getCheckedRadioButtonId();
//                radioButton = promptsView.findViewById(selectedId);
//                bsr = radioButton.getText().toString();
//
//                String nbs = nobs.getText().toString();
//                //String lu = spinner8.getSelectedItem().toString();
//                //String lur = spinner81.getSelectedItem().toString();
//                //String sc = spinner9.getSelectedItem().toString();
//                //String enc = spinner10.getSelectedItem().toString();
//                //String slp = spinner11.getSelectedItem().toString();
//                //String slt = spinner12.getSelectedItem().toString();
//                //String sb = spinner13.getSelectedItem().toString();
//                //String rm = spinner14.getSelectedItem().toString();
//                String rmks = rms.getText().toString();
//                if (lu.equals("Others")) {
//
//                    lu = luo.getText().toString();
//                    if (lu.isEmpty())
//                        lu = "Others";
//                }
//                if (lur.equals("Others")) {
//
//                    lur = luor.getText().toString();
//                    if (lur.isEmpty())
//                        lur = "Others";
//                }
//                String trackdetails = "", trackdetailsave = "";
//                if (resultc[0].isEmpty()) {
//                    trackdetails = result1[0];
//                    trackdetailsave = result1[0];
//                } else {
//                    trackdetails = result1[0] + "\nChainage: " + resultc[0] + " km";
//                    trackdetailsave = result1[0] + " " + resultc[0] + " km";
//                }
//
//                noden = nn.getText().toString();
//                if (noden.isEmpty()) {
//                    Toast.makeText(Home.this, "Enter Node number!!",
//                            Toast.LENGTH_LONG).show();
//                } else {
//                    if (ridst == 1) {
//                        loc1 = pos;
//                    }
//                    if (!loc1.toString().isEmpty()) {
//                        //String[] separated = ridp.split(",");
//                        // this will contain latitude
//                        //double latitudeE6 = Double.parseDouble(separated[0]);
//                        // this will contain longitude
//                        //double longitudeE6 = Double.parseDouble(separated[1]);
//                        //GeoPoint ridgp = new GeoPoint(latitudeE6, longitudeE6);
//
//                        //Edit Road inventory details
//                        if (ridst == 1) {
//                            loc1 = pos;
//                            Log.i(Constants.TAG, "RID ID: " + ridid);
//                            ArrayList<KmlFeature> RIDList = mKmlDocument.mKmlRoot.mItems;
//                            for (KmlFeature eachPoint : RIDList) {
//                                Log.i(Constants.TAG, "eachPoint ID: " + eachPoint.mName);
//                                if (eachPoint.mName.equals(ridid)) {
//
//                                    mKmlDocument.mKmlRoot.removeItem(RIDList.indexOf(eachPoint));
//                                    Log.i(Constants.TAG, "RID ID: " + ridid + " Deleted..");
//                                    //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                    for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                        Overlay overlay = mapView.getOverlays().get(i);
//                                        if (overlay instanceof Marker && ((Marker) overlay).getId().equals(ridid)) {
//                                            mapView.getOverlays().remove(overlay);
//                                        }
//                                    }
//                                    int cr = sheet2.getRows();
//                                    //crsh1=sheet1.getRows();
//                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                    for (int j = 1; j < cr; j++) {
//                                        Cell[] cells = sheet2.getRow(j);
//                                        if (cells.length > 0) {
//                                            if (cells[0].getContents().equals(ridid)) {
//                                                sheet2.removeRow(j);
//
//
//                                                Log.i(Constants.TAG, "Removed RID Row: " + j);
//                                                //break;
//                                            }
//                                        }
//                                    }
//                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                    mapView.invalidate();
//
//                                    //alertDialog.dismiss();
//                                    openLocalFileDialog(true);
//                                    break;
//                                }
//
//                            }
//                            for (int z = 0; z < listdatarid.size(); z++) {
//                                if (listdatarid.get(z).getpid().equals(ridid)) {
//                                    listdatarid.remove(z);
//                                    break;
//                                }
//                            }
//
//                            int cr = sheet2.getRows();
//                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                            for (int j = 1; j < cr; j++) {
//                                Cell[] cells = sheet2.getRow(j);
//                                if (cells.length > 0) {
//                                    if (cells[0].getContents().length() == 0) {
//                                        sheet2.removeRow(j);
//                                        Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                        //break;
//                                    }
//                                } else {
//                                    sheet2.removeRow(j);
//                                    Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                }
//                            }
//                        }
//
//                        String riddesc = "Track Name: " + trackdetailsave + "\nPavement Type: " + pavt + "\nShoulder Type(LHS): " + shlt + "\nShoulder Type(RHS): " + shltr + "\nFootpath Type(LHS): " + fpt + "\nFootpath Type(RHS): " + fptr + "\nSide Drain Type(LHS): " + sdt + "\nSide Drain Type(RHS): " + sdtr + "\nLand Use(LHS): " + lu + "\nLand Use(RHS): " + lur + "\nPosted Speed Limit: " + speed + "\nAuto Stand: " + ats + "\nTaxi Stand: " + txs + "\nBus Route: " + bsr + "\nNo. of Bus stops: " + nbs + "\nSurface Condition: " + sc + "\nEncroachment: " + enc + "\nStreet lighting position: " + slp + "\nStreet light type: " + slt + "\nSign boards: " + sb + "\nRoad markings: " + rm + "\nRemarks: " + rmks;
//                        addKmlPoint(loc1, noden, riddesc, trackdetails, pavt, shlt, shltr, fpt, fptr, sdt, sdtr, lu, lur, speed, ats, txs, bsr, nbs, sc, enc, slp, slt, sb, rm, rmks, ts, ridstop);
//                        //Toast.makeText(Home.this, rm, Toast.LENGTH_LONG).show();
//                        openLocalFileDialog(true);
//                        drawer.closeDrawer(GravityCompat.END);
//                        nn.getText().clear();
//                        speedtext.getText().clear();
//                        rms.getText().clear();
//                        nobs.getText().clear();
//                        luo.getText().clear();
//                        //.clearCheck();
//                        radioGroup.check(R.id.radioButton6);
//                        //show.dismiss();
//                    } else {
//                        Log.i(Constants.TAG, "ridpoint = null");
//                        Toast.makeText(Home.this, "Road inventory data cannot be added!!",
//                                Toast.LENGTH_LONG).show();
//                    }
//                }
//            }
//        });
//
//        Button cancelButton = promptsView.findViewById(R.id.btn_ridc);
//        cancelButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(Home.this, "Road inventory data cancelled!!",
//                        Toast.LENGTH_LONG).show();
//                drawer.closeDrawer(GravityCompat.END);
//                //Clear all fields in the RID drawer
//                nn.getText().clear();
//                speedtext.getText().clear();
//                rms.getText().clear();
//                nobs.getText().clear();
//                luo.getText().clear();
//                //radioGroup.clearCheck();
//                radioGroup.check(R.id.radioButton6);
//
//                noden = "";
//                if (ridst == 0) {
//                    new AlertDialog.Builder(Home.this)
//                            .setTitle("Road cross section")
//                            .setMessage("Do you want to add road cross section details?")
//                            .setPositiveButton("YES", new
//                                    DialogInterface.OnClickListener() {
//                                        @Override
//                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                            //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//                                            //String trackname=trackTxt.getText().toString();
//
//                                            openLocalFileDialogRcs(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                            //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                            //le[0] =true;
//                                        }
//                                    })
//                            .setNegativeButton("NO", null)
//                            .show();
//                }
//                //show.dismiss();
//            }
//        });
//
//    }
//
//
//    boolean getKMLFromOverpass(String query) {
//        OverpassAPIProvider overpassProvider = new OverpassAPIProvider();
//        String oUrl = overpassProvider.urlForTagSearchKml(query, mapView.getBoundingBox(), 500, 30);
//        return overpassProvider.addInKmlFolder(mKmlDocument.mKmlRoot, oUrl);
//    }
//
//
//    ProgressDialog createSpinningDialog(String title) {
//        ProgressDialog pd = new ProgressDialog(mapView.getContext());
//        pd.setTitle(title);
//        pd.setMessage(getString(R.string.wait));
//        pd.setCancelable(false);
//        pd.setIndeterminate(true);
//        return pd;
//    }
//
//    //To craete KML point for the road inventory marker
//    void addKmlPoint(GeoPoint position, String noden, String result, String result1, String result2, String result3, String result4, String result5, String result6, String result7, String result8, String result9, String result10, String result11, String result12, String result13, String result14, String result15, String result16, String result17, String result18, String result19, String result20, String result21, String result22, String ts, int ridstop) {
//
//        Log.i(Constants.TAG, "addKmlPoint");
//        String tmp;
//
//        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//        String currentDateandTime;
//        if (!ts.equals("")) {
//            currentDateandTime = ts;
//            tmp = noden;
//        } else {
//            currentDateandTime = sdf.format(new Date());
//            tmp = "RID " + noden;
//        }
//
//        KmlFeature kmlPoint = new KmlPlacemark(position);
//        mKmlDocument.mKmlRoot.add(kmlPoint);
//        //new KMLGeocodingTask().execute((KmlPlacemark)kmlPoint);
//
//        kmlPoint.mName = tmp;
//        kmlPoint.mDescription = result + "\n" + currentDateandTime;
//        kmlPoint.mId = tmp;
//        //updateUIWithKml();
//        Double lt = position.getLatitude();
//        Double lng = position.getLongitude();
//
//        //To store RID detalils in excel file worksheet
//        try {
//            listdatarid.add(new Bean_RID(tmp, String.format("%.4f", lt) + "," + String.format("%.4f", lng), result1, result2, result3, result4, result5, result6, result7, result8, result9, result10, result11, result12, result13, result14, result15, result16, result17, result18, result19, result20, result21, result22, currentDateandTime));
//            //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//            //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//            // san condition added for null
//            if (sheet2 != null) {
//                for (int i = 0; i < listdatarid.size(); i++) {
//                    Log.i(Constants.TAG, listdatarid.get(i).getpid() + " added to excel");
//                    sheet2.addCell(new Label(0, i + 1 + crsh2, listdatarid.get(i).getpid()));
//                    sheet2.addCell(new Label(1, i + 1 + crsh2, listdatarid.get(i).getlatlng()));
//                    sheet2.addCell(new Label(2, i + 1 + crsh2, listdatarid.get(i).gettname()));
//                    sheet2.addCell(new Label(3, i + 1 + crsh2, listdatarid.get(i).getpavt()));
//                    sheet2.addCell(new Label(4, i + 1 + crsh2, listdatarid.get(i).getshlt()));
//                    sheet2.addCell(new Label(5, i + 1 + crsh2, listdatarid.get(i).getshltr()));
//                    sheet2.addCell(new Label(6, i + 1 + crsh2, listdatarid.get(i).getfpt()));
//                    sheet2.addCell(new Label(7, i + 1 + crsh2, listdatarid.get(i).getfptr()));
//                    sheet2.addCell(new Label(8, i + 1 + crsh2, listdatarid.get(i).getsdt()));
//                    sheet2.addCell(new Label(9, i + 1 + crsh2, listdatarid.get(i).getsdtr()));
//                    sheet2.addCell(new Label(10, i + 1 + crsh2, listdatarid.get(i).getlu()));
//                    sheet2.addCell(new Label(11, i + 1 + crsh2, listdatarid.get(i).getlur()));
//                    sheet2.addCell(new Label(12, i + 1 + crsh2, listdatarid.get(i).getspeed()));
//                    sheet2.addCell(new Label(13, i + 1 + crsh2, listdatarid.get(i).getats()));
//                    sheet2.addCell(new Label(14, i + 1 + crsh2, listdatarid.get(i).gettxs()));
//                    sheet2.addCell(new Label(15, i + 1 + crsh2, listdatarid.get(i).getbsr()));
//                    sheet2.addCell(new Label(16, i + 1 + crsh2, listdatarid.get(i).getnbs()));
//                    sheet2.addCell(new Label(17, i + 1 + crsh2, listdatarid.get(i).getsc()));
//                    sheet2.addCell(new Label(18, i + 1 + crsh2, listdatarid.get(i).getenc()));
//                    sheet2.addCell(new Label(19, i + 1 + crsh2, listdatarid.get(i).getslp()));
//                    sheet2.addCell(new Label(20, i + 1 + crsh2, listdatarid.get(i).getslt()));
//                    sheet2.addCell(new Label(21, i + 1 + crsh2, listdatarid.get(i).getsb()));
//                    sheet2.addCell(new Label(22, i + 1 + crsh2, listdatarid.get(i).getrm()));
//                    sheet2.addCell(new Label(23, i + 1 + crsh2, listdatarid.get(i).getrmks()));
//                    sheet2.addCell(new Label(24, i + 1 + crsh2, listdatarid.get(i).getts()));
//                }
//            }
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        if (ridstop == 1) {
//            listdatarid.remove(listdatarid.size() - 1);
//        }
//        Log.i(Constants.TAG, "No. of rows in listdatarid: " + listdatarid.size());
//        // san condition added for null
//        if (sheet2 != null) {
//            int cr = sheet2.getRows();
//            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//            for (int j = 1; j < cr; j++) {
//                Cell[] cells = sheet2.getRow(j);
//                if (cells.length > 0) {
//                    if (cells[0].getContents().length() == 0) {
//                        sheet2.removeRow(j);
//                        Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                        //break;
//                    }
//                } else {
//                    sheet2.removeRow(j);
//                    Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                }
//            }
//        }
//
//
//        Marker marker = new Marker(mapView);
//        marker.setPosition(position);
//        marker.setAnchor(0.5f, 0.5f);
//        marker.setIcon(getResources().getDrawable(R.drawable.twotone_edit_road_black_48));
//        CustomInfoWindow myCustomInfoWindow = new CustomInfoWindow(mapView);
//        marker.setInfoWindow(myCustomInfoWindow);
//        marker.setId(tmp);
//        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//            @Override
//            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                Log.i(Constants.TAG, "onMarkerClick");
//
//                //mKmlDocument.mKmlRoot.removeItem(1);
//                //mapView.getOverlays().remove(kmlPoint);
//
//
//                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                LayoutInflater li = LayoutInflater.from(Home.this);
//                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                TextView bubble_title = promptsView.findViewById(R.id.bubble_title);
//                TextView bubble_description = promptsView.findViewById(R.id.bubble_description);
//                TextView bubble_subdescription = promptsView.findViewById(R.id.bubble_subdescription);
//                TextView bubble_tname = promptsView.findViewById(R.id.bubble_tname);
//                TextView bubble_ptype = promptsView.findViewById(R.id.bubble_ptype);
//                TextView bubble_shlt = promptsView.findViewById(R.id.bubble_shlt);
//                TextView bubble_shltr = promptsView.findViewById(R.id.bubble_shltr);
//                TextView bubble_fpt = promptsView.findViewById(R.id.bubble_fpt);
//                TextView bubble_fptr = promptsView.findViewById(R.id.bubble_fptr);
//                TextView bubble_sdt = promptsView.findViewById(R.id.bubble_sdt);
//                TextView bubble_sdtr = promptsView.findViewById(R.id.bubble_sdtr);
//                TextView bubble_lu = promptsView.findViewById(R.id.bubble_lu);
//                TextView bubble_lur = promptsView.findViewById(R.id.bubble_lur);
//                TextView bubble_sp = promptsView.findViewById(R.id.bubble_sp);
//                TextView bubble_ats = promptsView.findViewById(R.id.bubble_ats);
//                TextView bubble_txs = promptsView.findViewById(R.id.bubble_txs);
//                TextView bubble_bsr = promptsView.findViewById(R.id.bubble_bsr);
//                TextView bubble_nbs = promptsView.findViewById(R.id.bubble_nbs);
//                TextView bubble_sc = promptsView.findViewById(R.id.bubble_sc);
//                TextView bubble_enc = promptsView.findViewById(R.id.bubble_enc);
//                TextView bubble_slp = promptsView.findViewById(R.id.bubble_slp);
//                TextView bubble_slt = promptsView.findViewById(R.id.bubble_slt);
//                TextView bubble_sb = promptsView.findViewById(R.id.bubble_sb);
//                TextView bubble_rm = promptsView.findViewById(R.id.bubble_rm);
//                TextView bubble_rmks = promptsView.findViewById(R.id.bubble_rmks);
//                Button buttondelrid = promptsView.findViewById(R.id.buttondelrid);
//                Button buttoneditrid = promptsView.findViewById(R.id.buttoneditrid);
//
//                //Display RID details as a table in the alert dialog
//                p_table.setVisibility(View.GONE);
//                rid_table.setVisibility(View.VISIBLE);
//                bubble_title.setText(tmp);
//                bubble_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                bubble_tname.setText(result1);
//                bubble_ptype.setText(result2);
//                bubble_shlt.setText(result3);
//                bubble_shltr.setText(result4);
//                bubble_fpt.setText(result5);
//                bubble_fptr.setText(result6);
//                bubble_sdt.setText(result7);
//                bubble_sdtr.setText(result8);
//                bubble_lu.setText(result9);
//                bubble_lur.setText(result10);
//                bubble_sp.setText(result11);
//                bubble_ats.setText(result12);
//                bubble_txs.setText(result13);
//                bubble_bsr.setText(result14);
//                bubble_nbs.setText(result15);
//                bubble_sc.setText(result16);
//                bubble_enc.setText(result17);
//                bubble_slp.setText(result18);
//                bubble_slt.setText(result19);
//                bubble_sb.setText(result20);
//                bubble_rm.setText(result21);
//                bubble_rmks.setText(result22);
//                bubble_subdescription.setText(currentDateandTime);
//                // set prompts.xml to alertdialog builder
//                //alertDialogBuilder.setView(spinner);
//
//
//                alertDialogBuilder.setView(promptsView);
//                alertDialogBuilder.setCancelable(false);
//                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                alertDialogBuilder
//                        .setTitle("Details")
//                        .setCancelable(false)
//
//                        .setNegativeButton("OK",
//                                new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int id) {
//                                        dialog.cancel();
//                                    }
//                                });
//
//                // create alert dialog
//                AlertDialog alertDialog = alertDialogBuilder.create();
//
//                //To delete RID details
//                buttondelrid.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "delete RID button clicked");
//                                //checklist=0;
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderDel.setCancelable(false);
//                                alertDialogBuilderDel
//                                        .setTitle("Delete RID?")
//                                        .setMessage("Do you want to delete this data?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                        ArrayList<KmlFeature> RIDList = mKmlDocument.mKmlRoot.mItems;
//                                                        for (KmlFeature eachPoint : RIDList) {
//                                                            if (eachPoint.mId.equals(kmlPoint.mId)) {
//
//                                                                mKmlDocument.mKmlRoot.removeItem(RIDList.indexOf(eachPoint));
//                                                                Toast.makeText(Home.this, "RID ID: " + kmlPoint.mId + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                                                marker.remove(mapView);
//                                                                //To remove corresponding row from the excel worksheet
//                                                                if (sheet2 != null) {
//                                                                    int cr = sheet2.getRows();
//                                                                    //crsh1=sheet1.getRows();
//                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                                                    for (int j = 1; j < cr; j++) {
//                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                        if (cells.length > 0) {
//                                                                            if (cells[0].getContents().equals(kmlPoint.mId)) {
//                                                                                sheet2.removeRow(j);
//
//
//                                                                                Log.i(Constants.TAG, "Removed RID Row: " + j);
//                                                                                //break;
//                                                                            }
//                                                                        }
//                                                                    }
//                                                                }
//
//                                                                Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                                                mapView.invalidate();
//
//                                                                alertDialog.dismiss();
//                                                                openLocalFileDialog(true);
//                                                                break;
//                                                            }
//
//                                                        }
//                                                        for (int z = 0; z < listdatarid.size(); z++) {
//                                                            if (listdatarid.get(z).getpid().equals(kmlPoint.mId)) {
//                                                                listdatarid.remove(z);
//                                                                break;
//                                                            }
//                                                        }
//                                                        if (sheet2 != null) {
//                                                            int cr = sheet2.getRows();
//                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                            for (int j = 1; j < cr; j++) {
//                                                                Cell[] cells = sheet2.getRow(j);
//                                                                if (cells.length > 0) {
//                                                                    if (cells[0].getContents().length() == 0) {
//                                                                        sheet2.removeRow(j);
//                                                                        Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                        //break;
//                                                                    }
//                                                                } else {
//                                                                    sheet2.removeRow(j);
//                                                                    Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                }
//                                                            }
//                                                        }
//
//
//                                                     /*   if(Integer.parseInt(kmlPoint.mId)<previd) {
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//                                                        else{
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1-dc);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//
//                                                      */
//
//                                                        dialog.cancel();
//
//                                                        //To delete corresponding RCS details along with the RID
//                                                        AlertDialog.Builder alertDialogBuilderpRCS = new AlertDialog.Builder(Home.this);
//                                                        alertDialogBuilderpRCS.setCancelable(false);
//                                                        alertDialogBuilderpRCS
//                                                                .setTitle("Delete RCS?")
//                                                                .setMessage("Do you want to delete RCS of this data?")
//                                                                .setCancelable(false)
//
//                                                                .setPositiveButton("Yes",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//
//                                                                                ArrayList<KmlFeature> RCSList = mKmlDocument.mKmlRoot.mItems;
//                                                                                for (KmlFeature eachPoint : RCSList) {
//                                                                                    if (eachPoint.mId.equals("RCS " + noden)) {
//
//                                                                                        //mKmlDocument.mKmlRoot.removeItem(RCSList.indexOf(eachPoint));
//                                                                                        //Toast.makeText(Home.this, "RCS ID: "+"RCS "+noden+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                        //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//
//                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals("RCS " + noden)) {
//                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                            }
//                                                                                        }
//                                                                                        mKmlDocument.mKmlRoot.removeItem(RCSList.indexOf(eachPoint));
//                                                                                        Toast.makeText(Home.this, "RCS ID: " + "RCS " + noden + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                        marker.remove(mapView);
//                                                                                        //Delete corresponding RCS details from the Excel worksheet
//                                                                                        if (sheet3 != null) {
//                                                                                            int cr = sheet3.getRows();
//                                                                                            //crsh1=sheet1.getRows();
//                                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + crsh3);
//                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                Cell[] cells = sheet3.getRow(j);
//                                                                                                if (cells.length > 0) {
//                                                                                                    if (cells[0].getContents().equals("RCS " + noden)) {
//                                                                                                        sheet3.removeRow(j);
//                                                                                                        // san removed commented code
//
//                                                                                                        Log.i(Constants.TAG, "Removed RCS Row: " + j);
//                                                                                                        //break;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + crsh3);
//                                                                                        }
//
//                                                                                        mapView.invalidate();
//
//                                                                                        alertDialog.dismiss();
//                                                                                        openLocalFileDialog(true);
//                                                                                        break;
//                                                                                    }
//
//                                                                                }
//                                                                                for (int z = 0; z < listdatarcs.size(); z++) {
//                                                                                    if (listdatarcs.get(z).getpid().equals("RCS " + noden)) {
//                                                                                        listdatarcs.remove(z);
//                                                                                        break;
//                                                                                    }
//                                                                                }
//                                                                                if (sheet3 != null) {
//                                                                                    int cr = sheet3.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                sheet3.removeRow(j);
//                                                                                                Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                                //break;
//                                                                                            }
//                                                                                        } else {
//                                                                                            sheet3.removeRow(j);
//                                                                                            Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//
//                                                                                dialog.cancel();
//                                                                            }
//                                                                        })
//                                                                .setNegativeButton("No",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                dialog.cancel();
//                                                                            }
//                                                                        });
//
//
//                                                        // create alert dialog
//                                                        AlertDialog alertDialog = alertDialogBuilderpRCS.create();
//
//                                                        // show it
//                                                        alertDialog.show();
//
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//
//                //To edit RID details
//                buttoneditrid.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "edit rid button clicked");
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderEdit.setCancelable(false);
//                                alertDialogBuilderEdit
//                                        .setTitle("Edit RID Details?")
//                                        .setMessage("Do you want to edit this RID?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                        openLocalFileDialogRid(1, currentDateandTime, position, kmlPoint.mId, result2, result3, result4, result5, result6, result7, result8, result9, result10, result11, result12, result13, result14, result15, result16, result17, result18, result19, result20, result21, result22, 0);
//                                                        dialog.cancel();
//                                                        alertDialog.dismiss();
//
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//
//                // show it
//                alertDialog.show();
//
//                return true;
//            }
//        });
//        //mapView.getOverlays().clear();
//        mapView.getOverlays().add(marker);
//
//        mapView.invalidate();
//        Log.i(Constants.TAG, "marker added");
//
//        if (ts.equals("")) {
//            new AlertDialog.Builder(Home.this)
//                    .setTitle("Road cross section")
//                    .setMessage("Do you want to add road cross section details?")
//                    .setPositiveButton("YES", new
//                            DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                    //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//                                    //String trackname=trackTxt.getText().toString();
//
//                                    openLocalFileDialogRcs(0, "", null, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", 0);
//                                    //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                    //le[0] =true;
//                                }
//                            })
//                    .setNegativeButton("NO", null)
//                    .show();
//        }
//
//        //geoPointsm.add(position);
//
//        ct = ct + 1;
//    }
//
//    //To enter RCS details as a KML point
//    void addKmlPointRcs(GeoPoint position, String result, String result1, String rcat, String laneName, String laned, String lanet, String sdlhs, String sdrhs, String fplhs, String fprhs, String fsw, String cwwlhs, String mdw, String cwwrhs, String ssw, String rww, String ts, String cww, int edstop) {
//
//        Log.i(Constants.TAG, "addKmlPointRcs");
//        String tmp;
//
//        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//        String currentDateandTime;
//
//        if (!ts.equals("")) {
//            currentDateandTime = ts;
//            tmp = result1;
//        } else {
//            tmp = "RCS " + result1;
//            currentDateandTime = sdf.format(new Date());
//        }
//
//        KmlFeature kmlPoint = new KmlPlacemark(position);
//        mKmlDocument.mKmlRoot.add(kmlPoint);
//        //new KMLGeocodingTask().execute((KmlPlacemark)kmlPoint);
//        if (!ts.equals("")) {
//            kmlPoint.mId = result1;
//            kmlPoint.mName = result1;
//        } else {
//            kmlPoint.mId = "RCS " + result1;
//            kmlPoint.mName = "RCS " + result1;
//        }
//        //kmlPoint.mId = "RCS "+result1;
//        //kmlPoint.mName = "RCS "+result1;
//        kmlPoint.mDescription = result + "\n" + currentDateandTime;
//
//        //updateUIWithKml();
//        Double lt = position.getLatitude();
//        Double lng = position.getLongitude();
//        int cr = 0;
//        //To store RCS details in the corresponding Excel worksheet
//        if (sheet3 != null) {
//            cr = sheet3.getRows();
//            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//            Log.i(Constants.TAG, "No. of rows in listdatarcs: " + listdatarcs.size());
//            try {
//                listdatarcs.add(new Bean_RCS(tmp, String.format("%.4f", lt) + "," + String.format("%.4f", lng), rcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs, ssw, rww, currentDateandTime));
//                //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//                //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//                if (sheet3 != null) {
//                    for (int i = 0; i < listdatarcs.size(); i++) {
//                        Log.i(Constants.TAG, listdatarcs.get(i).getpid() + " added to excel");
//                        sheet3.addCell(new Label(0, i + 1 + crsh3, listdatarcs.get(i).getpid()));
//                        sheet3.addCell(new Label(1, i + 1 + crsh3, listdatarcs.get(i).getlatlng()));
//                        sheet3.addCell(new Label(2, i + 1 + crsh3, listdatarcs.get(i).getrcat()));
//                        sheet3.addCell(new Label(3, i + 1 + crsh3, listdatarcs.get(i).getlaneName()));
//                        sheet3.addCell(new Label(4, i + 1 + crsh3, listdatarcs.get(i).getlaned()));
//                        sheet3.addCell(new Label(5, i + 1 + crsh3, listdatarcs.get(i).getlanet()));
//                        sheet3.addCell(new Label(6, i + 1 + crsh3, listdatarcs.get(i).getsdlhs()));
//                        sheet3.addCell(new Label(7, i + 1 + crsh3, listdatarcs.get(i).getsdrhs()));
//                        sheet3.addCell(new Label(8, i + 1 + crsh3, listdatarcs.get(i).getfplhs()));
//                        sheet3.addCell(new Label(9, i + 1 + crsh3, listdatarcs.get(i).getfprhs()));
//                        sheet3.addCell(new Label(10, i + 1 + crsh3, listdatarcs.get(i).getfsw()));
//                        sheet3.addCell(new Label(11, i + 1 + crsh3, listdatarcs.get(i).getcwwlhs()));
//                        sheet3.addCell(new Label(12, i + 1 + crsh3, listdatarcs.get(i).getmdw()));
//                        sheet3.addCell(new Label(13, i + 1 + crsh3, listdatarcs.get(i).getcwwrhs()));
//                        sheet3.addCell(new Label(14, i + 1 + crsh3, listdatarcs.get(i).getssw()));
//                        sheet3.addCell(new Label(15, i + 1 + crsh3, listdatarcs.get(i).getrww()));
//
//                        sheet3.addCell(new Label(16, i + 1 + crsh3, listdatarcs.get(i).getts()));
//                    }
//                }
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        if (edstop == 1) {
//            listdatarcs.remove(listdatarcs.size() - 1);
//        }
//        Log.i(Constants.TAG, "No. of rows in listdatarcs: " + listdatarcs.size());
//        if (sheet3 != null) {
//            cr = sheet3.getRows();
//            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//            for (int j = 1; j < cr; j++) {
//
//                Cell[] cells = sheet3.getRow(j);
//                if (cells.length > 0) {
//                    if (cells[0].getContents().length() == 0) {
//                        sheet3.removeRow(j);
//                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                        //break;
//                    }
//                } else {
//                    sheet3.removeRow(j);
//                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                }
//            }
//        }
//
//
//        Marker marker = new Marker(mapView);
//        marker.setPosition(position);
//        marker.setAnchor(0.5f, 0.5f);
//        marker.setIcon(getResources().getDrawable(R.drawable.twotone_pin_drop_black_48));
//        CustomInfoWindow myCustomInfoWindow = new CustomInfoWindow(mapView);
//        marker.setInfoWindow(myCustomInfoWindow);
//        marker.setId(tmp);
//        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//            @Override
//            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                Log.i(Constants.TAG, "onMarkerClick RCS");
//                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                LayoutInflater li = LayoutInflater.from(Home.this);
//                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                TextView p_title = promptsView.findViewById(R.id.p_title);
//                TextView p_description = promptsView.findViewById(R.id.p_description);
//                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                Button buttoneditrcs = promptsView.findViewById(R.id.buttonedit);
//
//                //buttondel.setVisibility(View.GONE);
//                //buttonedit.setVisibility(View.GONE);
//
//                //int index= pdes.lastIndexOf("\n");
//                //fullName = edittextroadname.getText().toString();
//                //Log.i(Constants.TAG, "line onClick");
//
//                //To display RCS details as a table
//                p_title.setText(tmp);
//                Log.i(Constants.TAG, tmp);
//                //p_desc.setText(pdes.substring(0, index));
//                p_ptype.setText("Road cross section");
//                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                //String strlst[] = pdes.split("\n");
//                p_subdescription.setText(currentDateandTime);
//                p_desc.setText(result);
//                //TextView bubble_title=promptsView.findViewById(R.id.bubble_title);
//                //TextView bubble_description=promptsView.findViewById(R.id.bubble_description);
//                //bubble_title.setText(fullName);
//                //if(laned.equals("Divided")){
//                //p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway(LHS): " + cwwlhs+ "\nMedian: " + mdw+ "\nCarriageway(RHS): " + cwwrhs + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww);
//
//                //}else {
//                //    p_desc.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nSide Drain(LHS): " + sdlhs+ "\nSide Drain(RHS): " + sdrhs+ "\nFootpath(LHS): " + fplhs+ "\nFootpath(RHS): " + fprhs+ "\nShoulder(LHS): " + fsw + "\nCarriageway: " + cww + "\nShoulder(RHS): " + ssw + "\nRoad way width: " + rww);
//
//                //}
//                //bubble_description.setText("No. of lanes: " + laneName + " " + laned + " " + lanet + "\nFirst shoulder width: " + fsw + "\nCarriage way width: " + cww + "\nSecond shoulder width: " + ssw + "\nRoad way width: " + rww);
//                // set prompts.xml to alertdialog builder
//                //alertDialogBuilder.setView(spinner);
//                p_table.setVisibility(View.VISIBLE);
//                rid_table.setVisibility(View.GONE);
//                alertDialogBuilder.setView(promptsView);
//                alertDialogBuilder.setCancelable(false);
//                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                alertDialogBuilder
//                        .setTitle("Details")
//                        .setCancelable(false)
//
//                        .setNegativeButton("OK",
//                                new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int id) {
//                                        dialog.cancel();
//                                    }
//                                });
//
//
//                AlertDialog alertDialog = alertDialogBuilder.create();
//                // To delete RCS details
//                buttondel.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "delete RCS button clicked");
//                                //checklist=0;
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderDel.setCancelable(false);
//                                alertDialogBuilderDel
//                                        .setTitle("Delete RCS?")
//                                        .setMessage("Do you want to delete this data?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                        ArrayList<KmlFeature> RCSList = mKmlDocument.mKmlRoot.mItems;
//                                                        for (KmlFeature eachPoint : RCSList) {
//                                                            if (eachPoint.mId.equals(kmlPoint.mId)) {
//
//                                                                mKmlDocument.mKmlRoot.removeItem(RCSList.indexOf(eachPoint));
//                                                                Toast.makeText(Home.this, "RCS ID: " + kmlPoint.mId + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                                                marker.remove(mapView);
//
//                                                                //Delete corresponding RCS row from Excel worksheet
//                                                                if (sheet3 != null) {
//                                                                    int cr = sheet3.getRows();
//                                                                    //crsh1=sheet1.getRows();
//                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + crsh3);
//                                                                    for (int j = 1; j < cr; j++) {
//                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                        if (cells.length > 0) {
//                                                                            if (cells[0].getContents().equals(kmlPoint.mId)) {
//                                                                                sheet3.removeRow(j);
//                                                                                // san removed commented code
//                                                                                Log.i(Constants.TAG, "Removed RCS Row: " + j);
//                                                                                //break;
//                                                                            }
//                                                                        }
//                                                                    }
//                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + crsh3);
//                                                                }
//
//
//                                                                mapView.invalidate();
//
//                                                                alertDialog.dismiss();
//                                                                openLocalFileDialog(true);
//                                                                break;
//                                                            }
//
//                                                        }
//                                                        for (int z = 0; z < listdatarcs.size(); z++) {
//                                                            if (listdatarcs.get(z).getpid().equals(kmlPoint.mId)) {
//                                                                listdatarcs.remove(z);
//                                                                break;
//                                                            }
//                                                        }
//                                                        if (sheet3 != null) {
//                                                            int cr = sheet3.getRows();
//                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                            for (int j = 1; j < cr; j++) {
//                                                                Cell[] cells = sheet3.getRow(j);
//                                                                if (cells.length > 0) {
//                                                                    if (cells[0].getContents().length() == 0) {
//                                                                        sheet3.removeRow(j);
//                                                                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                        //break;
//                                                                    }
//                                                                } else {
//                                                                    sheet3.removeRow(j);
//                                                                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                }
//                                                            }
//                                                        }
//
//
//                                                     /*   if(Integer.parseInt(kmlPoint.mId)<previd) {
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//                                                        else{
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1-dc);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//
//                                                      */
//
//                                                        //Delete corresponding RID of RCS data
//                                                        AlertDialog.Builder alertDialogBuilderpRID = new AlertDialog.Builder(Home.this);
//                                                        alertDialogBuilderpRID.setCancelable(false);
//                                                        alertDialogBuilderpRID
//                                                                .setTitle("Delete RID?")
//                                                                .setMessage("Do you want to delete RID of this data?")
//                                                                .setCancelable(false)
//
//                                                                .setPositiveButton("Yes",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                Log.i(Constants.TAG, "Delete RID with RCS ");
//                                                                                ArrayList<KmlFeature> RIDList = mKmlDocument.mKmlRoot.mItems;
//                                                                                for (KmlFeature eachPoint : RIDList) {
//                                                                                    Log.i(Constants.TAG, eachPoint.mId);
//                                                                                    if (eachPoint.mId.equals("RID " + result1)) {
//                                                                                        Log.i(Constants.TAG, "Deleting RID with RCS " + "RID " + result1);
//                                                                                        //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//
//                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals("RID " + result1)) {
//                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                            }
//                                                                                        }
//                                                                                        mKmlDocument.mKmlRoot.removeItem(RIDList.indexOf(eachPoint));
//                                                                                        Toast.makeText(Home.this, "RID ID: " + "RID " + result1 + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                        marker.remove(mapView);
//                                                                                        if (sheet2 != null) {
//                                                                                            int cr = sheet2.getRows();
//                                                                                            //crsh1=sheet1.getRows();
//                                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                                if (cells.length > 0) {
//                                                                                                    if (cells[0].getContents().equals("RID " + result1)) {
//                                                                                                        sheet2.removeRow(j);
//
//
//                                                                                                        Log.i(Constants.TAG, "Removed RID Row: " + j);
//                                                                                                        //break;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//
//                                                                                        Log.i(Constants.TAG, "No. of rows in sheet2: " + crsh2);
//                                                                                        mapView.invalidate();
//
//                                                                                        alertDialog.dismiss();
//                                                                                        openLocalFileDialog(true);
//                                                                                        break;
//                                                                                    } else {
//                                                                                        Log.i(Constants.TAG, "Deleting RID with RCS Not Found" + "RID " + result1);
//                                                                                    }
//
//                                                                                }
//                                                                                for (int z = 0; z < listdatarid.size(); z++) {
//                                                                                    if (listdatarid.get(z).getpid().equals("RID " + result1)) {
//                                                                                        listdatarid.remove(z);
//                                                                                        break;
//                                                                                    }
//                                                                                }
//                                                                                if (sheet2 != null) {
//                                                                                    int cr = sheet2.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                sheet2.removeRow(j);
//                                                                                                Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                                //break;
//                                                                                            }
//                                                                                        } else {
//                                                                                            sheet2.removeRow(j);
//                                                                                            Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//
//                                                                                dialog.cancel();
//                                                                            }
//                                                                        })
//                                                                .setNegativeButton("No",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                dialog.cancel();
//                                                                            }
//                                                                        });
//                                                        // create alert dialog
//                                                        AlertDialog alertDialog = alertDialogBuilderpRID.create();
//
//                                                        // show it
//                                                        alertDialog.show();
//                                                        dialog.cancel();
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//                //Splitting RCS details string to extract each data
//                String[] strsdl = sdlhs.split(" ");
//                Log.i(Constants.TAG, strsdl[0]);
//                String[] strsdr = sdrhs.split(" ");
//                Log.i(Constants.TAG, strsdr[0]);
//                String[] strfpl = fplhs.split(" ");
//                Log.i(Constants.TAG, strfpl[0]);
//                String[] strfpr = fprhs.split(" ");
//                Log.i(Constants.TAG, strfpr[0]);
//                String[] strfsw = fsw.split(" ");
//                Log.i(Constants.TAG, strfsw[0]);
//                String[] strcww = cww.split(" ");
//                Log.i(Constants.TAG, strcww[0]);
//                String[] strssw = ssw.split(" ");
//                Log.i(Constants.TAG, strssw[0]);
//                String[] strrww = rww.split(" ");
//                Log.i(Constants.TAG, strrww[0]);
//                String[] strcwwlhs = cwwlhs.split(" ");
//                Log.i(Constants.TAG, strcwwlhs[0]);
//                String[] strcwwrhs = cwwrhs.split(" ");
//                Log.i(Constants.TAG, strcwwrhs[0]);
//                String[] strmdw = mdw.split(" ");
//                Log.i(Constants.TAG, strmdw[0]);
//
//                //Edit button to edit the RCS details
//                buttoneditrcs.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "edit rcs button clicked");
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderEdit.setCancelable(false);
//                                alertDialogBuilderEdit
//                                        .setTitle("Edit RCS Details?")
//                                        .setMessage("Do you want to edit this RCS?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                        openLocalFileDialogRcs(1, currentDateandTime, position, kmlPoint.mId, rcat, laneName, laned, lanet, strsdl[0], strsdr[0], strfpl[0], strfpr[0], strfsw[0], strcww[0], strssw[0], strrww[0], strcwwlhs[0], strcwwrhs[0], strmdw[0], 0);
//                                                        dialog.cancel();
//                                                        alertDialog.dismiss();
//
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//
//
//                // show it
//                alertDialog.show();
//
//
//                return true;
//            }
//        });
//        //mapView.getOverlays().clear();
//        mapView.getOverlays().add(marker);
//
//        mapView.invalidate();
//        Log.i(Constants.TAG, "marker added");
////
//
//
//        //geoPointsm.add(position);
//
//        //ct = ct + 1;
//    }
//
//    void clearSheet1Points() {
//        if (sheet1 != null) {
//            int cr = sheet1.getRows();
//            Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//            for (int j = 1; j < cr; j++) {
//                Cell[] cells = sheet1.getRow(j);
//                if (cells.length > 0) {
//                    if (cells[0].getContents().length() == 0) {
//                        sheet1.removeRow(j);
//                        Log.i(Constants.TAG, "Removed blank row: " + j);
//                        //break;
//                    }
//                } else {
//                    sheet1.removeRow(j);
//                    Log.i(Constants.TAG, "Removed blank row: " + j);
//                }
//            }
//        }
//
//    }
//
//    //To add points on the map as a KML point
//    void addKmlPointP(GeoPoint position, String result, String resultd, String pidd, String DateandTime) {
//
//        Log.i(Constants.TAG, "addKmlPointP");
//        String tmp, currentDateandTime;
//        if (pidd.equals("0")) {
//            tmp = "P " + String.valueOf(cp);
//            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//            currentDateandTime = sdf.format(new Date());
//        } else {
//            tmp = pidd;
//            currentDateandTime = DateandTime;
//        }
//
//        String imgnametemp = "", newimgname = "", excelimgname = "", desc = "";
//        desc = resultd;
//        KmlFeature kmlPoint = new KmlPlacemark(position);
//        mKmlDocument.mKmlRoot.add(kmlPoint);
//        //new KMLGeocodingTask().execute((KmlPlacemark)kmlPoint);
//        for (int i = 0; i < imglistnew.size(); i++) {
//            newimgname = newimgname + "<img style=\"width:300px\" src=\"" + imglistnew.get(i) + "\"/><br><br>";
//            excelimgname = excelimgname + " " + imglistnew.get(i);
//        }
//        Log.i(Constants.TAG, imgname);
//        kmlPoint.mId = tmp;
//        kmlPoint.mName = tmp;
//        if (imglistnew.size() > 0) {
//            kmlPoint.mDescription = "Type: " + result + "\nDescription: " + resultd + " Photo-" + imgname + "\n" + currentDateandTime + "\n" + newimgname;
//            if (!imgname.equals("")) {
//                resultd = resultd + "\nPhoto- " + imgname;
//                imgnametemp = imglistnew.get(0);
//            }
//        } else
//            kmlPoint.mDescription = "Type: " + result + "\nDescription: " + resultd + "\n" + currentDateandTime;
//
//        Double lt = position.getLatitude();
//        Double lng = position.getLongitude();
//        //To enter point details in the corresponding Excel worksheet
//        try {
//            listdata.add(new Bean(tmp, String.format("%.4f", lt) + "," + String.format("%.4f", lng), result, desc, currentDateandTime, excelimgname.trim()));
//            //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//            //listdata.add(new Bean("mr","firstName1","middleName1","lastName1"));
//            //crsh1=sheet1.getRows()-1;
//            if (sheet1 != null) {
//                for (int i = 0; i < listdata.size(); i++) {
//                    Log.i(Constants.TAG, listdata.get(i).getpid() + " added to excel");
//                    Log.i(Constants.TAG, "add crsh1: " + crsh1);
//                    sheet1.addCell(new Label(0, i + 1 + crsh1, listdata.get(i).getpid()));
//                    sheet1.addCell(new Label(1, i + 1 + crsh1, listdata.get(i).getlatlng()));
//                    sheet1.addCell(new Label(2, i + 1 + crsh1, listdata.get(i).gettype()));
//                    sheet1.addCell(new Label(3, i + 1 + crsh1, listdata.get(i).getdesc()));
//                    //sheet1.addCell(new Label(5, i + 1, listdata.get(i).getimg()));
//                    sheet1.addCell(new Label(4, i + 1 + crsh1, listdata.get(i).getts()));
//                    String[] splitimg = listdata.get(i).getimg().split(" ");
//                    for (int j = 0; j < splitimg.length; j++) {
//                        if (!splitimg[j].isEmpty())
//                            sheet1.addCell(new Label(5 + j, i + 1 + crsh1, "=HYPERLINK(\"" + splitimg[j] + "\",\"" + splitimg[j] + "\")"));
//                    }
//
//                }
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        //updateUIWithKml();
//        clearSheet1Points();
//        Marker marker = new Marker(mapView);
//        marker.setId(tmp);
//        marker.setPosition(position);
//        //marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
//        marker.setAnchor(0.5f, 0.5f);
//        //To set different icons for different markers
//        switch (result) {
//            case "Junction":
//                marker.setIcon(getResources().getDrawable(R.drawable.marker_jn));
//                break;
//            case "Bridge":
//                marker.setIcon(getResources().getDrawable(R.drawable.bridge_icon1));
//                break;
//            case "Approach_road":
//                marker.setIcon(getResources().getDrawable(R.drawable.approad));
//                break;
//            case "Culvert":
//                marker.setIcon(getResources().getDrawable(R.drawable.culverticon));
//                break;
//            case "Construction":
//                marker.setIcon(getResources().getDrawable(R.drawable.constructionicon));
//                break;
//            default:
//                marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                break;
//        }
//
//        CustomInfoWindow myCustomInfoWindow = new CustomInfoWindow(mapView);
//        marker.setInfoWindow(myCustomInfoWindow);
//        String finalResultd = resultd;
//        String finalImgnametemp = imgnametemp;
//        int finalPhoto_status = photo_status;
//        List<String> finalImglist = new ArrayList<String>(imglistnew);
//        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//            @Override
//            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                Log.i(Constants.TAG, "onMarkerClick");
//                Log.i(Constants.TAG, String.valueOf(photo_status));
//                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                LayoutInflater li = LayoutInflater.from(Home.this);
//                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                //View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                //AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                //ImageView fullimage=promptsViewimg.findViewById(R.id.fullimage);
//                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                TextView p_title = promptsView.findViewById(R.id.p_title);
//                TextView p_description = promptsView.findViewById(R.id.p_description);
//                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                ImageView viewimage = promptsView.findViewById(R.id.view_picture);
//                ImageView viewimage1 = promptsView.findViewById(R.id.picture1);
//                ImageView viewimage2 = promptsView.findViewById(R.id.picture2);
//                ImageView viewimage3 = promptsView.findViewById(R.id.picture3);
//                ImageView viewimage4 = promptsView.findViewById(R.id.picture4);
//                ImageView viewimage5 = promptsView.findViewById(R.id.picture5);
//                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                Button buttonedit = promptsView.findViewById(R.id.buttonedit);
//                buttondel.setVisibility(View.VISIBLE);
//                buttonedit.setVisibility(View.VISIBLE);
//                //File imgFile = new  File("/storage/emulated/0/kml/" + finalImgnametemp);
//                //if(imgFile.exists())            {
//                //To display the point details with images as a table
//                if (finalPhoto_status == 1) {
//                    viewimage.setVisibility(View.VISIBLE);
//                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                    //new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                    viewimage.setImageURI(Uri.fromFile(imgFile0));
//                    viewimage1.setVisibility(View.GONE);
//                    viewimage2.setVisibility(View.GONE);
//                    viewimage3.setVisibility(View.GONE);
//                    viewimage4.setVisibility(View.GONE);
//                    viewimage5.setVisibility(View.GONE);
//                } else if (finalPhoto_status == 2) {
//                    viewimage.setVisibility(View.GONE);
//                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                    viewimage1.setVisibility(View.VISIBLE);
//                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                    viewimage2.setVisibility(View.VISIBLE);
//                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                    viewimage3.setVisibility(View.GONE);
//                    viewimage4.setVisibility(View.GONE);
//                    viewimage5.setVisibility(View.GONE);
//
//                } else if (finalPhoto_status == 3) {
//                    viewimage.setVisibility(View.GONE);
//                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                    viewimage1.setVisibility(View.VISIBLE);
//                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                    viewimage2.setVisibility(View.VISIBLE);
//                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                    viewimage3.setVisibility(View.VISIBLE);
//                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                    viewimage4.setVisibility(View.GONE);
//                    viewimage5.setVisibility(View.GONE);
//                } else if (finalPhoto_status == 4) {
//                    viewimage.setVisibility(View.GONE);
//                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                    viewimage1.setVisibility(View.VISIBLE);
//                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                    viewimage2.setVisibility(View.VISIBLE);
//                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                    viewimage3.setVisibility(View.VISIBLE);
//                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                    viewimage4.setVisibility(View.VISIBLE);
//                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                    //viewimage4.setVisibility(View.GONE);
//                    viewimage5.setVisibility(View.GONE);
//                } else if (finalPhoto_status == 5) {
//                    viewimage.setVisibility(View.GONE);
//                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                    viewimage1.setVisibility(View.VISIBLE);
//                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                    viewimage2.setVisibility(View.VISIBLE);
//                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                    viewimage3.setVisibility(View.VISIBLE);
//                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                    viewimage4.setVisibility(View.VISIBLE);
//                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                    File imgFile4 = Utils.getDefaultPathForAndroid(finalImglist.get(4));
//                    viewimage5.setVisibility(View.VISIBLE);
//                    viewimage5.setImageURI(Uri.fromFile(imgFile4));
//                    //btn_add_photo.setVisibility(View.GONE);
//                } else {
//                    viewimage.setVisibility(View.GONE);
//                    viewimage1.setVisibility(View.GONE);
//                    viewimage2.setVisibility(View.GONE);
//                    viewimage3.setVisibility(View.GONE);
//                    viewimage4.setVisibility(View.GONE);
//                    viewimage5.setVisibility(View.GONE);
//
//                }
//                //++photo_status;
//                //To display the images in full screen with previous and next buttons
//                viewimage.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                nxt.hide();
//                                prev.hide();
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(0))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                            }
//                        });
//                viewimage1.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                nxtc = 0;
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                //nxt.hide();
//                                prev.hide();
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage1 clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage1.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(0))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                                //for(int i=0;i<finalImglist.size();i++) {
//
//                                nxt.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc++;
//                                        if (nxtc < finalImglist.size()) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc + 1 == finalImglist.size())
//                                                nxt.hide();
//                                        } else {
//                                            nxt.hide();
//                                        }
//                                        prev.show();
//                                    }
//                                });
//
//                                prev.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc--;
//                                        if (nxtc >= 0) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc - 1 == -1)
//                                                prev.hide();
//                                        } else {
//                                            prev.hide();
//                                        }
//                                        nxt.show();
//                                    }
//                                });
//                            }
//                        });
//                viewimage2.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                nxtc = 1;
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage2 clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage2.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(1))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                                nxt.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc++;
//                                        if (nxtc < finalImglist.size()) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc + 1 == finalImglist.size())
//                                                nxt.hide();
//                                        } else {
//                                            nxt.hide();
//                                        }
//                                        prev.show();
//                                    }
//                                });
//                                prev.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc--;
//                                        if (nxtc >= 0) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc - 1 == -1)
//                                                prev.hide();
//                                        } else {
//                                            prev.hide();
//                                        }
//                                        nxt.show();
//                                    }
//                                });
//                            }
//                        });
//                viewimage3.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                nxtc = 2;
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage3 clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage3.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(2))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                                nxt.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc++;
//                                        if (nxtc < finalImglist.size()) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc + 1 == finalImglist.size())
//                                                nxt.hide();
//                                        } else {
//                                            nxt.hide();
//                                        }
//                                        prev.show();
//                                    }
//                                });
//                                prev.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc--;
//                                        if (nxtc >= 0) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc - 1 == -1)
//                                                prev.hide();
//                                        } else {
//                                            prev.hide();
//                                        }
//                                        nxt.show();
//                                    }
//                                });
//                            }
//                        });
//                viewimage4.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                nxtc = 3;
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage4 clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage4.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(3))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                                nxt.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc++;
//                                        if (nxtc < finalImglist.size()) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc + 1 == finalImglist.size())
//                                                nxt.hide();
//                                        } else {
//                                            nxt.hide();
//                                        }
//                                        prev.show();
//                                    }
//                                });
//                                prev.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc--;
//                                        if (nxtc >= 0) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc - 1 == -1)
//                                                prev.hide();
//                                        } else {
//                                            prev.hide();
//                                        }
//                                        nxt.show();
//                                    }
//                                });
//
//                            }
//                        });
//                viewimage5.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                nxtc = 4;
//                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                nxt.hide();
//                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                Log.i(Constants.TAG, "viewimage5 clicked");
//                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                Drawable drawable = viewimage5.getDrawable();
//                                fullimage.setImageDrawable(drawable);
//                                //marker.remove(mapView);
//                                //mapView.invalidate();
//                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                alertDialogBuilderImg.setView(promptsViewimg);
//                                alertDialogBuilderImg.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilderImg
//                                        .setTitle(finalImglist.get(4))
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                // show it
//                                alertDialog.show();
//                                //alertDialog.dismiss();
//                                nxt.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc++;
//                                        if (nxtc < finalImglist.size()) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc + 1 == finalImglist.size())
//                                                nxt.hide();
//                                        } else {
//                                            nxt.hide();
//                                        }
//                                        prev.show();
//                                    }
//                                });
//                                prev.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        nxtc--;
//                                        if (nxtc >= 0) {
//                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                            if (nxtc - 1 == -1)
//                                                prev.hide();
//                                        } else {
//                                            prev.hide();
//                                        }
//                                        nxt.show();
//                                    }
//                                });
//                            }
//                        });
//                p_title.setText(tmp);
//                p_ptype.setText(result);
//                p_desc.setText(finalResultd);
//                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                p_subdescription.setText(currentDateandTime);
//                Log.i(Constants.TAG, finalImgnametemp);
//
//                //if(!finalImgnametemp.equals("")) {
//                //    viewimage.setVisibility(View.VISIBLE);
//                //    viewimage.setImageURI(Uri.fromFile(imgFile));
//                //}else {
//                //    viewimage.setVisibility(View.GONE);
//                //}
//                p_table.setVisibility(View.VISIBLE);
//                rid_table.setVisibility(View.GONE);
//                // set prompts.xml to alertdialog builder
//                //alertDialogBuilder.setView(spinner);
//                alertDialogBuilder.setView(promptsView);
//                alertDialogBuilder.setCancelable(false);
//                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                alertDialogBuilder
//                        .setTitle("Details")
//                        .setCancelable(false)
//
//                        .setNegativeButton("OK",
//                                new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int id) {
//                                        dialog.cancel();
//                                    }
//                                });
//
//                // create alert dialog for point details
//                AlertDialog alertDialogMain = alertDialogBuilder.create();
//                //Button to delete point details
//                buttondel.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "delete button clicked");
//                                checklist = 0;
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderDel.setCancelable(false);
//                                alertDialogBuilderDel
//                                        .setTitle("Delete Marker?")
//                                        .setMessage("Do you want to delete this point?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        for (int i = 0; i < finalImglist.size(); i++) {
//                                                            FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//                                                            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                                                            String flname = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "");
//                                                            String[] splitnew = flname.split(".kml");
//                                                            String strFileNamenew = splitnew[0];
//                                                            StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid).child(strFileNamenew).child(finalImglist.get(i));
//                                                            File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(i));
//                                                            //To delete corresponding images from phone memory
//                                                            if (imgFile0.exists()) {
//                                                                if (imgFile0.delete()) {
//                                                                    Log.d(Constants.TAG, "image file Deleted :" + imgFile0.getPath());
//                                                                } else {
//                                                                    Log.d(Constants.TAG, "image file not Deleted :" + imgFile0.getPath());
//                                                                }
//                                                            }
//                                                            //To delete corresponding images from cloud server
//                                                            storageImgRef.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                                                @Override
//                                                                public void onSuccess(Void aVoid) {
//                                                                    // File deleted successfully
//                                                                    Log.d(Constants.TAG, "onSuccess: deleted image file" + storageImgRef.getPath());
//                                                                }
//                                                            }).addOnFailureListener(new OnFailureListener() {
//                                                                @Override
//                                                                public void onFailure(@NonNull Exception exception) {
//                                                                    // Uh-oh, an error occurred!
//                                                                    Log.d(Constants.TAG, "onFailure: did not delete image file" + storageImgRef.getPath());
//                                                                }
//                                                            });
//                                                        }
//                                                        //To delete KML point
//                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                        for (KmlFeature eachPoint : pointList) {
//                                                            if (eachPoint.mId.equals(kmlPoint.mId)) {
//
//                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                Toast.makeText(Home.this, "ID: " + kmlPoint.mId + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                //Toast.makeText(Home.this, "pidList:"+pidList.size(), Toast.LENGTH_SHORT).show();
//                                                                marker.remove(mapView);
//                                                                //To delete corresponding Excel worksheet row of the point
//                                                                int cr = sheet1.getRows();
//                                                                //crsh1=sheet1.getRows();
//                                                                Log.i(Constants.TAG, "No. of rows in sheet1: " + crsh1);
//                                                                for (int j = 1; j < cr; j++) {
//                                                                    Cell[] cells = sheet1.getRow(j);
//                                                                    if (cells.length > 0) {
//                                                                        if (cells[0].getContents().equals(kmlPoint.mId)) {
//                                                                            sheet1.removeRow(j);
//                                                                            //for (int i = 0; i < pidList.size(); i++) {
//                                                                            //if(!pidList.isEmpty()) {
//                                                                            //Log.i(Constants.TAG, "pidList:"+pidList.size());
//                                                                            //if (pidList.contains(kmlPoint.mId)) {
//                                                                            //--crsh1;
//                                                                            //}
//                                                                            //}
//                                                                            // }
//
//                                                                            //if(checklist==0) {
//                                                                            //crsh1=sheet1.getRows();
//                                                                            // --crsh1;
//                                                                            //}
//
//                                                                            Log.i(Constants.TAG, "Removed Row: " + j);
//                                                                            //break;
//                                                                        }
//                                                                    }
//                                                                }
//                                                                Log.i(Constants.TAG, "No. of rows in sheet1: " + crsh1);
//                                                                mapView.invalidate();
//
//                                                                alertDialogMain.dismiss();
//                                                                openLocalFileDialog(true);
//                                                                break;
//                                                            }
//
//                                                        }
//                                                        for (int z = 0; z < listdata.size(); z++) {
//                                                            if (listdata.get(z).getpid().equals(kmlPoint.mId)) {
//                                                                listdata.remove(z);
//                                                                break;
//                                                            }
//                                                        }
//                                                     /*   if(Integer.parseInt(kmlPoint.mId)<previd) {
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//                                                        else{
//                                                            mKmlDocument.mKmlRoot.removeItem(Integer.parseInt(kmlPoint.mId)-1-dc);
//                                                            previd=Integer.parseInt(kmlPoint.mId);
//                                                            Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                            marker.remove(mapView);
//                                                            mapView.invalidate();
//
//                                                            alertDialog.dismiss();
//                                                            openLocalFileDialog(true);
//                                                            dc++;
//                                                        }
//
//                                                      */
//
//                                                        dialog.cancel();
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//                //To edit point details
//                buttonedit.setOnClickListener(
//                        new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                Log.i(Constants.TAG, "edit button clicked");
//                                Log.i(Constants.TAG, kmlPoint.mId);
//                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                alertDialogBuilderDel.setCancelable(false);
//                                alertDialogBuilderDel
//                                        .setTitle("Edit Details?")
//                                        .setMessage("Do you want to edit this point?")
//                                        .setCancelable(false)
//
//                                        .setPositiveButton("Yes",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                        LayoutInflater li = LayoutInflater.from(Home.this);
//                                                        promptsViewc = li.inflate(R.layout.dialog_add_point, null);
//                                                        /*image=promptsViewc.findViewById(R.id.picture);
//                                                        image1=promptsViewc.findViewById(R.id.picture1);
//                                                        image2=promptsViewc.findViewById(R.id.picture2);
//                                                        image3=promptsViewc.findViewById(R.id.picture3);
//                                                        image4=promptsViewc.findViewById(R.id.picture4);
//                                                        image5=promptsViewc.findViewById(R.id.picture5);
//
//                                                         */
//                                                        Spinner spinnerp = promptsViewc.findViewById(R.id.spinnerp);
//                                                        ArrayList<String> arrayList = new ArrayList<>();
//                                                        arrayList.add(result);
//                                                        arrayList.add("Junction");
//                                                        arrayList.add("Bridge");
//                                                        arrayList.add("Approach_road");
//                                                        arrayList.add("Culvert");
//                                                        arrayList.add("Construction");
//                                                        arrayList.add("Landmark");
//                                                        arrayList.add("Others");
//                                                        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, R.layout.spinner_item, arrayList);
//                                                        arrayAdapter.setDropDownViewResource(R.layout.spinner_item);
//                                                        spinnerp.setAdapter(arrayAdapter);
//                                                        spinnerp.setSelection(0, false);
//
//                                                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//
//                                                        // set prompts.xml to alertdialog builder
//                                                        alertDialogBuilder.setView(promptsViewc);
//
//                                                        final EditText userInput = promptsViewc
//                                                                .findViewById(R.id.editTextDialogUserInput);
//                                                        String[] splitdes;
//                                                        String destext, imgnames;
//                                                        if (finalResultd.contains("Photo-")) {
//
//                                                            splitdes = finalResultd.split("Photo-");
//
//                                                            destext = splitdes[0];
//                                                            imgnames = splitdes[1];
//
//                                                        } else {
//                                                            destext = finalResultd;
//                                                            imgnames = "";
//                                                        }
//                                                        userInput.setText(destext.trim());
//
//                                                        camb = promptsViewc.findViewById(R.id.camButton);
//                                                        camb.hide();
//                                                        //btn_add_photo=promptsViewc.findViewById(R.id.btn_add_photo);
//                                                        // set dialog message
//                                                        alertDialogBuilder
//                                                                .setTitle("Edit Point")
//                                                                .setCancelable(false)
//                                                                .setPositiveButton("UPDATE",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                // get user input and set it to result
//                                                                                // edit text
//
//
//                                                                            }
//                                                                        })
//                                                                .setNegativeButton("Cancel",
//                                                                        new DialogInterface.OnClickListener() {
//                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                dialog.cancel();
//                                                                            }
//                                                                        });
//
//                                                        // create alert dialog for displaying point details
//                                                        AlertDialog alertDialog = alertDialogBuilder.create();
//                                                        //image.setVisibility(View.GONE);
//                                                        // show it
//                                                        alertDialog.show();
//                                                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//                                                            @Override
//                                                            public void onClick(View v) {
//                                                                Log.i(Constants.TAG, "UPDATE");
//                                                                //imgname = "";
//                                                                photo_status = 0;
//                                                                imglist.clear();
//                                                                imglistnew.clear();
//                                                                Log.i(Constants.TAG, imgnames.trim());
//                                                                if (imgnames.trim().contains(" ")) {
//                                                                    String[] imglistsplit = imgnames.split(" ");
//                                                                    for (int i = 0; i < imglistsplit.length; i++) {
//                                                                        Log.i(Constants.TAG, String.valueOf(imglistsplit.length));
//                                                                        if (imglistsplit[i].contains(".jpg")) {
//                                                                            imglistnew.add(imglistsplit[i]);
//                                                                            ++photo_status;
//                                                                        }
//                                                                    }
//                                                                } else if (!imgnames.trim().isEmpty()) {
//                                                                    imglistnew.add(imgnames.trim());
//                                                                    ++photo_status;
//                                                                }
//                                                                Boolean wantToCloseDialog = false;
//                                                                pnnew = userInput.getText().toString();
//                                                                if (!imgnames.isEmpty())
//                                                                    pnnew = pnnew + " Photo-" + imgnames;
//                                                                else
//                                                                    pnnew = pnnew + imgnames;
//                                                                spptnew = spinnerp.getSelectedItem().toString();
//                                                                if (sppt.equals("Select point type")) {
//                                                                    Toast.makeText(getApplicationContext(), "Please select point type", Toast.LENGTH_SHORT).show();
//                                                                } else {
//                                                                    //addToGallery();
//
//                                                                    imgname = "";
//
//                                                                    int cr = sheet1.getRows();
//                                                                    Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//                                                                    for (int j = 1; j < cr; j++) {
//                                                                        Cell[] cells = sheet1.getRow(j);
//                                                                        if (cells.length > 0) {
//                                                                            if (cells[0].getContents().equals(kmlPoint.mId)) {
//                                                                                sheet1.removeRow(j);
//                                                                                break;
//                                                                            }
//                                                                        }
//                                                                    }
//                                                                    for (int z = 0; z < listdata.size(); z++) {
//                                                                        if (listdata.get(z).getpid().equals(kmlPoint.mId)) {
//                                                                            listdata.remove(z);
//                                                                            break;
//                                                                        }
//                                                                    }
//
//                                                                    addKmlPointP(position, spptnew, pnnew, kmlPoint.mId, currentDateandTime);
//
//
//                                                                    ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                    for (KmlFeature eachPoint : pointList) {
//                                                                        if (eachPoint.mId.equals(kmlPoint.mId)) {
//                                                                            mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                            //Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                                            marker.remove(mapView);
//                                                                            mapView.invalidate();
//                                                                            //dialog.cancel();
//                                                                            //alertDialog.dismiss();placemarks
//                                                                            openLocalFileDialog(true);
//                                                                            break;
//                                                                        }
//                                                                    }
//
//
//                                                                    //if(!imgname.equals("")) {
//                                                                    //kmlPoint.mDescription = "Type: " + spptnew + "\nDescription: " + pnnew + "\n" + currentDateandTime+ "\n" ;
//                                                                    //resultd=resultd+"\nPhoto: "+imgname;
//                                                                    //imgnametemp=imglistnew.get(0);
//                                                                    //}else
//                                                                    //kmlPoint.mDescription = "Type: "+spptnew+"\nDescription: "+pnnew + "\n" + currentDateandTime;
//                                                                    wantToCloseDialog = true;
//                                                                }
//                                                                //Do stuff, possibly set wantToCloseDialog to true then...
//                                                                if (wantToCloseDialog) {
//                                                                    alertDialogMain.dismiss();
//                                                                    alertDialog.dismiss();
//                                                                    dialog.cancel();
//                                                                }
//                                                                //else dialog stays open. Make sure you have an obvious way to close the dialog especially if you set cancellable to false.
//                                                            }
//                                                        });
//
//                                                    }
//                                                })
//                                        .setNegativeButton("No",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                // show it
//                                alertDialog.show();
//
//                            }
//                        });
//
//                // show it
//                alertDialogMain.show();
//
//                return true;
//            }
//        });
//        //mapView.getOverlays().clear();
//        mapView.getOverlays().add(marker);
//
//        mapView.invalidate();
//        Log.i(Constants.TAG, "marker added");
//
//
//        //geoPointsm.add(position);
//        if (pidd.equals("0"))
//            cp = cp + 1;
//
//    }
//
//    void addRcsKmlPoint(GeoPoint position, String rname, String result) {
//        Log.i(Constants.TAG, "addRcsKmlPoint");
//        KmlFeature kmlPoint = new KmlPlacemark(position);
//        mKmlDocument.mKmlRoot.add(kmlPoint);
//        //new KMLGeocodingTask().execute((KmlPlacemark)kmlPoint);
//        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//        String currentDateandTime = sdf.format(new Date());
//        //String tmp= String.valueOf(ct);
//        kmlPoint.mName = rname;
//        kmlPoint.mDescription = result + "\n" + currentDateandTime;
//        updateUIWithKml(1);
//        //ct=ct+1;
//    }
//
//    @Override
//    public boolean singleTapConfirmedHelper(GeoPoint p) {
//
//        Log.i(Constants.TAG, "singleTapConfirmedHelper");
//        //Toast.makeText(this, "singleTapConfirmedHelper", Toast.LENGTH_SHORT).show();
//        return true;
//    }
//
//    GeoPoint mClickedGeoPoint;
//
//    //Function to add points by long pressing on the map
//    @Override
//    public boolean longPressHelper(GeoPoint p) {
//        Log.i(Constants.TAG, "longPressHelper");
//        imgname = "";
//        photo_status = 0;
//        imglist.clear();
//        imglistnew.clear();
//        mClickedGeoPoint = p;
//        String pp = mClickedGeoPoint.toString();
//        Log.i(Constants.TAG, pp);
//        GeoPoint kmlPoint = new GeoPoint(mClickedGeoPoint);
//
//        //result = (EditText) findViewById(R.id.editTextResult);
//        // get prompts.xml view
//        //TextView result = (TextView)findViewById(R.id.textView);
//        //final String[] result = new String[1];
//        LayoutInflater li = LayoutInflater.from(this);
//        promptsViewc = li.inflate(R.layout.dialog_add_point, null);
//        image = promptsViewc.findViewById(R.id.picture);
//        image1 = promptsViewc.findViewById(R.id.picture1);
//        image2 = promptsViewc.findViewById(R.id.picture2);
//        image3 = promptsViewc.findViewById(R.id.picture3);
//        image4 = promptsViewc.findViewById(R.id.picture4);
//        image5 = promptsViewc.findViewById(R.id.picture5);
//        Spinner spinnerp = promptsViewc.findViewById(R.id.spinnerp);
//        ArrayList<String> arrayList = new ArrayList<>();
//        arrayList.add("Select point type");
//        arrayList.add("Junction");
//        arrayList.add("Bridge");
//        arrayList.add("Approach_road");
//        arrayList.add("Culvert");
//        arrayList.add("Construction");
//        arrayList.add("Landmark");
//        arrayList.add("Others");
//        //spinnerp = drawer.findViewById(R.id.spinner);
//        //arrayList.add("5");
//        //arrayList.add("6");
//        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, R.layout.spinner_item, arrayList);
//        arrayAdapter.setDropDownViewResource(R.layout.spinner_item);
//        spinnerp.setAdapter(arrayAdapter);
//        spinnerp.setSelection(0, false);
//
//        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
//                this);
//
//        // set prompts.xml to alertdialog builder
//        alertDialogBuilder.setView(promptsViewc);
//
//        final EditText userInput = promptsViewc
//                .findViewById(R.id.editTextDialogUserInput);
//        camb = promptsViewc.findViewById(R.id.camButton);
//        btn_add_photo = promptsViewc.findViewById(R.id.btn_add_photo);
//        // set dialog message
//        alertDialogBuilder
//                .setTitle("Add Point")
//                .setCancelable(false)
//                .setPositiveButton("OK",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                // get user input and set it to result
//                                // edit text
//
//
//                            }
//                        })
//                .setNegativeButton("Cancel",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                dialog.cancel();
//                            }
//                        });
//
//        // create alert dialog
//        AlertDialog alertDialog = alertDialogBuilder.create();
//        image.setVisibility(View.GONE);
//        // show it
//        alertDialog.show();
//        //To capture photos of the point
//        camb.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Log.i(Constants.TAG, "camera button clicked");
//                if (getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//                    sendTakePictureIntent();
//                }
//            }
//        });
//        btn_add_photo.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Log.i(Constants.TAG, "Add photo button clicked");
//                if (getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//
//                    sendTakePictureIntent();
//                }
//            }
//        });
//        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Boolean wantToCloseDialog = false;
//                pn = userInput.getText().toString();
//
//                sppt = spinnerp.getSelectedItem().toString();
//                if (sppt.equals("Select point type")) {
//                    Toast.makeText(getApplicationContext(), "Please select point type", Toast.LENGTH_SHORT).show();
//                } else {
//                    addToGallery();
//                    addKmlPointP(kmlPoint, sppt, pn, "0", "");
//                    wantToCloseDialog = true;
//                }
//                //Do stuff, possibly set wantToCloseDialog to true then...
//                if (wantToCloseDialog)
//                    alertDialog.dismiss();
//                //else dialog stays open. Make sure you have an obvious way to close the dialog especially if you set cancellable to false.
//            }
//        });
//
//        //menu is hooked on the "Search Destination" button, as it must be hooked somewhere.
//        return true;
//    }
//
//    //To capture photos and store it in local folder in phone memory
//    private void sendTakePictureIntent() {
//        Log.i(Constants.TAG, "sendTakePictureIntent");
//
//        if (checkSelfPermission(Manifest.permission.CAMERA)
//                != PackageManager.PERMISSION_GRANTED) {
//            requestPermissions(new String[]{Manifest.permission.CAMERA},
//                    MY_CAMERA_REQUEST_CODE);
//            return;
//        }
//        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//        cameraIntent.putExtra(MediaStore.EXTRA_FINISH_ON_COMPLETION, true);
//        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
//            //startActivityForResult(cameraIntent, REQUEST_PICTURE_CAPTURE);
//
//            File pictureFile = null;
//            try {
//                pictureFile = getPictureFile();
//            } catch (IOException ex) {
//                Toast.makeText(this,
//                        "Photo file can't be created, please try again",
//                        Toast.LENGTH_SHORT).show();
//                return;
//            }
//            if (pictureFile != null) {
//                Uri photoURI = FileProvider.getUriForFile(this, "com.natpac.myapp.android.fileprovider", pictureFile);
//                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
//                startActivityForResult(cameraIntent, REQUEST_PICTURE_CAPTURE);
//            }
//        }
//    }
//
//    //Rename name of photos to current date and time
//    private File getPictureFile() throws IOException {
//        Log.i(Constants.TAG, "getPictureFile");
//        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
//        String pictureFile = "Getmap_" + timeStamp;
//        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
//        File image = File.createTempFile(pictureFile, ".jpg", storageDir);
//        pictureFilePath = image.getAbsolutePath();
//        Log.i(Constants.TAG, pictureFilePath);
//        return image;
//    }
//
//    //Rename and copy the files to KML folder in the phone memory
//    private void addToGallery() {
//        Log.i(Constants.TAG, "addToGallery");
//        //Intent galleryIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
//        for (int i = 0; i < imglist.size(); i++) {
//            File f = new File(imglist.get(i));
//
//            if (f.exists()) {
//
//                //File file =Utils.getDefaultPathForAndroid(fileName);
//                //File from = new File(Environment.getExternalStorageDirectory().getAbsolutePath()+"/kaic1/imagem.jpg");
//                String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());
//
//                String tmp = "P" + String.valueOf(cp) + "_";
//                File to = Utils.getDefaultPathForAndroid(tmp + timeStamp + "_" + (i + 1) + ".jpg");
//                boolean s = f.renameTo(to);
//                if (s) {
//                    imglistnew.add(tmp + timeStamp + "_" + (i + 1) + ".jpg");
//                    String imgFileName = tmp + timeStamp + "_" + (i + 1) + ".jpg";
//                    imgname = imgname + " " + tmp + timeStamp + "_" + (i + 1) + ".jpg";
//                    Log.i(Constants.TAG, "renameTo success");
//                    String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                    String[] split = filename.split(".kml");
//                    String strFileName1 = split[0];
//
//                    //Upload images to corresponding project folder of the current user
//                    Uri file = Uri.fromFile(new File(to.getPath()));
//                    StorageReference riversRef = mStorageRef.child(uid + "/" + strFileName1 + "/" + imgFileName);
//                    /*
//                    riversRef.putFile(file)
//                            .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                                @Override
//                                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                                    // Get a URL to the uploaded content
//                                    Uri downloadUrl = taskSnapshot.getUploadSessionUri();
//                                    //String FileList=mStorageRef.child(strFileName1).listAll().toString();
//                                    //Log.i(Constants.TAG, FileList);
//                                    Log.i(Constants.TAG, "Image Upload success");
//                                    Log.i(Constants.TAG, downloadUrl.getPath());
//                                }
//                            })
//                            .addOnFailureListener(new OnFailureListener() {
//                                @Override
//                                public void onFailure(@NonNull Exception exception) {
//                                    // Handle unsuccessful uploads
//                                    // ...
//                                    Log.i(Constants.TAG, "Image Upload failed");
//                                }
//                            });
//                     */
//
//                    Bitmap bmp = null;
//                    try {
//                        bmp = MediaStore.Images.Media.getBitmap(getContentResolver(), file);
//                    } catch (IOException e) {
//                        e.printStackTrace();
//                    }
//                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
//                    if (bmp != null) {
//                        bmp.compress(Bitmap.CompressFormat.JPEG, 25, baos);
//                    }
//                    byte[] data = baos.toByteArray();
//                    //uploading the image
//                    UploadTask uploadTask2 = riversRef.putBytes(data);
//                    uploadTask2.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                        @Override
//                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                            // Get a URL to the uploaded content
//                            Uri downloadUrl = taskSnapshot.getUploadSessionUri();
//                            //String FileList=mStorageRef.child(strFileName1).listAll().toString();
//                            //Log.i(Constants.TAG, FileList);
//                            Log.i(Constants.TAG, "Image Upload success");
//                            Log.i(Constants.TAG, downloadUrl.getPath());
//                        }
//                    }).addOnFailureListener(new OnFailureListener() {
//                        @Override
//                        public void onFailure(@NonNull Exception e) {
//                            Log.i(Constants.TAG, "Image Upload failed");
//                        }
//                    });
//
//                }
//
//            } else {
//                imgname = "";
//                Log.i(Constants.TAG, "no image");
//            }
//        }
//        //Uri picUri = Uri.fromFile(f);
//        //galleryIntent.setData(picUri);
//        //this.sendBroadcast(galleryIntent);
//    }
//
//    @Override
//    public void onDrawerSlide(View drawerView, float slideOffset) {
//
//    }
//
//    @Override
//    public void onDrawerOpened(View drawerView) {
//        drawer.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_OPEN);
//    }
//
//    @Override
//    public void onDrawerClosed(View drawerView) {
//
//    }
//
//    @Override
//    public void onDrawerStateChanged(int newState) {
//
//    }
////og code
//    //To open existing KML file using the app
////    class KmlLoadingTask extends AsyncTask<Object, Void, Boolean> {
////        String mUri;
////        boolean mOnCreate;
////        ProgressDialog mPD;
////        String mMessage;
////
////        KmlLoadingTask(String message) {
////            super();
////            mMessage = message;
////
////        }
////
////        @Override
////        protected void onPreExecute() {
////            //setupMap(null);
////            //mapView.getOverlays().clear();
////            mPD = createSpinningDialog(mMessage);
////            mPD.show();
////        }
////
////        @Override
////        protected Boolean doInBackground(Object... params) {
////            mUri = (String) params[0];
////            mOnCreate = (Boolean) params[1];
////            boolean isOverpassRequest = (Boolean) params[2];
////            mKmlDocument = new KmlDocument();
////            boolean ok = false;
////            if (isOverpassRequest) {
////                //mUri contains the query
////                ok = getKMLFromOverpass(mUri);
////            } else if (mUri.startsWith("file:/")) {
////                mUri = mUri.substring("file:/".length());
////                File file = new File(mUri);
////                if (mUri.endsWith(".json"))
////                    ok = mKmlDocument.parseGeoJSON(file);
////                else if (mUri.endsWith(".kmz"))
////                    ok = mKmlDocument.parseKMZFile(file);
////                else //assume KML
////                    ok = mKmlDocument.parseKMLFile(file);
////            } else if (mUri.startsWith("http")) {
////                ok = mKmlDocument.parseKMLUrl(mUri);
////            }
////            return ok;
////        }
////
////        @Override
////        protected void onPostExecute(Boolean ok) {
////            if (mPD != null)
////                mPD.dismiss();
////            if (!ok)
////                Toast.makeText(getApplicationContext(), "Sorry, unable to read " + mUri, Toast.LENGTH_SHORT).show();
////            updateUIWithKml(0);
////
////            if (ok) {
////                //setupMap(null);
////
////                BoundingBox bb = mKmlDocument.mKmlRoot.getBoundingBox();
////                if (bb != null) {
////                    if (!mOnCreate)
////                        setViewOn(bb);
////                    else  //KO in onCreate (osmdroid bug) - Workaround:
////                        setInitialViewOn(bb);
////                }
////            }
////        }
////    }
////og till here
//
//    //aadhi new code
//    class KmlLoadingTask extends AsyncTask<Object, Void, Boolean> {
//        String mUri;
//        boolean mOnCreate;
//        ProgressDialog mPD;
//        String mMessage;
//
//        KmlLoadingTask(String message) {
//            super();
//            mMessage = message;
//        }
//
//        @Override
//        protected void onPreExecute() {
//            mPD = createSpinningDialog(mMessage);
//            mPD.show();
//        }
//
//        @Override
//        protected Boolean doInBackground(Object... params) {
//            mUri = (String) params[0];
//            mOnCreate = (Boolean) params[1];
//            boolean isOverpassRequest = (Boolean) params[2];
//            mKmlDocument = new KmlDocument();
//            boolean ok = false;
//
//            Log.d("KmlLoadingTask", "Starting KML parsing for URI: " + mUri);
//            try {
//                if (isOverpassRequest) {
//                    ok = getKMLFromOverpass(mUri);
//                } else if (mUri.startsWith("file:/")) {
//                    mUri = mUri.substring("file:/".length());
//                    File file = new File(mUri);
//                    Log.d("KmlLoadingTask", "Parsing local file: " + file.getAbsolutePath());
//
//                    if (mUri.endsWith(".json")) {
//                        ok = mKmlDocument.parseGeoJSON(file);
//                    } else if (mUri.endsWith(".kmz")) {
//                        ok = mKmlDocument.parseKMZFile(file);
//                    } else {
//                        ok = mKmlDocument.parseKMLFile(file);
//                    }
//                } else if (mUri.startsWith("http")) {
//                    ok = mKmlDocument.parseKMLUrl(mUri);
//                }
//            } catch (Exception e) {
//                Log.e("KmlLoadingTask", "Error parsing KML file", e);
//            }
//
//            Log.d("KmlLoadingTask", "KML parsing result: " + ok);
//            return ok;
//        }
//
//        @Override
//        protected void onPostExecute(Boolean ok) {
//            if (mPD != null)
//                mPD.dismiss();
//
//            if (!ok)
//                Toast.makeText(getApplicationContext(), "Sorry, unable to read " + mUri, Toast.LENGTH_SHORT).show();
////og commented
////            updateUIWithKml(0);
//
//            //aadhi new
//            if (downloadedFileNames != null)
//                updateUIWithKmlGlobal(0);
//            else
//                updateUIWithKml(0);
//
//            if (ok) {
//                BoundingBox bb = mKmlDocument.mKmlRoot.getBoundingBox();
//                if (bb != null) {
//                    if (!mOnCreate)
//                        setViewOn(bb);
//                    else
//                        setInitialViewOn(bb);
//                }
//            }
//        }
//    }
//
//    //new code till here
//
//
//    void openFile(String uri, boolean onCreate, boolean isOverpassRequest) {
//        Toast.makeText(this, "Loading " + uri, Toast.LENGTH_SHORT).show();
//        new KmlLoadingTask(getString(R.string.loading) + " " + uri).execute(uri, onCreate, isOverpassRequest);
//    }
//
//
//    /**
//     * save fileName locally, as KML or GeoJSON depending on the extension
//     */
//    void saveFile(String fileName, int st) {
//        boolean result, Gresult;
///*
//        File dir_ = new File(this.getFilesDir(), fileName);
//        Boolean b=dir_.mkdirs();
//        if(b)
//        {
//            Toast.makeText(this, fileName + " folder created", Toast.LENGTH_SHORT).show();
//            Log.i(Constants.TAG, " folder created");
//        }
//
// */
//
//        File file = Utils.getDefaultPathForAndroid(fileName);
//        //File Gfile =Utils.getDefaultPathForAndroid("globaltrack.kml");
//        Log.i(Constants.TAG, fileName);
//        if (st == 1) {
//            //Gresult = mKmlDocument.saveAsKML(Gfile);
//            if (fileName.endsWith(".json"))
//                result = mKmlDocument.saveAsGeoJSON(file);
//            else
//                result = mKmlDocument.saveAsKML(file);
//            if (result) {
//                Toast.makeText(this, fileName + " updated", Toast.LENGTH_SHORT).show();
//
//
//                //To upload KML file to corresponding project folder in the cloud server
//                uploadKMLToServer(file, fileName);
//
//            }
//        } else {
//            if (fileName.equals("null")) {
//                Toast.makeText(this, "Unable to load\nEnter valid project name.. " + fileName, Toast.LENGTH_SHORT).show();
//            } else {
//
//
//                String sf = file.toString();
//                Log.i(Constants.TAG, sf);
//                //To check whether the file name is already exist or not. If file exists, confirm user to replace the file. Otherwise user have to enter another name.
//                if (file.exists() && stsave == 0) {
//
//                    Toast.makeText(this, "Project name: " + fileName + " already exists\nProject not created.. ", Toast.LENGTH_SHORT).show();
//                    new AlertDialog.Builder(Home.this)
//                            .setTitle("Project name already exists!")
//                            .setCancelable(false)
//                            .setMessage("Project name: " + fileName + " already exists..\nDo you want to replace the file?")
//                            .setPositiveButton("YES", new
//                                    DialogInterface.OnClickListener() {
//                                        @Override
//                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                            //TextView trackTxt = (TextView)findViewById(R.id.textViewt);
//                                            //String trackname=trackTxt.getText().toString();
//
//                                            stsave = 1;
//                                            saveFile(fileName, 0);
//                                            createExcelSheet();
//                                            SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                                            prefs.edit().putString("KML_LOCAL_FILE", fileName).apply();
//                                            //startActivity( new Intent(Settings. ACTION_LOCATION_SOURCE_SETTINGS )) ;
//                                            //le[0] =true;
//                                        }
//                                    })
//
//                            .setNegativeButton("NO", new
//                                    DialogInterface.OnClickListener() {
//                                        @Override
//                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
//                                            Toast.makeText(Home.this, "Enter new project name..", Toast.LENGTH_SHORT).show();
//                                            openLocalFileDialog(false);
//                                        }
//                                    })
//                            .show();
//                    //Toast.makeText(this, fileName + " not saved!!", Toast.LENGTH_SHORT).show();
//                } else {
//                    stsave = 0;
//                    //Gresult = mKmlDocument.saveAsKML(Gfile);
//                    if (fileName.endsWith(".json"))
//                        result = mKmlDocument.saveAsGeoJSON(file);
//                    else
//                        result = mKmlDocument.saveAsKML(file);
//                    if (result) {
//                        Toast.makeText(this, fileName + " created", Toast.LENGTH_SHORT).show();
//                        getSupportActionBar().setSubtitle(fileName);
//                        alertDialogst.dismiss();
//                        createExcelSheet();
//                        String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                        String[] split = filename.split(".kml");
//                        String strFileName1 = split[0];
//
//                        //Upload KML file to corresponding project folder in the cloud server
//                        uploadKMLToServer(file, fileName);
//
//
//                    } else
//                        Toast.makeText(this, "Unable to save\nEnter valid file name.. " + fileName, Toast.LENGTH_SHORT).show();
//                }
//            }
//        }
//    }
//
//    // To set up OSM map initially
//    private void setupMap(Bundle savedInstanceState) {
//        Log.i(Constants.TAG, "setupMap");
//        //ctx = activity!!.applicationContext
//        //Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
//        //Configuration.getInstance().setUserAgentValue(BuildConfig.APPLICATION_ID);
//
//        ctx = getApplicationContext();
//        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
//
//
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        //setContentView(R.layout.activity_home);
//
//        //mapView = (MapView) findViewById(R.id.mapview);
//        mapView.setUseDataConnection(true);
//        //acbar = (MapView) findViewById(R.id.);
//        //setContentView(mapView); //displaying the MapView
//
//
//        //mapView.getController().setCenter(ONCATIVO);
//        //mapView.setUseDataConnection(false); //keeps the mapView from loading online tiles using network connection.
//        mapView.setTileSource(TileSourceFactory.MAPNIK);
//        mapView.setMultiTouchControls(true);
//        mapView.setClickable(true);
//        mapView.setBuiltInZoomControls(true);
//        mapView.getController().setZoom(16); //set initial zoom-level, depends on your need
//        //MyLocationNewOverlay oMapLocationOverlay = new MyLocationNewOverlay((IMyLocationProvider) getApplicationContext(), mapView);
//        //mapView.getOverlays().add(oMapLocationOverlay);
//        //oMapLocationOverlay.enableFollowLocation();
//        //oMapLocationOverlay.enableMyLocation();
//        //oMapLocationOverlay.enableFollowLocation();
//        //MyLocationNewOverlay mLocationOverlay;
//        mapView.setTilesScaledToDpi(true);
//        //mapView.getZoomController().setVisibility(CustomZoomButtonsController.Visibility.SHOW_AND_FADEOUT);
//        mapView.setMultiTouchControls(true);
//        mapView.setMinZoomLevel(1.0);
//        mapView.setMaxZoomLevel(19.0);
//        mapView.setVerticalMapRepetitionEnabled(false);
//        mapView.setScrollableAreaLimitLatitude(TileSystem.MaxLatitude, -TileSystem.MaxLatitude, 0/*map.getHeight()/2*/);
//        //Toast.makeText(this, "H="+map.getHeight(), Toast.LENGTH_LONG).show();
//        ScaleBarOverlay myScaleBarOverlay = new ScaleBarOverlay(mapView);
//        mapView.getOverlays().add(myScaleBarOverlay);
//
//
//        //mSensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
//        //mOrientation = mSensorManager.getDefaultSensor(Sensor.TYPE_ORIENTATION);
//
//        //map prefs:
//        //mapController.setZoom((double)prefs.getFloat("MAP_ZOOM_LEVEL_F", 10));
//        //mapController.setCenter(new GeoPoint((double) prefs.getFloat("MAP_CENTER_LAT", 8.522616f),
//        //       (double)prefs.getFloat("MAP_CENTER_LON", 76.910223f)));
//
//        //myLocationOverlay = new DirectedLocationOverlay(this);
//        //mapView.getOverlays().add(myLocationOverlay);
//
//
//        //mLocationOverlay = new MyLocationNewOverlay(new GpsMyLocationProvider(ctx), mapView);
//        //this.mLocationOverlay.enableMyLocation();
//        //mLocationOverlay.enableFollowLocation();
//        //mLocationOverlay.setPersonIcon(BitmapFactory.decodeResource(resources, com.app.base.R.drawable.ic_menu_compass));
//        //mapView.getOverlays().add(this.mLocationOverlay);
//
//        //mLocationOverlay.runOnFirstFix();
//        //      mapView.getOverlays().clear();
//        //mapView.getOverlays().add(mLocationOverlay);
//        //mapView.getController().animateTo(mLocationOverlay.getMyLocation());
//        IMapController mapController = mapView.getController();
//
//        //To use MapEventsReceiver methods, we add a MapEventsOverlay:
//        MapEventsOverlay overlay = new MapEventsOverlay(this);
//        mapView.getOverlays().add(overlay);
//
//
//        myLocationOverlay = new DirectedLocationOverlay(this);
//        mapView.getOverlays().add(myLocationOverlay);
//
//        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
//        if (savedInstanceState == null) {
//            Location location = null;
//            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
//                location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
//                if (location == null)
//                    location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
//            }
//            if (location != null) {
//                //location known:
//                Log.i(Constants.TAG, "location != null");
//                float lat1 = (float) location.getLatitude();
//                float lon1 = (float) location.getLongitude();
//                GeoPoint startloc = new GeoPoint(location.getLatitude(), location.getLongitude());
//                mapController.setZoom((double) prefs.getFloat("MAP_ZOOM_LEVEL_F", 16));
//                mapController.setCenter(new GeoPoint((double) prefs.getFloat("MAP_CENTER_LAT", lat1),
//                        (double) prefs.getFloat("MAP_CENTER_LON", lon1)));
//
//
//                mapView.getController().animateTo(startloc);
//
//                onLocationChanged(location);
//            } else {
//                //no location known: hide myLocationOverlay
//                myLocationOverlay.setEnabled(false);
//                locationEnabled();
//            }
//            startPoint = null;
//            destinationPoint = null;
//            viaPoints = new ArrayList<GeoPoint>();
//        } else {
//            myLocationOverlay.setLocation(savedInstanceState.getParcelable("location"));
//            //TODO: restore other aspects of myLocationOverlay...
//            startPoint = savedInstanceState.getParcelable("start");
//            destinationPoint = savedInstanceState.getParcelable("destination");
//            viaPoints = savedInstanceState.getParcelableArrayList("viapoints");
//        }
//        //);
//        //GpsMyLocationProvider mGpsMyLocationProvider = null;
//        //mLocationOverlay = MyLocationNewOverlay(mGpsMyLocationProvider, mapView);
//        CompassOverlay compassOverlay = new CompassOverlay(ctx, mapView);
//        compassOverlay.enableCompass();
//        mapView.getOverlays().add(compassOverlay);
//
//
//        //to add data from KML file to the map using URL of KML file
//        //KmlDocument kmlDocument = new KmlDocument();
//        //kmlDocument.parseKMLUrl("http://mapsengine.google.com/map/kml?forcekml=1&mid=z6IJfj90QEd4.kUUY9FoHFRdE");
//        //FolderOverlay kmlOverlay = (FolderOverlay)kmlDocument.mKmlRoot.buildOverlay(mapView, null, null, kmlDocument);
//        //mapView.getOverlays().add(kmlOverlay);
//        //mapView.invalidate();
//
//
//        //to add data from KML file to the map using local KML file in the folder
//        /*
//        try (InputStream fileStream = getAssets().open("ParisTour.kml")) {
//            KmlDocument kmlDocument = new KmlDocument();
//            boolean isOk = kmlDocument.parseKMLStream(fileStream, null);
//            Log.e(Constants.TAG, "onCreate: file ok");
//            if (!isOk) {
//                Log.e(Constants.TAG, "onCreate: parsing Failed, is this a valid KML?");
//            } else {
//                Log.e(Constants.TAG, "onCreate: map is ok");
//                FolderOverlay kmlOverlay = (FolderOverlay) kmlDocument.mKmlRoot.buildOverlay(mapView, null, null, kmlDocument);
//                mapView.getOverlays().add(kmlOverlay);
//                //BoundingBox bb = kmlDocument.mKmlRoot.getBoundingBox();
//                //mapView.zoomToBoundingBox(bb, true);
//                mapView.invalidate();
//            }
//
//        } catch (IOException e) {
//            Log.e(Constants.TAG, "onCreate: Error reading KMZ file", e);
//        }
//
//         */
//
//        //GeoPoint center = new GeoPoint(-5.1251,-38.3640);
//        //mc.animateTo(center);
//
//        //Marker marker = new Marker(mapView);
//        //marker.setPosition(mLocationOverlay.getMyLocation());
//        //marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
//        //marker.setIcon(getResources().getDrawable(R.drawable.person));
//        //mapView.getOverlays().clear();
//        //mapView.getOverlays().add(marker);
//        //mapView.invalidate();
//        //marker.setTitle("You are here!!!");
//
//        //addMarker(mLocationOverlay.getMyLocation());
//
//
//        mapView.setMapListener(new DelayedMapListener(new MapListener() {
//            public boolean onZoom(final ZoomEvent e) {
//                Log.i(Constants.TAG, "onZoom");
//                //MapView mapView = (MapView) findViewById(R.id.mapview);
//                //mLocationOverlay.disableFollowLocation();
//                //String latitudeStr = "" + mapView.getMapCenter().getLatitude();
//                //String longitudeStr = "" + mapView.getMapCenter().getLongitude();
//
//                //String latitudeFormattedStr = latitudeStr.substring(0, Math.min(latitudeStr.length(), 7));
//                //String longitudeFormattedStr = longitudeStr.substring(0, Math.min(longitudeStr.length(), 7));
//
//                //Log.i("zoom", "" + mapView.getMapCenter().getLatitude() + ", " + mapView.getMapCenter().getLongitude());
//                //TextView latLongTv = (TextView) findViewById(R.id.textView);
//                //latLongTv.setText("" + latitudeFormattedStr + ", " + longitudeFormattedStr);
//                return true;
//            }
//
//            public boolean onScroll(final ScrollEvent e) {
//                Log.i(Constants.TAG, "onScroll");
//                //MapView mapView = (MapView) findViewById(R.id.mapview);
//                //mLocationOverlay.disableFollowLocation();
//                //String latitudeStr = "" + mapView.getMapCenter().getLatitude();
//                //String longitudeStr = "" + mapView.getMapCenter().getLongitude();
//
//                //String latitudeFormattedStr = latitudeStr.substring(0, Math.min(latitudeStr.length(), 7));
//                //String longitudeFormattedStr = longitudeStr.substring(0, Math.min(longitudeStr.length(), 7));
//
//                //Log.i("scroll", "" + mapView.getMapCenter().getLatitude() + ", " + mapView.getMapCenter().getLongitude());
//                //TextView latLongTv = (TextView) findViewById(R.id.textView);
//                //latLongTv.setText("" + latitudeFormattedStr + ", " + longitudeFormattedStr);
//                return true;
//            }
//        }, 1000));
//    }
///*
//    public void getRoadAsync() {
//        Log.i(Constants.TAG, "getRoadAsync");
//        //mRoads = null;
//        GeoPoint roadStartPoint = null;
//        if (this.mLocationOverlay.isEnabled() && this.mLocationOverlay.getMyLocation() != null) {
//            Log.i(Constants.TAG, "roadStartPoint: MyLocation");
//            //use my current location as itinerary start point:
//            roadStartPoint = mLocationOverlay.getMyLocation();
//        }
//        else{
//            Log.i(Constants.TAG, "startPoint");
//            roadStartPoint = startPoint;
//        }
//        Log.i(Constants.TAG, String.valueOf(roadStartPoint));
//        ArrayList<GeoPoint> waypoints = new ArrayList<GeoPoint>(2);
//        //waypoints.add(currenLocation);
//        //waypoints.add(startPoint);
//        waypoints.add(roadStartPoint);
//        //add intermediate via points:
////        for (GeoPoint p:viaPoints){
////            waypoints.add(p);
////        }
//        waypoints.add(destinationPoint);
//        //new UpdateRoadTask().execute(waypoints);
//
//
//        Polyline line = new Polyline(mapView);
//        line.setTitle("Route");
//        line.setSubDescription(Polyline.class.getCanonicalName());
//        line.setWidth(20f);
//        line.setPoints(waypoints);
//        Log.i(Constants.TAG, "back to getRoadAsync");
//        mapView.getOverlayManager().add(line);
//        mapView.invalidate();
//        if(line!=null) {
//            Log.i(Constants.TAG, "roadPolyline!=null");
//            KmlDocument kmlDocument1 = new KmlDocument();
//            kmlDocument1.mKmlRoot.addOverlay(line, kmlDocument1);
//            File localFile = kmlDocument1.getDefaultPathForAndroid("GetMaP_route.kml");
//            kmlDocument1.saveAsKML(localFile);
//            Log.i(Constants.TAG, "saved GetMaP_route");
//        }
//        else{
//            Log.i(Constants.TAG, "not saved GetMaP_route");
//        }
//    }
//    */
//
//    public void addMarker(GeoPoint center) {
//        Marker marker = new Marker(mapView);
//        marker.setPosition(center);
//        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
//        marker.setIcon(getResources().getDrawable(R.drawable.person));
//        //mapView.getOverlays().clear();
//        mapView.getOverlays().add(marker);
//        mapView.invalidate();
//        Log.i(Constants.TAG, "marker added");
//        //marker.setTitle("You are here!!!");
//        //KmlDocument kmlDocument = new KmlDocument();
//        //kmlDocument.mKmlRoot.addOverlay(marker, kmlDocument);
//        //File localFile = kmlDocument.getDefaultPathForAndroid("GetMaP_marker.kml");
//        //kmlDocument.saveAsKML(localFile);
//        //Log.i(Constants.TAG, "marker file saved");
//    }
//
//    void downloadExcelFromServer(File localExcFile, String s) {
//        try {
//            String uid1 = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//            firebaseStorage = FirebaseStorage.getInstance();
//            StorageReference storageExcRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid1).child(s).child(s + "_excel.xls");
//            storageExcRef.getFile(localExcFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
//                @Override
//                public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
//                    Log.e(Constants.TAG, "excel file downloaded " + localExcFile.toString());
//
//                    double bytes = taskSnapshot.getTotalByteCount();
//                    Log.i(Constants.TAG, "Excel downloaded Size " + String.valueOf(bytes));
//
//                    Toast.makeText(Home.this, "Excel file downloaded " + localExcFile.toString(), Toast.LENGTH_LONG).show();
//                    try {
//                        loadExcelDatafromFile(localExcFile, s);
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                }
//            }).addOnFailureListener(new OnFailureListener() {
//                @Override
//                public void onFailure(@NonNull Exception exception) {
//                    Log.e(Constants.TAG, "unable to download excel file " + exception.toString());
//                    Toast.makeText(Home.this, "unable to download excel file ", Toast.LENGTH_LONG).show();
//
//                }
//            });
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
//
//    void uploadExcelWorkbook() {
//        if (workbook != null) {
//            try {
//                if (workbook.getNumberOfSheets() > 0) {
//                    //Log.i(Constants.TAG, "KML File Exists in Phone Memory");
//                    workbook.write();
//                    workbook.close();
//                    workbook = null;
//                    String[] split = filename.split(".kml");
//                    String strFileName1 = split[0];
//                    String csvFile = strFileName1 + "_excel.xls";
//                    Uri file = Uri.fromFile(new File(Utils.getDefaultPathForAndroid("") + "/" + csvFile));
//                    String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                    java.io.File excelFile = new java.io.File(Utils.getDefaultPathForAndroid("") + "/" + csvFile);
//
//                    StorageReference riversRef = mStorageRef.child(uid + "/" + strFileName1 + "/" + csvFile);
//
//                    riversRef.putFile(file)
//                            .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                                @Override
//                                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                                    // Get a URL to the uploaded content
//                                    double bytes = taskSnapshot.getTotalByteCount();
//                                    Log.i(Constants.TAG, "Excel Upload Size " + String.valueOf(bytes));
//
//                                    Uri downloadUrl = taskSnapshot.getUploadSessionUri();
//                                    Log.i(Constants.TAG, csvFile + " Excel Upload success");
//                                    Log.i(Constants.TAG, downloadUrl.getPath());
//                                    // san for excel save
////                                    if (excelFile.exists()){
////                                        loadExcelDatafromFile(excelFile,strFileName1);
////                                    }
//
//                                }
//                            })
//                            .addOnFailureListener(new OnFailureListener() {
//                                @Override
//                                public void onFailure(@NonNull Exception exception) {
//                                    // Handle unsuccessful uploads
//                                    // ...
//                                    Log.i(Constants.TAG, "Excel Upload failed");
//                                }
//                            });
//
//
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            } catch (WriteException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    //aadhi og
//    //To update map with tracks and points after opening the project
//    void updateUIWithKml(int stst) {
//        Log.i(Constants.TAG, filename);
//        Log.i(Constants.TAG, "updateUIWithKml");
//        if (mKmlOverlay != null) {
//            Log.i(Constants.TAG, "mKmlOverlay != null");
//            mKmlOverlay.closeAllInfoWindows();
//            mapView.getOverlays().remove(mKmlOverlay);
//        }
//        mKmlOverlay = (FolderOverlay) mKmlDocument.mKmlRoot.buildOverlay(mapView, buildDefaultStyle(stst), null, mKmlDocument);
//        mapView.getOverlays().add(mKmlOverlay);
//        if (stst == 0) {
//            //SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//            //String currentDateandTime = sdf.format(new Date());
//            mc = 0;
//            ArrayList<KmlFeature> featureList = mKmlDocument.mKmlRoot.mItems;
//            for (KmlFeature documentFeature : featureList) {
//                if (documentFeature instanceof KmlPlacemark) {
//                    KmlPlacemark placemark = (KmlPlacemark) documentFeature;
//                    KmlGeometry geometry = placemark.mGeometry;
//                    GeoPoint latLng = new GeoPoint(geometry.mCoordinates.get(0));
//                    Double lt = latLng.getLatitude();
//                    Double lng = latLng.getLongitude();
//                    //String ppid=placemark.mId;
//                    //Log.i(Constants.TAG,ppid);
//                    String pname = placemark.mName;
//                    String pdes = placemark.mDescription;
//                    //Log.i(Constants.TAG, pdes);
//
//                    String[] split = pdes.split("\\n");
//                    String strFileName1 = split[0];
//                    String[] split2 = strFileName1.split(":");
//                    String strFileNameT = split2[0];
//                    Log.i(Constants.TAG, strFileNameT);
//                    Marker marker = new Marker(mapView);
//                    marker.setPosition(latLng);
//                    marker.setAnchor(0.5f, 0.5f);
//                    marker.setId(pname);
//                    //marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                    CustomInfoWindow myCustomInfoWindow = new CustomInfoWindow(mapView);
//                    marker.setInfoWindow(myCustomInfoWindow);
//                    //To set up point details as markers with table in the dialog box
//                    if (strFileNameT.equals("Type")) {
//                        pidList.add(pname);
//                        Log.i(Constants.TAG, "pidList:" + pidList.size());
//                        String[] spname = pname.split(" ");
//                        String pid = spname[1];
//                        Log.i(Constants.TAG, pid);
//                        placemark.mId = pid;
//                        mc = Integer.parseInt(pid);
//                        String strFileNametype = split2[1];
//                        Log.i(Constants.TAG, strFileNametype);
//                        switch (strFileNametype.trim()) {
//                            case "Junction":
//                                marker.setIcon(getResources().getDrawable(R.drawable.marker_jn));
//                                break;
//                            case "Bridge":
//                                marker.setIcon(getResources().getDrawable(R.drawable.bridge_icon1));
//                                break;
//                            case "Approach_road":
//                                marker.setIcon(getResources().getDrawable(R.drawable.approad));
//                                break;
//                            case "Culvert":
//                                marker.setIcon(getResources().getDrawable(R.drawable.culverticon));
//                                break;
//                            case "Construction":
//                                marker.setIcon(getResources().getDrawable(R.drawable.constructionicon));
//                                break;
//                            default:
//                                marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                                break;
//                        }
//                        String strFileName2 = split[1];
//                        String[] split3 = strFileName2.split(":");
//                        String strFileName12 = split3[1];
//                        String currentDateandTime = split[2];
//                        Log.i(Constants.TAG, strFileName1);
//                        Log.i(Constants.TAG, strFileName2);
//                        Log.i(Constants.TAG, strFileName12);
//                        String[] splitn = strFileName12.split(" ");
//                        int index = splitn.length;
//                        String finalImgnametemp = "";
//                        List<String> imglisttmp = new ArrayList<String>();
//                        for (int i = 0; i < index; i++) {
//                            if (splitn[i].endsWith(".jpg")) {
//                                imglisttmp.add(splitn[i]);
//                                Log.i(Constants.TAG, splitn[i]);
//                            }
//                        }
//                        String finalImgnametemp1 = finalImgnametemp;
//                        int finalPhoto_status = imglisttmp.size();
//                        List<String> finalImglist = new ArrayList<String>(imglisttmp);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick point");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView p_title = promptsView.findViewById(R.id.p_title);
//                                TextView p_description = promptsView.findViewById(R.id.p_description);
//                                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                ImageView viewimage = promptsView.findViewById(R.id.view_picture);
//                                ImageView viewimage1 = promptsView.findViewById(R.id.picture1);
//                                ImageView viewimage2 = promptsView.findViewById(R.id.picture2);
//                                ImageView viewimage3 = promptsView.findViewById(R.id.picture3);
//                                ImageView viewimage4 = promptsView.findViewById(R.id.picture4);
//                                ImageView viewimage5 = promptsView.findViewById(R.id.picture5);
//                                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                                Button buttonedit = promptsView.findViewById(R.id.buttonedit);
//                                buttondel.setVisibility(View.VISIBLE);
//                                buttonedit.setVisibility(View.VISIBLE);
//                                //File imgFile = new  File("/storage/emulated/0/kml/" + finalImgnametemp1);
//                                //if((!finalImgnametemp1.equals(""))&& (imgFile.getPath().endsWith(".jpg"))) {
//                                //    viewimage.setVisibility(View.VISIBLE);
//                                //   viewimage.setImageURI(Uri.fromFile(imgFile));
//                                //}else {
//                                //    viewimage.setVisibility(View.GONE);
//                                //}
//                                //To display corresponding photos of the point
//                                if (finalPhoto_status == 1) {
//                                    viewimage.setVisibility(View.VISIBLE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage.setImageURI(Uri.fromFile(imgFile0));
//                                    viewimage1.setVisibility(View.GONE);
//                                    viewimage2.setVisibility(View.GONE);
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 2) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//
//                                } else if (finalPhoto_status == 3) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 4) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                                    viewimage4.setVisibility(View.VISIBLE);
//                                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                                    //viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 5) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                                    viewimage4.setVisibility(View.VISIBLE);
//                                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                                    File imgFile4 = Utils.getDefaultPathForAndroid(finalImglist.get(4));
//                                    viewimage5.setVisibility(View.VISIBLE);
//                                    viewimage5.setImageURI(Uri.fromFile(imgFile4));
//                                    //btn_add_photo.setVisibility(View.GONE);
//                                } else {
//                                    viewimage.setVisibility(View.GONE);
//                                    viewimage1.setVisibility(View.GONE);
//                                    viewimage2.setVisibility(View.GONE);
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//
//                                }
//
//                                //To display the photos in full screen with next and previous buttons.
//                                viewimage.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                nxt.hide();
//                                                prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(0))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//                                            }
//                                        });
//                                viewimage1.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 0;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage1 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage1.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(0))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage2.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 1;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage2 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage2.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(1))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage3.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 2;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage3 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage3.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(2))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage4.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 3;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage4 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage4.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(3))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage5.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 4;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage5 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage5.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(4))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//
//                                Log.i(Constants.TAG, finalImgnametemp1);
//                                //To display the details of point as table in the alert dialog
//                                p_title.setText(pname);
//                                p_desc.setText(strFileName12);
//                                p_ptype.setText(strFileNametype);
//                                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                p_subdescription.setText(currentDateandTime);
//                                p_table.setVisibility(View.VISIBLE);
//                                rid_table.setVisibility(View.GONE);
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog to display details of the point
//                                AlertDialog alertDialogMain = alertDialogBuilder.create();
//
//                                //To delete point details after opening the file
//                                buttondel.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete button clicked");
//                                                Log.i(Constants.TAG, placemark.mId);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete Marker?")
//                                                        .setMessage("Do you want to delete this point?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        for (int i = 0; i < finalImglist.size(); i++) {
//                                                                            //To delete corresponding images from the cloud server and phone memory
//                                                                            FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//                                                                            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                                                                            String flname = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "");
//                                                                            String[] splitnew = flname.split(".kml");
//                                                                            String strFileNamenew = splitnew[0];
//                                                                            StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid).child(strFileNamenew).child(finalImglist.get(i));
//                                                                            File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(i));
//                                                                            if (imgFile0.exists()) {
//                                                                                if (imgFile0.delete()) {
//                                                                                    Log.d(Constants.TAG, "image file Deleted :" + imgFile0.getPath());
//                                                                                } else {
//                                                                                    Log.d(Constants.TAG, "image file not Deleted :" + imgFile0.getPath());
//                                                                                }
//                                                                            }
//                                                                            storageImgRef.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                                                                @Override
//                                                                                public void onSuccess(Void aVoid) {
//                                                                                    // File deleted successfully
//                                                                                    Log.d(Constants.TAG, "onSuccess: deleted image file" + storageImgRef.getPath());
//                                                                                }
//                                                                            }).addOnFailureListener(new OnFailureListener() {
//                                                                                @Override
//                                                                                public void onFailure(@NonNull Exception exception) {
//                                                                                    // Uh-oh, an error occurred!
//                                                                                    Log.d(Constants.TAG, "onFailure: did not delete image file" + storageImgRef.getPath());
//                                                                                }
//                                                                            });
//                                                                        }
//                                                                       /* Log.i(Constants.TAG, String.valueOf(mapView.getOverlays().size()));
//                                                                        for(int i=0;i<mapView.getOverlays().size();i++){
//                                                                            Overlay overlay=mapView.getOverlays().get(i);
//                                                                            if(overlay instanceof Marker){
//                                                                                if(((Marker) overlay).getId().equals(placemark.mId))
//                                                                                mapView.getOverlays().remove(overlay);
//                                                                            }
//                                                                        }
//
//                                                                        */
//
//                                                                        //Delete corresponding row from Excel worksheet
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            if (eachPoint.mId.equals(placemark.mId)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mId);
//                                                                                Log.i(Constants.TAG, placemark.mId);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "ID: " + placemark.mId + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                if (sheet1 != null) {
//                                                                                    int cr = sheet1.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet1.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals("P " + placemark.mId)) {
//                                                                                                sheet1.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!pidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "pidList:" + pidList.size());
//                                                                                                    if (pidList.contains("P " + placemark.mId)) {
//                                                                                                        --crsh1;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//                                                                                Log.i(Constants.TAG, "open crsh1: " + crsh1);
//                                                                                mapView.invalidate();
//
//                                                                                alertDialogMain.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit point details
//                                buttonedit.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit button clicked");
//                                                Log.i(Constants.TAG, placemark.mId);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Edit Details?")
//                                                        .setMessage("Do you want to edit this point?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        LayoutInflater li = LayoutInflater.from(Home.this);
//                                                                        promptsViewc = li.inflate(R.layout.dialog_add_point, null);
//                                                        /*image=promptsViewc.findViewById(R.id.picture);
//                                                        image1=promptsViewc.findViewById(R.id.picture1);
//                                                        image2=promptsViewc.findViewById(R.id.picture2);
//                                                        image3=promptsViewc.findViewById(R.id.picture3);
//                                                        image4=promptsViewc.findViewById(R.id.picture4);
//                                                        image5=promptsViewc.findViewById(R.id.picture5);
//
//                                                         */
//                                                                        Spinner spinnerp = promptsViewc.findViewById(R.id.spinnerp);
//                                                                        ArrayList<String> arrayList = new ArrayList<>();
//                                                                        arrayList.add(strFileNametype);
//                                                                        arrayList.add("Junction");
//                                                                        arrayList.add("Bridge");
//                                                                        arrayList.add("Approach_road");
//                                                                        arrayList.add("Culvert");
//                                                                        arrayList.add("Construction");
//                                                                        arrayList.add("Landmark");
//                                                                        arrayList.add("Others");
//                                                                        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, R.layout.spinner_item, arrayList);
//                                                                        arrayAdapter.setDropDownViewResource(R.layout.spinner_item);
//                                                                        spinnerp.setAdapter(arrayAdapter);
//                                                                        spinnerp.setSelection(0, false);
//
//                                                                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//
//                                                                        // set prompts.xml to alertdialog builder
//                                                                        alertDialogBuilder.setView(promptsViewc);
//
//                                                                        final EditText userInput = promptsViewc
//                                                                                .findViewById(R.id.editTextDialogUserInput);
//                                                                        String[] splitdes;
//                                                                        String destext, imgnames;
//                                                                        if (strFileName12.contains("Photo-")) {
//
//                                                                            splitdes = strFileName12.split("Photo-");
//
//                                                                            destext = splitdes[0];
//                                                                            imgnames = splitdes[1];
//
//                                                                        } else {
//                                                                            destext = strFileName12;
//                                                                            imgnames = "";
//                                                                        }
//                                                                        userInput.setText(destext.trim());
//
//                                                                        camb = promptsViewc.findViewById(R.id.camButton);
//                                                                        camb.hide();
//                                                                        //btn_add_photo=promptsViewc.findViewById(R.id.btn_add_photo);
//                                                                        // set dialog message
//                                                                        alertDialogBuilder
//                                                                                .setTitle("Edit Point")
//                                                                                .setCancelable(false)
//                                                                                .setPositiveButton("UPDATE",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                // get user input and set it to result
//                                                                                                // edit text
//
//
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("Cancel",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilder.create();
//                                                                        //image.setVisibility(View.GONE);
//                                                                        // show it
//                                                                        alertDialog.show();
//                                                                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//                                                                            @Override
//                                                                            public void onClick(View v) {
//                                                                                Log.i(Constants.TAG, "UPDATE");
//                                                                                //imgname = "";
//                                                                                photo_status = 0;
//                                                                                imglist.clear();
//                                                                                imglistnew.clear();
//                                                                                Log.i(Constants.TAG, imgnames.trim());
//                                                                                if (imgnames.trim().contains(" ")) {
//                                                                                    String[] imglistsplit = imgnames.split(" ");
//                                                                                    for (int i = 0; i < imglistsplit.length; i++) {
//                                                                                        Log.i(Constants.TAG, String.valueOf(imglistsplit.length));
//                                                                                        if (imglistsplit[i].contains(".jpg")) {
//                                                                                            imglistnew.add(imglistsplit[i]);
//                                                                                            ++photo_status;
//                                                                                        }
//                                                                                    }
//                                                                                } else if (!imgnames.trim().isEmpty()) {
//                                                                                    imglistnew.add(imgnames.trim());
//                                                                                    ++photo_status;
//                                                                                }
//                                                                                Boolean wantToCloseDialog = false;
//                                                                                pnnew = userInput.getText().toString();
//                                                                                if (!imgnames.isEmpty())
//                                                                                    pnnew = pnnew + " Photo-" + imgnames;
//                                                                                else
//                                                                                    pnnew = pnnew + imgnames;
//                                                                                spptnew = spinnerp.getSelectedItem().toString();
//                                                                                if (sppt.equals("Select point type")) {
//                                                                                    Toast.makeText(getApplicationContext(), "Please select point type", Toast.LENGTH_SHORT).show();
//                                                                                } else {
//                                                                                    //addToGallery();
//
//                                                                                    imgname = "";
//                                                                                    if (sheet1 != null) {
//                                                                                        int cr = sheet1.getRows();
//                                                                                        Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//                                                                                        for (int j = 1; j < cr; j++) {
//                                                                                            Cell[] cells = sheet1.getRow(j);
//                                                                                            if (cells.length > 0) {
//                                                                                                if (cells[0].getContents().equals("P " + placemark.mId)) {
//                                                                                                    sheet1.removeRow(j);
//                                                                                                    //break;
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//
//                                                                                    for (int z = 0; z < listdata.size(); z++) {
//                                                                                        if (listdata.get(z).getpid().equals("P " + placemark.mId)) {
//                                                                                            listdata.remove(z);
//                                                                                            break;
//                                                                                        }
//                                                                                    }
//
//                                                                                    addKmlPointP(latLng, spptnew, pnnew, "P " + placemark.mId, currentDateandTime);
//
//
//                                                                                    ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                    for (KmlFeature eachPoint : pointList) {
//                                                                                        if (eachPoint.mId.equals(placemark.mId)) {
//                                                                                            mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                            //Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                            marker.remove(mapView);
//                                                                                            mapView.invalidate();
//                                                                                            //dialog.cancel();
//                                                                                            //alertDialog.dismiss();
//                                                                                            openLocalFileDialog(true);
//                                                                                            break;
//                                                                                        }
//                                                                                    }
//
//                                                                                    //if(!imgname.equals("")) {
//                                                                                    //kmlPoint.mDescription = "Type: " + spptnew + "\nDescription: " + pnnew + "\n" + currentDateandTime+ "\n" ;
//                                                                                    //resultd=resultd+"\nPhoto: "+imgname;
//                                                                                    //imgnametemp=imglistnew.get(0);
//                                                                                    //}else
//                                                                                    //kmlPoint.mDescription = "Type: "+spptnew+"\nDescription: "+pnnew + "\n" + currentDateandTime;
//                                                                                    wantToCloseDialog = true;
//                                                                                }
//                                                                                //Do stuff, possibly set wantToCloseDialog to true then...
//                                                                                if (wantToCloseDialog) {
//                                                                                    alertDialogMain.dismiss();
//                                                                                    alertDialog.dismiss();
//                                                                                    dialog.cancel();
//                                                                                }
//                                                                                //else dialog stays open. Make sure you have an obvious way to close the dialog especially if you set cancellable to false.
//                                                                            }
//                                                                        });
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialogMain.show();
//
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up RID details as markers with table in the dialog box
//                    else if (strFileNameT.equals("Track Name")) {
//                        RIDidList.add(pname);
//                        Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                        //mc++;
//                        marker.setIcon(getResources().getDrawable(R.drawable.twotone_edit_road_black_48));
//                        marker.setId(pname);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Road inventory");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                //To extract road inventory details from String data
//                                String strFileName11 = split2[1];
//                                String strFileName2 = split[1];
//                                String[] split3 = strFileName2.split(":");
//                                String strFileName12 = split3[1].trim();
//                                String strFileName3 = split[2];
//                                String[] split13 = strFileName3.split(":");
//                                String strFileName13 = split13[1].trim();
//                                String strFileName4 = split[3];
//                                String[] split14 = strFileName4.split(":");
//                                String strFileName14 = split14[1].trim();
//                                String strFileName5 = split[4];
//                                String[] split15 = strFileName5.split(":");
//                                String strFileName15 = split15[1].trim();
//                                String strFileName6 = split[5];
//                                String[] split16 = strFileName6.split(":");
//                                String strFileName16 = split16[1].trim();
//                                String strFileName7 = split[6];
//                                String[] split17 = strFileName7.split(":");
//                                String strFileName17 = split17[1].trim();
//                                String strFileName8 = split[7];
//                                String[] split18 = strFileName8.split(":");
//                                String strFileName18 = split18[1].trim();
//                                String strFileName9 = split[8];
//                                String[] split19 = strFileName9.split(":");
//                                String strFileName19 = split19[1].trim();
//                                String strFileName10 = split[9];
//                                String[] split20 = strFileName10.split(":");
//                                String strFileName20 = split20[1].trim();
//                                String strFileName31 = split[10];
//                                String[] split21 = strFileName31.split(":");
//                                String strFileName21 = split21[1].trim();
//                                String strFileName32 = split[11];
//                                String[] split22 = strFileName32.split(":");
//                                String strFileName22 = split22[1].trim();
//                                String strFileName33 = split[12];
//                                String[] split23 = strFileName33.split(":");
//                                String strFileName23 = split23[1].trim();
//                                String strFileName34 = split[13];
//                                String[] split24 = strFileName34.split(":");
//                                String strFileName24 = split24[1].trim();
//                                String strFileName35 = split[14];
//                                String[] split25 = strFileName35.split(":");
//                                String strFileName25 = split25[1].trim();
//                                String strFileName36 = split[15];
//                                String[] split26 = strFileName36.split(":");
//                                String strFileName26 = split26[1].trim();
//                                String strFileName37 = split[16];
//                                String[] split27 = strFileName37.split(":");
//                                String strFileName27 = split27[1].trim();
//                                String strFileName38 = split[17];
//                                String[] split28 = strFileName38.split(":");
//                                String strFileName28 = split28[1].trim();
//                                String strFileName39 = split[18];
//                                String[] split29 = strFileName39.split(":");
//                                String strFileName29 = split29[1].trim();
//                                String strFileName40 = split[19];
//                                String[] split30 = strFileName40.split(":");
//                                String strFileName30 = split30[1].trim();
//                                String strFileName41 = split[20];
//                                String[] split31 = strFileName41.split(":");
//                                String strFileName42 = split31[1].trim();
//                                String strFileName43 = split[21];
//                                String[] split32 = strFileName43.split(":");
//                                String strFileName44 = split32[1].trim();
//                                String currentDateandTime = split[22];
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView bubble_title = promptsView.findViewById(R.id.bubble_title);
//                                TextView bubble_description = promptsView.findViewById(R.id.bubble_description);
//                                TextView bubble_subdescription = promptsView.findViewById(R.id.bubble_subdescription);
//                                TextView bubble_tname = promptsView.findViewById(R.id.bubble_tname);
//                                TextView bubble_ptype = promptsView.findViewById(R.id.bubble_ptype);
//                                TextView bubble_shlt = promptsView.findViewById(R.id.bubble_shlt);
//                                TextView bubble_shltr = promptsView.findViewById(R.id.bubble_shltr);
//                                TextView bubble_fpt = promptsView.findViewById(R.id.bubble_fpt);
//                                TextView bubble_fptr = promptsView.findViewById(R.id.bubble_fptr);
//                                TextView bubble_sdt = promptsView.findViewById(R.id.bubble_sdt);
//                                TextView bubble_sdtr = promptsView.findViewById(R.id.bubble_sdtr);
//                                TextView bubble_lu = promptsView.findViewById(R.id.bubble_lu);
//                                TextView bubble_lur = promptsView.findViewById(R.id.bubble_lur);
//                                TextView bubble_sp = promptsView.findViewById(R.id.bubble_sp);
//                                TextView bubble_ats = promptsView.findViewById(R.id.bubble_ats);
//                                TextView bubble_txs = promptsView.findViewById(R.id.bubble_txs);
//                                TextView bubble_bsr = promptsView.findViewById(R.id.bubble_bsr);
//                                TextView bubble_nbs = promptsView.findViewById(R.id.bubble_nbs);
//                                TextView bubble_sc = promptsView.findViewById(R.id.bubble_sc);
//                                TextView bubble_enc = promptsView.findViewById(R.id.bubble_enc);
//                                TextView bubble_slp = promptsView.findViewById(R.id.bubble_slp);
//                                TextView bubble_slt = promptsView.findViewById(R.id.bubble_slt);
//                                TextView bubble_sb = promptsView.findViewById(R.id.bubble_sb);
//                                TextView bubble_rm = promptsView.findViewById(R.id.bubble_rm);
//                                TextView bubble_rmks = promptsView.findViewById(R.id.bubble_rmks);
//                                Button buttondelrid = promptsView.findViewById(R.id.buttondelrid);
//                                Button buttoneditrid = promptsView.findViewById(R.id.buttoneditrid);
//                                //buttondelrid.setVisibility(View.VISIBLE);
//                                //buttonedit.setVisibility(View.VISIBLE);
//                                //To display RID details as a table in the alert dialog
//                                p_table.setVisibility(View.GONE);
//                                rid_table.setVisibility(View.VISIBLE);
//                                bubble_title.setText(pname);
//                                bubble_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                bubble_tname.setText(strFileName11);
//                                bubble_ptype.setText(strFileName12);
//                                bubble_shlt.setText(strFileName13);
//                                bubble_shltr.setText(strFileName14);
//                                bubble_fpt.setText(strFileName15);
//                                bubble_fptr.setText(strFileName16);
//                                bubble_sdt.setText(strFileName17);
//                                bubble_sdtr.setText(strFileName18);
//                                bubble_lu.setText(strFileName19);
//                                bubble_lur.setText(strFileName20);
//                                bubble_sp.setText(strFileName21);
//                                bubble_ats.setText(strFileName22);
//                                bubble_txs.setText(strFileName23);
//                                bubble_bsr.setText(strFileName24);
//                                bubble_nbs.setText(strFileName25);
//                                bubble_sc.setText(strFileName26);
//                                bubble_enc.setText(strFileName27);
//                                bubble_slp.setText(strFileName28);
//                                bubble_slt.setText(strFileName29);
//                                bubble_sb.setText(strFileName30);
//                                bubble_rm.setText(strFileName42);
//                                bubble_rmks.setText(strFileName44);
//                                bubble_subdescription.setText(currentDateandTime);
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilder.create();
//                                //To delete RID details after opening file
//                                buttondelrid.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete RID button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete RID data?")
//                                                        .setMessage("Do you want to delete this data?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        /*for(int i=0;i<finalImglist.size();i++) {
//                                                                            FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//                                                                            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                                                                            String flname = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "");
//                                                                            String[] splitnew = flname.split(".kml");
//                                                                            String strFileNamenew = splitnew[0];
//                                                                            StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid).child(strFileNamenew).child(finalImglist.get(i));
//                                                                            File imgFile0 = new File("/storage/emulated/0/kml/" + finalImglist.get(i));
//                                                                            if (imgFile0.exists()) {
//                                                                                if (imgFile0.delete()) {
//                                                                                    Log.d(Constants.TAG,"image file Deleted :" + imgFile0.getPath());
//                                                                                } else {
//                                                                                    Log.d(Constants.TAG,"image file not Deleted :" + imgFile0.getPath());
//                                                                                }
//                                                                            }
//                                                                            storageImgRef.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                                                                @Override
//                                                                                public void onSuccess(Void aVoid) {
//                                                                                    // File deleted successfully
//                                                                                    Log.d(Constants.TAG, "onSuccess: deleted image file"+storageImgRef.getPath());
//                                                                                }
//                                                                            }).addOnFailureListener(new OnFailureListener() {
//                                                                                @Override
//                                                                                public void onFailure(@NonNull Exception exception) {
//                                                                                    // Uh-oh, an error occurred!
//                                                                                    Log.d(Constants.TAG, "onFailure: did not delete image file"+storageImgRef.getPath());
//                                                                                }
//                                                                            });
//                                                                        }
//
//                                                                         */
//                                                                       /* Log.i(Constants.TAG, String.valueOf(mapView.getOverlays().size()));
//                                                                        for(int i=0;i<mapView.getOverlays().size();i++){
//                                                                            Overlay overlay=mapView.getOverlays().get(i);
//                                                                            if(overlay instanceof Marker){
//                                                                                if(((Marker) overlay).getId().equals(placemark.mId))
//                                                                                mapView.getOverlays().remove(overlay);
//                                                                            }
//                                                                        }
//
//                                                                        */
//
//
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            Log.i(Constants.TAG, eachPoint.mName);
//                                                                            if (eachPoint.mName.equals(pname)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mName);
//                                                                                Log.i(Constants.TAG, pname);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "RID ID: " + pname + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                //To delete corresponding row from the Excel worksheet
//                                                                                if (sheet2 != null) {
//                                                                                    int cr = sheet2.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals(pname)) {
//                                                                                                sheet2.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!RIDidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                    if (RIDidList.contains(pname)) {
//                                                                                                        --crsh2;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//                                                                                Log.i(Constants.TAG, "open crsh2: " + crsh2);
//                                                                                mapView.invalidate();
//
//                                                                                alertDialog.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//                                                                        if (sheet2 != null) {
//                                                                            int cr = sheet2.getRows();
//                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                            for (int j = 1; j < cr; j++) {
//                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                if (cells.length > 0) {
//                                                                                    if (cells[0].getContents().length() == 0) {
//                                                                                        sheet2.removeRow(j);
//                                                                                        Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                        //break;
//                                                                                    }
//                                                                                } else {
//                                                                                    sheet2.removeRow(j);
//                                                                                    Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                }
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//
//                                                                        String[] splitrcs = pname.split(" ");
//                                                                        String rcsid = "RCS " + splitrcs[1];
//                                                                        Log.i(Constants.TAG, rcsid);
//
//                                                                        //To delete corresponding RCS details along with RID data
//                                                                        AlertDialog.Builder alertDialogBuilderpRCS = new AlertDialog.Builder(Home.this);
//                                                                        alertDialogBuilderpRCS.setCancelable(false);
//                                                                        alertDialogBuilderpRCS
//                                                                                .setTitle("Delete RCS?")
//                                                                                .setMessage("Do you want to delete RCS of this data?")
//                                                                                .setCancelable(false)
//
//                                                                                .setPositiveButton("Yes",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//
//                                                                                                ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                                for (KmlFeature eachPoint : pointList) {
//                                                                                                    Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                    if (eachPoint.mName.equals(rcsid)) {
//                                                                                                        Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                        Log.i(Constants.TAG, rcsid);
//
//                                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals(rcsid)) {
//                                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                                            }
//                                                                                                        }
//                                                                                                        mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                                        Toast.makeText(Home.this, "RCS ID: " + rcsid + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                                        marker.remove(mapView);
//                                                                                                        //mapView.getOverlays().remove(overlay);
//                                                                                                        //To delete corresponding RCS row from the Excel worksheet
//                                                                                                        if (sheet3 != null) {
//                                                                                                            int cr = sheet3.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet3.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(rcsid)) {
//                                                                                                                        sheet3.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RCSidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//                                                                                                                            if (RCSidList.contains(rcsid)) {
//                                                                                                                                --crsh3;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                            Log.i(Constants.TAG, "open crsh3: " + crsh3);
//                                                                                                        }
//
//
//                                                                                                        mapView.invalidate();
//
//                                                                                                        alertDialog.dismiss();
//                                                                                                        openLocalFileDialog(true);
//                                                                                                        break;
//                                                                                                    }
//                                                                                                }
//
//                                                                                                if (sheet3 != null) {
//                                                                                                    int cr = sheet3.getRows();
//                                                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                                                        if (cells.length > 0) {
//                                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                                sheet3.removeRow(j);
//                                                                                                                Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                                                //break;
//                                                                                                            }
//                                                                                                        } else {
//                                                                                                            sheet3.removeRow(j);
//                                                                                                            Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                                        }
//                                                                                                    }
//                                                                                                }
//
//
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("No",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilderpRCS.create();
//
//                                                                        // show it
//                                                                        alertDialog.show();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit RID details after opening the file.
//                                buttoneditrid.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit rid button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderEdit.setCancelable(false);
//                                                alertDialogBuilderEdit
//                                                        .setTitle("Edit RID Details?")
//                                                        .setMessage("Do you want to edit this RID?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        openLocalFileDialogRid(1, currentDateandTime, latLng, pname, strFileName12, strFileName13, strFileName14, strFileName15, strFileName16, strFileName17, strFileName18, strFileName19, strFileName20, strFileName21, strFileName22, strFileName23, strFileName24, strFileName25, strFileName26, strFileName27, strFileName28, strFileName29, strFileName30, strFileName42, strFileName44, 1);
//                                                                        dialog.cancel();
//                                                                        alertDialog.dismiss();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialog.show();
//
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up track details as markers
//                    else if (pname.equals(pdes)) {
//                        marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Track without Chainage");
//                                Toast.makeText(Home.this, "Track Name: " + pname, Toast.LENGTH_SHORT).show();
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up RCS details as markers with table in the dialog box
//                    else if (pdes.contains("Roadway width:")) {
//
//                        RCSidList.add(pname);
//                        Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//
//                        marker.setIcon(getResources().getDrawable(R.drawable.twotone_pin_drop_black_48));
//                        marker.setId(pname);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Road cross section");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView p_title = promptsView.findViewById(R.id.p_title);
//                                TextView p_description = promptsView.findViewById(R.id.p_description);
//                                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                                Button buttonedit = promptsView.findViewById(R.id.buttonedit);
//                                //buttondel.setVisibility(View.GONE);
//                                //buttonedit.setVisibility(View.GONE);
//                                int index = pdes.lastIndexOf("\n");
//                                //To display the RCS details as table after opening the file
//                                p_title.setText(pname);
//                                Log.i(Constants.TAG, pname);
//                                p_desc.setText(pdes.substring(0, index));
//                                p_ptype.setText("Road cross section");
//                                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                String[] strlst = pdes.split("\n");
//                                p_subdescription.setText(strlst[(strlst.length - 1)]);
//                                p_table.setVisibility(View.VISIBLE);
//                                rid_table.setVisibility(View.GONE);
//                                Log.i(Constants.TAG, strlst[0]);
//                                //To extract RCS details from the String data
//                                String[] strrc = strlst[0].split(":");
//                                Log.i(Constants.TAG, strrc[1].trim());
//                                Log.i(Constants.TAG, strlst[1]);
//                                String[] strnol = strlst[1].split(":");
//                                Log.i(Constants.TAG, strnol[1].trim());
//                                String[] strnoln = strnol[1].trim().split(" ");
//                                Log.i(Constants.TAG, strnoln[0].trim());
//                                Log.i(Constants.TAG, strnoln[1].trim());
//                                Log.i(Constants.TAG, strnoln[2].trim());
//                                //Log.i(Constants.TAG, strlst[1]);
//                                Log.i(Constants.TAG, strlst[2]);
//                                String[] strsdl = strlst[2].trim().split(" ");
//                                Log.i(Constants.TAG, strsdl[2]);
//                                Log.i(Constants.TAG, strlst[3]);
//                                String[] strsdr = strlst[3].trim().split(" ");
//                                Log.i(Constants.TAG, strsdr[2]);
//                                Log.i(Constants.TAG, strlst[4]);
//                                String[] strfpl = strlst[4].trim().split(" ");
//                                Log.i(Constants.TAG, strfpl[1]);
//                                Log.i(Constants.TAG, strlst[5]);
//                                String[] strfpr = strlst[5].trim().split(" ");
//                                Log.i(Constants.TAG, strfpr[1]);
//                                Log.i(Constants.TAG, strlst[6]);
//                                String[] strslhs, strcw, strsrhs, strrw, strcwlhs, strcwrhs, strm;
//                                String strslhsv = "0.0", strcwv = "", strsrhsv = "0.0", strrwv = "", strcwlhsv = "", strcwrhsv = "", strmv = "";
//                                if (strnoln[1].trim().equals("Undivided") && strlst[6].contains("Shoulder(LHS)")) {
//
//                                    strslhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strslhs[1]);
//                                    strslhsv = strslhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strcw = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strcw[1]);
//                                    strcwv = strcw[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strsrhs = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strsrhs[1]);
//                                    strsrhsv = strsrhs[1];
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strrw = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                } else if (strnoln[1].trim().equals("Undivided") && strlst[6].contains("Carriageway")) {
//                                    //strslhs= new String[]{""};
//                                    strcw = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strcw[1]);
//                                    strcwv = strcw[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strrw = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                } else if (strnoln[1].trim().equals("Divided") && strlst[6].contains("Shoulder(LHS)")) {
//
//                                    strslhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strslhs[1]);
//                                    strslhsv = strslhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strcwlhs = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwlhs[1]);
//                                    strcwlhsv = strcwlhs[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strm = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strm[1]);
//                                    strmv = strm[1];
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strcwrhs = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwrhs[1]);
//                                    strcwrhsv = strcwrhs[1];
//                                    Log.i(Constants.TAG, strlst[10]);
//                                    strsrhs = strlst[10].trim().split(" ");
//                                    Log.i(Constants.TAG, strsrhs[1]);
//                                    strsrhsv = strsrhs[1];
//                                    Log.i(Constants.TAG, strlst[11]);
//                                    strrw = strlst[11].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//                                } else if (strnoln[1].trim().equals("Divided") && strlst[6].contains("Carriageway")) {
//
//                                    //strslhs = strlst[6].trim().split(" ");
//                                    //Log.i(Constants.TAG, strslhs[1]);
//                                    //Log.i(Constants.TAG, strlst[6]);
//                                    strcwlhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwlhs[1]);
//                                    strcwlhsv = strcwlhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strm = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strm[1]);
//                                    strmv = strm[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strcwrhs = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwrhs[1]);
//                                    strcwrhsv = strcwrhs[1];
//                                    //Log.i(Constants.TAG, strlst[10]);
//                                    //strsrhs = strlst[10].trim().split(" ");
//                                    //Log.i(Constants.TAG, strsrhs[1]);
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strrw = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                }
//
//                                String finalStrslhsv = strslhsv;
//                                String finalStrcwv = strcwv;
//                                String finalStrsrhsv = strsrhsv;
//                                String finalStrrwv = strrwv;
//                                String finalStrcwlhsv = strcwlhsv;
//                                String finalStrcwrhsv = strcwrhsv;
//                                String finalStrmv = strmv;
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilder.create();
//
//                                //To delete RCS details after opening file
//                                buttondel.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete RCS button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete RCS data?")
//                                                        .setMessage("Do you want to delete this data?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        //removed commented code here
//
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            Log.i(Constants.TAG, eachPoint.mName);
//                                                                            if (eachPoint.mName.equals(pname)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mName);
//                                                                                Log.i(Constants.TAG, pname);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "RCS ID: " + pname + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                //To delete corresonding row from the Excel worksheet
//                                                                                if (sheet3 != null) {
//                                                                                    int cr = sheet3.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals(pname)) {
//                                                                                                sheet3.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!RCSidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//                                                                                                    if (RCSidList.contains(pname)) {
//                                                                                                        --crsh3;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                    Log.i(Constants.TAG, "open crsh3: " + crsh3);
//                                                                                }
//
//
//                                                                                mapView.invalidate();
//
//                                                                                alertDialog.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//                                                                        if (sheet3 != null) {
//                                                                            int cr = sheet3.getRows();
//                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                            for (int j = 1; j < cr; j++) {
//                                                                                Cell[] cells = sheet3.getRow(j);
//                                                                                if (cells.length > 0) {
//                                                                                    if (cells[0].getContents().length() == 0) {
//                                                                                        sheet3.removeRow(j);
//                                                                                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                        //break;
//                                                                                    }
//                                                                                } else {
//                                                                                    sheet3.removeRow(j);
//                                                                                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                }
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//
//                                                                        String[] splitrid = pname.split(" ");
//                                                                        String ridid = "RID " + splitrid[1];
//                                                                        Log.i(Constants.TAG, ridid);
//
//                                                                        //To delete corresponding RID along with RCS
//                                                                        AlertDialog.Builder alertDialogBuilderpRID = new AlertDialog.Builder(Home.this);
//                                                                        alertDialogBuilderpRID.setCancelable(false);
//                                                                        alertDialogBuilderpRID
//                                                                                .setTitle("Delete RID?")
//                                                                                .setMessage("Do you want to delete RID of this data?")
//                                                                                .setCancelable(false)
//
//                                                                                .setPositiveButton("Yes",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//
//                                                                                                ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                                for (KmlFeature eachPoint : pointList) {
//                                                                                                    Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                    if (eachPoint.mName.equals(ridid)) {
//                                                                                                        Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                        Log.i(Constants.TAG, ridid);
//
//                                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals(ridid)) {
//                                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                                            }
//                                                                                                        }
//                                                                                                        mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                                        Toast.makeText(Home.this, "RID ID: " + ridid + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                                        marker.remove(mapView);
//                                                                                                        //mapView.getOverlays().remove(overlay);
//                                                                                                        //To delete corresponding row from the Excel worksheet
//                                                                                                        if (sheet2 != null) {
//                                                                                                            int cr = sheet2.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(ridid)) {
//                                                                                                                        sheet2.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RIDidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                                            if (RIDidList.contains(ridid)) {
//                                                                                                                                --crsh2;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                        }
//                                                                                                        if (sheet2 != null) {
//                                                                                                            int cr = sheet2.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(ridid)) {
//                                                                                                                        sheet2.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RIDidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                                            if (RIDidList.contains(ridid)) {
//                                                                                                                                --crsh2;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                        }
//
//                                                                                                        Log.i(Constants.TAG, "open crsh2: " + crsh2);
//                                                                                                        mapView.invalidate();
//
//                                                                                                        alertDialog.dismiss();
//                                                                                                        openLocalFileDialog(true);
//                                                                                                        break;
//                                                                                                    }
//                                                                                                }
//                                                                                                if (sheet2 != null) {
//                                                                                                    int cr = sheet2.getRows();
//                                                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                                                        if (cells.length > 0) {
//                                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                                sheet2.removeRow(j);
//                                                                                                                Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                                                //break;
//                                                                                                            }
//                                                                                                        } else {
//                                                                                                            sheet2.removeRow(j);
//                                                                                                            Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                                        }
//                                                                                                    }
//                                                                                                }
//
//
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("No",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilderpRID.create();
//
//                                                                        // show it
//                                                                        alertDialog.show();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit RCS details after opening file
//                                buttonedit.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit rcs button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderEdit.setCancelable(false);
//                                                alertDialogBuilderEdit
//                                                        .setTitle("Edit RCS Details?")
//                                                        .setMessage("Do you want to edit this RCS?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        openLocalFileDialogRcs(1, p_subdescription.getText().toString(), latLng, pname, strrc[1].trim(), strnoln[0].trim(), strnoln[1].trim(), strnoln[2].trim(), strsdl[2], strsdr[2], strfpl[1], strfpr[1], finalStrslhsv, finalStrcwv, finalStrsrhsv, finalStrrwv, finalStrcwlhsv, finalStrcwrhsv, finalStrmv, 1);
//                                                                        dialog.cancel();
//                                                                        alertDialog.dismiss();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialog.show();
//
//                                return true;
//                            }
//                        });
//                    } else {
//                        marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Track with Chainage");
//                                Toast.makeText(Home.this, "Track Name: " + pname + "\n" + pdes, Toast.LENGTH_SHORT).show();
//                                return true;
//                            }
//                        });
//                    }
//                    mapView.getOverlays().add(marker);
//
//                    mapView.invalidate();
//
//                    //Toast.makeText(Home.this, pname, Toast.LENGTH_SHORT).show();
//                    Log.i(Constants.TAG, "pname: " + pname);
//                }
//
//            }
//            String smc = String.valueOf(mc);
//            //Toast.makeText(Home.this, smc, Toast.LENGTH_SHORT).show();
//            Log.i(Constants.TAG, "pname: " + smc);
//            ct = mc + 1;
//            cp = mc + 1;
//        }
//        mapView.invalidate();
//    }
//
//    //aadhi new
//    //to update ui for global track
//    void updateUIWithKmlGlobal(int stst) {
//        Log.i(Constants.TAG, filename);
//        Log.i(Constants.TAG, "updateUIWithKml");
//
//        //aadhi og overlay not cleared
////        if (mKmlOverlay != null) {
////            Log.i(Constants.TAG, "mKmlOverlay != null");
////            mKmlOverlay.closeAllInfoWindows();
////            mapView.getOverlays().remove(mKmlOverlay);
////        }
//        //aadhi new
//        if (downloadedFileNames.size() == 1) {
//            Log.i(Constants.TAG, "mKmlOverlay != null");
//            mKmlOverlay.closeAllInfoWindows();
//            mapView.getOverlays().remove(mKmlOverlay);
//        }
//
//
//
//        mKmlOverlay = (FolderOverlay) mKmlDocument.mKmlRoot.buildOverlay(mapView, buildDefaultStyle(stst), null, mKmlDocument);
//        mapView.getOverlays().add(mKmlOverlay);
//        if (stst == 0) {
//            //SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy ' ' HH:mm:ss");
//            //String currentDateandTime = sdf.format(new Date());
//            mc = 0;
//            ArrayList<KmlFeature> featureList = mKmlDocument.mKmlRoot.mItems;
//            for (KmlFeature documentFeature : featureList) {
//                if (documentFeature instanceof KmlPlacemark) {
//                    KmlPlacemark placemark = (KmlPlacemark) documentFeature;
//                    KmlGeometry geometry = placemark.mGeometry;
//                    GeoPoint latLng = new GeoPoint(geometry.mCoordinates.get(0));
//                    Double lt = latLng.getLatitude();
//                    Double lng = latLng.getLongitude();
//                    //String ppid=placemark.mId;
//                    //Log.i(Constants.TAG,ppid);
//                    String pname = placemark.mName;
//                    String pdes = placemark.mDescription;
//                    //Log.i(Constants.TAG, pdes);
//
//                    String[] split = pdes.split("\\n");
//                    String strFileName1 = split[0];
//                    String[] split2 = strFileName1.split(":");
//                    String strFileNameT = split2[0];
//                    Log.i(Constants.TAG, strFileNameT);
//                    Marker marker = new Marker(mapView);
//                    marker.setPosition(latLng);
//                    marker.setAnchor(0.5f, 0.5f);
//                    marker.setId(pname);
//                    //marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                    CustomInfoWindow myCustomInfoWindow = new CustomInfoWindow(mapView);
//                    marker.setInfoWindow(myCustomInfoWindow);
//                    //To set up point details as markers with table in the dialog box
//                    if (strFileNameT.equals("Type")) {
//                        pidList.add(pname);
//                        Log.i(Constants.TAG, "pidList:" + pidList.size());
//                        String[] spname = pname.split(" ");
//                        String pid = spname[1];
//                        Log.i(Constants.TAG, pid);
//                        placemark.mId = pid;
//                        mc = Integer.parseInt(pid);
//                        String strFileNametype = split2[1];
//                        Log.i(Constants.TAG, strFileNametype);
//                        switch (strFileNametype.trim()) {
//                            case "Junction":
//                                marker.setIcon(getResources().getDrawable(R.drawable.marker_jn));
//                                break;
//                            case "Bridge":
//                                marker.setIcon(getResources().getDrawable(R.drawable.bridge_icon1));
//                                break;
//                            case "Approach_road":
//                                marker.setIcon(getResources().getDrawable(R.drawable.approad));
//                                break;
//                            case "Culvert":
//                                marker.setIcon(getResources().getDrawable(R.drawable.culverticon));
//                                break;
//                            case "Construction":
//                                marker.setIcon(getResources().getDrawable(R.drawable.constructionicon));
//                                break;
//                            default:
//                                marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                                break;
//                        }
//                        String strFileName2 = split[1];
//                        String[] split3 = strFileName2.split(":");
//                        String strFileName12 = split3[1];
//                        String currentDateandTime = split[2];
//                        Log.i(Constants.TAG, strFileName1);
//                        Log.i(Constants.TAG, strFileName2);
//                        Log.i(Constants.TAG, strFileName12);
//                        String[] splitn = strFileName12.split(" ");
//                        int index = splitn.length;
//                        String finalImgnametemp = "";
//                        List<String> imglisttmp = new ArrayList<String>();
//                        for (int i = 0; i < index; i++) {
//                            if (splitn[i].endsWith(".jpg")) {
//                                imglisttmp.add(splitn[i]);
//                                Log.i(Constants.TAG, splitn[i]);
//                            }
//                        }
//                        String finalImgnametemp1 = finalImgnametemp;
//                        int finalPhoto_status = imglisttmp.size();
//                        List<String> finalImglist = new ArrayList<String>(imglisttmp);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick point");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView p_title = promptsView.findViewById(R.id.p_title);
//                                TextView p_description = promptsView.findViewById(R.id.p_description);
//                                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                ImageView viewimage = promptsView.findViewById(R.id.view_picture);
//                                ImageView viewimage1 = promptsView.findViewById(R.id.picture1);
//                                ImageView viewimage2 = promptsView.findViewById(R.id.picture2);
//                                ImageView viewimage3 = promptsView.findViewById(R.id.picture3);
//                                ImageView viewimage4 = promptsView.findViewById(R.id.picture4);
//                                ImageView viewimage5 = promptsView.findViewById(R.id.picture5);
//                                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                                Button buttonedit = promptsView.findViewById(R.id.buttonedit);
//                                buttondel.setVisibility(View.VISIBLE);
//                                buttonedit.setVisibility(View.VISIBLE);
//                                //File imgFile = new  File("/storage/emulated/0/kml/" + finalImgnametemp1);
//                                //if((!finalImgnametemp1.equals(""))&& (imgFile.getPath().endsWith(".jpg"))) {
//                                //    viewimage.setVisibility(View.VISIBLE);
//                                //   viewimage.setImageURI(Uri.fromFile(imgFile));
//                                //}else {
//                                //    viewimage.setVisibility(View.GONE);
//                                //}
//                                //To display corresponding photos of the point
//                                if (finalPhoto_status == 1) {
//                                    viewimage.setVisibility(View.VISIBLE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage.setImageURI(Uri.fromFile(imgFile0));
//                                    viewimage1.setVisibility(View.GONE);
//                                    viewimage2.setVisibility(View.GONE);
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 2) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//
//                                } else if (finalPhoto_status == 3) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 4) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                                    viewimage4.setVisibility(View.VISIBLE);
//                                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                                    //viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//                                } else if (finalPhoto_status == 5) {
//                                    viewimage.setVisibility(View.GONE);
//                                    File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(0));
//                                    viewimage1.setVisibility(View.VISIBLE);
//                                    viewimage1.setImageURI(Uri.fromFile(imgFile0));
//                                    File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(1));
//                                    viewimage2.setVisibility(View.VISIBLE);
//                                    viewimage2.setImageURI(Uri.fromFile(imgFile1));
//                                    File imgFile2 = Utils.getDefaultPathForAndroid(finalImglist.get(2));
//                                    viewimage3.setVisibility(View.VISIBLE);
//                                    viewimage3.setImageURI(Uri.fromFile(imgFile2));
//                                    File imgFile3 = Utils.getDefaultPathForAndroid(finalImglist.get(3));
//                                    viewimage4.setVisibility(View.VISIBLE);
//                                    viewimage4.setImageURI(Uri.fromFile(imgFile3));
//                                    File imgFile4 = Utils.getDefaultPathForAndroid(finalImglist.get(4));
//                                    viewimage5.setVisibility(View.VISIBLE);
//                                    viewimage5.setImageURI(Uri.fromFile(imgFile4));
//                                    //btn_add_photo.setVisibility(View.GONE);
//                                } else {
//                                    viewimage.setVisibility(View.GONE);
//                                    viewimage1.setVisibility(View.GONE);
//                                    viewimage2.setVisibility(View.GONE);
//                                    viewimage3.setVisibility(View.GONE);
//                                    viewimage4.setVisibility(View.GONE);
//                                    viewimage5.setVisibility(View.GONE);
//
//                                }
//
//                                //To display the photos in full screen with next and previous buttons.
//                                viewimage.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                nxt.hide();
//                                                prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(0))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//                                            }
//                                        });
//                                viewimage1.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 0;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage1 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage1.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(0))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage2.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 1;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage2 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage2.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(1))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage3.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 2;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage3 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage3.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(2))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage4.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 3;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                //nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage4 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage4.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(3))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//                                viewimage5.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                nxtc = 4;
//                                                View promptsViewimg = li.inflate(R.layout.point_img_layout, null);
//                                                ImageView fullimage = promptsViewimg.findViewById(R.id.fullimage);
//                                                FloatingActionButton nxt = promptsViewimg.findViewById(R.id.floatingActionButtonNxt);
//                                                FloatingActionButton prev = promptsViewimg.findViewById(R.id.floatingActionButtonPrev);
//                                                nxt.hide();
//                                                //prev.hide();
//                                                AlertDialog.Builder alertDialogBuilderImg = new AlertDialog.Builder(Home.this);
//                                                Log.i(Constants.TAG, "viewimage5 clicked");
//                                                //File imgFile0=new File("/storage/emulated/0/kml/" + finalImglist.get(0));
//                                                Drawable drawable = viewimage5.getDrawable();
//                                                fullimage.setImageDrawable(drawable);
//                                                //marker.remove(mapView);
//                                                //mapView.invalidate();
//                                                //Toast.makeText(Home.this, "viewimage clicked..", Toast.LENGTH_SHORT).show();
//                                                alertDialogBuilderImg.setView(promptsViewimg);
//                                                alertDialogBuilderImg.setCancelable(false);
//                                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                                alertDialogBuilderImg
//                                                        .setTitle(finalImglist.get(4))
//                                                        .setCancelable(false)
//
//                                                        .setNegativeButton("OK",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderImg.create();
//
//                                                // show it
//                                                alertDialog.show();
//                                                //alertDialog.dismiss();
//
//                                                nxt.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc++;
//                                                        if (nxtc < finalImglist.size()) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc + 1 == finalImglist.size())
//                                                                nxt.hide();
//                                                        } else {
//                                                            nxt.hide();
//                                                        }
//                                                        prev.show();
//                                                    }
//                                                });
//
//                                                prev.setOnClickListener(new View.OnClickListener() {
//                                                    @Override
//                                                    public void onClick(View v) {
//                                                        nxtc--;
//                                                        if (nxtc >= 0) {
//                                                            File imgFile1 = Utils.getDefaultPathForAndroid(finalImglist.get(nxtc));
//
//                                                            fullimage.setImageURI(Uri.fromFile(imgFile1));
//                                                            alertDialog.setTitle(finalImglist.get(nxtc));
//                                                            if (nxtc - 1 == -1)
//                                                                prev.hide();
//                                                        } else {
//                                                            prev.hide();
//                                                        }
//                                                        nxt.show();
//                                                    }
//                                                });
//
//                                            }
//                                        });
//
//                                Log.i(Constants.TAG, finalImgnametemp1);
//                                //To display the details of point as table in the alert dialog
//                                p_title.setText(pname);
//                                p_desc.setText(strFileName12);
//                                p_ptype.setText(strFileNametype);
//                                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                p_subdescription.setText(currentDateandTime);
//                                p_table.setVisibility(View.VISIBLE);
//                                rid_table.setVisibility(View.GONE);
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog to display details of the point
//                                AlertDialog alertDialogMain = alertDialogBuilder.create();
//
//                                //To delete point details after opening the file
//                                buttondel.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete button clicked");
//                                                Log.i(Constants.TAG, placemark.mId);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete Marker?")
//                                                        .setMessage("Do you want to delete this point?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        for (int i = 0; i < finalImglist.size(); i++) {
//                                                                            //To delete corresponding images from the cloud server and phone memory
//                                                                            FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//                                                                            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                                                                            String flname = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "");
//                                                                            String[] splitnew = flname.split(".kml");
//                                                                            String strFileNamenew = splitnew[0];
//                                                                            StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid).child(strFileNamenew).child(finalImglist.get(i));
//                                                                            File imgFile0 = Utils.getDefaultPathForAndroid(finalImglist.get(i));
//                                                                            if (imgFile0.exists()) {
//                                                                                if (imgFile0.delete()) {
//                                                                                    Log.d(Constants.TAG, "image file Deleted :" + imgFile0.getPath());
//                                                                                } else {
//                                                                                    Log.d(Constants.TAG, "image file not Deleted :" + imgFile0.getPath());
//                                                                                }
//                                                                            }
//                                                                            storageImgRef.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                                                                @Override
//                                                                                public void onSuccess(Void aVoid) {
//                                                                                    // File deleted successfully
//                                                                                    Log.d(Constants.TAG, "onSuccess: deleted image file" + storageImgRef.getPath());
//                                                                                }
//                                                                            }).addOnFailureListener(new OnFailureListener() {
//                                                                                @Override
//                                                                                public void onFailure(@NonNull Exception exception) {
//                                                                                    // Uh-oh, an error occurred!
//                                                                                    Log.d(Constants.TAG, "onFailure: did not delete image file" + storageImgRef.getPath());
//                                                                                }
//                                                                            });
//                                                                        }
//                                                                       /* Log.i(Constants.TAG, String.valueOf(mapView.getOverlays().size()));
//                                                                        for(int i=0;i<mapView.getOverlays().size();i++){
//                                                                            Overlay overlay=mapView.getOverlays().get(i);
//                                                                            if(overlay instanceof Marker){
//                                                                                if(((Marker) overlay).getId().equals(placemark.mId))
//                                                                                mapView.getOverlays().remove(overlay);
//                                                                            }
//                                                                        }
//
//                                                                        */
//
//                                                                        //Delete corresponding row from Excel worksheet
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            if (eachPoint.mId.equals(placemark.mId)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mId);
//                                                                                Log.i(Constants.TAG, placemark.mId);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "ID: " + placemark.mId + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                if (sheet1 != null) {
//                                                                                    int cr = sheet1.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet1.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals("P " + placemark.mId)) {
//                                                                                                sheet1.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!pidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "pidList:" + pidList.size());
//                                                                                                    if (pidList.contains("P " + placemark.mId)) {
//                                                                                                        --crsh1;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//                                                                                Log.i(Constants.TAG, "open crsh1: " + crsh1);
//                                                                                mapView.invalidate();
//
//                                                                                alertDialogMain.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit point details
//                                buttonedit.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit button clicked");
//                                                Log.i(Constants.TAG, placemark.mId);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Edit Details?")
//                                                        .setMessage("Do you want to edit this point?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        LayoutInflater li = LayoutInflater.from(Home.this);
//                                                                        promptsViewc = li.inflate(R.layout.dialog_add_point, null);
//                                                        /*image=promptsViewc.findViewById(R.id.picture);
//                                                        image1=promptsViewc.findViewById(R.id.picture1);
//                                                        image2=promptsViewc.findViewById(R.id.picture2);
//                                                        image3=promptsViewc.findViewById(R.id.picture3);
//                                                        image4=promptsViewc.findViewById(R.id.picture4);
//                                                        image5=promptsViewc.findViewById(R.id.picture5);
//
//                                                         */
//                                                                        Spinner spinnerp = promptsViewc.findViewById(R.id.spinnerp);
//                                                                        ArrayList<String> arrayList = new ArrayList<>();
//                                                                        arrayList.add(strFileNametype);
//                                                                        arrayList.add("Junction");
//                                                                        arrayList.add("Bridge");
//                                                                        arrayList.add("Approach_road");
//                                                                        arrayList.add("Culvert");
//                                                                        arrayList.add("Construction");
//                                                                        arrayList.add("Landmark");
//                                                                        arrayList.add("Others");
//                                                                        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(Home.this, R.layout.spinner_item, arrayList);
//                                                                        arrayAdapter.setDropDownViewResource(R.layout.spinner_item);
//                                                                        spinnerp.setAdapter(arrayAdapter);
//                                                                        spinnerp.setSelection(0, false);
//
//                                                                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//
//                                                                        // set prompts.xml to alertdialog builder
//                                                                        alertDialogBuilder.setView(promptsViewc);
//
//                                                                        final EditText userInput = promptsViewc
//                                                                                .findViewById(R.id.editTextDialogUserInput);
//                                                                        String[] splitdes;
//                                                                        String destext, imgnames;
//                                                                        if (strFileName12.contains("Photo-")) {
//
//                                                                            splitdes = strFileName12.split("Photo-");
//
//                                                                            destext = splitdes[0];
//                                                                            imgnames = splitdes[1];
//
//                                                                        } else {
//                                                                            destext = strFileName12;
//                                                                            imgnames = "";
//                                                                        }
//                                                                        userInput.setText(destext.trim());
//
//                                                                        camb = promptsViewc.findViewById(R.id.camButton);
//                                                                        camb.hide();
//                                                                        //btn_add_photo=promptsViewc.findViewById(R.id.btn_add_photo);
//                                                                        // set dialog message
//                                                                        alertDialogBuilder
//                                                                                .setTitle("Edit Point")
//                                                                                .setCancelable(false)
//                                                                                .setPositiveButton("UPDATE",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                // get user input and set it to result
//                                                                                                // edit text
//
//
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("Cancel",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilder.create();
//                                                                        //image.setVisibility(View.GONE);
//                                                                        // show it
//                                                                        alertDialog.show();
//                                                                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
//                                                                            @Override
//                                                                            public void onClick(View v) {
//                                                                                Log.i(Constants.TAG, "UPDATE");
//                                                                                //imgname = "";
//                                                                                photo_status = 0;
//                                                                                imglist.clear();
//                                                                                imglistnew.clear();
//                                                                                Log.i(Constants.TAG, imgnames.trim());
//                                                                                if (imgnames.trim().contains(" ")) {
//                                                                                    String[] imglistsplit = imgnames.split(" ");
//                                                                                    for (int i = 0; i < imglistsplit.length; i++) {
//                                                                                        Log.i(Constants.TAG, String.valueOf(imglistsplit.length));
//                                                                                        if (imglistsplit[i].contains(".jpg")) {
//                                                                                            imglistnew.add(imglistsplit[i]);
//                                                                                            ++photo_status;
//                                                                                        }
//                                                                                    }
//                                                                                } else if (!imgnames.trim().isEmpty()) {
//                                                                                    imglistnew.add(imgnames.trim());
//                                                                                    ++photo_status;
//                                                                                }
//                                                                                Boolean wantToCloseDialog = false;
//                                                                                pnnew = userInput.getText().toString();
//                                                                                if (!imgnames.isEmpty())
//                                                                                    pnnew = pnnew + " Photo-" + imgnames;
//                                                                                else
//                                                                                    pnnew = pnnew + imgnames;
//                                                                                spptnew = spinnerp.getSelectedItem().toString();
//                                                                                if (sppt.equals("Select point type")) {
//                                                                                    Toast.makeText(getApplicationContext(), "Please select point type", Toast.LENGTH_SHORT).show();
//                                                                                } else {
//                                                                                    //addToGallery();
//
//                                                                                    imgname = "";
//                                                                                    if (sheet1 != null) {
//                                                                                        int cr = sheet1.getRows();
//                                                                                        Log.i(Constants.TAG, "No. of rows in sheet1: " + cr);
//                                                                                        for (int j = 1; j < cr; j++) {
//                                                                                            Cell[] cells = sheet1.getRow(j);
//                                                                                            if (cells.length > 0) {
//                                                                                                if (cells[0].getContents().equals("P " + placemark.mId)) {
//                                                                                                    sheet1.removeRow(j);
//                                                                                                    //break;
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//
//                                                                                    for (int z = 0; z < listdata.size(); z++) {
//                                                                                        if (listdata.get(z).getpid().equals("P " + placemark.mId)) {
//                                                                                            listdata.remove(z);
//                                                                                            break;
//                                                                                        }
//                                                                                    }
//
//                                                                                    addKmlPointP(latLng, spptnew, pnnew, "P " + placemark.mId, currentDateandTime);
//
//
//                                                                                    ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                    for (KmlFeature eachPoint : pointList) {
//                                                                                        if (eachPoint.mId.equals(placemark.mId)) {
//                                                                                            mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                            //Toast.makeText(Home.this, "ID: "+kmlPoint.mId+" Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                            marker.remove(mapView);
//                                                                                            mapView.invalidate();
//                                                                                            //dialog.cancel();
//                                                                                            //alertDialog.dismiss();
//                                                                                            openLocalFileDialog(true);
//                                                                                            break;
//                                                                                        }
//                                                                                    }
//
//                                                                                    //if(!imgname.equals("")) {
//                                                                                    //kmlPoint.mDescription = "Type: " + spptnew + "\nDescription: " + pnnew + "\n" + currentDateandTime+ "\n" ;
//                                                                                    //resultd=resultd+"\nPhoto: "+imgname;
//                                                                                    //imgnametemp=imglistnew.get(0);
//                                                                                    //}else
//                                                                                    //kmlPoint.mDescription = "Type: "+spptnew+"\nDescription: "+pnnew + "\n" + currentDateandTime;
//                                                                                    wantToCloseDialog = true;
//                                                                                }
//                                                                                //Do stuff, possibly set wantToCloseDialog to true then...
//                                                                                if (wantToCloseDialog) {
//                                                                                    alertDialogMain.dismiss();
//                                                                                    alertDialog.dismiss();
//                                                                                    dialog.cancel();
//                                                                                }
//                                                                                //else dialog stays open. Make sure you have an obvious way to close the dialog especially if you set cancellable to false.
//                                                                            }
//                                                                        });
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialogMain.show();
//
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up RID details as markers with table in the dialog box
//                    else if (strFileNameT.equals("Track Name")) {
//                        RIDidList.add(pname);
//                        Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                        //mc++;
//                        marker.setIcon(getResources().getDrawable(R.drawable.twotone_edit_road_black_48));
//                        marker.setId(pname);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Road inventory");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                //To extract road inventory details from String data
//                                String strFileName11 = split2[1];
//                                String strFileName2 = split[1];
//                                String[] split3 = strFileName2.split(":");
//                                String strFileName12 = split3[1].trim();
//                                String strFileName3 = split[2];
//                                String[] split13 = strFileName3.split(":");
//                                String strFileName13 = split13[1].trim();
//                                String strFileName4 = split[3];
//                                String[] split14 = strFileName4.split(":");
//                                String strFileName14 = split14[1].trim();
//                                String strFileName5 = split[4];
//                                String[] split15 = strFileName5.split(":");
//                                String strFileName15 = split15[1].trim();
//                                String strFileName6 = split[5];
//                                String[] split16 = strFileName6.split(":");
//                                String strFileName16 = split16[1].trim();
//                                String strFileName7 = split[6];
//                                String[] split17 = strFileName7.split(":");
//                                String strFileName17 = split17[1].trim();
//                                String strFileName8 = split[7];
//                                String[] split18 = strFileName8.split(":");
//                                String strFileName18 = split18[1].trim();
//                                String strFileName9 = split[8];
//                                String[] split19 = strFileName9.split(":");
//                                String strFileName19 = split19[1].trim();
//                                String strFileName10 = split[9];
//                                String[] split20 = strFileName10.split(":");
//                                String strFileName20 = split20[1].trim();
//                                String strFileName31 = split[10];
//                                String[] split21 = strFileName31.split(":");
//                                String strFileName21 = split21[1].trim();
//                                String strFileName32 = split[11];
//                                String[] split22 = strFileName32.split(":");
//                                String strFileName22 = split22[1].trim();
//                                String strFileName33 = split[12];
//                                String[] split23 = strFileName33.split(":");
//                                String strFileName23 = split23[1].trim();
//                                String strFileName34 = split[13];
//                                String[] split24 = strFileName34.split(":");
//                                String strFileName24 = split24[1].trim();
//                                String strFileName35 = split[14];
//                                String[] split25 = strFileName35.split(":");
//                                String strFileName25 = split25[1].trim();
//                                String strFileName36 = split[15];
//                                String[] split26 = strFileName36.split(":");
//                                String strFileName26 = split26[1].trim();
//                                String strFileName37 = split[16];
//                                String[] split27 = strFileName37.split(":");
//                                String strFileName27 = split27[1].trim();
//                                String strFileName38 = split[17];
//                                String[] split28 = strFileName38.split(":");
//                                String strFileName28 = split28[1].trim();
//                                String strFileName39 = split[18];
//                                String[] split29 = strFileName39.split(":");
//                                String strFileName29 = split29[1].trim();
//                                String strFileName40 = split[19];
//                                String[] split30 = strFileName40.split(":");
//                                String strFileName30 = split30[1].trim();
//                                String strFileName41 = split[20];
//                                String[] split31 = strFileName41.split(":");
//                                String strFileName42 = split31[1].trim();
//                                String strFileName43 = split[21];
//                                String[] split32 = strFileName43.split(":");
//                                String strFileName44 = split32[1].trim();
//                                String currentDateandTime = split[22];
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView bubble_title = promptsView.findViewById(R.id.bubble_title);
//                                TextView bubble_description = promptsView.findViewById(R.id.bubble_description);
//                                TextView bubble_subdescription = promptsView.findViewById(R.id.bubble_subdescription);
//                                TextView bubble_tname = promptsView.findViewById(R.id.bubble_tname);
//                                TextView bubble_ptype = promptsView.findViewById(R.id.bubble_ptype);
//                                TextView bubble_shlt = promptsView.findViewById(R.id.bubble_shlt);
//                                TextView bubble_shltr = promptsView.findViewById(R.id.bubble_shltr);
//                                TextView bubble_fpt = promptsView.findViewById(R.id.bubble_fpt);
//                                TextView bubble_fptr = promptsView.findViewById(R.id.bubble_fptr);
//                                TextView bubble_sdt = promptsView.findViewById(R.id.bubble_sdt);
//                                TextView bubble_sdtr = promptsView.findViewById(R.id.bubble_sdtr);
//                                TextView bubble_lu = promptsView.findViewById(R.id.bubble_lu);
//                                TextView bubble_lur = promptsView.findViewById(R.id.bubble_lur);
//                                TextView bubble_sp = promptsView.findViewById(R.id.bubble_sp);
//                                TextView bubble_ats = promptsView.findViewById(R.id.bubble_ats);
//                                TextView bubble_txs = promptsView.findViewById(R.id.bubble_txs);
//                                TextView bubble_bsr = promptsView.findViewById(R.id.bubble_bsr);
//                                TextView bubble_nbs = promptsView.findViewById(R.id.bubble_nbs);
//                                TextView bubble_sc = promptsView.findViewById(R.id.bubble_sc);
//                                TextView bubble_enc = promptsView.findViewById(R.id.bubble_enc);
//                                TextView bubble_slp = promptsView.findViewById(R.id.bubble_slp);
//                                TextView bubble_slt = promptsView.findViewById(R.id.bubble_slt);
//                                TextView bubble_sb = promptsView.findViewById(R.id.bubble_sb);
//                                TextView bubble_rm = promptsView.findViewById(R.id.bubble_rm);
//                                TextView bubble_rmks = promptsView.findViewById(R.id.bubble_rmks);
//                                Button buttondelrid = promptsView.findViewById(R.id.buttondelrid);
//                                Button buttoneditrid = promptsView.findViewById(R.id.buttoneditrid);
//                                //buttondelrid.setVisibility(View.VISIBLE);
//                                //buttonedit.setVisibility(View.VISIBLE);
//                                //To display RID details as a table in the alert dialog
//                                p_table.setVisibility(View.GONE);
//                                rid_table.setVisibility(View.VISIBLE);
//                                bubble_title.setText(pname);
//                                bubble_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                bubble_tname.setText(strFileName11);
//                                bubble_ptype.setText(strFileName12);
//                                bubble_shlt.setText(strFileName13);
//                                bubble_shltr.setText(strFileName14);
//                                bubble_fpt.setText(strFileName15);
//                                bubble_fptr.setText(strFileName16);
//                                bubble_sdt.setText(strFileName17);
//                                bubble_sdtr.setText(strFileName18);
//                                bubble_lu.setText(strFileName19);
//                                bubble_lur.setText(strFileName20);
//                                bubble_sp.setText(strFileName21);
//                                bubble_ats.setText(strFileName22);
//                                bubble_txs.setText(strFileName23);
//                                bubble_bsr.setText(strFileName24);
//                                bubble_nbs.setText(strFileName25);
//                                bubble_sc.setText(strFileName26);
//                                bubble_enc.setText(strFileName27);
//                                bubble_slp.setText(strFileName28);
//                                bubble_slt.setText(strFileName29);
//                                bubble_sb.setText(strFileName30);
//                                bubble_rm.setText(strFileName42);
//                                bubble_rmks.setText(strFileName44);
//                                bubble_subdescription.setText(currentDateandTime);
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilder.create();
//                                //To delete RID details after opening file
//                                buttondelrid.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete RID button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete RID data?")
//                                                        .setMessage("Do you want to delete this data?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        /*for(int i=0;i<finalImglist.size();i++) {
//                                                                            FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//                                                                            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//                                                                            String flname = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE).getString("KML_LOCAL_FILE", "");
//                                                                            String[] splitnew = flname.split(".kml");
//                                                                            String strFileNamenew = splitnew[0];
//                                                                            StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid).child(strFileNamenew).child(finalImglist.get(i));
//                                                                            File imgFile0 = new File("/storage/emulated/0/kml/" + finalImglist.get(i));
//                                                                            if (imgFile0.exists()) {
//                                                                                if (imgFile0.delete()) {
//                                                                                    Log.d(Constants.TAG,"image file Deleted :" + imgFile0.getPath());
//                                                                                } else {
//                                                                                    Log.d(Constants.TAG,"image file not Deleted :" + imgFile0.getPath());
//                                                                                }
//                                                                            }
//                                                                            storageImgRef.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                                                                @Override
//                                                                                public void onSuccess(Void aVoid) {
//                                                                                    // File deleted successfully
//                                                                                    Log.d(Constants.TAG, "onSuccess: deleted image file"+storageImgRef.getPath());
//                                                                                }
//                                                                            }).addOnFailureListener(new OnFailureListener() {
//                                                                                @Override
//                                                                                public void onFailure(@NonNull Exception exception) {
//                                                                                    // Uh-oh, an error occurred!
//                                                                                    Log.d(Constants.TAG, "onFailure: did not delete image file"+storageImgRef.getPath());
//                                                                                }
//                                                                            });
//                                                                        }
//
//                                                                         */
//                                                                       /* Log.i(Constants.TAG, String.valueOf(mapView.getOverlays().size()));
//                                                                        for(int i=0;i<mapView.getOverlays().size();i++){
//                                                                            Overlay overlay=mapView.getOverlays().get(i);
//                                                                            if(overlay instanceof Marker){
//                                                                                if(((Marker) overlay).getId().equals(placemark.mId))
//                                                                                mapView.getOverlays().remove(overlay);
//                                                                            }
//                                                                        }
//
//                                                                        */
//
//
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            Log.i(Constants.TAG, eachPoint.mName);
//                                                                            if (eachPoint.mName.equals(pname)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mName);
//                                                                                Log.i(Constants.TAG, pname);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "RID ID: " + pname + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                //To delete corresponding row from the Excel worksheet
//                                                                                if (sheet2 != null) {
//                                                                                    int cr = sheet2.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals(pname)) {
//                                                                                                sheet2.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!RIDidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                    if (RIDidList.contains(pname)) {
//                                                                                                        --crsh2;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                }
//
//                                                                                Log.i(Constants.TAG, "open crsh2: " + crsh2);
//                                                                                mapView.invalidate();
//
//                                                                                alertDialog.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//                                                                        if (sheet2 != null) {
//                                                                            int cr = sheet2.getRows();
//                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                            for (int j = 1; j < cr; j++) {
//                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                if (cells.length > 0) {
//                                                                                    if (cells[0].getContents().length() == 0) {
//                                                                                        sheet2.removeRow(j);
//                                                                                        Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                        //break;
//                                                                                    }
//                                                                                } else {
//                                                                                    sheet2.removeRow(j);
//                                                                                    Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                }
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//
//                                                                        String[] splitrcs = pname.split(" ");
//                                                                        String rcsid = "RCS " + splitrcs[1];
//                                                                        Log.i(Constants.TAG, rcsid);
//
//                                                                        //To delete corresponding RCS details along with RID data
//                                                                        AlertDialog.Builder alertDialogBuilderpRCS = new AlertDialog.Builder(Home.this);
//                                                                        alertDialogBuilderpRCS.setCancelable(false);
//                                                                        alertDialogBuilderpRCS
//                                                                                .setTitle("Delete RCS?")
//                                                                                .setMessage("Do you want to delete RCS of this data?")
//                                                                                .setCancelable(false)
//
//                                                                                .setPositiveButton("Yes",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//
//                                                                                                ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                                for (KmlFeature eachPoint : pointList) {
//                                                                                                    Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                    if (eachPoint.mName.equals(rcsid)) {
//                                                                                                        Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                        Log.i(Constants.TAG, rcsid);
//
//                                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals(rcsid)) {
//                                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                                            }
//                                                                                                        }
//                                                                                                        mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                                        Toast.makeText(Home.this, "RCS ID: " + rcsid + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                                        marker.remove(mapView);
//                                                                                                        //mapView.getOverlays().remove(overlay);
//                                                                                                        //To delete corresponding RCS row from the Excel worksheet
//                                                                                                        if (sheet3 != null) {
//                                                                                                            int cr = sheet3.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet3.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(rcsid)) {
//                                                                                                                        sheet3.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RCSidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//                                                                                                                            if (RCSidList.contains(rcsid)) {
//                                                                                                                                --crsh3;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                            Log.i(Constants.TAG, "open crsh3: " + crsh3);
//                                                                                                        }
//
//
//                                                                                                        mapView.invalidate();
//
//                                                                                                        alertDialog.dismiss();
//                                                                                                        openLocalFileDialog(true);
//                                                                                                        break;
//                                                                                                    }
//                                                                                                }
//
//                                                                                                if (sheet3 != null) {
//                                                                                                    int cr = sheet3.getRows();
//                                                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                                                        if (cells.length > 0) {
//                                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                                sheet3.removeRow(j);
//                                                                                                                Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                                                //break;
//                                                                                                            }
//                                                                                                        } else {
//                                                                                                            sheet3.removeRow(j);
//                                                                                                            Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                                        }
//                                                                                                    }
//                                                                                                }
//
//
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("No",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilderpRCS.create();
//
//                                                                        // show it
//                                                                        alertDialog.show();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit RID details after opening the file.
//                                buttoneditrid.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit rid button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderEdit.setCancelable(false);
//                                                alertDialogBuilderEdit
//                                                        .setTitle("Edit RID Details?")
//                                                        .setMessage("Do you want to edit this RID?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        openLocalFileDialogRid(1, currentDateandTime, latLng, pname, strFileName12, strFileName13, strFileName14, strFileName15, strFileName16, strFileName17, strFileName18, strFileName19, strFileName20, strFileName21, strFileName22, strFileName23, strFileName24, strFileName25, strFileName26, strFileName27, strFileName28, strFileName29, strFileName30, strFileName42, strFileName44, 1);
//                                                                        dialog.cancel();
//                                                                        alertDialog.dismiss();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialog.show();
//
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up track details as markers
//                    else if (pname.equals(pdes)) {
//                        marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Track without Chainage");
//                                Toast.makeText(Home.this, "Track Name: " + pname, Toast.LENGTH_SHORT).show();
//                                return true;
//                            }
//                        });
//                    }
//                    //To set up RCS details as markers with table in the dialog box
//                    else if (pdes.contains("Roadway width:")) {
//
//                        RCSidList.add(pname);
//                        Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//
//                        marker.setIcon(getResources().getDrawable(R.drawable.twotone_pin_drop_black_48));
//                        marker.setId(pname);
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Road cross section");
//                                //Toast.makeText(Home.this, "onMarkerClick", Toast.LENGTH_SHORT).show();
//                                LayoutInflater li = LayoutInflater.from(Home.this);
//                                View promptsView = li.inflate(R.layout.dialog_view_rid, null);
//                                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
//                                TableLayout p_table = promptsView.findViewById(R.id.p_table);
//                                TableLayout rid_table = promptsView.findViewById(R.id.rid_table);
//                                TextView p_title = promptsView.findViewById(R.id.p_title);
//                                TextView p_description = promptsView.findViewById(R.id.p_description);
//                                TextView p_subdescription = promptsView.findViewById(R.id.p_subdescription);
//                                TextView p_ptype = promptsView.findViewById(R.id.p_ptype);
//                                TextView p_desc = promptsView.findViewById(R.id.p_desc);
//                                Button buttondel = promptsView.findViewById(R.id.buttondel);
//                                Button buttonedit = promptsView.findViewById(R.id.buttonedit);
//                                //buttondel.setVisibility(View.GONE);
//                                //buttonedit.setVisibility(View.GONE);
//                                int index = pdes.lastIndexOf("\n");
//                                //To display the RCS details as table after opening the file
//                                p_title.setText(pname);
//                                Log.i(Constants.TAG, pname);
//                                p_desc.setText(pdes.substring(0, index));
//                                p_ptype.setText("Road cross section");
//                                p_description.setText(String.format("%.4f", lt) + "," + String.format("%.4f", lng));
//                                String[] strlst = pdes.split("\n");
//                                p_subdescription.setText(strlst[(strlst.length - 1)]);
//                                p_table.setVisibility(View.VISIBLE);
//                                rid_table.setVisibility(View.GONE);
//                                Log.i(Constants.TAG, strlst[0]);
//                                //To extract RCS details from the String data
//                                String[] strrc = strlst[0].split(":");
//                                Log.i(Constants.TAG, strrc[1].trim());
//                                Log.i(Constants.TAG, strlst[1]);
//                                String[] strnol = strlst[1].split(":");
//                                Log.i(Constants.TAG, strnol[1].trim());
//                                String[] strnoln = strnol[1].trim().split(" ");
//                                Log.i(Constants.TAG, strnoln[0].trim());
//                                Log.i(Constants.TAG, strnoln[1].trim());
//                                Log.i(Constants.TAG, strnoln[2].trim());
//                                //Log.i(Constants.TAG, strlst[1]);
//                                Log.i(Constants.TAG, strlst[2]);
//                                String[] strsdl = strlst[2].trim().split(" ");
//                                Log.i(Constants.TAG, strsdl[2]);
//                                Log.i(Constants.TAG, strlst[3]);
//                                String[] strsdr = strlst[3].trim().split(" ");
//                                Log.i(Constants.TAG, strsdr[2]);
//                                Log.i(Constants.TAG, strlst[4]);
//                                String[] strfpl = strlst[4].trim().split(" ");
//                                Log.i(Constants.TAG, strfpl[1]);
//                                Log.i(Constants.TAG, strlst[5]);
//                                String[] strfpr = strlst[5].trim().split(" ");
//                                Log.i(Constants.TAG, strfpr[1]);
//                                Log.i(Constants.TAG, strlst[6]);
//                                String[] strslhs, strcw, strsrhs, strrw, strcwlhs, strcwrhs, strm;
//                                String strslhsv = "0.0", strcwv = "", strsrhsv = "0.0", strrwv = "", strcwlhsv = "", strcwrhsv = "", strmv = "";
//                                if (strnoln[1].trim().equals("Undivided") && strlst[6].contains("Shoulder(LHS)")) {
//
//                                    strslhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strslhs[1]);
//                                    strslhsv = strslhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strcw = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strcw[1]);
//                                    strcwv = strcw[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strsrhs = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strsrhs[1]);
//                                    strsrhsv = strsrhs[1];
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strrw = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                } else if (strnoln[1].trim().equals("Undivided") && strlst[6].contains("Carriageway")) {
//                                    //strslhs= new String[]{""};
//                                    strcw = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strcw[1]);
//                                    strcwv = strcw[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strrw = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                } else if (strnoln[1].trim().equals("Divided") && strlst[6].contains("Shoulder(LHS)")) {
//
//                                    strslhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strslhs[1]);
//                                    strslhsv = strslhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strcwlhs = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwlhs[1]);
//                                    strcwlhsv = strcwlhs[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strm = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strm[1]);
//                                    strmv = strm[1];
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strcwrhs = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwrhs[1]);
//                                    strcwrhsv = strcwrhs[1];
//                                    Log.i(Constants.TAG, strlst[10]);
//                                    strsrhs = strlst[10].trim().split(" ");
//                                    Log.i(Constants.TAG, strsrhs[1]);
//                                    strsrhsv = strsrhs[1];
//                                    Log.i(Constants.TAG, strlst[11]);
//                                    strrw = strlst[11].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//                                } else if (strnoln[1].trim().equals("Divided") && strlst[6].contains("Carriageway")) {
//
//                                    //strslhs = strlst[6].trim().split(" ");
//                                    //Log.i(Constants.TAG, strslhs[1]);
//                                    //Log.i(Constants.TAG, strlst[6]);
//                                    strcwlhs = strlst[6].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwlhs[1]);
//                                    strcwlhsv = strcwlhs[1];
//                                    Log.i(Constants.TAG, strlst[7]);
//                                    strm = strlst[7].trim().split(" ");
//                                    Log.i(Constants.TAG, strm[1]);
//                                    strmv = strm[1];
//                                    Log.i(Constants.TAG, strlst[8]);
//                                    strcwrhs = strlst[8].trim().split(" ");
//                                    Log.i(Constants.TAG, strcwrhs[1]);
//                                    strcwrhsv = strcwrhs[1];
//                                    //Log.i(Constants.TAG, strlst[10]);
//                                    //strsrhs = strlst[10].trim().split(" ");
//                                    //Log.i(Constants.TAG, strsrhs[1]);
//                                    Log.i(Constants.TAG, strlst[9]);
//                                    strrw = strlst[9].trim().split(" ");
//                                    Log.i(Constants.TAG, strrw[2]);
//                                    strrwv = strrw[2];
//
//                                }
//
//                                String finalStrslhsv = strslhsv;
//                                String finalStrcwv = strcwv;
//                                String finalStrsrhsv = strsrhsv;
//                                String finalStrrwv = strrwv;
//                                String finalStrcwlhsv = strcwlhsv;
//                                String finalStrcwrhsv = strcwrhsv;
//                                String finalStrmv = strmv;
//                                // set prompts.xml to alertdialog builder
//                                //alertDialogBuilder.setView(spinner);
//                                alertDialogBuilder.setView(promptsView);
//                                alertDialogBuilder.setCancelable(false);
//                                //alertDialogBuilder.setFinishOnTouchOutside(false);
//
//
//                                alertDialogBuilder
//                                        .setTitle("Details")
//                                        .setCancelable(false)
//
//                                        .setNegativeButton("OK",
//                                                new DialogInterface.OnClickListener() {
//                                                    public void onClick(DialogInterface dialog, int id) {
//                                                        dialog.cancel();
//                                                    }
//                                                });
//
//                                // create alert dialog
//                                AlertDialog alertDialog = alertDialogBuilder.create();
//
//                                //To delete RCS details after opening file
//                                buttondel.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "delete RCS button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderDel = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderDel.setCancelable(false);
//                                                alertDialogBuilderDel
//                                                        .setTitle("Delete RCS data?")
//                                                        .setMessage("Do you want to delete this data?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        //removed commented code here
//
//                                                                        ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                        for (KmlFeature eachPoint : pointList) {
//                                                                            Log.i(Constants.TAG, eachPoint.mName);
//                                                                            if (eachPoint.mName.equals(pname)) {
//                                                                                Log.i(Constants.TAG, eachPoint.mName);
//                                                                                Log.i(Constants.TAG, pname);
//                                                                                mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                Toast.makeText(Home.this, "RCS ID: " + pname + " Deleted..", Toast.LENGTH_SHORT).show();
//                                                                                marker.remove(mapView);
//                                                                                //mapView.getOverlays().remove(overlay);
//                                                                                //To delete corresonding row from the Excel worksheet
//                                                                                if (sheet3 != null) {
//                                                                                    int cr = sheet3.getRows();
//                                                                                    Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                        Cell[] cells = sheet3.getRow(j);
//                                                                                        if (cells.length > 0) {
//                                                                                            if (cells[0].getContents().equals(pname)) {
//                                                                                                sheet3.removeRow(j);
//                                                                                                //break;
//                                                                                                if (!RCSidList.isEmpty()) {
//                                                                                                    Log.i(Constants.TAG, "RCSidList:" + RCSidList.size());
//                                                                                                    if (RCSidList.contains(pname)) {
//                                                                                                        --crsh3;
//                                                                                                    }
//                                                                                                }
//                                                                                            }
//                                                                                        }
//                                                                                    }
//                                                                                    Log.i(Constants.TAG, "open crsh3: " + crsh3);
//                                                                                }
//
//
//                                                                                mapView.invalidate();
//
//                                                                                alertDialog.dismiss();
//                                                                                openLocalFileDialog(true);
//                                                                                break;
//                                                                            }
//                                                                        }
//                                                                        if (sheet3 != null) {
//                                                                            int cr = sheet3.getRows();
//                                                                            Log.i(Constants.TAG, "No. of rows in sheet3: " + cr);
//                                                                            for (int j = 1; j < cr; j++) {
//                                                                                Cell[] cells = sheet3.getRow(j);
//                                                                                if (cells.length > 0) {
//                                                                                    if (cells[0].getContents().length() == 0) {
//                                                                                        sheet3.removeRow(j);
//                                                                                        Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                        //break;
//                                                                                    }
//                                                                                } else {
//                                                                                    sheet3.removeRow(j);
//                                                                                    Log.i(Constants.TAG, "Removed RCS blank row: " + j);
//                                                                                }
//                                                                            }
//                                                                        }
//
//
//                                                                        dialog.cancel();
//
//                                                                        String[] splitrid = pname.split(" ");
//                                                                        String ridid = "RID " + splitrid[1];
//                                                                        Log.i(Constants.TAG, ridid);
//
//                                                                        //To delete corresponding RID along with RCS
//                                                                        AlertDialog.Builder alertDialogBuilderpRID = new AlertDialog.Builder(Home.this);
//                                                                        alertDialogBuilderpRID.setCancelable(false);
//                                                                        alertDialogBuilderpRID
//                                                                                .setTitle("Delete RID?")
//                                                                                .setMessage("Do you want to delete RID of this data?")
//                                                                                .setCancelable(false)
//
//                                                                                .setPositiveButton("Yes",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//
//                                                                                                ArrayList<KmlFeature> pointList = mKmlDocument.mKmlRoot.mItems;
//                                                                                                for (KmlFeature eachPoint : pointList) {
//                                                                                                    Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                    if (eachPoint.mName.equals(ridid)) {
//                                                                                                        Log.i(Constants.TAG, eachPoint.mName);
//                                                                                                        Log.i(Constants.TAG, ridid);
//
//                                                                                                        for (int i = 0; i < mapView.getOverlays().size(); i++) {
//                                                                                                            Overlay overlay = mapView.getOverlays().get(i);
//                                                                                                            if (overlay instanceof Marker && ((Marker) overlay).getId().equals(ridid)) {
//                                                                                                                mapView.getOverlays().remove(overlay);
//                                                                                                            }
//                                                                                                        }
//                                                                                                        mKmlDocument.mKmlRoot.removeItem(pointList.indexOf(eachPoint));
//                                                                                                        Toast.makeText(Home.this, "RID ID: " + ridid + " Deleted..", Toast.LENGTH_SHORT).show();
//
//                                                                                                        marker.remove(mapView);
//                                                                                                        //mapView.getOverlays().remove(overlay);
//                                                                                                        //To delete corresponding row from the Excel worksheet
//                                                                                                        if (sheet2 != null) {
//                                                                                                            int cr = sheet2.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(ridid)) {
//                                                                                                                        sheet2.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RIDidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                                            if (RIDidList.contains(ridid)) {
//                                                                                                                                --crsh2;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                        }
//                                                                                                        if (sheet2 != null) {
//                                                                                                            int cr = sheet2.getRows();
//                                                                                                            Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                            for (int j = 1; j < cr; j++) {
//                                                                                                                Cell[] cells = sheet2.getRow(j);
//                                                                                                                if (cells.length > 0) {
//                                                                                                                    if (cells[0].getContents().equals(ridid)) {
//                                                                                                                        sheet2.removeRow(j);
//                                                                                                                        //break;
//                                                                                                                        if (!RIDidList.isEmpty()) {
//                                                                                                                            Log.i(Constants.TAG, "RIDidList:" + RIDidList.size());
//                                                                                                                            if (RIDidList.contains(ridid)) {
//                                                                                                                                --crsh2;
//                                                                                                                            }
//                                                                                                                        }
//                                                                                                                    }
//                                                                                                                }
//                                                                                                            }
//                                                                                                        }
//
//                                                                                                        Log.i(Constants.TAG, "open crsh2: " + crsh2);
//                                                                                                        mapView.invalidate();
//
//                                                                                                        alertDialog.dismiss();
//                                                                                                        openLocalFileDialog(true);
//                                                                                                        break;
//                                                                                                    }
//                                                                                                }
//                                                                                                if (sheet2 != null) {
//                                                                                                    int cr = sheet2.getRows();
//                                                                                                    Log.i(Constants.TAG, "No. of rows in sheet2: " + cr);
//                                                                                                    for (int j = 1; j < cr; j++) {
//                                                                                                        Cell[] cells = sheet2.getRow(j);
//                                                                                                        if (cells.length > 0) {
//                                                                                                            if (cells[0].getContents().length() == 0) {
//                                                                                                                sheet2.removeRow(j);
//                                                                                                                Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                                                //break;
//                                                                                                            }
//                                                                                                        } else {
//                                                                                                            sheet2.removeRow(j);
//                                                                                                            Log.i(Constants.TAG, "Removed RID blank row: " + j);
//                                                                                                        }
//                                                                                                    }
//                                                                                                }
//
//
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        })
//                                                                                .setNegativeButton("No",
//                                                                                        new DialogInterface.OnClickListener() {
//                                                                                            public void onClick(DialogInterface dialog, int id) {
//                                                                                                dialog.cancel();
//                                                                                            }
//                                                                                        });
//                                                                        // create alert dialog
//                                                                        AlertDialog alertDialog = alertDialogBuilderpRID.create();
//
//                                                                        // show it
//                                                                        alertDialog.show();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderDel.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                //To edit RCS details after opening file
//                                buttonedit.setOnClickListener(
//                                        new View.OnClickListener() {
//                                            @Override
//                                            public void onClick(View v) {
//                                                Log.i(Constants.TAG, "edit rcs button clicked on open");
//                                                Log.i(Constants.TAG, pname);
//                                                AlertDialog.Builder alertDialogBuilderEdit = new AlertDialog.Builder(Home.this);
//                                                alertDialogBuilderEdit.setCancelable(false);
//                                                alertDialogBuilderEdit
//                                                        .setTitle("Edit RCS Details?")
//                                                        .setMessage("Do you want to edit this RCS?")
//                                                        .setCancelable(false)
//
//                                                        .setPositiveButton("Yes",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//
//                                                                        openLocalFileDialogRcs(1, p_subdescription.getText().toString(), latLng, pname, strrc[1].trim(), strnoln[0].trim(), strnoln[1].trim(), strnoln[2].trim(), strsdl[2], strsdr[2], strfpl[1], strfpr[1], finalStrslhsv, finalStrcwv, finalStrsrhsv, finalStrrwv, finalStrcwlhsv, finalStrcwrhsv, finalStrmv, 1);
//                                                                        dialog.cancel();
//                                                                        alertDialog.dismiss();
//
//                                                                    }
//                                                                })
//                                                        .setNegativeButton("No",
//                                                                new DialogInterface.OnClickListener() {
//                                                                    public void onClick(DialogInterface dialog, int id) {
//                                                                        dialog.cancel();
//                                                                    }
//                                                                });
//
//
//                                                // create alert dialog
//                                                AlertDialog alertDialog = alertDialogBuilderEdit.create();
//
//                                                // show it
//                                                alertDialog.show();
//
//                                            }
//                                        });
//
//                                // show it
//                                alertDialog.show();
//
//                                return true;
//                            }
//                        });
//                    } else {
//                        marker.setIcon(getResources().getDrawable(R.drawable.marker_kml_point));
//                        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
//                            @Override
//                            public boolean onMarkerClick(Marker marker, MapView mapView) {
//                                Log.i(Constants.TAG, "onMarkerClick Track with Chainage");
//                                Toast.makeText(Home.this, "Track Name: " + pname + "\n" + pdes, Toast.LENGTH_SHORT).show();
//                                return true;
//                            }
//                        });
//                    }
//                    mapView.getOverlays().add(marker);
//
//                    mapView.invalidate();
//
//                    //Toast.makeText(Home.this, pname, Toast.LENGTH_SHORT).show();
//                    Log.i(Constants.TAG, "pname: " + pname);
//                }
//
//            }
//            String smc = String.valueOf(mc);
//            //Toast.makeText(Home.this, smc, Toast.LENGTH_SHORT).show();
//            Log.i(Constants.TAG, "pname: " + smc);
//            ct = mc + 1;
//            cp = mc + 1;
//        }
//        mapView.invalidate();
//    }
//
//
//    @Override
//    protected void onStart() {
//        super.onStart();
//        Log.i(Constants.TAG, "onStart");
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//                // TODO: Consider calling
//                //    Activity#requestPermissions
//                // here to request the missing permissions, and then overriding
//                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
//                //                                          int[] grantResults)
//                // to handle the case where the user grants the permission. See the documentation
//                // for Activity#requestPermissions for more details.
//                return;
//            }
//            locationManager.registerGnssStatusCallback(mGnssStatusCallback);
//            //locationManager.registerGnssMeasurementsCallback(mGnssMeasurmentscallbak);
//        }
//        /*
//        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//
//
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
//                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//            return;
//        }
//
//        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MINIMUM_TIME_BETWEEN_UPDATES,
//                MINIMUM_DISTANCE_CHANGE_FOR_UPDATES, this);
//
//         */
//    }
//
//    void savePrefs() {
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        SharedPreferences.Editor ed = prefs.edit();
//        ed.putFloat("MAP_ZOOM_LEVEL_F", (float) mapView.getZoomLevelDouble());
//        GeoPoint c = (GeoPoint) mapView.getMapCenter();
//        ed.putFloat("MAP_CENTER_LAT", (float) c.getLatitude());
//        ed.putFloat("MAP_CENTER_LON", (float) c.getLongitude());
//        //View searchPanel = findViewById(R.id.search_panel);
//        //ed.putInt("PANEL_VISIBILITY", searchPanel.getVisibility());
//        MapTileProviderBase tileProvider = mapView.getTileProvider();
//        String tileProviderName = tileProvider.getTileSource().name();
//        ed.putString("TILE_PROVIDER", tileProviderName);
//        ed.putBoolean("NIGHT_MODE", mNightMode);
//        //ed.putInt("ROUTE_PROVIDER", mWhichRouteProvider);
//        ed.apply();
//    }
//
//
//    @Override
//    protected void onSaveInstanceState(Bundle outState) {
//        super.onSaveInstanceState(outState);
//        outState.putParcelable("location", myLocationOverlay.getLocation());
//        //outState.putBoolean("tracking_mode", mTrackingMode);
//        outState.putParcelable("start", startPoint);
//        outState.putParcelable("destination", destinationPoint);
//        outState.putParcelableArrayList("viapoints", viaPoints);
//        //STATIC - outState.putParcelable("road", mRoad);
//        //STATIC - outState.putParcelableArrayList("poi", mPOIs);
//        //STATIC - outState.putParcelable("kml", mKmlDocument);
//        //STATIC - outState.putParcelable("friends", mFriends);
//        //mFriendsManager.onSaveInstanceState(outState);
//
//        savePrefs();
//    }
//
//
//    boolean startLocationUpdates() {
//        boolean result = false;
//        for (final String provider : locationManager.getProviders(true)) {
//            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
//                locationManager.requestLocationUpdates(provider, MINIMUM_TIME_BETWEEN_UPDATES, MINIMUM_DISTANCE_CHANGE_FOR_UPDATES, this);
//                result = true;
//            }
//        }
//        return result;
//    }
//
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//        Log.i(Constants.TAG, "onResume");
//        /*
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
//                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this,
//                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//
//            return;
//        }
//        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MINIMUM_TIME_BETWEEN_UPDATES,
//                MINIMUM_DISTANCE_CHANGE_FOR_UPDATES, this);
//        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));
//        //add
//        mLocationOverlay.enableMyLocation();
//
//         */
//        boolean isOneProviderEnabled = startLocationUpdates();
//        myLocationOverlay.setEnabled(isOneProviderEnabled);
//
//        IntentFilter filter = new IntentFilter();
//        filter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
//        registerReceiver(stateReceiver, filter);
//    }
//
//
//    @Override
//    protected void onPause() {
//        super.onPause();
//        //myLocationOverlay.disableLocation();
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
//            locationManager.removeUpdates(this);
//        }
//        //TODO: mSensorManager.unregisterListener(this);
//        //mFriendsManager.onPause();
//        savePrefs();
//        Log.i(Constants.TAG, "onPause");
//        unregisterReceiver(stateReceiver);
//    }
//
//
//    @Override
//    protected void onStop() {
///*
//        try {
//            if(workbook!=null) {
//                workbook.write();
//                workbook.close();
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        } catch (WriteException e) {
//         e.printStackTrace();
//        }
//        listdata.clear();
//        listdatarcs.clear();
//        listdatarid.clear();
//*/
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            locationManager.unregisterGnssStatusCallback(
//                    mGnssStatusCallback
//            );
//        }
//        super.onStop();
//        Log.i(Constants.TAG, "onStop");
//        //Toast.makeText(EIS.this, "Please turn off location access to save power.", Toast.LENGTH_LONG).show();
//        //Intent intent=new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
//        //startActivity(intent);
//    }
//
//
//    @Override
//    protected void onRestart() {
//        super.onRestart();
//        Log.i(Constants.TAG, "onRestart");
//    }
//
//
//    @Override
//    protected void onDestroy() {
//        super.onDestroy();
//        Log.i(Constants.TAG, "onDestroy");
//    }
//
//
//    @Override
//    public void onBackPressed() {
//        Log.d(Constants.TAG, "onBackPressed Called");
//        Intent setIntent = new Intent(Intent.ACTION_MAIN);
//        setIntent.addCategory(Intent.CATEGORY_HOME);
//        setIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//        startActivity(setIntent);
//    }
//
//
//    //------------ LocationListener implementation
//    private final NetworkLocationIgnorer mIgnorer = new NetworkLocationIgnorer();
//    long mLastTime = 0; // milliseconds
//    double mSpeed = 0.0; // km/h
//
//    //To update track recording during every location updates occured
//    @Override
//    public void onLocationChanged(Location location) {
//        Log.i(Constants.TAG, "onLocationChanged");
//
//        if (location != null) {
//
//
//            if (!location.hasSpeed()) {
//                // if just standing no need to proceed
//                Log.i(Constants.TAG, "returns no speed");
//                return;
//            }
//            long currentTime = System.currentTimeMillis();
//            if (mIgnorer.shouldIgnore(location.getProvider(), currentTime)) {
//                Log.i(Constants.TAG, "returns ignorer");
//                return;
//            }
//
//            double dT = currentTime - mLastTime;
//            //if less than 2 sec no update
//            if (dT < 2000.0) {
//                Log.i(Constants.TAG, "returns less than 2 sec");
//                //Toast.makeText(this, pLoc.getProvider()+" dT="+dT, Toast.LENGTH_SHORT).show();
//                return;
//            }
//            mLastTime = currentTime;
//
//            //GeoPoint newLocation = new GeoPoint(location);
//            //san uncomment
//            //Log.i("onLocationChanged:", "" + location.getLatitude() + ", " + location.getLongitude());
//
//            center = new GeoPoint(location.getLatitude(), location.getLongitude());
//            if (!myLocationOverlay.isEnabled()) {
//                //we get the location for the first time:
//                myLocationOverlay.setEnabled(true);
//                mapView.getController().animateTo(center);
//            }
//
//            //Change colour of direction arrow to red
//            Bitmap bitmapNotMoving = BitmapFactory.decodeResource(getResources(), R.drawable.baseline_navigation_red2_48dp);
//            //Bitmap bitmapMoving = BitmapFactory.decodeResource(getResources(), R.drawable.marker_jn);
//            myLocationOverlay.setDirectionArrow(bitmapNotMoving);
//
//            if (locationst != null) {
//                float distanceTemp = locationst.distanceTo(location);
//                // if not less than 2 meter no update
//                if (distanceTemp < 2.0f) {
//                    return;
//                }
//            }
//
//
//            GeoPoint prevLocation = myLocationOverlay.getLocation();
//            myLocationOverlay.setLocation(center);
//
//            myLocationOverlay.setAccuracy((int) location.getAccuracy());
//
//            if (mIsRecordingTrack) {
//                Log.i(Constants.TAG, "mIsRecordingTrack true");
//                mapView.getController().animateTo(center);
//
//
//                Log.i(Constants.TAG, result1[0]);
//                Log.i(Constants.TAG, resultc[0]);
//                String distd = String.valueOf(distance);
//                Log.i(Constants.TAG, distd);
//                recordCurrentLocationInTrack(result1[0], resultc[0], center, 1);
//                //addMarker(center);
//                //mapView.getController().animateTo(center);
//
//
//                //if(prevLocation!=null) {
//                //   double latitude = prevLocation.getLatitude();
//                //   double longitude = prevLocation.getLongitude();
//                //   locationst.setLatitude(latitude);
//                //  locationst.setLongitude(longitude);
//                //}
//
//                if ((locationst != null) && (prevLocation != null) && location.getProvider().equals(LocationManager.GPS_PROVIDER)) {
//                    String distb = String.valueOf(distance);
//                    Log.i(Constants.TAG, distb);
//                    distance = distance + locationst.distanceTo(location);
//                    //distance=distance/1000.0;
//                    String dist = String.format("%.3f", distance);
//                    //String dist=String.valueOf(distance);
//                    String locst = locationst.toString();
//                    Log.i(Constants.TAG, locst);
//                    Log.i(Constants.TAG, dist);
//                    locationst = location;
//                    mSpeed = location.getSpeed() * 3.6;
//                    long speedInt = Math.round(mSpeed);
//                    TextView speedTxt = findViewById(R.id.textView);
//                    speedTxt.setText("Speed: " + speedInt + " km/h   " + "Distance: " + dist + " m");
//
//                    //TODO: check if speed is not too small
//                    if (mSpeed >= 0.1) {
//                        mAzimuthAngleSpeed = location.getBearing();
//                        myLocationOverlay.setBearing(mAzimuthAngleSpeed);
//                    }
//                }
//
//
//                //viaPoints.add(center);
//
//                //line = new Polyline();
//                //line.setPoints(viaPoints);
//                //mapView.getOverlayManager().clear();
//                //mapView.getOverlayManager().add(0,line);
//            } else {
//                Log.i(Constants.TAG, "mIsRecordingTrack false");
//                //locationManager.removeUpdates(this);
//            }
//
//        }
//    }
//
//
//    //To set different colors for different tracks
//    static int[] TrackColor = {
//            Color.CYAN - 0x20000000, Color.BLUE - 0x20000000, Color.MAGENTA - 0x20000000, Color.RED - 0x20000000, Color.GREEN - 0x20000000
//    };
//
//    //To create track as KML poly line
//    KmlTrack createTrack(String id, String name, String trackdetails, int tmp) {
//        Log.i(Constants.TAG, "createTrack");
//        Log.i(Constants.TAG, trackdetails);
//        KmlTrack t = new KmlTrack();
//        KmlPlacemark p = new KmlPlacemark();
//        p.mId = id;
//        p.mName = name;
//        if (trackdetails.equals("")) {
//            p.mDescription = name;
//        } else if (tmp == 1) {
//            p.mDescription = "Chainage: " + trackdetails + " km";
//        } else {
//            p.mDescription = trackdetails;
//        }
//        p.mGeometry = t;
//        mKmlDocument.mKmlRoot.add(p);
//        //set a color to this track by creating a style:
//        if (colorst > 5)
//            colorst = 0;
//        else
//            colorst++;
//        Style s = new Style();
//        int color;
//        try {
//            //color = Integer.parseInt(id);
//            color = colorst;
//            color = color % TrackColor.length;
//            color = TrackColor[color];
//        } catch (NumberFormatException e) {
//            color = Color.GREEN - 0x20000000;
//        }
//        s.mLineStyle = new LineStyle(color, 8.0f);
//        String styleId = mKmlDocument.addStyle(s);
//        p.mStyle = styleId;
//        return t;
//    }
//
//    //To record track during each loaction updates
//    void recordCurrentLocationInTrack(String trackName, String trackdetails, GeoPoint currentLocation, int tmp) {
//        Log.i(Constants.TAG, "recordCurrentLocationInTrack");
//        Log.i(Constants.TAG, trackdetails);
//        String trackId = String.valueOf(trackName + trackdetails);
//        Log.i(Constants.TAG, trackId);
//        //Find the KML track in the current KML structure - and create it if necessary:
//        KmlTrack t;
//        KmlFeature f = mKmlDocument.mKmlRoot.findFeatureId(trackId, false);
//
//        if (f == null) {
//            t = createTrack(trackId, trackName, trackdetails, tmp);
//        } else if (!(f instanceof KmlPlacemark)) {
//            Log.i(Constants.TAG, "f == null");
//            //id already defined but is not a PlaceMark
//            return;
//        } else {
//            Log.i(Constants.TAG, "f == null");
//            KmlPlacemark p = (KmlPlacemark) f;
//            if (!(p.mGeometry instanceof KmlTrack))
//                //id already defined but is not a Track
//                return;
//            else
//                t = (KmlTrack) p.mGeometry;
//        }
//        //TODO check if current location is really different from last point of the track
//        //record in the track the current location at current time:
//        t.add(currentLocation, new Date());
//
//
//        //refresh KML:
//        updateUIWithKml(1);
//    }
//
//    Style buildDefaultStyle(int stst) {
//        Drawable defaultKmlMarker;
//        if (stst == 1)
//            defaultKmlMarker = ResourcesCompat.getDrawable(getResources(), R.drawable.a11, null);
//        else
//            defaultKmlMarker = ResourcesCompat.getDrawable(getResources(), R.drawable.a11, null);
//        //defaultKmlMarker = ResourcesCompat.getDrawable(getResources(), R.drawable.marker_kml_point, null);
//        Bitmap bitmap = ((BitmapDrawable) defaultKmlMarker).getBitmap();
//        return new Style(bitmap, 0x901010AA, 3.0f, 0x20AA1010);
//    }
//
//
//    @Override
//    public void onStatusChanged(String provider, int status, Bundle extras) {
//        Log.i(Constants.TAG, "onStatusChanged");
//    }
//
//    @Override
//    public void onProviderEnabled(String provider) {
//        Log.i(Constants.TAG, "onProviderEnabled");
//        Toast.makeText(Home.this, "GPS turned on. Press back button to view map..", Toast.LENGTH_LONG).show();
//
//    }
//
//    @Override
//    public void onProviderDisabled(String provider) {
//        Log.i(Constants.TAG, "onProviderDisabled");
//        AlertDialog mDialog = new AlertDialog.Builder(Home.this)
//                .setTitle("Location services disabled")
//                .setMessage("GetMap needs access to your location. Please turn on location access.")
//                .setIcon(R.drawable.ic_menu_mylocation)
//                .setPositiveButton("Settings", new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog, int id) {
//                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
//                        startActivity(intent);
//                    }
//                })
//                .setNegativeButton("Cancel", null)
//                .show();
//
//        WindowManager.LayoutParams layoutParams = mDialog.getWindow().getAttributes();
//        layoutParams.dimAmount = 0.1f;
//        mDialog.getWindow().setAttributes(layoutParams);
//        mDialog.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
//    }
//
//    private class UpdateRoadTask extends AsyncTask<Object, Void, Road[]> {
//
//        @Override
//        protected Road[] doInBackground(Object... params) {
//            Log.i(Constants.TAG, "doInBackground");
//            @SuppressWarnings("unchecked")
//            ArrayList<GeoPoint> waypoints = (ArrayList<GeoPoint>) params[0];
//            RoadManager roadManager = new OSRMRoadManager(Home.this);
//            return roadManager.getRoads(waypoints);
//        }
//
//        @Override
//        protected void onPostExecute(Road[] roads) {
//            Log.i(Constants.TAG, "onPostExecute");
//            double minLength = 0;
//            Road bestRoad = null;
//            //mRoads = roads;
//            if (roads == null)
//                return;
//            if (roads[0].mStatus == Road.STATUS_TECHNICAL_ISSUE) {
//                Toast.makeText(Home.this, "Technical issue when getting the route", Toast.LENGTH_SHORT).show();
//            } else if (roads[0].mStatus > Road.STATUS_TECHNICAL_ISSUE) { //functional issues
//                Toast.makeText(Home.this, "No possible route here", Toast.LENGTH_SHORT).show();
//            }
//            List<Overlay> mapOverlays = mapView.getOverlays();
//            for (Road road : roads) {
//                if (road.mLength < minLength || minLength == 0) {
//                    minLength = road.mLength;
//                    bestRoad = road;
//                }
//            }
//
//            String routeDesc = bestRoad.getLengthDurationText(activity, -1);
//            Polyline roadPolyline = RoadManager.buildRoadOverlay(bestRoad);
//            //roadPolyline.setPoints();
//            roadPolyline.setTitle(getString(R.string.app_name) + " - " + routeDesc);
//            roadPolyline.setInfoWindow(new BasicInfoWindow(org.osmdroid.bonuspack.R.layout.bonuspack_bubble, mapView));
//            //mapView.getOverlays().remove(kmlDocument);
//            mapOverlays.add(0, roadPolyline);
//            //mapView.invalidate();
//
//
//            /*
//            Polyline[] mRoadOverlays = new Polyline[roads.length];
//            List<Overlay> mapOverlays = mapView.getOverlays();
//            for (int i = 0; i < roads.length; i++) {
//                Log.i(Constants.TAG, String.valueOf(i));
//
//                roadPolyline = RoadManager.buildRoadOverlay(roads[i]);
//                mRoadOverlays[i] = roadPolyline;
//                String routeDesc = roads[i].getLengthDurationText(Home.this, -1);
//                roadPolyline.setTitle(getString(R.string.app_name) + " - " + routeDesc);
//                roadPolyline.setInfoWindow(new BasicInfoWindow(org.osmdroid.bonuspack.R.layout.bonuspack_bubble, mapView));
//                roadPolyline.setRelatedObject(i);
////                roadPolyline.setOnClickListener(new RoadOnClickListener());
//                mapOverlays.add(1, roadPolyline);
//
//                //selectRoad(0);
//                mapView.invalidate();
//                //we insert the road overlays at the "bottom", just above the MapEventsOverlay,
//                //to avoid covering the other overlays.
//            }
//
//
//            roadOverlay = RoadManager.buildRoadOverlay(roads[0]);
//            String routeDesc = roads[0].getLengthDurationText(Home.this, -1);
//            roadOverlay.setTitle(getString(R.string.app_name) + " - " + routeDesc);
//            roadOverlay.setInfoWindow(new BasicInfoWindow(org.osmdroid.bonuspack.R.layout.bonuspack_bubble, mapView));
//            mapView.getOverlays().clear();
//            mapView.getOverlays().add(0,roadOverlay);
//            mapView.invalidate();
//             */
//
//            Log.i(Constants.TAG, "Polyline ready");
//            //return roadOverlay;
//            Log.i(Constants.TAG, String.valueOf(mapView.getOverlays().size()));
//            if (roadPolyline != null) {
//                Log.i(Constants.TAG, "roadPolyline!=null");
//                KmlDocument kmlDocument1 = new KmlDocument();
//                kmlDocument1.mKmlRoot.addOverlay(roadPolyline, kmlDocument1);
//                File localFile = kmlDocument1.getDefaultPathForAndroid("GetMaP_route.kml");
//                kmlDocument1.saveAsKML(localFile);
//                Log.i(Constants.TAG, "saved GetMaP_route");
//            } else {
//                Log.i(Constants.TAG, "not saved GetMaP_route");
//            }
//        }
//    }
//
//    /*
//        private class MyLocationListener implements LocationListener {
//            @Override
//            public void onLocationChanged(Location location) {
//
//
//            }
//
//            @Override
//            public void onStatusChanged(String provider, int status, Bundle extras) {
//
//            }
//
//            @Override
//            public void onProviderEnabled(String provider) {
//
//            }
//
//            @Override
//            public void onProviderDisabled(String provider) {
//
//            }
//
//        }
//
//
//
//     */
//    @Override
//    public boolean onPrepareOptionsMenu(Menu menu) {
//
//        return true;
//    }
//
//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        // Inflate the menu; this adds items to the action bar if it is present.
//        getMenuInflater().inflate(R.menu.main, menu);
//
//        return true;
//    }
//
//    //To create three dot menu on top of the map screen
//    @Override
//    public boolean onOptionsItemSelected(final MenuItem item) {
//
//        switch (item.getItemId()) {
//            //Menu option to create new project
//            case R.id.action_new:
//                if (st == 0) {
//                    uploadExcelWorkbook();
//                    pidList.clear();
//                    listdata.clear();
//                    listdatarcs.clear();
//                    listdatarid.clear();
//
//                    mIsRecordingTrack = false;
//                    result1[0] = "";
//                    resultc[0] = "";
//                    openLocalFileDialog(true);
//                    mapView.getOverlays().clear();
//                    ct = 1;
//                    cp = 1;
//                    dc = 0;
//                    previd = 0;
//                    crsh1 = 0;
//                    crsh2 = 0;
//                    crsh3 = 0;
//                    setupMap(null);
//                    trackTxt.setText(R.string.current_track);
//                    lstspeedtxt.setVisibility(View.GONE);
//                    speedtxt.setVisibility(View.VISIBLE);
//                    speedtxt.setText(R.string.your_location);
//                    //myLocationOverlay = new DirectedLocationOverlay(this);
//                    //mapView.getOverlays().add(myLocationOverlay);
//                    mKmlDocument = new KmlDocument();
//                    updateUIWithKml(1);
//                    openLocalFileDialog(false);
//                    Toast.makeText(Home.this, "Enter New Project Name..", Toast.LENGTH_LONG).show();
//                    return true;
//                } else {
//
//                    Toast.makeText(Home.this, "Please stop tracking to create new project..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Please stop tracking");
//                    return true;
//                }
//                //To display the list of projects in the cloud server
//            case R.id.action_list:
//                showProjectListForDeletion();
//                return true;
//            case R.id.action_global_track:
//                // show new page for global track
//                //aadhi
//                Intent intent = new Intent(this,TrackingDetails.class);
//                startActivity(intent);
//
//                return true;
//            case R.id.action_version:
//                // do nothing
//                return true;
//            case R.id.action_logout:
//                //To logout the current user. Save and upload current files to cloud server.
//                if (st == 0) {
//                    openLocalFileDialog(true);
//
//                    uploadExcelWorkbook();
//
//                    startActivity(new Intent(this, LoginActivity.class));
//                    overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);
//                    // Set LoggedIn status to false
//                    SaveSharedPreference.setLoggedIn(getApplicationContext(), false);
//                    SharedPreferences sharedPref = getSharedPreferences("myKey", MODE_PRIVATE);
//                    SharedPreferences.Editor editor = sharedPref.edit();
//                    editor.putString("value", "");
//                    editor.putString("valueuid", "");
//                    editor.apply();
//
//                    return true;
//                } else {
//
//                    Toast.makeText(Home.this, "Please stop tracking to logout..", Toast.LENGTH_LONG).show();
//                    Log.i(Constants.TAG, "Please stop tracking");
//                }
//            default:
//                return super.onOptionsItemSelected(item);
//        }
//    }
//
//    @Override
//    public boolean onSupportNavigateUp() {
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
//        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
//                || super.onSupportNavigateUp();
//    }
//
//    public class CustomInfoWindow extends MarkerInfoWindow {
//        public CustomInfoWindow(MapView mapView) {
//            super(R.layout.dialog_view_rid, mapView);
//        }
//    }
//
//    void uploadKMLToServer(File file, String fileName) {
//        try {
//            String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//            String[] split = filename.split(".kml");
//            String strFileName1 = split[0];
//            Uri kmlfile = Uri.fromFile(new File(file.getPath()));
//            StorageReference riversRef = mStorageRef.child(uid + "/" + strFileName1 + "/" + fileName);
//
//            riversRef.putFile(kmlfile)
//                    .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                        @Override
//                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                            // Get a URL to the uploaded content
//                            Uri downloadUrl = taskSnapshot.getUploadSessionUri();
//                            Log.i(Constants.TAG, "KML Upload success");
//                            Log.i(Constants.TAG, downloadUrl.getPath());
//                            // san update excel alongwith KML
//                            //uploadExcelWorkbook();
//                        }
//                    })
//                    .addOnFailureListener(new OnFailureListener() {
//                        @Override
//                        public void onFailure(@NonNull Exception exception) {
//                            // Handle unsuccessful uploads
//                            // ...
//                            Log.i(Constants.TAG, "KML Upload failed");
//                        }
//                    });
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    void loadExcelDatafromFile(File excelFile, String s) {
//        try {
//            workbook1 = Workbook.getWorkbook(excelFile);
//            workbook = Workbook.createWorkbook(excelFile, workbook1);
//
//            Log.i(Constants.TAG, s + "_excel.xls" + " Excel File copied");
//            sheet1 = workbook.getSheet(0);
//            crsh1 = sheet1.getRows() - 1;
//            Log.i(Constants.TAG, crsh1 + " Rows copied from sheet1");
//            sheet2 = workbook.getSheet(1);
//            crsh2 = sheet2.getRows() - 1;
//            Log.i(Constants.TAG, crsh2 + " Rows copied from sheet2");
//            sheet3 = workbook.getSheet(2);
//            crsh3 = sheet3.getRows() - 1;
//            Log.i(Constants.TAG, crsh3 + " Rows copied from sheet3");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
//
//    // delete section
//
//    private void showProjectListForDeletion() {
//        LayoutInflater li = LayoutInflater.from(Home.this);
//        View promptsView = li.inflate(R.layout.dialog_project_list, null);
//        AlertDialog.Builder alertDialogBuilderList = new AlertDialog.Builder(Home.this);
//        projectListView = promptsView.findViewById(R.id.project_list);
//        progressBar = promptsView.findViewById(R.id.progressBar);
//        deleteButton = promptsView.findViewById(R.id.delete_buttons);
//
//        progressBar.setVisibility(View.VISIBLE);
//
//        projectArrayList = new ArrayList<>();
//        selectedProjects = new ArrayList<>();
//        adapter = new CustomAdapter(this, projectArrayList, isDeleteMode);
//
//        // Get the current user UID to identify the folder
//        String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//
//        if (!uid.isEmpty()) {
//            StorageReference listRef = mStorageRef.child(uid);
//
//            listRef.listAll()
//                    .addOnSuccessListener(listResult -> {
//                        for (StorageReference prefix : listResult.getPrefixes()) {
//                            String strFolderName = prefix.getName();
//                            projectArrayList.add(strFolderName);
//                        }
//                        adapter.notifyDataSetChanged();
//                        progressBar.setVisibility(View.GONE);
//                    })
//                    .addOnFailureListener(e -> {
//                        Log.e(Constants.TAG, "listAll failed", e);
//                        progressBar.setVisibility(View.GONE);
//                    });
//        } else {
//            Log.i(Constants.TAG, "UID is null, project list failed");
//            progressBar.setVisibility(View.GONE);
//        }
//
//        projectListView.setAdapter(adapter);
//        projectListView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
//
//        // Handle delete button click
//        deleteButton.setOnClickListener(v -> {
//            if (isDeleteMode) {
//                handleDeleteButtonClick(uid);
//            } else {
//                isDeleteMode = true;
//                deleteButton.setText("Delete the selected items");
//                ((CustomAdapter) adapter).setDeleteMode(true);
//            }
//        });
//
//        // To open project when clicking on the project name in the list
//        projectListView.setOnItemClickListener((parent, view, position, id) -> {
//            if (!isDeleteMode) {
//                String projectName = projectArrayList.get(position);
//                openProject(projectName);
//            } else {
//                boolean currentCheckState = projectListView.isItemChecked(position);
//                projectListView.setItemChecked(position, !currentCheckState);
//            }
//        });
//
//        alertDialogBuilderList.setView(promptsView);
//        alertDialogBuilderList.setCancelable(false)
//                .setTitle("Project List")
//                .setNegativeButton("Cancel", (dialog, id) -> {
//                    isDeleteMode = false;
//                    deleteButton.setText("Delete");
//                    ((CustomAdapter) adapter).setDeleteMode(false);
//                    dialog.cancel();
//                });
//
//        alertDialogFlist = alertDialogBuilderList.create();
//        alertDialogFlist.show();
//    }
//
//
//    private void handleDeleteButtonClick(String uid) {
//        SparseBooleanArray checkedItems = ((CustomAdapter) adapter).getCheckedItems();
//        for (int i = 0; i < checkedItems.size(); i++) {
//            int key = checkedItems.keyAt(i);
//            if (checkedItems.get(key)) {
//                selectedProjects.add(adapter.getItem(key));
//            }
//        }
//
//        if (!selectedProjects.isEmpty()) {
//            new AlertDialog.Builder(Home.this)
//                    .setTitle("Delete Projects")
//                    .setMessage("Are you sure you want to delete the selected projects?")
//                    .setPositiveButton("Yes", (dialog, which) -> deleteSelectedProjects(uid))
//                    .setNegativeButton("No", null)
//                    .show();
//        } else {
//            Toast.makeText(Home.this, "No projects selected for deletion.", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//
//    private void openProject(String projectName) {
//        File filenew = Utils.getDefaultPathForAndroid(projectName + ".kml");
//        if (st == 0) {
//            if (filenew.exists()) {
//                Log.i(Constants.TAG, "KML File Exists in Phone Memory");
//                uploadExcelWorkbook();
//                pidList.clear();
//                listdata.clear();
//                listdatarcs.clear();
//                listdatarid.clear();
//                noden = "";
//                result1[0] = "";
//                resultc[0] = "";
//                ct = 1;
//                cp = 1;
//                dc = 0;
//                mIsRecordingTrack = false;
//                openLocalFileDialog(true);
//                mapView.getOverlays().clear();
//                MapEventsOverlay overlay = new MapEventsOverlay(Home.this);
//                mapView.getOverlays().add(overlay);
//                myLocationOverlay = new DirectedLocationOverlay(Home.this);
//                mapView.getOverlays().add(myLocationOverlay);
//                openFile("file:/" + filenew.toString(), false, false);
//                alertDialogst.dismiss();
//
//                filename = projectName + ".kml";
//                Log.i(Constants.TAG, filename);
//                SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//                prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//                getSupportActionBar().setSubtitle(projectName + ".kml");
//                trackTxt.setText(R.string.current_track);
//                lstspeedtxt.setVisibility(View.GONE);
//                speedtxt.setVisibility(View.VISIBLE);
//                speedtxt.setText(R.string.your_location);
//                File excelFile = new File(Utils.getDefaultPathForAndroid("") + "/" + projectName + "_excel.xls");
//                WorkbookSettings wbSettings = new WorkbookSettings();
//                wbSettings.setLocale(new Locale("en", "EN"));
//                try {
//                    if (excelFile.exists()) {
//                        loadExcelDatafromFile(excelFile, projectName);
//                    } else {
//                        Log.i(Constants.TAG, " ExcelSheet not available");
//                        Toast.makeText(Home.this, "excel not found..", Toast.LENGTH_LONG).show();
//                        downloadExcelFromServer(excelFile, projectName);
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//                alertDialogFlist.dismiss();
//            } else {
//                Log.i(Constants.TAG, "KML File Not Exists in Phone Memory");
//                downloadProjectFromCloud(projectName);
//            }
//        } else {
//            Snackbar.make(projectListView, "Please stop tracking to view your projects..!!!", Snackbar.LENGTH_LONG)
//                    .setAction("Action", null).show();
//            Toast.makeText(Home.this, "Please stop tracking..", Toast.LENGTH_LONG).show();
//            Log.i(Constants.TAG, "Please stop tracking");
//        }
//    }
//
//    private void downloadProjectFromCloud(String projectName) {
//        FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
//        String uid1 = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//        StorageReference storageFileRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid1).child(projectName);
//
//        storageFileRef.listAll()
//                .addOnSuccessListener(listResult -> {
//                    for (StorageReference prefix : listResult.getPrefixes()) {
//                        Log.i(Constants.TAG, "File list" + prefix.toString());
//                        String[] splitlist = prefix.toString().split("/");
//                        String strFileName = splitlist[splitlist.length - 1];
//                        projectFileList.add(strFileName);
//                    }
//
//                    for (StorageReference item : listResult.getItems()) {
//                        Log.i(Constants.TAG, "File list " + item.toString());
//                        String[] splitlist = item.toString().split("/");
//                        String strFileName = splitlist[splitlist.length - 1];
//                        projectFileList.add(strFileName);
//                        Log.i(Constants.TAG, "File list " + strFileName);
//                    }
//                })
//                .addOnFailureListener(e -> Log.i(Constants.TAG, "listAll failed"));
//
//        StorageReference storageRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid1).child(projectName).child(projectName + ".kml");
//        File rootPath = Utils.getDefaultPathForAndroid("");
//        if (!rootPath.exists()) {
//            rootPath.mkdirs();
//        }
//
//        final File localFile = new File(rootPath, projectName + ".kml");
//
//        storageRef.getFile(localFile).addOnSuccessListener(taskSnapshot -> {
//            Log.e(Constants.TAG, "kml file downloaded " + localFile.toString());
//            Toast.makeText(Home.this, "KML file downloaded " + localFile.toString(), Toast.LENGTH_LONG).show();
//
//            for (int i = 0; i < projectFileList.size(); i++) {
//                if (projectFileList.get(i).endsWith(".jpg")) {
//                    File localImgFile = new File(rootPath, projectFileList.get(i));
//                    StorageReference storageImgRef = firebaseStorage.getReferenceFromUrl("gs://reflecting-poet-381606.appspot.com").child(uid1).child(projectName).child(projectFileList.get(i));
//                    storageImgRef.getFile(localImgFile).addOnSuccessListener(taskSnapshot1 -> {
//                        Log.e(Constants.TAG, "image file downloaded " + localImgFile.toString());
//                        Toast.makeText(Home.this, "Image file downloaded " + localImgFile.toString(), Toast.LENGTH_LONG).show();
//                    }).addOnFailureListener(exception -> {
//                        Log.e(Constants.TAG, "unable to downloaded image file " + exception.toString());
//                        Toast.makeText(Home.this, "unable to downloaded image file ", Toast.LENGTH_LONG).show();
//                    });
//                }
//            }
//
//            uploadExcelWorkbook();
//            pidList.clear();
//            listdata.clear();
//            listdatarcs.clear();
//            listdatarid.clear();
//            noden = "";
//            result1[0] = "";
//            resultc[0] = "";
//            ct = 1;
//            cp = 1;
//            dc = 0;
//            mIsRecordingTrack = false;
//            openLocalFileDialog(true);
//            mapView.getOverlays().clear();
//            MapEventsOverlay overlay = new MapEventsOverlay(Home.this);
//            mapView.getOverlays().add(overlay);
//            myLocationOverlay = new DirectedLocationOverlay(Home.this);
//            mapView.getOverlays().add(myLocationOverlay);
//            openFile("file:/" + localFile.toString(), false, false);
//            alertDialogst.dismiss();
//
//            filename = projectName + ".kml";
//            Log.i(Constants.TAG, filename);
//            SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//            prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//            getSupportActionBar().setSubtitle(projectName + ".kml");
//            trackTxt.setText(R.string.current_track);
//            lstspeedtxt.setVisibility(View.GONE);
//            speedtxt.setVisibility(View.VISIBLE);
//            speedtxt.setText(R.string.your_location);
//
//            File excelFile = new File(Utils.getDefaultPathForAndroid("") + "/" + projectName + "_excel.xls");
//            WorkbookSettings wbSettings = new WorkbookSettings();
//            wbSettings.setLocale(new Locale("en", "EN"));
//            try {
//                if (excelFile.exists()) {
//                    loadExcelDatafromFile(excelFile, projectName);
//                } else {
//                    Log.i(Constants.TAG, " ExcelSheet not available in phone memory");
//                    File localExcFile = new File(rootPath, projectName + "_excel.xls");
//                    downloadExcelFromServer(excelFile, projectName);
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//
//            alertDialogFlist.dismiss();
//        }).addOnFailureListener(exception -> {
//            Log.e(Constants.TAG, "unable to downloaded kml file " + exception.toString());
//            Toast.makeText(Home.this, "unable to downloaded kml file ", Toast.LENGTH_LONG).show();
//        });
//
//        alertDialogFlist.dismiss();
//    }
//
//
//    private void deleteSelectedProjects(String uid) {
//        List<Task<Void>> deleteTasks = new ArrayList<>();
//        for (String projectName : selectedProjects) {
//            StorageReference projectRef = mStorageRef.child(uid).child(projectName);
//            deleteTasks.add(deleteFolderAndFiles(projectRef));
//        }
//
//        Tasks.whenAll(deleteTasks)
//                .addOnCompleteListener(task -> updateUIAfterDeletion());
//    }
//
//    private Task<Void> deleteFolderAndFiles(StorageReference ref) {
//        TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
//        ref.listAll()
//                .addOnSuccessListener(listResult -> {
//                    List<Task<Void>> deleteTasks = new ArrayList<>();
//
//                    for (StorageReference item : listResult.getItems()) {
//                        deleteTasks.add(item.delete().addOnFailureListener(e -> handleDeletionFailure(e, item, taskCompletionSource)));
//                    }
//                    for (StorageReference prefix : listResult.getPrefixes()) {
//                        deleteTasks.add(deleteFolderAndFiles(prefix).addOnFailureListener(e -> handleDeletionFailure(e, prefix, taskCompletionSource)));
//                    }
//                    deleteTasks.add(ref.delete().addOnFailureListener(e -> handleDeletionFailure(e, ref, taskCompletionSource)));
//
//                    Tasks.whenAll(deleteTasks)
//                            .addOnSuccessListener(aVoid -> taskCompletionSource.setResult(null))
//                            .addOnFailureListener(taskCompletionSource::setException);
//                })
//                .addOnFailureListener(taskCompletionSource::setException);
//        return taskCompletionSource.getTask();
//    }
//
//    private void handleDeletionFailure(Exception e, StorageReference ref, TaskCompletionSource<Void> taskCompletionSource) {
//        if (e instanceof StorageException && ((StorageException) e).getErrorCode() == StorageException.ERROR_OBJECT_NOT_FOUND) {
//            Log.w(Constants.TAG, "Object not found for deletion: " + ref.getPath(), e);
//        } else {
//            taskCompletionSource.setException(e);
//        }
//    }
//
//    private void updateUIAfterDeletion() {
//        for (String projectName : selectedProjects) {
//            projectArrayList.remove(projectName);
//        }
//        selectedProjects.clear();
//        adapter.notifyDataSetChanged();
//        if (alertDialogFlist != null && alertDialogFlist.isShowing()) {
//            alertDialogFlist.dismiss();
//        }
//        isDeleteMode = false;
//        showProjectListForDeletion();
//    }
//
//    private void refreshProjectList(String uid) {
//        projectArrayList.clear();
//        selectedProjects.clear();
//
//        StorageReference listRef = mStorageRef.child(uid);
//        listRef.listAll()
//                .addOnSuccessListener(listResult -> {
//                    for (StorageReference prefix : listResult.getPrefixes()) {
//                        String strFolderName = prefix.getName();
//                        projectArrayList.add(strFolderName);
//                    }
//                    adapter.notifyDataSetChanged();
//                    if (alertDialogFlist != null && alertDialogFlist.isShowing()) {
//                        alertDialogFlist.dismiss();
//                    }
//                    showProjectListForDeletion();
//                })
//                .addOnFailureListener(e -> Log.e(Constants.TAG, "listAll failed", e));
//    }
//
//    // Method to open the project
////    private void openProject(String projectName) {
////        // Logic to open the project
////        Toast.makeText(Home.this, "Opening project: " + projectName, Toast.LENGTH_SHORT).show();
////    }
//
//    // Method to update the Excel sheet to remove the row corresponding to pointId
//    private void updateExcelSheet(String pointId) {
//        int rowCount = sheet1.getRows();
//        for (int j = 1; j < rowCount; j++) {
//            Cell[] cells = sheet1.getRow(j);
//            if (cells.length > 0 && cells[0].getContents().equals(pointId)) {
//                sheet1.removeRow(j);
//                break;
//            }
//        }
//        // Save changes to the Excel file if needed
//    }
//
//    // Method to update in-memory data structures to remove the entry corresponding to pointId
//    private void updateInMemoryData(String pointId) {
//        for (int i = 0; i < listdata.size(); i++) {
//            if (listdata.get(i).getpid().equals(pointId)) {
//                listdata.remove(i);
//                break;
//            }
//        }
//    }
//
//    // Method to refresh the UI to reflect the changes
//    private void refreshUI() {
//        mapView.invalidate();
//        // Additional UI updates if necessary
//    }
//
//    //aadhi
//    private void handleFileSelection(String filePath) {
//        // Ensure filePath is not null or empty
//        if (filePath == null || filePath.isEmpty()) {
//            return;
//        }
//
//        // Code snippet for user UID
//        String uid = getSharedPreferences("myKey", MODE_PRIVATE).getString("valueuid", "");
//
//        if (workbook != null) {
//            uploadExcelWorkbook();
//            pidList.clear();
//            listdata.clear();
//            listdatarcs.clear();
//            listdatarid.clear();
//            noden = "";
//            result1[0] = "";
//            resultc[0] = "";
//            ct = 1;
//            cp = 1;
//            dc = 0;
//            mIsRecordingTrack = false;
//            openLocalFileDialog(true);
//            mapView.getOverlays().clear();
//            MapEventsOverlay overlay = new MapEventsOverlay(Home.this);
//            mapView.getOverlays().add(overlay);
//            myLocationOverlay = new DirectedLocationOverlay(Home.this);
//            mapView.getOverlays().add(myLocationOverlay);
//            mKmlDocument = new KmlDocument();
//        }
//
//        // Process the filePath based on its extension
//        File file1 = new File(filePath);
//        if (file1.getPath().endsWith(".kml")) {
//            processKmlFile(file1);
//        } else if (file1.getPath().endsWith(".kmz")) {
//            processKmzFile(file1);
//        } else if (file1.getPath().endsWith(".json")) {
//            processJsonFile(file1);
//        } else {
//            Toast.makeText(Home.this, "Invalid file name..", Toast.LENGTH_LONG).show();
//            alertDialogst.show();
//        }
//    }
//    //aadhi
//    private void processKmlFile(File file1) {
//        String strFileName = file1.getName();
//        //since already as file name
////        String[] split = strFileName.split("kml%2F");
////        String strFileName1 = split[1];
////        String strFileName2 = strFileName1.replaceAll("%20", " ");
//        Log.i(Constants.TAG, strFileName);
//        filename = strFileName;
//
//        // To copy worksheets from existing excel file
//        String[] splitnew = filename.split(".kml");
//        String strFileNamenew = splitnew[0];
//        String csvFile = strFileNamenew + "_excel.xls";
//        java.io.File excelFile = new java.io.File(Utils.getDefaultPathForAndroid("") + "/" + csvFile);
//        WorkbookSettings wbSettings = new WorkbookSettings();
//        wbSettings.setLocale(new Locale("en", "EN"));
//        try {
//            if (excelFile.exists()) {
//                loadExcelDatafromFile(excelFile, strFileNamenew);
//            } else {
//                Log.i(Constants.TAG, " ExcelSheet not available");
//                //aadhi
////                Toast.makeText(Home.this, "excel not found..", Toast.LENGTH_LONG).show();
//                downloadExcelFromServer(excelFile, strFileNamenew);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
////og code
////        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
////        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
////        getSupportActionBar().setSubtitle(strFileName);
////
////        Toast.makeText(Home.this, strFileName, Toast.LENGTH_LONG).show();
////        File file = Utils.getDefaultPathForAndroid(strFileName);
////        openFile("file:/" + file.toString(), false, false);
////        trackTxt.setText(R.string.current_track);
////        lstspeedtxt.setVisibility(View.GONE);
////        speedtxt.setVisibility(View.VISIBLE);
////        speedtxt.setText(R.string.your_location);
//        alertDialogst.dismiss();
//
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//
//        ActionBar actionBar = getSupportActionBar();
//        if (actionBar != null) {
//            actionBar.setSubtitle(strFileName);
//        } else {
//            Log.e("Home", "ActionBar is null");
//
//        }
////og code
////        Toast.makeText(Home.this, strFileName, Toast.LENGTH_LONG).show();
////        File file = Utils.getDefaultPathForAndroid(strFileName);
////        openFile("file:/" + file.toString(), false, false);
//        //aadhi
//        // Display a toast message with the file name
//        Toast.makeText(Home.this, strFileName, Toast.LENGTH_LONG).show();
//
//// Get the path to the Downloads folder
//        File downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
//
//// Create a File object for the file in the Downloads folder
//        File file = new File(downloadsFolder, strFileName);
//
//// Open the file using the constructed file path
//        openFile("file:/" + file.toString(), false, false);
//
//
//        //till here new
//
//        //og code
//
////        trackTxt.setText(R.string.current_track);
////        lstspeedtxt.setVisibility(View.GONE);
////        speedtxt.setVisibility(View.VISIBLE);
////        speedtxt.setText(R.string.your_location);
//        alertDialogst.dismiss();
//
//        //aadhi og commented
////        updateUIWithKml(0);
//
//        //aadhi new
////        if (mKmlOverlay != null) {
////            Log.i(Constants.TAG, "mKmlOverlay != null");
////            mKmlOverlay.closeAllInfoWindows();
////            mapView.getOverlays().remove(mKmlOverlay);
////        }
//        updateUIWithKmlGlobal(0);
//    }
//    //aadhi
////not yet changed.strFileName2 to strFileName
//    private void processKmzFile(File file1) {
//        String strFileName = file1.getName();
//        String[] split = strFileName.split("kml%2F");
//        String strFileName1 = split[1];
//        String strFileName2 = strFileName1.replaceAll("%20", " ");
//        Log.i(Constants.TAG, strFileName2);
//        filename = strFileName2;
//
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//        getSupportActionBar().setSubtitle(strFileName2);
//        Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
//        File file = Utils.getDefaultPathForAndroid(strFileName2);
//        openFile("file:/" + file.toString(), false, false);
//        trackTxt.setText(R.string.current_track);
//        lstspeedtxt.setVisibility(View.GONE);
//        speedtxt.setVisibility(View.VISIBLE);
//        speedtxt.setText(R.string.your_location);
//        alertDialogst.dismiss();
//    }
//
//    private void processJsonFile(File file1) {
//        String strFileName = file1.getName();
//        String[] split = strFileName.split("kml%2F");
//        String strFileName1 = split[1];
//        String strFileName2 = strFileName1.replaceAll("%20", " ");
//        Log.i(Constants.TAG, strFileName2);
//        filename = strFileName2;
//
//        SharedPreferences prefs = getSharedPreferences("OSMNAVIGATOR", MODE_PRIVATE);
//        prefs.edit().putString("KML_LOCAL_FILE", filename).apply();
//        getSupportActionBar().setSubtitle(strFileName2);
//        Toast.makeText(Home.this, strFileName2, Toast.LENGTH_LONG).show();
//        File file = Utils.getDefaultPathForAndroid(strFileName2);
//        openFile("file:/" + file.toString(), false, false);
//        trackTxt.setText(R.string.current_track);
//        lstspeedtxt.setVisibility(View.GONE);
//        speedtxt.setVisibility(View.VISIBLE);
//        speedtxt.setText(R.string.your_location);
//        alertDialogst.dismiss();
//    }
//
//
//
//}
//
//
