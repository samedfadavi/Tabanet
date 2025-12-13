package com.tba.pm;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ${ajinkya} on ${2016-04-04}.
 */
public class ShowNote extends AppCompatActivity {
    private BroadcastReceiver receiver;
    private long enqueue;
    private DownloadManager dm;
    boolean isDeleted;
    private APIService mAPIService;
    @Override
    protected void onStop()
    {
        super.onStop();
        if(isReceiverRegistered) {
            unregisterReceiver(receiver);
            isReceiverRegistered=false;
        }

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);


            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.ACCESS_FINE_LOCATION}, 1);

            if (Build.VERSION.SDK_INT >= 17)
                getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
                mAPIService = ApiUtils.getAPIService();
                mAPIService.GetAppVersion().enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {

                        if (response.isSuccessful()) {

                            int serverversion = Integer.valueOf(response.body());
                            int currentversion = BuildConfig.VERSION_CODE;
                            if (serverversion > currentversion) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(ShowNote.this);
                                builder.setTitle("طبانت");
                                builder.setIcon(R.mipmap.ic_sysicon);
                                builder.setMessage("نسخه جدید اپلیکیشن موجود است. دانلود شود؟");
                                builder.getContext().setTheme(R.style.AppTheme);
                                builder.setPositiveButton("بلی", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        Toast.makeText(getApplicationContext(), "در حال دریافت نسخه جدید. ", Toast.LENGTH_LONG).show();
                                        dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                                        File file = new File("/mnt/sdcard/Download/tabanet.apk");
                                        if (file.exists()) {
                                            isDeleted = file.delete();
                                            deleteAndInstall();
                                        } else {
                                            firstTimeInstall();
                                        }
                                    }
                                });
                                builder.setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {

                                        ShowNote.this.finish();
                                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                                        startActivity(intent);

                                    }
                                });

                                builder.show();
                            } else {
                                ShowNote.this.finish();
                                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                                // finish();
                                //animatedStartActivity();
                                startActivity(intent);
                            }
                            //showResponse(response.body().toString());
                            //Log.i(TAG, "post submitted to API." + response.body().toString());
                        }
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {
                        ShowNote.this.finish();
                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                        // finish();
                        //animatedStartActivity();
                        startActivity(intent);
                    }
                });


            } else {
                ShowNote.this.finish();
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                // finish();
                //animatedStartActivity();
                startActivity(intent);
            }

        }
        catch (Exception ex)
        {
            int z;
            z=0;
        }
    }
    private void firstTimeInstall() {
        Log.d("May be 1st Update:","OR deleteed from folder" );
        downloadAndInstall();
    }
    private void deleteAndInstall() {
        if(isDeleted){
            Log.d("Deleted Existance file:", String.valueOf(isDeleted));
            downloadAndInstall();
        }else {
            Log.d("NOT DELETED:", String.valueOf(isDeleted));
            Toast.makeText(getApplicationContext(), "Error in Updating...Please try Later", Toast.LENGTH_LONG).show();
        }
    }
    private long downloadReference;
    private boolean isReceiverRegistered = false;
    long bytes_downloaded=0;
    private  void InstallApk()
    {
        if(isRooted()==false){
//if your device is not rooted
            File file=new File(Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
            Uri uri1= FileProvider.getUriForFile(
                    getApplicationContext(),
                    "com.tba.pmmain.provider",
                    file);
            Intent intent_install = new Intent(Intent.ACTION_VIEW);
            intent_install.setDataAndType(uri1,
                    "application/vnd.android.package-archive");
            intent_install.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            if ((Build.VERSION.SDK_INT>= 24))
                intent_install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            Log.d("phone path", Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
            try {
                startActivity(intent_install);
                Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
            } catch (Exception ex) {
                int i = 0;
            }

        }else
        {
//if your device is rooted then you can install or update app in background directly
            Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
            File file = new File("/mnt/sdcard/Download/tabanet.apk");
            Log.d("IN INSTALLER:", "/mnt/sdcard/Download/tabanet.apk");
            if(file.exists()){
                try {
                    String command;
                    Log.d("IN File exists:","/mnt/sdcard/Download/tabanet.apk");
                    command = "pm install -r " + "/mnt/sdcard/Download/tabanet.apk";
                    Log.d("COMMAND:",command);
                    Process proc = Runtime.getRuntime().exec(new String[] { "su", "-c", command });
                    proc.waitFor();
                    Toast.makeText(getApplicationContext(), "  اپلیکیشن نصب شد.", Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    private void downloadAndInstall()
    {
        String url= StaticUtilities.base_url+ "/datafiles/tabanet.apk";
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        // this will request forfor permission when permission is not true{
        // Download code here
        try {
            final ProgressDialog progressBarDialog= new ProgressDialog(this);
            progressBarDialog.setTitle("در حال دریافت  اپلیکیشن");

            progressBarDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            progressBarDialog.setCancelable(false);
            progressBarDialog.setButton(DialogInterface.BUTTON_POSITIVE, "انصراف",new DialogInterface.OnClickListener(){
                public void onClick(DialogInterface dialog,
                                    int whichButton){
                    progressBarDialog.cancel();
                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    // finish();

                    //animatedStartActivity();
                    startActivity(intent);
                    // Toast.makeText(getBaseContext(),
                    //       "OK clicked!", Toast.LENGTH_SHORT).show();
                }
            });
            progressBarDialog.setProgress(0);

            new Thread(new Runnable() {

                @SuppressLint("Range")
                @Override
                public void run() {

                    HttpURLConnection conn = null;
                    try {
                        URL uri = new URL(url);
                        conn = (HttpURLConnection) uri.openConnection();
                        conn.setDoInput(true);
                        conn.connect();

                        File destination = new File( Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "tabanet.apk");

                        InputStream is = conn.getInputStream();

                        FileOutputStream fos = new FileOutputStream(destination);
                        long bytes_total= conn.getContentLength();
                        bytes_downloaded=0;


                        byte[] bytes = new byte[1024];

                        int count = 0;
                        int read=0;

                        while ((read=is.read(bytes))!=-1) {
                            bytes_downloaded+=read;
                            fos.write(bytes,0,read);
                            final int dl_progress = (int) ((count) / 100);
                            count++;
                            runOnUiThread(new Runnable() {

                                @Override
                                public void run() {
                                    final int dl_progress = (int) ((bytes_downloaded * 100) / bytes_total);
                                    progressBarDialog.setProgress((int) dl_progress);

                                }
                            });
                        }

                        fos.flush();
                        fos.close();
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        if (conn != null) {
                            conn.disconnect();
                        }
                    }


                    progressBarDialog.cancel();
                    try {
                        if(isRooted()==false){
//if your device is not rooted
                            File file=new File(Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
                            Uri uri1= FileProvider.getUriForFile(
                                    getApplicationContext(),
                                    "com.tba.pmmain.provider",
                                    file);
                            Intent intent_install = new Intent(Intent.ACTION_VIEW);
                            intent_install.setDataAndType(uri1,
                                    "application/vnd.android.package-archive");
                            intent_install.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                            if ((Build.VERSION.SDK_INT>= 24))
                                intent_install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            Log.d("phone path", Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
                            try {
                                startActivity(intent_install);
                                Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
                            } catch (Exception ex) {
                                int i = 0;
                            }

                        }else
                        {
//if your device is rooted then you can install or update app in background directly
                            Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
                            File file = new File("/mnt/sdcard/Download/tabanet.apk");
                            Log.d("IN INSTALLER:", "/mnt/sdcard/Download/tabanet.apk");
                            if(file.exists()){
                                try {
                                    String command;
                                    Log.d("IN File exists:","/mnt/sdcard/Download/tabanet.apk");
                                    command = "pm install -r " + "/mnt/sdcard/Download/tabanet.apk";
                                    Log.d("COMMAND:",command);
                                    Process proc = Runtime.getRuntime().exec(new String[] { "su", "-c", command });
                                    proc.waitFor();
                                    Toast.makeText(getApplicationContext(), "  اپلیکیشن نصب شد.", Toast.LENGTH_LONG).show();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                    } catch (Exception ex) {
                    }
                    finally {

                    }

                }
                /*public void run() {

                    boolean downloading = true;
                    DownloadManager manager = (DownloadManager) getSystemService(getApplicationContext().DOWNLOAD_SERVICE);
                    Uri uri = Uri.parse(url);

                    DownloadManager.Request request = new DownloadManager.Request(uri);
                    request.setTitle(" دریافت نسخه جدید");

                    request.setDescription("Downloading");//request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "tabanet.apk");
                    long DownloadManagerId = manager.enqueue(request);

                    while (downloading) {

                        DownloadManager.Query q = new DownloadManager.Query();
                        q.setFilterById(DownloadManagerId); //filter by id which you have receieved when reqesting download from download manager
                        Cursor cursor = manager.query(q);
                        cursor.moveToFirst();
                        @SuppressLint("Range") int bytes_downloaded = cursor.getInt(cursor
                                .getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR));
                        int bytes_total = cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES));

                        if (cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_STATUS)) == DownloadManager.STATUS_SUCCESSFUL) {
                            downloading = false;
                        }

                        final int dl_progress = (int) ((bytes_downloaded * 100l) / bytes_total);

                        runOnUiThread(new Runnable() {

                            @Override
                            public void run() {

                                progressBarDialog.setProgress((int) dl_progress);

                            }
                        });

                        // Log.d(Constants.MAIN_VIEW_ACTIVITY, statusMessage(cursor));
                        cursor.close();
                    }
                    progressBarDialog.cancel();
                    try {
                        if(isRooted()==false){
//if your device is not rooted
                            File file=new File(Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
                            Uri uri1= FileProvider.getUriForFile(
                                    getApplicationContext(),
                                    BuildConfig.APPLICATION_ID + ".provider",
                                    file);
                            Intent intent_install = new Intent(Intent.ACTION_VIEW);
                            intent_install.setDataAndType(uri1,
                                    "application/vnd.android.package-archive");
                            intent_install.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                            if ((Build.VERSION.SDK_INT>= 24))
                                intent_install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            Log.d("phone path", Environment.getExternalStorageDirectory() + "/Download/" + "tabanet.apk");
                            try {
                                startActivity(intent_install);
                                Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
                            } catch (Exception ex) {
                                int i = 0;
                            }

                        }else
                        {
//if your device is rooted then you can install or update app in background directly
                            Toast.makeText(getApplicationContext(), "در حال نصب نرم افزار لطفا شکیبا باشید. ", Toast.LENGTH_LONG).show();
                            File file = new File("/mnt/sdcard/Download/tabanet.apk");
                            Log.d("IN INSTALLER:", "/mnt/sdcard/Download/tabanet.apk");
                            if(file.exists()){
                                try {
                                    String command;
                                    Log.d("IN File exists:","/mnt/sdcard/Download/tabanet.apk");
                                    command = "pm install -r " + "/mnt/sdcard/Download/tabanet.apk";
                                    Log.d("COMMAND:",command);
                                    Process proc = Runtime.getRuntime().exec(new String[] { "su", "-c", command });
                                    proc.waitFor();
                                    Toast.makeText(getApplicationContext(), "  اپلیکیشن نصب شد.", Toast.LENGTH_LONG).show();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                    } catch (Exception ex) {
                    }
                    finally {

                    }

                }*/
            }).start();


            //show the dialog
            progressBarDialog.show();




        }
        catch (Exception ex) {
            int z = 0;
        }

    }

    private static boolean isRooted() {
        return findBinary("su");
    }
    public static boolean findBinary(String binaryName) {
        boolean found = false;
        if (!found) {
            String[] places = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/","/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (String where : places) {
                if ( new File( where + binaryName ).exists() ) {
                    found = true;
                    break;
                }
            }
        }
        return found;
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event)
    {
        if ((keyCode == KeyEvent.KEYCODE_BACK))
        {
            finish();
        }
        return super.onKeyDown(keyCode, event);
    }
}