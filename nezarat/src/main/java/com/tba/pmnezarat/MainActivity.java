package com.tba.pmnezarat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;

import com.esri.arcgisruntime.concurrent.ListenableFuture;
import com.esri.arcgisruntime.data.Feature;
import com.esri.arcgisruntime.data.FeatureQueryResult;
import com.esri.arcgisruntime.data.FeatureTable;
import com.esri.arcgisruntime.data.Geodatabase;
import com.esri.arcgisruntime.data.GeodatabaseFeatureTable;
import com.esri.arcgisruntime.data.QueryParameters;
import com.esri.arcgisruntime.data.ServiceFeatureTable;
import com.esri.arcgisruntime.data.TileCache;
import com.esri.arcgisruntime.geometry.Envelope;
import com.esri.arcgisruntime.geometry.Geometry;
import com.esri.arcgisruntime.geometry.GeometryEngine;
import com.esri.arcgisruntime.geometry.GeometryType;
import com.esri.arcgisruntime.geometry.Multipoint;
import com.esri.arcgisruntime.geometry.Point;
import com.esri.arcgisruntime.geometry.PointCollection;
import com.esri.arcgisruntime.geometry.Polygon;
import com.esri.arcgisruntime.geometry.SpatialReference;
import com.esri.arcgisruntime.geometry.Unit;
import com.esri.arcgisruntime.layers.ArcGISTiledLayer;
import com.esri.arcgisruntime.layers.BingMapsLayer;
import com.esri.arcgisruntime.layers.FeatureLayer;
import com.esri.arcgisruntime.layers.OpenStreetMapLayer;
import com.esri.arcgisruntime.layers.WmsLayer;
import com.esri.arcgisruntime.layers.WmtsLayer;
import com.esri.arcgisruntime.loadable.LoadStatus;
import com.esri.arcgisruntime.mapping.ArcGISMap;
import com.esri.arcgisruntime.mapping.Basemap;
import com.esri.arcgisruntime.mapping.BasemapStyle;
import com.esri.arcgisruntime.mapping.MobileMapPackage;
import com.esri.arcgisruntime.mapping.Viewpoint;
import com.esri.arcgisruntime.mapping.view.DefaultMapViewOnTouchListener;
import com.esri.arcgisruntime.mapping.view.Graphic;
import com.esri.arcgisruntime.mapping.view.GraphicsOverlay;
import com.esri.arcgisruntime.mapping.view.LocationDisplay;
import com.esri.arcgisruntime.mapping.view.MapView;
import com.esri.arcgisruntime.ogc.wmts.WmtsLayerInfo;
import com.esri.arcgisruntime.ogc.wmts.WmtsService;
import com.esri.arcgisruntime.ogc.wmts.WmtsServiceInfo;
import com.esri.arcgisruntime.symbology.PictureMarkerSymbol;
import com.esri.arcgisruntime.symbology.SimpleMarkerSymbol;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.Toast;


import com.google.android.material.navigation.NavigationView;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MainActivity extends AppCompatActivity {

    protected static final String TAG = "OfflineEditorActivity";
    private boolean offlinemode = false;
    private static final int POINT = 0;

    private static final int POLYLINE = 1;

    private static final int POLYGON = 2;


    Envelope envelope2;
    GraphicsOverlay graphicsLayerEditing;

    GraphicsOverlay highlightGraphics;

    boolean featureUpdate = false;

    boolean mDatabaseInitialized = false;

    boolean onlineData = true;

    long featureUpdateId;

    int addedGraphicId;


    ArrayList<Point> points = new ArrayList<Point>();

    ArrayList<Point> mpoints = new ArrayList<Point>();
    PointCollection selectedpoints;

    boolean midpointselected = false;

    boolean vertexselected = false;

    int insertingindex;

    int editingmode;

    static ProgressDialog progress;
    private static final int CAMERA_REQUEST = 0;
    private static final int BAZDID_REQUEST = 1;

    Geodatabase basemape;

    private FeatureLayer featureLayer;
    private FeatureLayer[] featureLayers;
    ServiceFeatureTable[] serviceFeatureTables;
    FeatureTable[] localFeatureTables;
    FeatureLayer mFeatureLayer;
    private MapView mMapView = null;
    private GraphicsOverlay graphicsLayer = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_bazdidshode = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_tamirnashode = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_location = new GraphicsOverlay();
    PictureMarkerSymbol bazdidshode_MarkerSymbol = null;


    private SpatialReference mMapSr = null;
    final static double ZOOM_BY = 20;
    private double telorence = 10;
    List<TajhizeBazdid> tajhizeBazdids;
    private boolean showform = false;
    Dialog dialog_selecttajhiz = null;
    Dialog dialog_search = null;
    Point newPoint = null;
    private boolean search_location = true;
    private boolean open_form = false;
    private boolean bazdid_moredi = false;
    private boolean in_serach_mode = true;
    float curx, cury;
    private Handler mHandler;
    LocationManager locationManager;
    ArcGISMap map = new ArcGISMap();
    private MobileMapPackage mMapPackage;
    private Geodatabase mGeodatabase;
    private WmtsService mWmtsService;
    private LocationDisplay mLocationDisplay;
    private final int requestCode = 2;
    private final String[] reqPermissions = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission
            .ACCESS_COARSE_LOCATION};
    Criteria criteria=null;
    Switch sw_online=null;
    String localquery = "";

    int cnt = 0;
    private int mInterval = 60000;
    Toolbar mToolbar;
    public DrawerLayout drawerLayout;
    public ActionBarDrawerToggle actionBarDrawerToggle;
    CompoundButton menu_search_place,menu_open_form,menu_bazdid_moredi;
    Runnable mStatusChecker = new Runnable() {
        @Override
        public void run() {
            try {
                Send_Data_ToServer(); //this function can change value of mInterval.
            } finally {
                // 100% guarantee that this always happens, even if
                // your update method throws an exception
                try {
                    mHandler.postDelayed(mStatusChecker, mInterval);
                } catch (Exception ex) {
                    int z = 0;
                }

            }
        }
    };

    void startRepeatingTask() {
        mStatusChecker.run();
    }

    void stopRepeatingTask() {
        mHandler.removeCallbacks(mStatusChecker);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopRepeatingTask();
    }
    /* private void Send_Data_ToServer() {
         ViewData viewData = new ViewData(getApplicationContext());

         if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {

             List<IradeTajhiz> iradeTajhizList = viewData.List_IradeTajhiz_Not_Sended();
             deleted=viewData.List_DeletedQuery();
             // localquery = "BEGIN TRANSACTION;";
             localquery = "";
             cnt = 0;
             for (IradeTajhiz iradeTajhiz : iradeTajhizList) {
                 //if (StaticUtilities.isConnectingToInternet(getApplicationContext()))
                 {
                     localquery = "";
                     try {

                         String query = "begin transaction\n" +
                                 " begin try ";
                         if(deleted!="0") {
                             query += deleted;
                             localquery+="delete from tbl_deleted;";
                             deleted="0";
                         }
                         if (iradeTajhiz.getFlag_enteghal() == 0) {
                             query += "INSERT INTO TBL_Bazdid_Shode(Code_Bazdid, olaviat, KHamoshi, Dorbin, Kharabi, no, payeh, Tarikh, GPS_X, GPS_Y, Tedad, zaman, Flag, Code_rizIrad, Olaviat_Khamoshi, flag_enteghal, ElateAdamSevice, Tozihat, adad_olaviat) VALUES   (" + iradeTajhiz.getCode_bazdid() + ", " + iradeTajhiz.getCode_ellate_irad() + ", " + iradeTajhiz.getKhamoshi() + ", " + iradeTajhiz.getTermo() + ", " + iradeTajhiz.getCode_irad() + ", " + iradeTajhiz.getNoe_tajhiz() + ", '0', '" + iradeTajhiz.getTarikh() + "', '" + iradeTajhiz.getX() + "', '" + iradeTajhiz.getY() + "', " + iradeTajhiz.getTedad() + ", '" + iradeTajhiz.getSaat() + "', 0, " + iradeTajhiz.getCode_rizirad() + ", 0, 1, 0, '" + iradeTajhiz.getTozihat() + "', " + iradeTajhiz.getOlaviat() + ") declare @pk_id int= @@IDENTITY";
                             query += " UPDATE Tbl_jozeiatezamanbandibazdid set vaziat = 2 WHERE code =" + iradeTajhiz.getCode_bazdid();
                             localquery += "update TBL_Bazdid_Shode set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                         } else
                             query += "declare @pk_id int=" + iradeTajhiz.getFlag_enteghal();

                         List<OlaviateIrad> olaviateIradList = iradeTajhiz.List_Olaviat_NotSend();
                         for (OlaviateIrad olaviateIrad : olaviateIradList) {
                             query += " INSERT INTO tbl_Olaviat_ElaatKharabi (Code_Elaat, pk_id, Olaviat, Code_Bazdid) VALUES     (" + olaviateIrad.get_code_Olaviat() + ", @pk_id, " + olaviateIrad.getOlaviat() + ", " + iradeTajhiz.getCode_bazdid() + ") ";

                             localquery += "update Tbl_Olaviat_ElaatKharabi set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                         }
                         List<KalaIrad> kalaIradList = iradeTajhiz.List_Kala_NotSend();

                         for (KalaIrad kalaIrad : kalaIradList) {
                             query += " INSERT INTO DS_KharabiKala (KharabiID, CO_KA, Tedad)VALUES (@pk_id, " + kalaIrad.getCode_kala() + ", " + kalaIrad.getTedad() + ")";
                             localquery += "update DS_kharabikala set flag_Enteghal= xyz where kharabiid=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                         }
                         List<TasvireIrad> tasvireIradList = viewData.List_Tasvireirad(iradeTajhiz.getCode_iradetajhiz());

                         List<MultipartBody.Part> bodys = new ArrayList<MultipartBody.Part>();
                         for (TasvireIrad tasvireIrad : tasvireIradList) {

                             //String q=" INSERT INTO tbl_tasvireirad VALUES (@pk_id, cast(" +img + " as image))";
                             //query += " INSERT INTO tbl_tasvireirad VALUES (@pk_id, cast(" +img + " as image))";
                             RequestBody reqFile = RequestBody.create(MediaType.parse("multipart/form-data"), tasvireIrad.get_tasvireirad());
                             MultipartBody.Part body = MultipartBody.Part.createFormData("file", String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), reqFile);
                             bodys.add(body);
                             //RequestBody pk_id = RequestBody.create(MediaType.parse("text/plain"),String.valueOf(flag_enteghal));
                             localquery += "update Tbl_Tasvireirad set flag_Enteghal= xyz where code_iradetajhiz=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                         }
                         query += "commit\n" +
                                 "end try\n" +
                                 "begin catch\n" +
                                 "rollback\n" +
                                 "set @pk_id=0\n" +
                                 "end catch\n" +
                                 "\n" +
                                 "select @pk_id";

                         RequestBody pk_id = RequestBody.create(MediaType.parse("text/plain"), query);

                         APIService mAPIService;
                         mAPIService = ApiUtils.getAPIService();
                         String local_query = localquery;
                         mAPIService.SabteTasavireIrad(bodys, pk_id, local_query).enqueue(new Callback<String>() {
                             @Override
                             public void onResponse(Call<String> call, Response<String> response) {

                                 if (response.isSuccessful()) {
                                     int flag_enteghal = Integer.parseInt(response.body());

                                     //localquery = String.format(localquery, flag_enteghal);
                                     String tempquery = local_query.replaceAll("xyz", String.valueOf(flag_enteghal));

                                     //localquery= localquery.replaceAll("xyz",String.valueOf(flag_enteghal));
                                     viewData.executesql(tempquery);
                                     cnt++;
                                     if (cnt == iradeTajhizList.size()) {
                                         //localquery += "COMMIT;";

                                     }

                                     cnt++;
                                     if(cnt==iradeTajhizList.size()) {
                                         localquery += "COMMIT;";
                                         viewData.executesql(localquery);
                                     }


                                 //showResponse(response.body().toString());
                                 //Log.i(TAG, "post submitted to API." + response.body().toString());
                             }
                         }

                         @Override
                         public void onFailure(Call<String> call, Throwable t) {

                         }


                     });
                 } catch (Exception ex)
                     {
                     int z = 0;
                 }

             }
         }

         if(deleted!="0" && iradeTajhizList.size()==0)
         {
             APIService mAPIService;
             mAPIService = ApiUtils.getAPIService();

             mAPIService.HazfeIradat(deleted).enqueue(new Callback<String>() {
                 @Override
                 public void onResponse(Call<String> call, Response<String> response) {

                     if (response.isSuccessful()) {
                         String res = response.body();
                         if(res=="1")
                             viewData.executesql("delete from tbl_deleted;");
                     }
                 }

                 @Override
                 public void onFailure(Call<String> call, Throwable t) {

                 }


             });
         }
     }
 }*/
    int bytes_downloaded=0;
    private void Download_ChecklistFile(String url,int new_version)
    {
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        // this will request forfor permission when permission is not true{
        // Download code here
        try {
            final ProgressDialog progressBarDialog= new ProgressDialog(this);
            progressBarDialog.setTitle("در حال  به روز رسانی چک لیست");

            progressBarDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            progressBarDialog.setButton(DialogInterface.BUTTON_POSITIVE, "تایید",new DialogInterface.OnClickListener(){
                public void onClick(DialogInterface dialog,
                                    int whichButton){
                    // Toast.makeText(getBaseContext(),
                    //       "OK clicked!", Toast.LENGTH_SHORT).show();
                }
            });

            progressBarDialog.setProgress(0);

            new Thread(new Runnable() {

                @SuppressLint("Range")
                @Override
                public void run() {

                    boolean downloading = true;

                    String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/checklist.db";

                    File file = new File(inputPath);
                    if (file.exists())
                        file.delete();


                    HttpURLConnection conn = null;
                    try{
                        URL uri = new URL(url);
                        conn = (HttpURLConnection) uri.openConnection();
                        conn.setDoInput(true);
                        conn.connect();

                        File destination = new File( Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "checklist.db");

                        InputStream is = conn.getInputStream();

                        FileOutputStream fos = new FileOutputStream(destination);
                        int bytes_total= conn.getContentLength();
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
                    SQLiteDatabase db = new DatabaseHandler(getApplicationContext()).getWritableDatabase();
                    try {

                        db.execSQL("ATTACH DATABASE '" + inputPath + "' AS tempDb");
                        db.beginTransaction();
                        db.execSQL("delete from tbl_ZirGoroh");
                        db.execSQL("INSERT INTO main.tbl_ZirGoroh SELECT * FROM tempDb.tbl_ZirGoroh");
                        db.execSQL("delete from Tbl_irad");
                        db.execSQL("INSERT INTO main.Tbl_irad SELECT * FROM tempDb.Tbl_irad");
                        db.execSQL("delete from tbl_iradatCheck");
                        db.execSQL("INSERT INTO main.tbl_iradatCheck SELECT * FROM tempDb.tbl_iradatCheck");
                        db.execSQL("delete from tbl_olaviat_goroh");
                        db.execSQL("INSERT INTO main.tbl_olaviat_goroh SELECT * FROM tempDb.tbl_olaviat_goroh");
                        db.execSQL("delete from tbl_olaviatRizKharabi");
                        db.execSQL("INSERT INTO main.tbl_olaviatRizKharabi SELECT * FROM tempDb.tbl_olaviatRizKharabi");
                        db.execSQL("delete from tbl_olaviatRizKharabi2");
                        db.execSQL("INSERT INTO main.tbl_olaviatRizKharabi2 SELECT * FROM tempDb.tbl_olaviatRizKharabi2");
                        db.execSQL("delete from Ds_kala");
                        db.execSQL("INSERT INTO main.Ds_kala SELECT * FROM tempDb.Ds_kala");
                        db.execSQL("delete from Ds_kalapishnahadi");
                        db.execSQL("INSERT INTO main.Ds_kalapishnahadi SELECT * FROM tempDb.Ds_kalapishnahadi");
                        db.execSQL("delete from tbl_checklist_version");
                        db.execSQL("INSERT INTO main.tbl_checklist_version SELECT * FROM tempDb.tbl_checklist_version");
                        db.setTransactionSuccessful();
                        db.execSQL("DETACH tempDb");


                    } catch (Exception ex) {

                    } finally {
                        progressBarDialog.cancel();
                        db.endTransaction();

                        db.close();

                    }

                }
            }).start();


            //show the dialog
            progressBarDialog.show();




        }
        catch (Exception ex) {
            int z = 0;
        }

    }
    private APIService mAPIService;
    private void Update_Checklist(int new_version) {
        if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
            mAPIService = ApiUtils.getAPIService();
            mAPIService.GetChecklistFile().enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (response.isSuccessful()) {
                        boolean has_error = false;
                        String errormessage = "";

                        if (response.body().equals("0")) {
                            has_error = true;
                            errormessage = "خطا در برقراری ارتباط با سرور";

                        }
                        if (has_error) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);


                            builder.setMessage(errormessage);

                            builder.setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {

                                }
                            });


                            builder.show();
                        } else {


                            Download_ChecklistFile(response.body(),new_version);
                        }
                        //showResponse(response.body().toString());
                        //Log.i(TAG, "post submitted to API." + response.body().toString());
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle(" خطا")
                            .setMessage("خطا در دریافت چک لیست  ")

                            // Specifying a listener allows you to take an action before dismissing the dialog.
                            // The dialog is automatically dismissed when a dialog button is clicked.
                            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    // Continue with delete operation
                                }
                            })

                            // A null listener allows the button to dismiss the dialog and take no further action.

                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show();
                }
            });
        } else {
            try {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(" خطا")
                        .setMessage(" شما متصل به اینترنت نمی باشید. ")

                        // Specifying a listener allows you to take an action before dismissing the dialog.
                        // The dialog is automatically dismissed when a dialog button is clicked.
                        .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Continue with delete operation
                            }
                        })

                        // A null listener allows the button to dismiss the dialog and take no further action.

                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
            } catch (Exception ex) {
                int z = 0;

            }
        }
    }
    private void  Check_Checklist_for_Update()
    {
        APIService mAPIService;
        mAPIService = ApiUtils.getAPIService();
        mAPIService.GetChecklistVersion().enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {

                if (response.isSuccessful()) {

                    int serverversion=Integer.valueOf(response.body());
                    int currentversion=new ViewData(getApplicationContext()).getChecklistversion();
                    if(serverversion>currentversion)
                    {
                        Update_Checklist(serverversion);
                    }

                    //showResponse(response.body().toString());
                    //Log.i(TAG, "post submitted to API." + response.body().toString());
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {


            }
        });




    }
    private void Send_Data_ToServer() {
        try {
            ViewData viewData = new ViewData(getApplicationContext());
            APIService mAPIService;
            mAPIService = ApiUtils.getAPIService();
            if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
                List<TajhizeBazdid> tajhizeBazdidListffz = viewData.List_Tajhiz_NotSended("5");
                List<TajhizeBazdid> tajhizeBazdidListpt = viewData.List_Tajhiz_NotSended("2");
                List<TajhizeBazdid> tajhizeBazdidListffm = viewData.List_Tajhiz_NotSended("3");
                List<TajhizeBazdid> tajhizeBazdidList=new ArrayList<TajhizeBazdid>() ;
                tajhizeBazdidList.addAll(tajhizeBazdidListffz);
                tajhizeBazdidList.addAll(tajhizeBazdidListffm);
                tajhizeBazdidList.addAll(tajhizeBazdidListpt);
                for (TajhizeBazdid tajhizeBazdid : tajhizeBazdidList)
                {
                    String query = tajhizeBazdid.code_gis + ";" + String.valueOf(StaticUtilities.user.getCode_zamanbandi()) + ";" + String.valueOf(tajhizeBazdid.getNoe_tajhiz()) + ";" + String.valueOf(StaticUtilities.user.getCode_ekip()) + ";" + new ShamsiCalender().getCurrentShamsidate()+";"+StaticUtilities.Hoze+";"+String.valueOf( tajhizeBazdid.getCode_ffm())+";"+tajhizeBazdid.getName_tajhiz()+";"+tajhizeBazdid.getAddress()+";"+tajhizeBazdid.getGisobjectid();
                    mAPIService.SabteTajhizejadid(query).enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, Response<String> response) {

                            if (response.isSuccessful()) {
                                String result = response.body();
                                if (result.contains(";")) {
                                    String[] data = result.split(";");
                                    tajhizeBazdid.SetSended(getApplicationContext(),data[0],data[1]);
                                    //if(tajhizeBazdid.Add(getActivity().getApplicationContext()))
                                    {
                                        // Toast.makeText(getActivity().getApplicationContext(), "ثبت اطلاعات انجام شد.",Toast.LENGTH_LONG).show();

                                    }
                                    //else
                                    {
                                        //Toast.makeText(getActivity().getApplicationContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                                    }
                                } else {
                                    //Toast.makeText(getContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<String> call, Throwable t) {
                            int err=0;

                        }


                    });
                }
                List<IradeTajhiz> iradeTajhizList = viewData.List_IradeTajhiz_Not_Sended();
                List<String>  deleted = viewData.List_DeletedQuery2();
                // localquery = "BEGIN TRANSACTION;";
                localquery = "";
                cnt = 0;
                for (IradeTajhiz iradeTajhiz : iradeTajhizList) {
                    //if (StaticUtilities.isConnectingToInternet(getApplicationContext()))
                    {
                        localquery = "";
                        try {

                            String query = "begin transaction\n" +
                                    " begin try ";
                         /*  if (deleted != "0") {
                               query += deleted;
                               localquery += "delete from tbl_deleted;";
                               deleted = "0";
                           }*/
                            if (iradeTajhiz.getFlag_enteghal() == 0) {
                                query += " INSERT INTO TBL_Bazdid_Shode(Code_Bazdid, olaviat, KHamoshi, Dorbin, Kharabi, no, payeh, Tarikh, GPS_X, GPS_Y, Tedad, zaman, Flag, Code_rizIrad, Olaviat_Khamoshi, flag_enteghal, ElateAdamSevice, Tozihat, adad_olaviat,Sathe_AsibePayeh,No_Bazdid) VALUES   (" + iradeTajhiz.getCode_bazdid() + ", " + iradeTajhiz.getCode_ellate_irad() + ", " + iradeTajhiz.getKhamoshi() + ", " + iradeTajhiz.getTermo() + ", " + iradeTajhiz.getCode_irad() + ", " + iradeTajhiz.getNoe_tajhiz() + ", '0', '" + iradeTajhiz.getTarikh() + "', '" + iradeTajhiz.getX() + "', '" + iradeTajhiz.getY() + "', " + iradeTajhiz.getTedad() + ", '" + iradeTajhiz.getSaat() + "', 0, " + iradeTajhiz.getCode_rizirad() + ", 0, "+iradeTajhiz.getTamirnashode()+", 0, '" + iradeTajhiz.getTozihat() + "', " + iradeTajhiz.getOlaviat() + "," + iradeTajhiz.getNahve_tashkhis() + ",2) declare @pk_id int= @@IDENTITY";
                                query += " INSERT INTO DS_ProjectKharabi(KharabiID, ProjectID) values ( @pk_id, " + String.valueOf(StaticUtilities.user.getProjectid()) +") ";
                                query += " UPDATE Tbl_jozeiatezamanbandibazdid set vaziat = 2 WHERE code =" + iradeTajhiz.getCode_bazdid();
                                localquery += "update TBL_Bazdid_Shode set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            } else
                                query += "declare @pk_id int=" + iradeTajhiz.getFlag_enteghal();

                            List<OlaviateIrad> olaviateIradList = iradeTajhiz.List_Olaviat_NotSend();
                            for (OlaviateIrad olaviateIrad : olaviateIradList) {
                                query += " INSERT INTO tbl_Olaviat_ElaatKharabi (Code_Elaat, pk_id, Olaviat, Code_Bazdid) VALUES     (" + olaviateIrad.get_code_Olaviat() + ", @pk_id, " + olaviateIrad.getOlaviat() + ", " + iradeTajhiz.getCode_bazdid() + ") ";

                                localquery += "update Tbl_Olaviat_ElaatKharabi set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            }
                            List<KalaIrad> kalaIradList = iradeTajhiz.List_Kala_NotSend();

                            for (KalaIrad kalaIrad : kalaIradList) {
                                query += " INSERT INTO DS_KharabiKala (KharabiID, CO_KA, Tedad,Tedad_Mojri,Tedad_Nazer_Bazdid,Tedad_Nazer_Tamir,no_sabt,mojri)VALUES (@pk_id, '" + kalaIrad.getCode_kala() + "', " + kalaIrad.getTedad() + ", " + kalaIrad.getTedad() + " ," + kalaIrad.getTedad() + "," + kalaIrad.getTedad()+",1,1)";
                                localquery += "update DS_kharabikala set flag_Enteghal= xyz where kharabiid=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            }
                            List<TasvireIrad> tasvireIradList = viewData.List_Tasvireirad(iradeTajhiz.getCode_iradetajhiz());

                            List<MultipartBody.Part> bodys = new ArrayList<MultipartBody.Part>();
                            for (TasvireIrad tasvireIrad : tasvireIradList) {

                                //String q=" INSERT INTO tbl_tasvireirad VALUES (@pk_id, cast(" +img + " as image))";
                                //query += " INSERT INTO tbl_tasvireirad VALUES (@pk_id, cast(" +img + " as image))";
                                RequestBody reqFile = RequestBody.create(MediaType.parse("multipart/form-data"), tasvireIrad.get_tasvireirad());
                                MultipartBody.Part body = MultipartBody.Part.createFormData("file", String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), reqFile);
                                bodys.add(body);
                                //RequestBody pk_id = RequestBody.create(MediaType.parse("text/plain"),String.valueOf(flag_enteghal));
                                localquery += "update Tbl_Tasvireirad set flag_Enteghal= xyz where code_iradetajhiz=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            }
                            query += "commit\n" +
                                    "end try\n" +
                                    "begin catch\n" +
                                    "rollback\n" +
                                    "set @pk_id=0\n" +
                                    "end catch\n" +
                                    "\n" +
                                    "select @pk_id";

                            RequestBody pk_id = RequestBody.create(MediaType.parse("text/plain"), query);


                            String local_query = localquery;

                            mAPIService.SabteTasavireIrad(bodys, pk_id, local_query).enqueue(new Callback<String>() {
                                @Override
                                public void onResponse(Call<String> call, Response<String> response) {

                                    if (response.isSuccessful()) {
                                        String resp = response.body();
                                        int flag_enteghal = 0;
                                        try {
                                            flag_enteghal = Integer.parseInt(response.body());
                                        } catch (Exception ex) {
                                        }
                                        //localquery = String.format(localquery, flag_enteghal);

                                        String tempquery = local_query.replaceAll("xyz", String.valueOf(flag_enteghal));

                                        //localquery= localquery.replaceAll("xyz",String.valueOf(flag_enteghal));
                                        if(flag_enteghal!=0)
                                            viewData.executesql(tempquery);
                                        cnt++;


                                        cnt++;
                                        if (cnt == iradeTajhizList.size()) {
                                            localquery += "COMMIT;";
                                            viewData.executesql(localquery);
                                        }


                                        //showResponse(response.body().toString());
                                        //Log.i(TAG, "post submitted to API." + response.body().toString());
                                    }
                                }

                                @Override
                                public void onFailure(Call<String> call, Throwable t) {

                                }


                            });
                        } catch (Exception ex) {
                            int z = 0;
                        }

                    }
                }

                if (deleted!=null && deleted.size()>0 ) {
                    for (String deletestr : deleted) {
                        mAPIService.HazfeIradat2(deletestr).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {

                                if (response.isSuccessful()) {
                                    String res = response.body();
                                    if(res!="0")
                                        viewData.executesql("update  tbl_deleted set sended=1 where id="+res);
                                    else {
                                        int z = 0;
                                    }
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {

                            }


                        });
                    }
                }
            }
        }
        catch (Exception ex)
        {
            int z=0;
        }
    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (in_serach_mode)
            search_location = true;

        if (resultCode == 2) {
            String Where = getApplicationContext().getString(R.string.mapid_fieldname) + " like '%" + StaticUtilities.tajhizeBazdidList.get(0).code_gis + "%'";
            int noe_tajhiz = StaticUtilities.tajhizeBazdidList.get(0).noe_tajhiz;
            if (noe_tajhiz == 3)
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);
            else if (noe_tajhiz == 1 || noe_tajhiz == 2) {
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);                }
            else if(noe_tajhiz==5)
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);


        }


        showform = false;

    }
    private void show_bazdidactivity() {

        if (showform == false) {
            Intent intent = new Intent(getApplicationContext(), BazdidActivity.class);

            //intent.putExtra("tajhizeBazdids", new DataWrapper(tajhizeBazdids));
            showform = true;
            search_location = false;
            startActivityForResult(intent, BAZDID_REQUEST);
        }
    }

    private void set_selecttajhiz_dialog() {
        {
            try {


                String provider = locationManager.getBestProvider(criteria, false);
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return;
                }
                @SuppressLint("MissingPermission") Location location = locationManager.getLastKnownLocation(provider);
                mMapSr = mMapView.getSpatialReference();
                if (mMapSr != null) {
                    Point mapPoint = getAsPoint(location);
                    StaticUtilities.location_x = String.valueOf(mapPoint.getX());
                    StaticUtilities.location_y = String.valueOf(mapPoint.getY());
                }
            } catch (Exception ex) {
            }

            if (StaticUtilities.tajhizeBazdidList.size() == 1) {
                show_bazdidactivity();
            } else {

                try {

                    dialog_selecttajhiz = new Dialog(this);
                } catch (Exception ex) {
                    Looper.prepare();
                    dialog_selecttajhiz = new Dialog(this);
                    String exx = ex.getMessage();
                }
                dialog_selecttajhiz.setContentView(R.layout.tajhizebazdid_item_nezarat);
                final ListView list_tajhiz = (ListView) dialog_selecttajhiz.findViewById(R.id.lv_tajhizebazdid);


                ArrayList<TajhizeBazdid> tajhizeBazdids1 = new ArrayList<TajhizeBazdid>();
                for (int i = 0; i < StaticUtilities.tajhizeBazdidList.size(); i++) {
                    tajhizeBazdids1.add(StaticUtilities.tajhizeBazdidList.get(i));
                }
                final ArrayAdapter<TajhizeBazdid> dataAdapter = new ArrayAdapter<TajhizeBazdid>(this, R.layout.spinner_item, tajhizeBazdids1);
                dataAdapter.setDropDownViewResource(R.layout.abc_activity_chooser_view_list_item);
                list_tajhiz.setAdapter(dataAdapter);
                list_tajhiz.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        try {
                            if (showform == false) {
                                StaticUtilities.tajhizeBazdidList.clear();
                                TajhizeBazdid tajhizeBazdid = dataAdapter.getItem(position);

                                StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid);
                                show_bazdidactivity();
                            }
                        } catch (Exception ex) {
                            //Toast.makeText(context, ex.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
                dialog_selecttajhiz.show();
            }
        }
    }

    public void show_AddDialog(final TajhizeBazdid tajhizeBazdid) throws Exception {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        String message = "این " + tajhizeBazdid.toString() + "در برنامه بازدید ثبت نشده است بازدید شود؟ درصورت تایید یک بار دیگر روی تجهیز کلیک کنید.";
        builder.setMessage(message);

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
                    APIService mAPIService;
                    mAPIService = ApiUtils.getAPIService();

                    String query = tajhizeBazdid.code_gis + ";" + String.valueOf(StaticUtilities.user.getCode_zamanbandi()) + ";" + String.valueOf(tajhizeBazdid.getNoe_tajhiz()) + ";" + String.valueOf(StaticUtilities.user.getCode_ekip()) + ";" + new ShamsiCalender().getCurrentShamsidate();
                    mAPIService.SabteTajhizejadid(query).enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, Response<String> response) {

                            if (response.isSuccessful()) {
                                String result = response.body();
                                if (result.contains(";")) {
                                    String[] data = result.split(";");
                                    tajhizeBazdid.setCode_tajhiz(Integer.valueOf(data[0]));
                                    tajhizeBazdid.setCode_bazdid(Integer.valueOf(data[1]));
                                    if (tajhizeBazdid.Add(getApplicationContext())) {

                                        tajhizeBazdids.add(tajhizeBazdid);
                                        StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid);
                                    }
                                } else {
                                    Toast.makeText(MainActivity.this, "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<String> call, Throwable t) {

                        }


                    });


                } else
                {
                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setTitle(R.string.app_name);
                    builder.setIcon(R.mipmap.ic_launcher);
                    builder.setMessage("ارتباط با سرور برقرار نمی باشد. از فعال بودن سرویس اینترنت خود مطمِن شوید.")
                            .setCancelable(false)
                            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    finish();
                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }
        });

        builder.setNegativeButton("خیر", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        builder.show();
    }

    Location prelocation = null;
    public boolean Do_Menu_Item(MenuItem item) throws IOException {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        RadioButton rb_ffm = findViewById(R.id.rb_ffm);
        RadioButton rb_pt = findViewById(R.id.rb_pt);
        RadioButton rb_ffz = findViewById(R.id.rb_ffz);
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.menu_bazdidhaie_emroz) {
            // Generate_Geodatabase();
            String tarikh = new ShamsiCalender().getCurrentShamsidate();
            if (rb_ffm.isChecked())
                namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_H_M_LayerID));


            if (rb_pt.isChecked())

                namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_T_H_M_LayerID));


            if (rb_ffz.isChecked())

                namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_H_Z_LayerID));

            return true;
        }
        if (id == R.id.menu_bazdiadhaie_farda) {
            if (rb_ffm.isChecked())
                namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_H_M_LayerID));


            if (rb_pt.isChecked())
                namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_T_H_M_LayerID));

            if (rb_ffz.isChecked())
                namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_H_Z_LayerID));
            return true;
        }

        if (id == R.id.menu_bazdiadhaie_diroz) {
            if (rb_ffm.isChecked())
                namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_H_M_LayerID));


            if (rb_pt.isChecked())

                namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_T_H_M_LayerID));


            if (rb_ffz.isChecked())

                namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_H_Z_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdidnashode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            if (rb_ffm.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.RED);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.RED);
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), Color.RED);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(R.integer.P_H_Z_LayerID), Color.RED);

            return true;
        }
        if (id == R.id.menu_bazdidshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();


            if (rb_ffm.isChecked())
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_Z_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);

            return true;



        }
        if (id == R.id.menu_nezarat_tamir_nashode) {

//9183757570
            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            ViewData viewData=    new ViewData(getApplicationContext());
            selectedpoints = new PointCollection(mMapSr);
            //if (rb_ffm.isChecked()) {
            for(Project p:list) {
                String where="";
                where= viewData.Nezarat_nashode(getResources().getInteger(R.integer.P_H_M_LayerID), p.get_projectid());

                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), where, p.getColor(),false);
                where= viewData.Nezarat_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID),where, p.getColor(),false);
                where= viewData.Nezarat_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID),where, p.getColor(),false);
                //get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID), p.get_projectid()), p.getColor());
                where= viewData.Nezarat_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr,getResources().getInteger(R.integer.P_H_Z_LayerID), where, p.getColor(),false);
                //get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid()), p.getColor());
            }
            if(selectedpoints.size()>0) {
                Polygon geometry = new Polygon(selectedpoints);
                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
            }
            //}

/*            if (rb_pt.isChecked()) {
                for(Project p:list) {
                    //get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_M_LayerID), p.get_projectid()), p.getColor());
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID),p.get_projectid()), p.getColor());
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID),p.get_projectid()), p.getColor());
//                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid()), p.getColor());
                }
            }

            if (rb_ffz.isChecked())
                for(Project p:list) {
//                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_M_LayerID), p.get_projectid()), p.getColor());
  //                  get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID),p.get_projectid()), p.getColor());
    //                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID),p.get_projectid()), p.getColor());
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid()), p.getColor());
                }*/

            return true;






        }


        if (id == R.id.menu_nezarat_tamir_shode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            ViewData viewData=    new ViewData(getApplicationContext());
            selectedpoints = new PointCollection(mMapSr);
            //if (rb_ffm.isChecked()) {
            for(Project p:list) {
                String where="";
                where= viewData.Nezarat_shode(getResources().getInteger(R.integer.P_H_M_LayerID), p.get_projectid());

                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), where, p.getColor(),false);
                where= viewData.Nezarat_shode(getResources().getInteger(R.integer.P_T_H_M_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID),where, p.getColor(),false);
                where= viewData.Nezarat_shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID),where, p.getColor(),false);
                //get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID), p.get_projectid()), p.getColor());
                where= viewData.Nezarat_shode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid());
                if(! where.equals( getApplicationContext().getString(R.string.mapid_fieldname)+" in( '')"))
                    get_element_by_mapcode(this.getApplicationContext(), mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID), where, p.getColor(),false);
                //get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID), p.get_projectid()), p.getColor());
            }
            if(selectedpoints.size()>0) {
                Polygon geometry = new Polygon(selectedpoints);
                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
            }

            return true;
        }
        if(id==R.id.menu_nezarat_project_jari)
        {
            Show_Datsade_Nezarat_Shode();
        }




        if (id == R.id.menu_search_place) {
            menu_search_place.setChecked(! menu_bazdid_moredi.isChecked());

            in_serach_mode =menu_bazdid_moredi.isChecked();

            //showEditTemplatePicker();
            //createofflinedatabase createdatabase=new createofflinedatabase(mMapView);
            // createdatabase.downloadData("http://192.168.1.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            //createdatabase.downloadData("http://10.0.2.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            return true;
        }
        if (id == R.id.menu_open_form) {
            menu_open_form.setChecked(! menu_open_form.isChecked());

            open_form =menu_open_form.isChecked();
            return true;
        }
        if (id == R.id.menu_bazdid_moredi) {
            menu_bazdid_moredi.setChecked(! menu_bazdid_moredi.isChecked());

            bazdid_moredi =menu_bazdid_moredi.isChecked();
            if (bazdid_moredi) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.app_name);
                builder.setIcon(R.mipmap.ic_launcher);
                builder.setMessage("جهت ثبت تجهیزات خارج از برنامه حتما باید متصل به اینترنت باشید.")
                        .setCancelable(false)
                        .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        })
                ;
                AlertDialog alert = builder.create();
                alert.show();
            }
            return true;
        }


        return true;
    }

    private void makeUseOfNewLocation(Location location) {
        try {
            mMapSr = mMapView.getSpatialReference();
            float dist = 0;
            if (prelocation != null) {
                dist = location.distanceTo(prelocation);
            }


            if (mMapSr != null) {
                Point mapPoint = getAsPoint(location);
                Point maploc;

                Unit mapUnit = mMapSr.getUnit();
                double x = location.getLongitude();
                double y = location.getLatitude();
                double x1, y1;
                StaticUtilities.location_x = String.valueOf(mapPoint.getX());
                StaticUtilities.location_y = String.valueOf(mapPoint.getY());
                //SimpleMarkerSymbol simpleMarkerSymbol = new SimpleMarkerSymbol(Color.RED, 30, SimpleMarkerSymbol.STYLE.CIRCLE);
                Resources res = getResources();
                Drawable drawable = res.getDrawable(R.drawable.location);
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(bitmapDrawable);
                Graphic graphic = new Graphic(mapPoint, pictureMarkerSymbol);
                graphicsLayer_location.getGraphics().clear();
                graphicsLayer_location.getGraphics().add(graphic);
                if(! mMapView.getGraphicsOverlays().contains(graphicsLayer_location))
                    mMapView.getGraphicsOverlays().add(graphicsLayer_location);
                mMapView.setViewpoint(new Viewpoint(mapPoint, 1000));
                //mMapView.centerAndZoom(x, y, (float) 0.01);
                try {
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    mapPoint=getAsPoint(mapPoint);
                    Envelope envelope = new Envelope(mapPoint, telorence, telorence);

                    Envelope envelope2 = new Envelope(mapPoint, 50, 50);
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    StaticUtilities.tajhizeBazdidList.clear();
                    {
                        if (open_form) {
                            if ( Math.abs(prelocation.distanceTo(location)) > 5) {



                                get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), n, false);
                                //get_element_in_currentlocation_as_bazdidshode(getApplicationContext(), envelope2, mMapView.getSpatialReference(), getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
                            }
                        }
                    }

                } catch (Exception ex) {
                    String exm = ex.getMessage();
                }
            }

            prelocation = location;
        } catch (Exception ex) {

        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.menu_bazdidhaie_emroz1) {
            String tarikh = new ShamsiCalender().getCurrentShamsidate();
            namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_H_M_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdidhaie_emroz2) {
            String tarikh = new ShamsiCalender().getCurrentShamsidate();
            namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_T_H_M_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdidhaie_emroz3) {
            String tarikh = new ShamsiCalender().getCurrentShamsidate();
            namaieshebazdidhaie_roz(tarikh, getResources().getInteger(R.integer.P_H_Z_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdiadhaie_farda1) {
            namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_H_M_LayerID));
            return true;

        }
        if (id == R.id.menu_bazdiadhaie_farda2) {
            namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_T_H_M_LayerID));
            return true;

        }
        if (id == R.id.menu_bazdiadhaie_farda3) {
            namaieshebazdidhaie_roz(changeday(1), getResources().getInteger(R.integer.P_H_Z_LayerID));
            return true;

        }
        if (id == R.id.menu_bazdiadhaie_diroz1) {

            namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_H_M_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdiadhaie_diroz2) {

            namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_T_H_M_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdiadhaie_diroz3) {

            namaieshebazdidhaie_roz(changeday(-1), getResources().getInteger(R.integer.P_H_Z_LayerID));
            return true;
        }
        if (id == R.id.menu_bazdidnashode1) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.RED);

            return true;
        }
        if (id == R.id.menu_bazdidnashode2) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.RED);
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), Color.RED);

            return true;
        }
        if (id == R.id.menu_bazdidnashode3) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
            mMapSr = mMapView.getSpatialReference();
            graphicsLayer.getGraphics().clear();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(layerid), Color.RED);
            return true;
        }
        if (id == R.id.menu_bazdidshode1) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
            return true;
        }
        if (id == R.id.menu_bazdidshode2) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
            get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
            return true;
        }
        if (id == R.id.menu_bazdidshode3) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_Z_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
            return true;
        }


        if (id == R.id.menu_tamirnashode1) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_nashode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.RED);

            return true;
        }
        if (id == R.id.menu_tamirnashode2) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.RED);
            // get_element_by_mapcode(this.getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)));

            return true;
        }
        if (id == R.id.menu_tamirnashode3) {

            mMapSr = mMapView.getSpatialReference();
            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.RED);
            return true;
        }
        if (id == R.id.menu_tamirshode1) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_shode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.GREEN);


            return true;
        }
        if (id == R.id.menu_tamirshode2) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.GREEN);
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), Color.GREEN);

            return true;
        }
        if (id == R.id.menu_tamirshode3) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Nezarat_Tamir_shode(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.GREEN);
            return true;
        }

        if (id == R.id.menu_akharinbazdidshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Akharin_Bazdid(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.RED);


            return true;
        }
        if (id == R.id.menu_manateghebazdidshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Manateghe_Bazdid_Shode(), Color.GREEN);

            return true;
        }
        if (id == R.id.menu_search_place) {
            setActionBarCheckboxChecked(item, !item.isChecked());

            in_serach_mode = item.isChecked();

            //showEditTemplatePicker();
            //createofflinedatabase createdatabase=new createofflinedatabase(mMapView);
            // createdatabase.downloadData("http://192.168.1.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            //createdatabase.downloadData("http://10.0.2.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            return true;
        }
        if (id == R.id.menu_open_form) {
            setActionBarCheckboxChecked(item, !item.isChecked());
            open_form = item.isChecked();
            return true;
        }
        if (id == R.id.menu_bazdid_moredi) {
            setActionBarCheckboxChecked(item, !item.isChecked());
            bazdid_moredi = item.isChecked();
            if (bazdid_moredi) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.app_name);
                builder.setIcon(R.mipmap.ic_launcher);
                builder.setMessage("جهت ثبت تجهیزات خارج از برنامه حتما باید متصل به اینترنت باشید.")
                        .setCancelable(false)
                        .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        })
                ;
                AlertDialog alert = builder.create();
                alert.show();
            }
            return true;
        }

        if (id == R.id.menu_restoredatabase) {

            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private String changeday(int day) {

        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();

        calendar.add(Calendar.DAY_OF_YEAR, day);
        Date tomorrow = calendar.getTime();


        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");

        String todayAsString = dateFormat.format(tomorrow);
        return new ShamsiCalender().getCurrentShamsidate(todayAsString);
    }

    private void namaieshebazdidhaie_roz(String tarikh) {
        mMapSr = mMapView.getSpatialReference();

        String where = new ViewData(getApplicationContext()).Bazdidhaie_Roz(tarikh, getResources().getInteger(R.integer.P_H_Z_LayerID));
        get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), where, Color.YELLOW);
        where = new ViewData(getApplicationContext()).Bazdidhaie_Roz(tarikh, getResources().getInteger(R.integer.P_H_M_LayerID));
        get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), where, Color.YELLOW);
        where = new ViewData(getApplicationContext()).Bazdidhaie_Roz(tarikh, getResources().getInteger(R.integer.P_T_H_M_LayerID));
        get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), where, Color.YELLOW);
        where = new ViewData(getApplicationContext()).Bazdidhaie_Roz(tarikh, getResources().getInteger(R.integer.P_T_Z_M_LayerID));
        get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), where, Color.YELLOW);
    }

    private void namaieshebazdidhaie_roz(String tarikh, int layerid) {
        mMapSr = mMapView.getSpatialReference();

        String where = new ViewData(getApplicationContext()).Bazdidhaie_Roz(tarikh, layerid);
        get_element_by_mapcode(this.getApplicationContext(), mMapSr, layerid, where, Color.YELLOW);
    }

    /*   @Override
       public boolean onCreateOptionsMenu(Menu menu) {
           // Inflate the menu; this adds items to the action bar if it is present.
           getMenuInflater().inflate(R.menu.menu_main, menu);
           super.onCreateOptionsMenu(menu);
           MenuItem bazdidMenuItem = menu.findItem(R.id.bazdid_menu_item);
           getMenuInflater().inflate(R.menu.bazdid_menu, bazdidMenuItem.getSubMenu());
           MenuItem tamirMenuItem = menu.findItem(R.id.tamir_menu_item);
           getMenuInflater().inflate(R.menu.tamir_menu, tamirMenuItem.getSubMenu());
           MenuItem settingMenuItem = menu.findItem(R.id.setting_menu_item);
           getMenuInflater().inflate(R.menu.setting_menu, settingMenuItem.getSubMenu());

           final MenuItem openform_item = menu.findItem(R.id.menu_open_form);
           setActionBarCheckboxChecked(openform_item, open_form);
           final MenuItem bazdid_moredi_item = menu.findItem(R.id.menu_bazdid_moredi);
           setActionBarCheckboxChecked(bazdid_moredi_item, bazdid_moredi);
           final MenuItem logItem = menu.findItem(R.id.menu_search_place);
           setActionBarCheckboxChecked(logItem, in_serach_mode);
           View view = MenuItemCompat.getActionView(logItem);
           if (view != null) {
               CheckBox cb = (CheckBox) MenuItemCompat.getActionView(logItem).findViewById(R.id.action_item_checkbox);
               if (cb != null) {
                   // Set the text to match the item.
                   cb.setText(logItem.getTitle());
                   // Add the onClickListener because the CheckBox doesn't automatically trigger onOptionsItemSelected.
                   cb.setOnClickListener(new View.OnClickListener() {
                       @Override
                       public void onClick(View v) {
                           onOptionsItemSelected(logItem);
                       }
                   });
               }
           }
           return true;
       }
   */
    private void setActionBarCheckboxChecked(MenuItem it, boolean checked) {
        if (it == null)
            return;

        it.setChecked(checked);


    }


    private Point getAsPoint(Location loc) {
        Point wgsPoint = new Point(loc.getLongitude(), loc.getLatitude());
        return (Point) GeometryEngine.project(wgsPoint, SpatialReference.create(4326));

    }

    private Point getAsPoint(Point point) {

        try {
            return (Point) GeometryEngine.project(point, SpatialReference.create(3857));
        }
        catch (Exception ex)
        {
            return  null;
        }
    }
    Dialog dialog_darsade_nezarat = null;
    /*private void Namaieshe_Liste_project() {
        List<String> NameZamanbandis = new ArrayList<String>();
        List<Zamanbandi> ListZamanbandi = new ArrayList<Zamanbandi>();
        String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "nezarat";

        File downloaddir = new File(inputPath);
        Button mEmailSignInButton = (Button) findViewById(R.id.btn_login);


        if (!downloaddir.exists()) {
            mEmailSignInButton.setEnabled(false);
            return;
        }
        File[] projectfiles = downloaddir.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return name.toLowerCase().equals("pm_android.db");
            }
        });
        projectfiles = downloaddir.listFiles();
        if (projectfiles.length == 0) {
            mEmailSignInButton.setEnabled(false);
            return;
        }
        Arrays.sort(projectfiles, new Comparator<File>() {
            @Override
            public int compare(File f1, File f2) {
                return -Long.compare(f1.lastModified(), f2.lastModified());
                // For descending
                // return -Long.compare(f1.lastModified(), f2.lastModified());
            }
        });

        for (File file1 : projectfiles
        ) {

            if(file1.isDirectory() ) {
                try {
                    File f=new File(file1.getPath()+File.separator+"pm_android.db");
                    if(f.exists()) {
                        String namezamanbandi = new ViewData(getApplicationContext(), file1.getPath() + File.separator + "pm_android.db").List_Project().get(0);

                        Zamanbandi zamanbandi = new Zamanbandi(namezamanbandi, file1.getPath() + File.separator + "pm_android.db");
                        ListZamanbandi.add(zamanbandi);
                    }
                }
                catch(Exception ex)
                {
                    int i=0;
                }
            }

        }

        //************************
        try {

            dialog_darsade_nezarat = new Dialog(this);
        } catch (Exception ex) {
            Looper.prepare();
            dialog_darsade_nezarat = new Dialog(this);
            String exx = ex.getMessage();
        }
        dialog_darsade_nezarat.setContentView(R.layout.project_item);
*//*        ImageButton im_sabteirad = (ImageButton) dialog_selecttajhiz.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog_selecttajhiz.hide();
            }
        });*//*


        final ListView list_tajhiz = (ListView) dialog_darsade_nezarat.findViewById(R.id.lv_project);


        final ArrayAdapter<Zamanbandi> dataAdapter = new ArrayAdapter<Zamanbandi>(this, R.layout.spinner_item,ListZamanbandi);
        dataAdapter.setDropDownViewResource(R.layout.abc_activity_chooser_view_list_item);
        list_tajhiz.setAdapter(dataAdapter);
        list_tajhiz.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                StaticUtilities.DATABASE_NAME=ListZamanbandi.get(position).getFile_zamanbandi();
getSupportActionBar().setTitle(ListZamanbandi.get(position).getName_zamanbandi());
                dialog_darsade_nezarat.cancel();
            }
        });
        dialog_darsade_nezarat.show();


    }*/
    List<Project> list=null;
    /*   private void Namaieshe_Liste_project() {
           List<String> NameZamanbandis = new ArrayList<String>();
           List<Zamanbandi> ListZamanbandi = new ArrayList<Zamanbandi>();







                   try {

                       list=new ViewData(getApplicationContext()).List_Project();



                   }
                   catch(Exception ex)
                   {
                       int i=0;
                   }




           //************************
           try {

               dialog_darsade_nezarat = new Dialog(this);
           } catch (Exception ex) {
               Looper.prepare();
               dialog_darsade_nezarat = new Dialog(this);
               String exx = ex.getMessage();
           }
           dialog_darsade_nezarat.setContentView(R.layout.project_item);
   *//*        ImageButton im_sabteirad = (ImageButton) dialog_selecttajhiz.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog_selecttajhiz.hide();
            }
        });*//*


        final ListView list_tajhiz = (ListView) dialog_darsade_nezarat.findViewById(R.id.lv_project);


        final ArrayAdapter<Zamanbandi> dataAdapter = new ArrayAdapter<Zamanbandi>(this, R.layout.spinner_item,ListZamanbandi);
        dataAdapter.setDropDownViewResource(R.layout.abc_activity_chooser_view_list_item);
        list_tajhiz.setAdapter(dataAdapter);
        list_tajhiz.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                StaticUtilities.DATABASE_NAME=ListZamanbandi.get(position).getFile_zamanbandi();
                getSupportActionBar().setTitle(ListZamanbandi.get(position).getName_zamanbandi());
                dialog_darsade_nezarat.cancel();
            }
        });
        dialog_darsade_nezarat.show();


    }*/
    private void Show_Datsade_Nezarat_Shode()
    {


        //************************
        try {

            dialog_darsade_nezarat = new Dialog(this);
        } catch (Exception ex) {
            Looper.prepare();
            dialog_darsade_nezarat = new Dialog(this);
            String exx = ex.getMessage();
        }

        dialog_darsade_nezarat.setContentView(R.layout.fragment_projects );
        if (Build.VERSION.SDK_INT >= 17)
            dialog_darsade_nezarat.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        final GridView gv_projects=(GridView)dialog_darsade_nezarat.findViewById(R.id.gv_projects);

        List<Project> list=null;//new ViewData(getApplicationContext()).List_Project();

        dialog_darsade_nezarat.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
      /*          if(StaticUtilities.project!=null)
                {
                    StaticUtilities.projectid=StaticUtilities.project.get_projectid();
                    //chadaeckBox.setChecked(!checkBox.isChecked());
                    projectname=StaticUtilities.project.get_Onvan();
                    tv_nezarat.setText("فعالیت جاری:"+ projectname);
                }*/
            }
        });
        dialog_darsade_nezarat.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
          /*      if(StaticUtilities.project!=null) {
                    StaticUtilities.projectid = StaticUtilities.project.get_projectid();
                    projectid= StaticUtilities.project.get_projectid();
                    //chadaeckBox.setChecked(!checkBox.isChecked());
                    projectname = StaticUtilities.project.get_Onvan();
                    tv_nezarat.setText("فعالیت جاری:"+ projectname);
                }*/

            }
        });






        list=new ViewData(getApplicationContext()).List_Project();

        gv_projects.setAdapter(new ProjectAdapter(this, list));

        gv_projects.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //String item=  gv_iradetajhiz.getItemAtPosition(position).getClass().toString();
                Project  project = (Project) gv_projects.getItemAtPosition(position);
/*                StaticUtilities.projectid=project.get_projectid();
                //chadaeckBox.setChecked(!checkBox.isChecked());
                projectname=project.get_Onvan();
                tv_nezarat.setText("فعالیت جاری :"+ projectname);*/
                dialog_darsade_nezarat.cancel();
                //StaticUtilities.change_rowstyle(parent, view,list);

            }
        });


        dialog_darsade_nezarat.show();
        //***********************



    }
    private void Show_Datsade_Nezarat_Shode2() {


        //************************
        try {

            dialog_darsade_nezarat = new Dialog(this);
        } catch (Exception ex) {
            Looper.prepare();
            dialog_darsade_nezarat = new Dialog(this);
            String exx = ex.getMessage();
        }
        dialog_darsade_nezarat.setContentView(R.layout.project_item);
/*        ImageButton im_sabteirad = (ImageButton) dialog_selecttajhiz.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog_selecttajhiz.hide();
            }
        });*/


        final ListView list_tajhiz = (ListView) dialog_darsade_nezarat.findViewById(R.id.lv_project);


        final ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, R.layout.spinner_item, new ViewData(getApplicationContext()).List_Project2());
        dataAdapter.setDropDownViewResource(R.layout.abc_activity_chooser_view_list_item);
        list_tajhiz.setAdapter(dataAdapter);
        dialog_darsade_nezarat.show();
        //***********************


    }

    private String getResponseText(String stringUrl) throws IOException
    {
        StringBuilder response  = new StringBuilder();

        URL url = new URL(stringUrl);
        HttpURLConnection httpconn = (HttpURLConnection)url.openConnection();
        if (httpconn.getResponseCode() == HttpURLConnection.HTTP_OK)
        {
            BufferedReader input = new BufferedReader(new InputStreamReader(httpconn.getInputStream()),8192);
            String strLine = null;
            while ((strLine = input.readLine()) != null)
            {
                response.append(strLine);
            }
            input.close();
        }
        return response.toString();
    }
    Date currenttime=new Date();
    String token="";
    boolean firstloadmap=true;
    String mapserverlink="http://10.150.145.35:6080/arcgis/rest/services/SAMAWMSservice/MapServer/";
    private void add_electerical_map() {
        try {
            if(StaticUtilities.base_url.contains("10.150.129.33"))
                mapserverlink="http://10.150.145.35:6080/arcgis/rest/services/SAMAWMSService/MapServer/";
            else

                mapserverlink="http://172.30.83.104:6080/arcgis/rest/services/SAMAWMSService/MapServer/";
            int inx = 0;
            StaticUtilities.offlinemode = false;
            if(mMapView.getMap()==null)
                mMapView.setMap(map);
            else {
                mMapView.getMap().getOperationalLayers().clear();
                map = mMapView.getMap();
            }

            mMapView.getBackgroundGrid().setVisible(false);
            inx =0;
            String token="nWePq8iIjV1vqzCvS_cW5rHjAYfemJHsNzOVWmy8pjmt3GuXIEZcexmaifK27yxW";


            //serviceFeatureTables[inx].setFeatureRequestMode(ServiceFeatureTable.FeatureRequestMode.MANUAL_CACHE);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"5");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx =9;
            //serviceFeatureTables[inx].setFeatureRequestMode(ServiceFeatureTable.FeatureRequestMode.MANUAL_CACHE);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"74");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.P_H_M_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+ "41");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.P_T_H_M_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"20");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setLabelsEnabled(true);

            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"21");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.P_H_Z_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"61");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.F_H_M_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"39");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.F_Z_M_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"38");
            // serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
          /*  inx = 7;
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"7");
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
*/
            inx = getResources().getInteger(R.integer.F_H_Z_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"58");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);
            inx = getResources().getInteger(R.integer.F_Z_Z_LayerID);
            serviceFeatureTables[inx] = new ServiceFeatureTable(mapserverlink+"58");
            //serviceFeatureTables[inx].setCredential(UserCredential.createFromToken(token, "Default public token"));
            featureLayers[inx] = new FeatureLayer(serviceFeatureTables[inx]);
            featureLayers[inx].setRenderingMode(FeatureLayer.RenderingMode.DYNAMIC);


            for (int i = 0; i < 10; i++) {
                map.getOperationalLayers().add(featureLayers[i]);
            }
            map.loadAsync();
            map.addDoneLoadingListener(() -> {
                String stats=map.getLoadStatus().toString();
                if (map.getLoadStatus() == LoadStatus.LOADED) {

                    mMapSr = map.getSpatialReference();
                    // mMapView.setViewpoint(new Viewpoint(featureLayers[0].getFullExtent()));
                }

            });
            featureLayers[0].addDoneLoadingListener(() -> {
                String stats= featureLayers[0].getLoadStatus().toString();
                if (featureLayers[0].getLoadStatus() == LoadStatus.LOADED) {

                    mMapView.setViewpoint(new Viewpoint(featureLayers[0].getFullExtent()));
                }

            });
            mMapView.getGraphicsOverlays().add(graphicsLayer);
            mMapView.getGraphicsOverlays().add(graphicsLayer_location);
            mMapView.getGraphicsOverlays().add(graphicsLayer_bazdidshode);
            mMapView.getGraphicsOverlays().add(graphicsLayer_tamirnashode);
            graphicsLayer.getGraphics().clear();
        } catch (Exception ex) {
        }

       /* get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);*/
    }

    int noe_tajhiz = 0;
    int n = 9;

    private void get_element_in_currentlocation_as_bazdidshode(final Context context, final Envelope env_v, SpatialReference sr, int layer_id) {

        try {
            QueryParameters query = new QueryParameters();
            query.setOutSpatialReference(sr);

            query.setGeometry(env_v);
            query.setReturnGeometry(true);
            //For now, max number of returned features is 10.
            query.setMaxFeatures(10);
            final int layerid = layer_id;
            noe_tajhiz = 3;
            final ListenableFuture<FeatureQueryResult> future;

            if(StaticUtilities.offlinemode)
                future = localFeatureTables[layerid].queryFeaturesAsync(query);
            else
                future = serviceFeatureTables[layerid].queryFeaturesAsync(query);
            // add done loading listener to fire when the selection returns
            future.addDoneListener(() -> {
                try {
                    // call get on the future to get the result
                    FeatureQueryResult result = future.get();
                    // check there are some results
                    Iterator<Feature> resultIterator = result.iterator();
                    int cnt = 0;
                    PointCollection points = new PointCollection(sr);
                    while (resultIterator.hasNext()) {
                        // get the extent of the first feature in the result to zoom to
                        Feature feature = resultIterator.next();
                        String code_gis = "";
                        Map<String, Object> attr = feature.getAttributes();
                        cnt++;
                        Set<String> keys = attr.keySet();
                        try {

                            code_gis = attr.get(getString(R.string.mapid_fieldname)).toString();


                        } catch (Exception ex) {
                            String mess = ex.getMessage();
                        }
                        TajhizeBazdid tajhizeBazdid = new ViewData(getApplicationContext()).TajhizeBazdid_By_GisCode(code_gis, String.valueOf(3));

                        if (tajhizeBazdid != null) {

                            tajhizeBazdid.BazdidShode(getApplicationContext());
                            Toast.makeText(getApplicationContext(), "یک تجهیز بدون ایراد شناسایی و ثبت شد.", Toast.LENGTH_LONG).show();
                        }

                    }


                } catch (Exception e) {
                    int z = 0;

                }
            });


        } catch (Exception ex) {

        }
    }

    private void get_element_in_currentlocation(final Context context, final Envelope env_v, SpatialReference sr, final int last, final boolean select) {
        try {

            QueryParameters query = new QueryParameters();
            query.setOutSpatialReference(sr);

            query.setGeometry(env_v);
            query.setReturnGeometry(true);
            final int layerid = last;
            ;
            if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID))
                noe_tajhiz = 3;

            else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID))
                noe_tajhiz = 1;

            else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                noe_tajhiz = 2;

            else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID))
                noe_tajhiz = 4;

            else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID))
                noe_tajhiz = 5;

            else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID))
                noe_tajhiz = 6;

            else
                noe_tajhiz = 0;

            if (select == false && noe_tajhiz == 0 && last>0) {
                get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, select);
            } else {

                if (layerid < n) {


                    //final ListenableFuture<FeatureQueryResult> future = featureLayers.selectFeaturesAsync(query, FeatureLayer.SelectionMode.NEW);
                    ListenableFuture<FeatureQueryResult> future;
                    if(StaticUtilities.offlinemode)
                        future = localFeatureTables[layerid].queryFeaturesAsync(query);
                    else
                        future = serviceFeatureTables[layerid].queryFeaturesAsync(query);
                    // add done loading listener to fire when the selection returns
                    try {
                        future.addDoneListener(() -> {
                            try {
                                // call get on the future to get the result
                                FeatureQueryResult result = future.get();
                                // check there are some results
                                Iterator<Feature> resultIterator = result.iterator();
                                PointCollection points = new PointCollection(sr);
                                int cnt = 0;

                                while (resultIterator.hasNext()) {
                                    try {

                                        cnt++;
                                        Feature feature = resultIterator.next();
                                        if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {


                                            noe_tajhiz = 3;
                                        } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID))
                                            noe_tajhiz = 1;

                                        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                                            noe_tajhiz = 2;

                                        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID))
                                            noe_tajhiz = 4;

                                        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID))
                                            noe_tajhiz = 5;

                                        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID))
                                            noe_tajhiz = 6;

                                        else
                                            noe_tajhiz = 0;
                                        // select_feature_onmap(feature);
                                        //code_irad=7281 12097   code project=4567
                                        if (noe_tajhiz != 0) {

                                            try {
                                                //calls the API method updateFeature taking a feature ID and the new geometry
                                                //
                                            } catch (Exception e) {
                                                // report/handle exception
                                                int i = 0;
                                            }
                                            String code_gis = "";
                                            String oid = "";
                                            Map<String, Object> attr = feature.getAttributes();

                                            Set<String> keys = attr.keySet();
                                            try {

                                                code_gis = attr.get(getString(R.string.mapid_fieldname)).toString();

                                                // code_gis=code_gis.toUpperCase();
                                                if (code_gis.contains(".")) {
                                                    //String[] num = code_gis.split(".");
                                                    code_gis = code_gis.substring(0, code_gis.length() - 2);
                                                }
                                                oid = attr.get("objectid").toString();

                                            } catch (Exception ex) {
                                                String mess = ex.getMessage();
                                            }
                                            TajhizeBazdid tajhizeBazdid = new ViewData(getApplicationContext()).TajhizeBazdid_By_GisCode(code_gis, String.valueOf(noe_tajhiz));

                                            if (tajhizeBazdid != null ) {
                                                if (tajhizeBazdid.getCode_bazdid() == 0)
                                                    tajhizeBazdid.setCode_bazdid(1);


                                                tajhizeBazdids.add(tajhizeBazdid);
                                                StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid);




                                                tajhizeBazdid.setFeature(feature);

                                            }
                                            else {

                                   /*             final TajhizeBazdid addedtajhizeBazdid = new TajhizeBazdid(code_gis, 0, noe_tajhiz);
                                                addedtajhizeBazdid.setName_tajhiz((String) attr.get(getString(R.string.namepayehffm_fieldname)));

                                                try {
                                                    Handler handler = new Handler(context.getMainLooper());
                                                    Runnable runnable = new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            try {
                                                                if (bazdid_moredi)
                                                                    show_AddDialog(addedtajhizeBazdid);
                                                            } catch (Exception ex) {
                                                            }
                                                        }
                                                    };
                                                    handler.post(runnable);

                                                } catch (Exception ex) {
                                                    String exx = ex.getMessage();
                                                }*/


                                            }

                                        }


                                        // select the feature
                                        //mFeatureLayer.selectFeature(feature);
                                    } catch (Exception ex) {
                                        int z;
                                        z = 0;
                                    }
                                }
                            } catch (Exception e) {
                                int z;
                                z=0;

                            }
                            if (last <= 0) {
                                if (tajhizeBazdids.size() > 0) {

                                    try {
                                        Handler handler = new Handler(context.getMainLooper());
                                        Runnable runnable = new Runnable() {
                                            @Override
                                            public void run() {
                                                set_selecttajhiz_dialog();
                                            }
                                        };
                                        handler.post(runnable);

                                    } catch (Exception ex) {
                                        String exx = ex.getMessage();
                                    }
                                }
                            } else
                                get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, select);


                        });
                    }
                    catch (Exception ex)
                    {
                        int z;
                        z=0;
                    }
                    // add done loading listener to fire when the selection returns


                } else
                    get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, true);
            }
        } catch (Exception ex) {
            int z;
            z=0;
        }
    }

    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final int color) {
        QueryParameters query = new QueryParameters();

        query.setOutSpatialReference(sr);
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        query.setMaxFeatures(100000);
        ListenableFuture<FeatureQueryResult> future;
        if(StaticUtilities.offlinemode) {
            query.setGeometry(localFeatureTables[0].getExtent());
            String nam=localFeatureTables[layerid].getTableName();
            String nam2=localFeatureTables[layerid].getDisplayName();
            future = localFeatureTables[layerid].queryFeaturesAsync(query);
        } else {
            query.setGeometry(featureLayers[0].getFullExtent());
            future = serviceFeatureTables[layerid].queryFeaturesAsync(query);
        }
        // add done loading listener to fire when the selection returns
        future.addDoneListener(() -> {
            try {
                // call get on the future to get the result
                FeatureQueryResult result = future.get();
                // check there are some results
                Iterator<Feature> resultIterator = result.iterator();
                PointCollection points = new PointCollection(sr);
                while (resultIterator.hasNext()) {
                    // get the extent of the first feature in the result to zoom to
                    Feature feature = resultIterator.next();
                    Geometry geometry = feature.getGeometry();
                    Point zoompoint;
                    if (geometry.getGeometryType() == GeometryType.POINT)
                        zoompoint = (Point) geometry;
                    else if (geometry.getGeometryType() == GeometryType.POLYGON){
                        Polygon points1 = (Polygon) geometry;
                        zoompoint = points1.getParts().get(0).getPoint(0);
                    }
                    else {
                        Multipoint points1 = (Multipoint) geometry;
                        zoompoint = points1.getPoints().get(0);
                    }
                    points.add(zoompoint);
                    Resources res = getResources();
                    Drawable drawable = res.getDrawable(R.drawable.tools);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    final PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(bitmapDrawable);
                    pictureMarkerSymbol.setHeight(40);
                    pictureMarkerSymbol.setWidth(40);
                    //Optionally set the offset, to align the base of the symbol aligns with the point geometry
                    pictureMarkerSymbol.setOffsetY(11); //

                    SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CROSS, color, 40);
                    Graphic graphic = new Graphic(zoompoint, buoyMarker);

                    graphicsLayer.getGraphics().add(graphic);


                    // select the feature
                    //mFeatureLayer.selectFeature(feature);
                }
                Polygon geometry = new Polygon(points);
                if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                    mMapView.getGraphicsOverlays().add(graphicsLayer);

                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));

            } catch (Exception e) {
                int z = 0;

            }
        });


    }
    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final int color, boolean zoom ) {
        QueryParameters query = new QueryParameters();

        query.setOutSpatialReference(sr);
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        query.setMaxFeatures(100000);
        ListenableFuture<FeatureQueryResult> future;
        if(StaticUtilities.offlinemode) {
            query.setGeometry(localFeatureTables[layerid].getExtent());
            String nam=localFeatureTables[layerid].getTableName();
            String nam2=localFeatureTables[layerid].getDisplayName();
            future = localFeatureTables[layerid].queryFeaturesAsync(query);
        } else {
            query.setGeometry(featureLayers[layerid].getFullExtent());
            future = serviceFeatureTables[layerid].queryFeaturesAsync(query);
        }
        // add done loading listener to fire when the selection returns
        future.addDoneListener(() -> {
            try {
                // call get on the future to get the result
                FeatureQueryResult result = future.get();
                // check there are some results
                Iterator<Feature> resultIterator = result.iterator();

                while (resultIterator.hasNext()) {
                    // get the extent of the first feature in the result to zoom to
                    Feature feature = resultIterator.next();
                    Geometry geometry = feature.getGeometry();
                    Point zoompoint;
                    if (geometry.getGeometryType() == GeometryType.POINT)
                        zoompoint = (Point) geometry;
                    else if (geometry.getGeometryType() == GeometryType.POLYGON){
                        Polygon points1 = (Polygon) geometry;
                        zoompoint = points1.getParts().get(0).getPoint(0);
                    }
                    else {
                        Multipoint points1 = (Multipoint) geometry;
                        zoompoint = points1.getPoints().get(0);
                    }
                    selectedpoints.add(zoompoint);
                    Resources res = getResources();
                    Drawable drawable = res.getDrawable(R.drawable.tools);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    final PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(bitmapDrawable);
                    pictureMarkerSymbol.setHeight(40);
                    pictureMarkerSymbol.setWidth(40);
                    //Optionally set the offset, to align the base of the symbol aligns with the point geometry
                    pictureMarkerSymbol.setOffsetY(11); //

                    SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CROSS, color, 40);
                    Graphic graphic = new Graphic(zoompoint, buoyMarker);

                    graphicsLayer.getGraphics().add(graphic);


                    // select the feature
                    //mFeatureLayer.selectFeature(feature);
                }
                int cnt=selectedpoints.size();
                if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                    mMapView.getGraphicsOverlays().add(graphicsLayer);

                Polygon geometry = new Polygon(selectedpoints);
                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));

            } catch (Exception e) {
                int z = 0;

            }
        });


    }
    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final GraphicsOverlay graphicLayer, final PictureMarkerSymbol simpleMarkerSymbol, final boolean zoom) {

        QueryParameters query = new QueryParameters();
        query.setOutSpatialReference(sr);
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        query.setMaxFeatures(10000);
        ListenableFuture<FeatureQueryResult> future;
        if(StaticUtilities.offlinemode){
            query.setGeometry(localFeatureTables[0].getExtent());
            future = localFeatureTables[layerid].queryFeaturesAsync(query);
        } else {
            query.setGeometry(featureLayers[0].getFullExtent());
            future = serviceFeatureTables[layerid].queryFeaturesAsync(query);
        }
        // add done loading listener to fire when the selection returns
        future.addDoneListener(() -> {
            try {
                // call get on the future to get the result
                FeatureQueryResult result = future.get();

                // check there are some results
                Iterator<Feature> resultIterator = result.iterator();
                int cnt = 0;

                PointCollection points = new PointCollection(mMapView.getSpatialReference());
                while (resultIterator.hasNext()) {
                    // get the extent of the first feature in the result to zoom to
                    Feature feature = resultIterator.next();
                    Geometry geometry = feature.getGeometry();
                    Point zoompoint;
                    cnt++;
                    if (geometry.getGeometryType() == GeometryType.POINT)
                        zoompoint = (Point) geometry;
                    else {
                        Multipoint points1 = (Multipoint) geometry;
                        zoompoint = points1.getPoints().get(0);
                    }
                    points.add(zoompoint);
                    Envelope envelope = feature.getGeometry().getExtent();

                    Graphic campsiteGraphic = new Graphic(zoompoint, simpleMarkerSymbol);
                    graphicLayer.getGraphics().add(campsiteGraphic);

                    // select the feature
                    //mFeatureLayer.selectFeature(feature);
                }
                Polygon geometry = new Polygon(points);
                if (!mMapView.getGraphicsOverlays().contains(graphicLayer))
                    mMapView.getGraphicsOverlays().add(graphicLayer);

                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
            } catch (Exception e) {

            }
        });
    }
    private void add_localMap() {
        mMapView = findViewById(R.id.map);

        StaticUtilities.offlinemode = true;
        mGeodatabase = new Geodatabase(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "map.geodatabase");
        // load the mobile map package asynchronously
        mGeodatabase.loadAsync();


        // add done listener which will invoke when mobile map package has loaded
        mGeodatabase.addDoneLoadingListener(() -> {
            // check load status and that the mobile map package has maps
            if (mGeodatabase.getLoadStatus() == LoadStatus.LOADED ) {
                // add the map from the mobile map package to the MapView
                ArcGISMap map =new ArcGISMap();


                mMapView.setMap(map);
                mMapView.getBackgroundGrid().setVisible(false);
                mMapSr = mMapView.getSpatialReference();
                List<GeodatabaseFeatureTable> layers =mGeodatabase.getGeodatabaseFeatureTables();

                try {
                    String t_name = "";
                    int cnt=layers.size();
                    int i=0;
                    for (GeodatabaseFeatureTable layer : layers) {
                        featureLayers[i]=new FeatureLayer(layer);
                        localFeatureTables[i]=layer;
                        String nam=localFeatureTables[i].getTableName();
                        String nam2=localFeatureTables[i].getDisplayName();

                        mMapView.getMap().getOperationalLayers().add(featureLayers[i]);
                        i++;
                       /* t_name=layer.getName();
                        if (layer.getName().contains(getResources().getString(R.string.P_H_M_TableID))) {
                            localFeatureTables[getResources().getInteger(R.integer.P_H_M_LayerID)] = ((FeatureLayer) layer).getFeatureTable();
                            featureLayers[getResources().getInteger(R.integer.P_H_M_LayerID)] = ((FeatureLayer) layer);
                            // override the current renderer with the new renderer defined above

                        } else if (layer.getName().contains(getResources().getString(R.string.P_H_Z_TableID))) {
                            localFeatureTables[getResources().getInteger(R.integer.P_H_Z_LayerID)] = ((FeatureLayer) layer).getFeatureTable();
                            featureLayers[getResources().getInteger(R.integer.P_H_Z_LayerID)] = ((FeatureLayer) layer);
                        } else if (layer.getName().contains(getResources().getString(R.string.P_T_H_M_TableID))) {
                            localFeatureTables[getResources().getInteger(R.integer.P_T_H_M_LayerID)] = ((FeatureLayer) layer).getFeatureTable();
                            featureLayers[getResources().getInteger(R.integer.P_T_H_M_LayerID)] = ((FeatureLayer) layer);
                        } else if (layer.getName().contains(getResources().getString(R.string.P_T_Z_M_TableID))) {
                            localFeatureTables[getResources().getInteger(R.integer.P_T_Z_M_LayerID)] = ((FeatureLayer) layer).getFeatureTable();
                            featureLayers[getResources().getInteger(R.integer.P_T_Z_M_LayerID)] = ((FeatureLayer) layer);
                        }*/


                    }
                    File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "basemap");
                    if(mapfile.exists()) {
                        ArcGISTiledLayer arcGISTiledLayer = new ArcGISTiledLayer(new TileCache(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + File.separator + "basemap"));
                        Basemap basemap = new Basemap(arcGISTiledLayer);
                        map.setBasemap(basemap);
                        map.getOperationalLayers().get(0).setOpacity(0);
                    }
                    featureLayers[0].addDoneLoadingListener(() -> {
                        if (featureLayers[0].getLoadStatus() == LoadStatus.LOADED) {
                            mMapView.setViewpoint(new Viewpoint(featureLayers[0].getFullExtent()));
                        }
                    });


                } catch (Exception ex) {
                    int z = 0;
                }


            } else {
                //String error = "Error loading mobile map package: " + mGeodatabase.getLoadError().getMessage();
                int s=0;

            }
        });


    }
    private class LoadMap extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... params) {

            if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
                String url = "https://api.mapbox.com/styles/v1/samed181/cjzfha13u16w41cqxgg8a5ee3/tiles/256/{level}/{col}/{row}@2x?access_token=pk.eyJ1Ijoic2FtZWQxODEiLCJhIjoiY2p6ZmN0czlwMDJuazNlbmdvaTFsbzYyOSJ9.CSPkJuyqmeUXzfChxeCjhg";//"http://services.arcgisonline.com/ArcGIS/rest/services/World_Street_Map/MapServer";
                ArcGISTiledLayer layer = new ArcGISTiledLayer(url);
                WmtsLayerInfo serviceInfo = null;
                try {

                    map = new ArcGISMap();
           /*         if(StaticUtilities.base_url.contains("10.150.129.33"))
                    {

                        BingMapsLayer bingMapsLayer=new BingMapsLayer(BingMapsLayer.Style.AERIAL,"AnDbHnBQgiLFn1VJZf_WiNIwzfczPTNGdxCpdu-GI8dzGoy1xlYB5NcaTAF6v1y_");
                        map.setBasemap(new Basemap(layer));
                        mMapView = findViewById(R.id.map);
                        mMapView.setMap(map);
                    }
                    else*/
                    {
                        try {
                            File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "basemap");
                            if(mapfile.exists()) {
                                ArcGISTiledLayer arcGISTiledLayer = new ArcGISTiledLayer(new TileCache(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + File.separator + "basemap"));
                                Basemap basemap = new Basemap(arcGISTiledLayer);
                                map.setBasemap(basemap);
                                map.getOperationalLayers().get(0).setOpacity(0);
                            }
                            else {
                                OpenStreetMapLayer openStreetMapLayer=new OpenStreetMapLayer();
                                openStreetMapLayer.loadAsync();
                                openStreetMapLayer.addDoneLoadingListener(() -> {
                                    String err="";
                                    try {



                                    }
                                    catch(Exception ex)
                                    {}
                                    if (openStreetMapLayer.getLoadStatus() == LoadStatus.LOADED) {
                                        map.setBasemap(new Basemap(openStreetMapLayer));

                                    }

                                });


                            }
                        }
                        catch (Exception ex)
                        {}
                    }
                    mMapView.setMap(map);

                    add_electerical_map();

                    //bingMapsLayer.loadAsync();
/*                    OpenStreetMapLayer openStreetMapLayer = new OpenStreetMapLayer();
                    openStreetMapLayer.addDoneLoadingListener(() -> {
                        if (openStreetMapLayer.getLoadStatus() == LoadStatus.LOADED) {

                            // set the basemap of the map with WMTS layer
                            map = new ArcGISMap();
                            map.setBasemap(new Basemap(openStreetMapLayer));
                            //map.getOperationalLayers().add(openStreetMapLayer);
                            mMapView = findViewById(R.id.map);
                            mMapView.setMap(map);
                        }
                        add_electerical_map();
                    });*/
                    // openStreetMapLayer.loadAsync();



                    //mWmtsService.loadAsync();

                } catch (Exception e) {
                    add_electerical_map();
                } finally {

                }
            }
            else
            {

                add_localMap();

            }

            //03531672361 khanome asadi it
            //03531672342 aghaie eslamee cp
            try { //Opens up the basemap.geodatabase file from it's location on the physical device


            } finally { //Takes each layer one by one from the Geodatabase and adds it to the MapView

                Envelope envelope;

            }
   /*         File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "map" + File.separator + "map.mmpk");
            if (mapfile.exists())
                add_localMap();
            else*/



            return null;
        }
    }
    private class LoadMapOffline extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... params) {


            add_localMap();

            return null;
        }
    }

    private void show_in_current_location(Location location) {
        try {
            mMapSr = mMapView.getSpatialReference();
            if (mMapSr != null) {
                Point mapPoint = getAsPoint(location);
                Unit mapUnit = mMapSr.getUnit();
                double zoomFactor = 20;// Unit.convertUnits(ZOOM_BY, Unit.create(LinearUnit.Code.MILE_US), mapUnit);
                Envelope zoomExtent = new Envelope(mapPoint, zoomFactor, zoomFactor);
                // mMapView.setExtent(zoomExtent);
                double x = location.getLongitude();
                double y = location.getLatitude();
                double x1, y1;
                StaticUtilities.location_x = String.valueOf(mapPoint.getX());
                StaticUtilities.location_y = String.valueOf(mapPoint.getY());
                //SimpleMarkerSymbol simpleMarkerSymbol = new SimpleMarkerSymbol(Color.RED, 30, SimpleMarkerSymbol.STYLE.CIRCLE);
                Resources res = getResources();
                Drawable drawable = res.getDrawable(R.drawable.location);
                BitmapDrawable location_symbol = (BitmapDrawable) drawable;
                PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(location_symbol);

                Graphic graphic = new Graphic(mapPoint, pictureMarkerSymbol);
                graphicsLayer_location.clearSelection();
                // graphicsLayer_location.addGraphic(graphic);
                //mMapView.zoomToResolution(mapPoint, 0.25);


                Envelope envelope = new Envelope(mapPoint, 200, 200);

               /* get_bazdid_nashode_in_currentlocation(getApplicationContext(), mMapSr,envelope, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_H_M_LayerID)));
                get_bazdid_nashode_in_currentlocation(getApplicationContext(), mMapSr,envelope, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)));
                get_bazdid_nashode_in_currentlocation(getApplicationContext(), mMapSr,envelope, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)));
                get_bazdid_nashode_in_currentlocation(getApplicationContext(), mMapSr,envelope, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_H_Z_LayerID)));*/

            }
        } catch (Exception ex) {

        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main_nezarat);

            mHandler = new Handler();
            featureLayers = new FeatureLayer[10];
            serviceFeatureTables = new ServiceFeatureTable[10];
            localFeatureTables = new FeatureTable[10];

            mToolbar = (Toolbar) findViewById(R.id.toolbar);
            setSupportActionBar(mToolbar);
            drawerLayout = findViewById(R.id.drawer_layout);

            actionBarDrawerToggle =new ActionBarDrawerToggle(this, drawerLayout, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
            drawerLayout.addDrawerListener(actionBarDrawerToggle);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
            NavigationView navigationView=findViewById(R.id.nav_view);
            navigationView.setItemIconTintList(null);
            navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                    try {
                        return Do_Menu_Item(menuItem);
                    } catch (IOException e) {
                        e.printStackTrace();
                        return  false;
                    }
                }
            });
            MenuItem menuItem1 = navigationView.getMenu().findItem(R.id.menu_search_place);
            menu_search_place = (CompoundButton) menuItem1.getActionView();
            menu_search_place.setChecked(in_serach_mode);
            menu_search_place.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    in_serach_mode=isChecked;
                }
            });
            // or set an eventListener to it.
            MenuItem menuItem2 = navigationView.getMenu().findItem(R.id.menu_open_form);
            menu_open_form = (CompoundButton) menuItem2.getActionView();
            menu_open_form.setChecked(open_form); // or set an eventListener to it.
            menu_open_form.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    open_form=isChecked;
                }
            });
            MenuItem menuItem3 = navigationView.getMenu().findItem(R.id.menu_bazdid_moredi);
            menu_bazdid_moredi = (CompoundButton) menuItem3.getActionView();
            menu_bazdid_moredi.setChecked(bazdid_moredi); // or set an eventListener to it.
            menu_bazdid_moredi.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    bazdid_moredi=isChecked;
                }
            });
            FloatingActionButton fab_track = (FloatingActionButton) findViewById(R.id.fab_track);
            fab_track.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    String provider = locationManager.getBestProvider(criteria, false);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                            // TODO: Consider calling
                            //    Activity#requestPermissions
                            // here to request the missing permissions, and then overriding
                            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                            //                                          int[] grantResults)
                            // to handle the case where the user grants the permission. See the documentation
                            // for Activity#requestPermissions for more details.
                            return;
                        }
                    }
                    Location location = locationManager.getLastKnownLocation(provider);
                    makeUseOfNewLocation(location);
                    //show_in_current_location(location);
                }
            });


            Resources res = getResources();
            Drawable drawable;
            drawable = res.getDrawable(R.drawable.pin);
            mMapView = (MapView) findViewById(R.id.map);

            BitmapDrawable bazdid_shode_symbol = (BitmapDrawable) drawable;
            bazdidshode_MarkerSymbol = new PictureMarkerSymbol(bazdid_shode_symbol);

            list=new ViewData(getApplicationContext()).List_Project();
            sw_online=findViewById(R.id.sw_online);
            sw_online.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if(isChecked)
                    {
                        if (StaticUtilities.isConnectingToInternet(getApplicationContext()))
                        {
                            sw_online.setChecked(true);
                            LoadMap mLoadMap = new LoadMap(); //Runs the LoadMap class on another thread
                            mLoadMap.execute();
                        }
                        else
                        {
                            sw_online.setChecked(false);
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle(R.string.app_name);
                            builder.setIcon(R.mipmap.ic_launcher);
                            builder.setMessage("شما به اینترنت متصل نیستید.")
                                    .setCancelable(false)
                                    .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();


                                        }
                                    });
                            AlertDialog alert = builder.create();
                            alert.show();
                        }
                    }
                    else
                    {
                        File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "map.geodatabase");
                        if (mapfile.exists()) {
                            sw_online.setChecked(false);
                            LoadMapOffline mLoadMap = new LoadMapOffline(); //Runs the LoadMap class on another thread
                            mLoadMap.execute();
                        }
                        else
                        {
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle(R.string.app_name);
                            builder.setIcon(R.mipmap.ic_launcher);
                            builder.setMessage("نقشه آفلاین یافت نشد. جهت ادامه   ابتدا نقشه آفلاین را بارگذاری نمایید.")
                                    .setCancelable(false)
                                    .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                            finish();

                                        }
                                    });
                            AlertDialog alert = builder.create();
                            alert.show();

                        }
                    }
                }
            });

            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath() + "/map.geodatabase";
            if (StaticUtilities.isConnectingToInternet(getApplicationContext()))
            {



                sw_online.setChecked(true);
                LoadMap mLoadMap = new LoadMap(); //Runs the LoadMap class on another thread
                mLoadMap.execute();
                Check_Checklist_for_Update();
            }
            else
            {

                File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "map.geodatabase");
                if (mapfile.exists()) {
                    sw_online.setChecked(false);
                /*LoadMapOffline mLoadMap = new LoadMapOffline(); //Runs the LoadMap class on another thread
                mLoadMap.execute();*/
                }
                else
                {
                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setTitle(R.string.app_name);
                    builder.setIcon(R.mipmap.ic_launcher);
                    builder.setMessage("شما به اینترنت متصل نیستید جهت ادامه به روش آفلاین ابتدا نقشه آفلاین را بارگذاری نمایید.")
                            .setCancelable(false)
                            .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                    finish();

                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();

                }
            }



            locationManager = (LocationManager) this.getSystemService (Context.LOCATION_SERVICE);
// Define a listener that responds to location updates
            LocationListener locationListener = new LocationListener() {
                public void onLocationChanged(Location location) {
                    try {


                        // Called when a new location is found by the network location provider.
                        if (in_serach_mode && search_location)
                            makeUseOfNewLocation(location);
                        // else
                        //  StaticUtilities.location_x = StaticUtilities.location_y = "-1";
                    } catch (Exception ex) {

                    }
                }

                //192.168.3.16
                public void onStatusChanged(String provider, int status, Bundle extras) {
                    int z=0;
                }

                public void onProviderEnabled(String provider) {
                    int z=0;
                }

                public void onProviderDisabled(String provider) {
                    int z=0;
                }
            };

// Register the listener with the Location Manager to receive location updates
            try {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    return;
                }
                criteria = new Criteria();
                criteria.setAccuracy(Criteria.ACCURACY_FINE);
                criteria.setPowerRequirement(Criteria.POWER_HIGH);
                criteria.setAltitudeRequired(false);
                criteria.setSpeedRequired(false);
                criteria.setCostAllowed(true);
                criteria.setBearingRequired(false);

//API level 9 and up
                criteria.setHorizontalAccuracy(Criteria.ACCURACY_HIGH);
                criteria.setVerticalAccuracy(Criteria.ACCURACY_HIGH);

                // locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,3000, (float) 5, locationListener, null);
                locationManager.requestLocationUpdates(10000, (float) 20, criteria, locationListener, null);



            } catch (Exception ex) {
                int i = 0;
            }




            mMapView.setOnTouchListener(new DefaultMapViewOnTouchListener(this, mMapView) {
                @Override
                public boolean onSingleTapConfirmed(MotionEvent e) {
                    android.graphics.Point screenPoint = new android.graphics.Point(Math.round(e.getX()), Math.round(e.getY()));
// create a map point from screen point
                    Point mapPoint = mMapView.screenToLocation(screenPoint);
                    //if(offlinemode)
                    mapPoint=getAsPoint(mapPoint);
                    Envelope envelope = new Envelope(mapPoint, telorence, telorence);
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    StaticUtilities.tajhizeBazdidList.clear();
                    get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), n, true);
                    return super.onSingleTapConfirmed(e);
                }

            });
            startRepeatingTask();
        }
        catch(Exception ex)
        {
            int i=0;
        }
    }
    public void onBackPressed() {

        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(R.string.app_name);
        builder.setIcon(R.mipmap.ic_launcher);
        builder.setMessage("ازبرنامه خارج می شوید؟")
                .setCancelable(false)
                .setPositiveButton("بلی", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        finish();
                    }
                })
                .setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();

    }
/*    @Override


    private enum EditMode {
        NONE, POINT, POLYLINE, POLYGON, SAVING
    }

    private boolean isConnectingToInternet(Context applicationContext) {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo ni = cm.getActiveNetworkInfo();
        if (ni.isConnected()) {

            // There are no active networks.
//            Toast.makeText(getApplicationContext(), "no internet", Toast.LENGTH_LONG).show();
            return true;
        } else
            return false;

    }



    private void set_serach_dialog() {


        try {

            dialog_search = new Dialog(this);
        } catch (Exception ex) {
            Looper.prepare();
            dialog_search = new Dialog(this);
            String exx = ex.getMessage();
        }

        dialog_search.setContentView(R.layout.fragment_search);
        if (Build.VERSION.SDK_INT >= 17)
            dialog_search.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        ImageButton im_sabteirad = (ImageButton) dialog_search.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int LayerID = 0;
                int noe_tajhiz = 0;
                String Code_Tajhiz = "", Name_Tajhiz = "", Addres_Tajhiz = "";
                Spinner sp_noe_tajhiz = (Spinner) dialog_search.findViewById(R.id.sp_noe_tajhiz);
                switch (sp_noe_tajhiz.getSelectedItemPosition()) {
                    case 0:
                        noe_tajhiz = 3;
                        Code_Tajhiz = "Code_Payeh";
                        Name_Tajhiz = "NamePayeh";
                        Addres_Tajhiz = "Address_Payeh";
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID);
                        break;
                    case 1:
                        noe_tajhiz = 1;
                        Code_Tajhiz = "Code_Pt";
                        Name_Tajhiz = "Name_Pt";
                        Addres_Tajhiz = "Address_Pt";
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID);
                        break;
                    case 2:
                        noe_tajhiz = 2;
                        Code_Tajhiz = "Code_Pt";
                        Name_Tajhiz = "Name_Pt";
                        Addres_Tajhiz = "Address_Pt";
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
                        break;
                    case 3:
                        noe_tajhiz = 5;
                        Code_Tajhiz = "Code_Payeh";
                        Name_Tajhiz = "NamePayeh";
                        Addres_Tajhiz = "Address_Payeh";
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
                        break;
                }
                Spinner sp_field = (Spinner) dialog_search.findViewById(R.id.sp_field);
                switch (sp_field.getSelectedItemPosition()) {
                    case 0:

                        get_element_by_mapcode(getApplicationContext(), mMapView.getSpatialReference(), LayerID, new ViewData(getApplicationContext()).Serach_Tajhiz_By_Query(LayerID, Code_Tajhiz + "=" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()), Color.GREEN);
                        break;
                    case 1:
                        get_element_by_mapcode(getApplicationContext(), mMapView.getSpatialReference(), LayerID, new ViewData(getApplicationContext()).Serach_Tajhiz_By_Query(LayerID, Name_Tajhiz + " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString() + "%'"), Color.GREEN);

                        break;
                    case 2:
                        get_element_by_mapcode(getApplicationContext(), mMapView.getSpatialReference(), LayerID, new ViewData(getApplicationContext()).Serach_Tajhiz_By_Query(LayerID, Addres_Tajhiz + " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString() + "%'"), Color.GREEN);
                        break;
                    case 3:
                        *//*Esri.ArcGISRuntime.Geometry.MapPoint Mp = new Esri.ArcGISRuntime.Geometry.MapPoint(X, Y, new Esri.ArcGISRuntime.Geometry.SpatialReference(32639));
                        var k = Esri.ArcGISRuntime.Geometry.ConvertCoordinate.ToDecimalDegrees(Mp, 10);
                        var latlong = k.Split('N');
                        var lat = latlong[0].Trim();
                        var longt = latlong[1].Split('E')[0];*//*
                        double x = Double.valueOf(((TextView) dialog_search.findViewById(R.id.tv_x)).getText().toString());
                        double y = Double.valueOf(((TextView) dialog_search.findViewById(R.id.tv_y)).getText().toString());
                        Point mapPoint = new Point(x, y);                     //02433157149-249
                        Envelope envelope = new Envelope(mapPoint, telorence, telorence);
                        get_element_in_any_location(getApplicationContext(), envelope, mMapView.getSpatialReference(), LayerID);
                        break;
                }
                dialog_search.hide();
            }
        });


        dialog_search.show();

    }

    private void show_info_dialog() {


        Dialog dialog_info = null;
        try {

            dialog_info = new Dialog(this);

        } catch (Exception ex) {
            Looper.prepare();
            dialog_info = new Dialog(this);
            String exx = ex.getMessage();
        }

        ArrayList<Entry> entries = new ArrayList<>();
        entries.add(new Entry(40f, 0));
        entries.add(new Entry(80f, 1));
        entries.add(new Entry(60f, 2));

        ArrayList<String> labels = new ArrayList<String>();
        labels.add("تجهیزات بازدید شده");
        labels.add("تجهیزات تاریخ گذشته");
        labels.add("تجهیزات در حال بازدید");


        PieDataSet dataset = new PieDataSet(entries, "وضعیت بازدید برنامه زمانبندی");


        dialog_info.setContentView(R.layout.activity_info);
        PieChart chart = (PieChart) dialog_info.findViewById(R.id.chart1);
        PieData data = new PieData(labels, dataset);
        chart.setData(data);


        dataset.setColors(ColorTemplate.COLORFUL_COLORS);
        chart.animateY(5000);


        dialog_info.show();

    }

    private void setrenderer(ArcGISFeatureLayer feature, List<String> bazdid_shode) {
        UniqueValue uv1, uv2, uv3, uv4, uv5, uv6, uv7, uv8, uv9;

        // Rendering Type which is used to fill the region


        UniqueValueRenderer uvrenderer = null;
        uvrenderer = new UniqueValueRenderer();

        uv1 = new UniqueValue();
        Object[] values = new Object[bazdid_shode.size()];
        for (int i = 0; i < bazdid_shode.size(); i++)
            values[i] = Integer.valueOf(bazdid_shode.get(i));


        // Defining the Unique attributes for classifier

        uv1.setDescription("");
        uv1.setValue(values);


        // The symbol definition for each region

        com.esri.core.symbol.SimpleMarkerSymbol symbol1 = new com.esri.core.symbol.SimpleMarkerSymbol(Color.RED, 20, SimpleMarkerSymbol.STYLE.CROSS);
        Resources res = getResources();
        Drawable drawable = res.getDrawable(R.drawable.pin);
        final PictureMarkerSymbol symbol2 = new PictureMarkerSymbol(drawable);

        SimpleMarkerSymbol defaultsymbol = new SimpleMarkerSymbol(Color.BLUE, 20, SimpleMarkerSymbol.STYLE.SQUARE);
        final SimpleFillSymbol symbol3 = new SimpleFillSymbol(Color.GRAY);
        final SimpleFillSymbol symbol4 = new SimpleFillSymbol(Color.MAGENTA);
        final SimpleFillSymbol symbol5 = new SimpleFillSymbol(Color.GREEN);
        final SimpleFillSymbol symbol6 = new SimpleFillSymbol(Color.RED);
        final SimpleFillSymbol symbol7 = new SimpleFillSymbol(Color.YELLOW);
        final SimpleFillSymbol symbol8 = new SimpleFillSymbol(Color.WHITE);
        final SimpleFillSymbol symbol9 = new SimpleFillSymbol(Color.BLACK);

        // The default symbol

        uvrenderer = new UniqueValueRenderer();

        // setting the field for the unique values
        uvrenderer.setField1("objectid");
        uv1.setSymbol(symbol2);
        uv1.setDescription("xx");
        uv1.setValue(values);
        // Setting the symbol to the unique values defined


        // Add the unique values to the renderer
        uvrenderer.setDefaultSymbol(defaultsymbol);
        uvrenderer.addUniqueValue(uv1);
        SimpleRenderer simpleRenderer = new SimpleRenderer(defaultsymbol);
        // Add the renderer to the feature
        //feature.setRenderer(uvrenderer);
        feature.setRenderer(simpleRenderer);

    }


    private void get_bazdid_nashode_in_currentlocation(final Context context,SpatialReference sr, final Envelope env_v,int layerid,String where) {


        Query query = new Query();
        query.setInSpatialReference(sr);
        query.setOutSpatialReference(sr);
        query.setGeometry(env_v);
        query.setWhere(where);
        //For now, max number of returned features is 10.
        query.setMaxFeatures(2);
        query.setOutFields(new String[]{"*"});


        featureLayers[layerid].queryFeatures(query, new CallbackListener<FeatureSet>() {

            public void onCallback(FeatureSet results) {

                if (results != null) {

                    boolean zoomed = false;

                    for (Object element : results.getGraphics()) {

                        if (element instanceof Graphic) {
                            Graphic feature = (Graphic) element;
                            //String map_cod = (String) feature.getAttributeValue("Map_cod_ol");
                            //String gid = (String) feature.getAttributeValue("GlobalID");
//String oid=(String) feature.getAttributeValue("OBJECTID_1");

                            //serahc other layer


                            //startActivityForResult(intent,1);
                            // turn feature into graphic
                            //com.esri.core.symbol.SimpleMarkerSymbol simpleMarkerSymbol = new com.esri.core.symbol.SimpleMarkerSymbol(color, 20, SimpleMarkerSymbol.STYLE.CROSS);

                            Resources res = getResources();
                            Drawable drawable = res.getDrawable(R.drawable.tools);
                            final PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(drawable);
                            Graphic graphic = new Graphic(feature.getGeometry(), pictureMarkerSymbol, feature.getAttributes());

                            //Graphic graphic = new Graphic(feature.getGeometry(),feature.getSymbol(), feature.getAttributes());
                            // add graphic to layer
                            graphicsLayer.addGraphic(graphic);
                            //featureLayers.selectFeature(feature.getId());
                            Geometry geometry = feature.getGeometry();
                            Point zoompoint;
                            if (geometry.getType() == Geometry.Type.POINT)
                                zoompoint = (Point) geometry;
                            else {
                                MultiPath points = (MultiPath) geometry;
                                zoompoint = points.getPoint(0);
                            }

                            if (!zoomed) {
                                mMapView.zoomToResolution(zoompoint, (float) 3);
                                zoomed = true;
                            }
                        }
                    }

                }


            }

            @Override
            public void onError(Throwable throwable) {

            }


        });
    }







    private void get_element_in_any_location(final Context context, final Envelope env_v, SpatialReference sr, int layerid) {


        Query query = new Query();
        query.setInSpatialReference(sr);
        query.setOutSpatialReference(sr);
        query.setGeometry(env_v);

        //For now, max number of returned features is 10.
        query.setMaxFeatures(2);
        query.setOutFields(new String[]{"*"});


        featureLayers[layerid].queryFeatures(query, new CallbackListener<FeatureSet>() {

            public void onCallback(FeatureSet results) {

                if (results != null) {


                    {
                        for (Object element : results.getGraphics()) {
                            if (element instanceof Graphic) {
                                Graphic feature = (Graphic) element;
                                com.esri.core.symbol.SimpleMarkerSymbol simpleMarkerSymbol = new com.esri.core.symbol.SimpleMarkerSymbol(Color.YELLOW, 20, SimpleMarkerSymbol.STYLE.CROSS);

                                Graphic graphic = new Graphic(feature.getGeometry(), simpleMarkerSymbol, feature.getAttributes());

                                //Graphic graphic = new Graphic(feature.getGeometry(),feature.getSymbol(), feature.getAttributes());
                                // add graphic to layer
                                graphicsLayer.addGraphic(graphic);
                                //featureLayers.selectFeature(feature.getId());

                                mMapView.zoomToResolution((Point) feature.getGeometry(), (float) 3);
                                //zoomed = true;

                            }
                        }
                    }

                }


            }

            @Override
            public void onError(Throwable throwable) {

            }


        });
    }


    String feader_name = "";

    private String get_feadername_in_currentlocation(final Context context, final Envelope env_v, SpatialReference sr, int layerid) {
        try {

            Query query = new Query();
            query.setInSpatialReference(sr);
            query.setOutSpatialReference(sr);

            query.setGeometry(env_v);

            //For now, max number of returned features is 10.
            query.setMaxFeatures(2);
            query.setOutFields(new String[]{"*"});


            featureLayers[layerid].queryFeatures(query, new CallbackListener<FeatureSet>() {
                @Override
                public void onCallback(FeatureSet results) {

                    if (results != null) {

                        for (Object element : results.getGraphics()) {

                            if (element instanceof Graphic) {
                                Graphic feature = (Graphic) element;

                                try {
                                    long id = feature.getId();
                                    //Object obj=feature.getAttributeValue(fields.get(9).getName());
                                    feader_name = (String) feature.getAttributeValue(getString(R.string.feader_name));


                                } catch (Exception ex) {

                                }
                            }
                        }

                    }

                }

                @Override
                public void onError(Throwable throwable) {

                }


            });
            return feader_name;
        } catch (Exception ex) {
            return "";
        }
    }

    private class QueryAsyncTask extends AsyncTask<String, Void, FeatureSet> {

        private Envelope env_v;
        private SpatialReference sr;
        private Point point;

        public QueryAsyncTask(Envelope env_v, SpatialReference sr, Point point) {
            super();
            this.env_v = env_v;
            this.sr = sr;
            this.point = point;
        }

        @Override
        protected FeatureSet doInBackground(String... params) {
            //Set query parameters
            QueryParameters query = new QueryParameters();
            query.setInSpatialReference(sr);
            query.setOutSpatialReference(sr);
            query.setGeometry(env_v);
            //For now, max number of returned features is 10.
            query.setMaxFeatures(100000);
            query.setOutFields(new String[]{"*"});


            return null;
        }

        protected void onPostExecute(FeatureResult results) {

            String message = "No result comes back";

            if (results != null) {
                int size = (int) results.featureCount();
                for (Object element : results) {

                    if (element instanceof Feature) {
                        Feature feature = (Feature) element;
                        // turn feature into graphic
                        Graphic graphic = new Graphic(feature.getGeometry(),
                                feature.getSymbol(), feature.getAttributes());
                        // add graphic to layer
                        graphicsLayer.addGraphic(graphic);
                    }
                }
                // update message with results
                message = String.valueOf(results.featureCount())
                        + " results have returned from query.";

            }

            Toast toast = Toast.makeText(MainActivity.this, message,
                    Toast.LENGTH_LONG);
            toast.show();
        }

    }



    ImageButton ib_delete_feature;
 // 5 seconds by default, can be changed later

    //09156237812 mahmodi




    @Override

private EditMode editMode=EditMode.NONE;

    public void show_DeleteDialog() throws Exception
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setMessage("تجهیز انتخاب شده حذف شود؟");

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });

        builder.setNegativeButton("خیر", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.dismiss();
            }
        });

        builder.show();
    }
    public void show_NewDialog() throws Exception
    {

    }







    public void clear() {
        if (graphicsLayer != null) {
            graphicsLayer.removeAll();
        }

        if (graphicsLayerEditing != null) {
            graphicsLayerEditing.removeAll();
        }
        if (highlightGraphics != null) {
            highlightGraphics.removeAll();
            mMapView.getCallout().hide();

        }

        featureUpdate = false;
        points.clear();
        mpoints.clear();
        midpointselected = false;
        vertexselected = false;
        insertingindex = 0;
        editingstates.clear();

    }


    public class EditingStates {
        ArrayList<Point> points1 = new ArrayList<Point>();

        boolean midpointselected1 = false;

        boolean vertexselected1 = false;

        int insertingindex1;

        public EditingStates(ArrayList<Point> points, boolean midpointselected,
                             boolean vertexselected, int insertingindex) {
            this.points1.addAll(points);
            this.midpointselected1 = midpointselected;
            this.vertexselected1 = vertexselected;
            this.insertingindex1 = insertingindex;
        }
    }


    void movePoint(Point point) {

        if (midpointselected) {
            // Move mid-point to the new location and make it a vertex.
            points.add(insertingindex + 1, point);
            editingstates.add(new EditingStates(points, midpointselected,
                    vertexselected, insertingindex));
        } else if (vertexselected) {
            ArrayList<Point> temp = new ArrayList<Point>();
            for (int i = 0; i < points.size(); i++) {
                if (i == insertingindex)
                    temp.add(point);
                else
                    temp.add(points.get(i));
            }
            points.clear();
            points.addAll(temp);
            editingstates.add(new EditingStates(points, midpointselected,
                    vertexselected, insertingindex));
        }
        midpointselected = false; // back to the normal drawing mode.
        vertexselected = false;

    }

    void refresh() {

        if (editingmode != POINT) {
            if (graphicsLayerEditing != null && graphicsLayer != null) {
                graphicsLayerEditing.removeAll();
                graphicsLayer.removeAll();
            }

            drawPolyline();
            drawMidPoints();
            drawVertices();
        }
    }

    private void drawMidPoints() {
        int index;
        Graphic graphic;
        if (graphicsLayerEditing == null) {
            graphicsLayerEditing = new GraphicsLayer();
            mMapView.addLayer(graphicsLayerEditing);
        }
        // draw mid-point
        if (points.size() > 1) {
            mpoints.clear();
            for (int i = 1; i < points.size(); i++) {
                Point p1 = points.get(i - 1);
                Point p2 = points.get(i);
                mpoints.add(new Point((p1.getX() + p2.getX()) / 2,
                        (p1.getY() + p2.getY()) / 2));
            }
            if (editingmode == POLYGON) { // complete the circle
                Point p1 = points.get(0);
                Point p2 = points.get(points.size() - 1);
                mpoints.add(new Point((p1.getX() + p2.getX()) / 2,
                        (p1.getY() + p2.getY()) / 2));
            }
            index = 0;
            for (Point pt : mpoints) {

                if (midpointselected && insertingindex == index)
                    graphic = new Graphic(pt, new SimpleMarkerSymbol(Color.RED,
                            20, SimpleMarkerSymbol.STYLE.CIRCLE));
                else
                    graphic = new Graphic(pt, new SimpleMarkerSymbol(
                            Color.GREEN, 15, SimpleMarkerSymbol.STYLE.CIRCLE));
                graphicsLayerEditing.addGraphic(graphic);
                index++;
            }
        }
    }

    private void drawVertices() {
        int index;
        // draw vertices
        index = 0;

        if (graphicsLayerEditing == null) {
            graphicsLayerEditing = new GraphicsLayer();
            mMapView.addLayer(graphicsLayerEditing);
        }

        for (Point pt : points) {
            if (vertexselected && index == insertingindex) {
                Graphic graphic = new Graphic(pt, new SimpleMarkerSymbol(
                        Color.RED, 20, SimpleMarkerSymbol.STYLE.CIRCLE));
                Log.d(TAG, "Add Graphic vertex");
                graphicsLayerEditing.addGraphic(graphic);
            } else if (index == points.size() - 1 && !midpointselected
                    && !vertexselected) {
                Graphic graphic = new Graphic(pt, new SimpleMarkerSymbol(
                        Color.RED, 20, SimpleMarkerSymbol.STYLE.CIRCLE));

                int id = graphicsLayer.addGraphic(graphic);

                Log.d(TAG,
                        "Add Graphic mid point" + pt.getX() + " " + pt.getY()
                                + " id = " + id);

            } else {
                Graphic graphic = new Graphic(pt, new SimpleMarkerSymbol(
                        Color.BLACK, 20, SimpleMarkerSymbol.STYLE.CIRCLE));
                Log.d(TAG, "Add Graphic point");
                graphicsLayerEditing.addGraphic(graphic);
            }

            index++;
        }
    }

    private void drawPolyline() {

        if (graphicsLayerEditing == null) {
            graphicsLayerEditing = new GraphicsLayer();
            mMapView.addLayer(graphicsLayerEditing);
        }
        if (points.size() <= 1)
            return;
        Graphic graphic;
        MultiPath multipath;
        if (editingmode == POLYLINE)
            multipath = new Polyline();
        else
            multipath = new Polygon();
        multipath.startPath(points.get(0));
        for (int i = 1; i < points.size(); i++) {
            multipath.lineTo(points.get(i));
        }
        Log.d(TAG, "DrawPolyline: Array coutn = " + points.size());
        if (editingmode == POLYLINE)
            graphic = new Graphic(multipath, new SimpleLineSymbol(Color.BLACK,
                    4));
        else {
            SimpleFillSymbol simpleFillSymbol = new SimpleFillSymbol(
                    Color.YELLOW);
            simpleFillSymbol.setAlpha(100);
            simpleFillSymbol.setOutline(new SimpleLineSymbol(Color.BLACK, 4));
            graphic = new Graphic(multipath, (simpleFillSymbol));
        }
        Log.d(TAG, "Add Graphic Line in DrawPolyline");
        graphicsLayerEditing.addGraphic(graphic);
    }



    *//**
     * return index of point in array whose distance to touch point is minimum
     * and less than 40.
     *//*
    int getSelectedIndex(double x, double y, ArrayList<Point> points1,
                         MapView map) {

        if (points1 == null || points1.size() == 0)
            return -1;

        int index = -1;
        double distSQ_Small = Double.MAX_VALUE;
        for (int i = 0; i < points1.size(); i++) {
            Point p = map.toScreenPoint(points1.get(i));
            double diffx = p.getX() - x;
            double diffy = p.getY() - y;
            double distSQ = diffx * diffx + diffy * diffy;
            if (distSQ < distSQ_Small) {
                index = i;
                distSQ_Small = distSQ;
            }
        }

        if (distSQ_Small < (40 * 40)) {
            return index;
        }
        return -1;

    }



    public MapView getMapView() {
        return mMapView;
    }


    */
}


