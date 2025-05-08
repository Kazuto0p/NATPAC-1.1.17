//Class for internet connectivity check
package com.natpac.myapp;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.widget.Toast;

public class NetworkStateReceiver extends BroadcastReceiver {

    private static boolean online = true;  // we expect the app being online when starting

    public static final String TAG = NetworkStateReceiver.class.getSimpleName();

    public void onReceive(Context context, Intent intent) {
        Log.d(Constants.TAG,"Network connectivity change");
        ConnectivityManager manager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo ni = manager.getActiveNetworkInfo();
        if (ni == null || ni.getState() != NetworkInfo.State.CONNECTED) {
            Log.d(Constants.TAG,"There's no network connectivity");
            if (online) // don't show the message if already offline
            {
                new AlertDialog.Builder(context)
                        .setMessage("You are offline!!!!\nCheck your internet connection..")
                        .setPositiveButton("OK", null)
                        .setNegativeButton("Cancel", null)
                        .create()
                        .show();
                Toast.makeText(context, "You are offline!!!!", Toast.LENGTH_SHORT).show();
            }
            online = false;
        } else {
            Log.d(Constants.TAG,"Network "+ni.getTypeName()+" connected");
            if (!online)  // don't show the message if already online
                Toast.makeText(context, "You are online!!!!", Toast.LENGTH_SHORT).show();
            online = true;
        }
    }
}
