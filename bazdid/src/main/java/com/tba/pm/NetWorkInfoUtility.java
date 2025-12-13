package com.tba.pm;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Telephony;

import com.esri.arcgisruntime.portal.HelperServices;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.util.Calendar;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import android.os.AsyncTask;



public class NetWorkInfoUtility
{
    public static boolean isServerReachable(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");
            urlConnection.setConnectTimeout(5000); // Set timeout to 3 seconds
            urlConnection.connect();

            if (urlConnection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                return true; // Server is reachable
            }
        } catch (IOException e) {
            //Log.e("ServerUtils", "Error checking server connection", e);
        }
        return false; // Server is not reachable
    }
    public static void printAllAPNs(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Telephony.Carriers.CONTENT_URI;

        Cursor cursor = null;

        try {
            cursor = contentResolver.query(uri, null, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String apnName = cursor.getString(cursor.getColumnIndex(Telephony.Carriers.APN));
                    //String isDefault = cursor.getString(cursor.getColumnIndex(Telephony.Carriers.IS_DEFAULT));
                   // Log.d("APN", "APN Name: " + apnName + ", Is Default: " + isDefault);
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
    public static String getActiveAPN(ContentResolver contentResolver) {

        Uri uri = Telephony.Carriers.CONTENT_URI;
        String[] projection = new String[]{Telephony.Carriers.APN, Telephony.Carriers.TYPE};

       // String selection = Telephony.Carriers.IS_DEFAULT + " = ?";
        //String[] selectionArgs = new String[]{"1"}; // 1 means is default APN

        Cursor cursor = null;
        String activeAPN = null;

        try {
            cursor = contentResolver.query(uri, projection, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                activeAPN = cursor.getString(cursor.getColumnIndex(Telephony.Carriers.APN));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return activeAPN; // Active APN or null
    }
    public static boolean isVpnActive(Context context) {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        if (connectivityManager != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null &&
                        networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN);
            } else {
                NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                return networkInfo != null &&
                        networkInfo.getType() == ConnectivityManager.TYPE_VPN;
            }
        }
        return false; // No VPN active
    }
    public boolean isWifiEnable() {
        return isWifiEnable;
    }

    public void setIsWifiEnable(boolean isWifiEnable) {
        this.isWifiEnable = isWifiEnable;
    }

    public boolean isMobileNetworkAvailable() {
        return isMobileNetworkAvailable;
    }

    public void setIsMobileNetworkAvailable(boolean isMobileNetworkAvailable) {
        this.isMobileNetworkAvailable = isMobileNetworkAvailable;
    }

    private boolean isWifiEnable = false;
    private boolean isMobileNetworkAvailable = false;

    public boolean isNetWorkAvailableNow(Context context) {
        boolean isNetworkAvailable = false;

        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        setIsWifiEnable(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).isConnected());
        setIsMobileNetworkAvailable(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).isConnected());

        if (isWifiEnable() || isMobileNetworkAvailable()) {
            /*Sometime wifi is connected but service provider never connected to internet
            so cross check one more time*/
            if (isOnline(context))
                isNetworkAvailable = true;
        }

        return isNetworkAvailable;
    }
    public static boolean isPortOpen(String host, int port) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<String> callableTask = new Callable<String>() {
            @Override
            public String call() throws Exception {
                try (Socket socket = new Socket()) {
                    socket.connect(new InetSocketAddress(host, port), 3000); // 3 seconds timeout
                    return "1"; // Port is open
                } catch (IOException e) {
                    return "0"; // Port is closed
                }
            }
        };

        Future<String> future = executor.submit(callableTask);
        try {
            String result = future.get(); // This will block until the result is available
            if(result=="1")
                return  true;
            else
                return  false;
        } catch (InterruptedException | ExecutionException e) {

        } finally {
            executor.shutdown();
        }
return  false;
    }
    public boolean isOnline(Context context) {
        try {
            /*Just to check Time delay*/

            String address = "";
            Runtime runtime = Runtime.getRuntime();
            boolean isVpnActive = isVpnActive(context);
            if (isVpnActive) {

                address = "/system/bin/ping -c 1 10.150.129.33";
                Process ipProcess = runtime.exec(address);
                int exitValue = ipProcess.waitFor();

                if (exitValue == 0) {
                    StaticUtilities.base_url = "http://10.150.129.33:8080";
                    return true;
                } else {
                    StaticUtilities.base_url = "0";
                    return false;

                }
            } else {
                address = "http://172.30.83.104:8080";
                //if (getActiveAPN(context.getContentResolver()) != null)
                    if(isPortOpen("172.30.83.104",8080))
                    { StaticUtilities.base_url = "http://172.30.83.104:8080";
                    return  true;
                    }
                    else
                    {
                        StaticUtilities.base_url = "0";
                        return  false;
                    }




            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {


        }
        return false;
    }
}
