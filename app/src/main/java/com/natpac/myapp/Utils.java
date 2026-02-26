package com.natpac.myapp;

import android.os.Environment;
import android.util.Log;
import android.content.Context;

import org.osmdroid.util.GeoPoint;

import java.io.File;

public class Utils {
    private static File appKmlDir = null;

    public static String stripExtension(final String s)
    {
        return s != null && s.lastIndexOf(".") > 0 ? s.substring(0, s.lastIndexOf(".")) : s;
    }
    public static GeoPoint getAdjustedRCSLocation(GeoPoint point){
        Double lttemp = point.getLatitude() + 0.00001;
        Double lngtemp = point.getLongitude() + 0.0001;
        return new GeoPoint(lttemp, lngtemp);

    }
    public static void initStorageDir(Context context) {
        if (context == null) {
            return;
        }
        try {
            File base = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
            if (base != null) {
                File kmlPath = new File(base, "kml");
                if (!kmlPath.exists()) {
                    kmlPath.mkdirs();
                }
                appKmlDir = kmlPath;
            }
        } catch (Exception e) {
            Log.i("Utils", "Could not init app storage dir", e);
        }
    }
    public static File getDefaultPathForAndroid(String fileName) {
            File kmlpath = appKmlDir;
            if (kmlpath == null) {
                kmlpath = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),"kml");
            }
            try{
                if (! kmlpath.exists()) {
                    kmlpath.mkdirs();
                }
                return new File(kmlpath.getAbsolutePath(), fileName);
            }
            catch(Exception e) {
                Log.i("Utils", "Could not create folder named kml",e);
                return null;
            }
    }
}
