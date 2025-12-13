package com.tba.pmmojri;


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
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;

import com.esri.arcgisruntime.concurrent.Job;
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
import com.esri.arcgisruntime.geometry.ImmutablePart;
import com.esri.arcgisruntime.geometry.ImmutablePartCollection;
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
import com.esri.arcgisruntime.ogc.wms.WmsService;
import com.esri.arcgisruntime.ogc.wmts.WmtsLayerInfo;
import com.esri.arcgisruntime.ogc.wmts.WmtsService;
import com.esri.arcgisruntime.ogc.wmts.WmtsServiceInfo;
import com.esri.arcgisruntime.symbology.PictureMarkerSymbol;
import com.esri.arcgisruntime.symbology.SimpleMarkerSymbol;
import com.esri.arcgisruntime.tasks.geodatabase.GenerateGeodatabaseJob;
import com.esri.arcgisruntime.tasks.geodatabase.GenerateGeodatabaseParameters;
import com.esri.arcgisruntime.tasks.geodatabase.GeodatabaseSyncTask;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.material.navigation.NavigationView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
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
import java.util.concurrent.ExecutionException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MainActivity extends AppCompatActivity {

    protected static final String TAG = "OfflineEditorActivity";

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
    private boolean bazdid_moredi = true;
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
    private  int id_barnamezamani=-1;
    private final String[] reqPermissions = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission
            .ACCESS_COARSE_LOCATION};
    Criteria criteria = null;

    String localquery = "";
    String deleted = "";
    int cnt = 0;
    private int mInterval = 60000;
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

    boolean isConnected = true;
    boolean first_time = true;
    // to check if we are monitoring Network
    private boolean monitoringConnectivity = false;
    Switch sw_online=null;
    private ConnectivityManager.NetworkCallback connectivityCallback
            = new ConnectivityManager.NetworkCallback() {
        @Override
        public void onAvailable(Network network) {
            if (isConnected == false){


                try {
                    if(sw_online!=null)
                        sw_online.setChecked(true);

                } catch (Exception ex) {
                }


            }

            isConnected =true;


        }

        @Override
        public void onLost(Network network) {
            if(isConnected==true) {



                try {
                    if(sw_online!=null)
                        sw_online.setChecked(false);

                } catch (Exception ex) {
                }

            }
            isConnected = false;

        }
    };
    private void checkConnectivity() {
        // here we are getting the connectivity service from connectivity manager
        final ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(
                Context.CONNECTIVITY_SERVICE);

        // Getting network Info
        // give Network Access Permission in Manifest
        final NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();

        // isConnected is a boolean variable
        // here we check if network is connected or is getting connected
        isConnected = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();

        //if (!isConnected) {
        // SHOW ANY ACTION YOU WANT TO SHOW
        // WHEN WE ARE NOT CONNECTED TO INTERNET/NETWORK

// if Network is not connected we will register a network callback to  monitor network
        connectivityManager.registerNetworkCallback(
                new NetworkRequest.Builder()
                        .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                        .build(), connectivityCallback);
        monitoringConnectivity = true;
        // }

    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        stopRepeatingTask();
    }
    private void  Check_Checklist_for_Update()
    {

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
            if (StaticUtilities.isConnectingToInternet(getApplicationContext()))
            {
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
                deleted = viewData.List_DeletedQuery();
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
                            if (deleted != "0") {
                                query += deleted;
                                localquery += "delete from tbl_deleted;";
                                deleted = "0";
                            }
                            if (iradeTajhiz.getFlag_enteghal() == 0) {
                                int flag=0;
                                if(iradeTajhiz.getTamirshode()==1)
                                    flag=6;
                                query += " INSERT INTO TBL_Bazdid_Shode(Code_Bazdid, olaviat, KHamoshi, Dorbin, Kharabi, no, payeh, Tarikh, GPS_X, GPS_Y, Tedad, zaman, Flag, Code_rizIrad, Olaviat_Khamoshi, flag_enteghal, ElateAdamSevice, Tozihat, adad_olaviat,Sathe_AsibePayeh,No_Bazdid,tamirshode,tarikh_tamir,saat_tamir) VALUES   (" + iradeTajhiz.getCode_bazdid() + ", " + iradeTajhiz.getCode_ellate_irad() + ", " + iradeTajhiz.getKhamoshi() + ", " + iradeTajhiz.getTermo() + ", " + iradeTajhiz.getCode_irad() + ", " + iradeTajhiz.getNoe_tajhiz() + ", '0', '" + iradeTajhiz.getTarikh() + "', '" + iradeTajhiz.getX() + "', '" + iradeTajhiz.getY() + "', " + iradeTajhiz.getTedad() + ", '" + iradeTajhiz.getSaat() + "', "+flag+", " + iradeTajhiz.getCode_rizirad() + ", 0, "+iradeTajhiz.getTamirnashode()+", 0, '" + iradeTajhiz.getTozihat() + "', " + iradeTajhiz.getOlaviat() + "," + iradeTajhiz.getNahve_tashkhis() + ",1,"+iradeTajhiz.getTamirshode()+",'"+iradeTajhiz.getTarikh_tamir()+"','"+iradeTajhiz.getSaat_tamir()+"') declare @pk_id int= @@IDENTITY";
                                query += " INSERT INTO DS_ProjectKharabi(KharabiID, ProjectID,ID_BarnameZamani) values ( @pk_id, " + String.valueOf(StaticUtilities.user.getProjectid()) +",0) ";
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
                                query += " INSERT INTO DS_KharabiKala (KharabiID, CO_KA, Tedad,Tedad_Mojri,Tedad_Nazer_Tamir,no_sabt,mojri)VALUES (@pk_id, '" + kalaIrad.getCode_kala() + "', " + kalaIrad.getTedad() + ", " + kalaIrad.getTedad() + " ," + kalaIrad.getTedad() + ",1,1)";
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
                                        viewData.executesql(tempquery);
                                        cnt++;
                                        if (cnt == iradeTajhizList.size()) {
                                            //localquery += "COMMIT;";

                                        }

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

                if (deleted != "0" && iradeTajhizList.size() == 0) {


                    mAPIService.HazfeIradat(deleted).enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, Response<String> response) {

                            if (response.isSuccessful()) {
                                String res = response.body();
                                if (res.equals("1"))
                                    viewData.executesql("delete from tbl_deleted;");
                                else
                                {
                                    int z=0;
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
        catch (Exception ex)
        {
            int z=0;
        }
    }


    @SuppressLint("MissingSuperCall")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (in_serach_mode)
            search_location = true;

        if (resultCode == 2) {
            String Where = getApplicationContext().getString(R.string.mapid_fieldname) + " like '%" + StaticUtilities.tajhizeBazdidList.get(0).code_gis + "%'";
            int noe_tajhiz = StaticUtilities.tajhizeBazdidList.get(0).noe_tajhiz;
            if (noe_tajhiz == 3)
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);
            else if (noe_tajhiz == 1 || noe_tajhiz == 2) {
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);
                get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), Where, graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, false);
            } else if (noe_tajhiz == 5)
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
                        Code_Tajhiz = "SDE.MV_Pole.OBJECTID";
                        if(!StaticUtilities.offlinemode) {
                            Code_Tajhiz = "SDE.MV_Pole.OBJECTID";
                            Name_Tajhiz = "EDS_SDE.EDS_VW_TBFC_MV_POLE.F11";
                            Addres_Tajhiz = "EDS_SDE.EDS_VW_TBFC_MV_POLE.F11";
                        }
                        else
                        {
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F11";
                            Addres_Tajhiz = "F11";
                        }
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID);
                        break;
                    case 1:
                        noe_tajhiz = 1;

                        if(!StaticUtilities.offlinemode) {
                            Code_Tajhiz = "SDE.pl_MDSub.OBJECTID";
                            Name_Tajhiz = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F18";
                            Addres_Tajhiz = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F17";
                        }
                        else {
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F18";
                            Addres_Tajhiz = "F17";
                        }
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID);
                        break;
                    case 2:
                        noe_tajhiz = 2;

                        if(!StaticUtilities.offlinemode) {
                            Code_Tajhiz = "SDE.pd_MDSub.OBJECTID";
                            Name_Tajhiz = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F34";
                            Addres_Tajhiz = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F32";
                        }
                        else
                        {
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F34";
                            Addres_Tajhiz = "F32";
                        }
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
                        break;
                    case 3:
                        noe_tajhiz = 5;
                        if(!StaticUtilities.offlinemode) {
                            Code_Tajhiz = "SDE.LV_Pole.OBJECTID";
                            Name_Tajhiz = "EDS_SDE.EDS_VW_TBFC_LV_POLE.F11";
                            Addres_Tajhiz = "EDS_SDE.EDS_VW_TBFC_LV_POLE.F11";
                        }
                        else
                        {
                            Code_Tajhiz = "SDE.LV_Pole.OBJECTID";
                            Name_Tajhiz = "F11";
                            Addres_Tajhiz = "F11";
                        }
                        LayerID = getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
                        break;
                }
                Spinner sp_field = (Spinner) dialog_search.findViewById(R.id.sp_field);
                graphicsLayer.getGraphics().clear();
                switch (sp_field.getSelectedItemPosition()) {
                    case 0:

                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID, Code_Tajhiz+"=" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"", Color.GREEN);
                        break;
                    case 1:
                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID,Name_Tajhiz+ " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"%'", Color.GREEN);

                        break;
                    case 2:
                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID, Name_Tajhiz+ " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"%'", Color.GREEN);
                        break;
                    case 3:
                        UTM2Deg utm2Deg=new UTM2Deg("38 s "+((TextView) dialog_search.findViewById(R.id.tv_x)).getText().toString()+" "+((TextView) dialog_search.findViewById(R.id.tv_y)).getText().toString());
                        Point p=new Point(utm2Deg.longitude,utm2Deg.latitude);
                        SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE, Color.RED, 20);
                        p=  (Point) GeometryEngine.project(p, SpatialReference.create(4326));
                        Graphic graphic = new Graphic(p, buoyMarker);
                        graphicsLayer.getGraphics().add(graphic);
                        mMapView.setViewpoint(new Viewpoint(p, 1000));
                        /*ri.ArcGISRuntime.Geometry.MapPoint Mp = new Esri.ArcGISRuntime.Geometry.MapPoint(X, Y, new Esri.ArcGISRuntime.Geometry.SpatialReference(32639));
                        var k = Esri.ArcGISRuntime.Geometry.ConvertCoordinate.ToDecimalDegrees(Mp, 10);
                        var latlong = k.Split('N');
                        var lat = latlong[0].Trim();
                        var longt = latlong[1].Split('E')[0];*//*
                        double x = Double.valueOf(((TextView) dialog_search.findViewById(R.id.tv_x)).getText().toString());
                        double y = Double.valueOf(((TextView) dialog_search.findViewById(R.id.tv_y)).getText().toString());
                        Point mapPoint = new Point(x, y);                     //02433157149-249
                        Envelope envelope = new Envelope(mapPoint, telorence, telorence);
                        get_element_in_any_location(getApplicationContext(), envelope, mMapView.getSpatialReference(), LayerID);*/
                        break;
                }
                dialog_search.hide();
            }
        });


        dialog_search.show();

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
                    StaticUtilities.location_x = String.valueOf(location.getLatitude());
                    StaticUtilities.location_y = String.valueOf(location.getLongitude());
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
                dialog_selecttajhiz.setContentView(R.layout.tajhizebazdid_item_mojri);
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
    private GeodatabaseSyncTask mGeodatabaseSyncTask;


    private void makeUseOfNewLocation(Location location) {
        try {
            mMapSr = mMapView.getSpatialReference();
            float dist = 0;
            if (prelocation != null) {
                if(location==null)
                    location=prelocation;
                dist = location.distanceTo(prelocation);
            }


            if (mMapSr != null) {
                Point mapPoint = getAsPoint(location);
                Point maploc;

                Unit mapUnit = mMapSr.getUnit();
                double x = location.getLongitude();
                double y = location.getLatitude();
                double x1, y1;
                StaticUtilities.location_x = String.valueOf(location.getLatitude());
                StaticUtilities.location_y = String.valueOf(location.getLongitude());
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
                        dist= Math.abs(prelocation.distanceTo(location));
                        if ( Math.abs(prelocation.distanceTo(location)) <=5) {

                            //get_element_in_currentlocation_as_bazdidshode(getApplicationContext(), envelope2, mMapView.getSpatialReference(), getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
                            if (open_form) {
                                if (StaticUtilities.offlinemode)
                                    n = 6;
                                else
                                    n = 9;
                                get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), n, false);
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
    Dialog dialog_adameservice;
    private void show_Dialog_Adame_AnjameService() {


        if(dialog_adameservice==null) {
            dialog_adameservice = new Dialog(this);
            try {
                dialog_adameservice.setContentView(R.layout.fragment_ellate_adameservice_mojri);
            }
            catch(Exception ex){
                int z=0;
            }
            if (Build.VERSION.SDK_INT >= 17)
                dialog_adameservice.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            Spinner sp_ellateadameservice=(Spinner)dialog_adameservice.findViewById(R.id.sp_ellateadameservice);
            List<EllateAdameService> list=new ViewData(this.getApplicationContext()).List_EllateAdameService();
            ArrayAdapter<EllateAdameService> dataAdapter = new ArrayAdapter<EllateAdameService>(dialog_adameservice.getContext(),R.layout.spinner_item, list);
            dataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_ellateadameservice.setAdapter(dataAdapter);
        }


        ImageButton im_sabteirad = (ImageButton) dialog_adameservice.findViewById(R.id.im_sabteirad);
        final Spinner sp_ellateadameservice = (Spinner) dialog_adameservice.findViewById(R.id.sp_ellateadameservice);



        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    {

                        List<IradeTajhiz> list=new ViewData(getApplicationContext()).List_IradeTajhiz(id_barnamezamani);
                        int ellate_adame_service=((EllateAdameService) sp_ellateadameservice.getSelectedItem()).get_code_EllateAdmaeService();
                        for (IradeTajhiz iradeTajhiz:list
                        ) {
                            iradeTajhiz.Adame_Anjame_Tamir(getApplicationContext(),ellate_adame_service);
                        }

                        Toast.makeText(getApplicationContext(), "برنامه زمانی مورد نظر لغو گردید.",Toast.LENGTH_SHORT).show();
                        dialog_adameservice.cancel();

                    } //edit

                }
                catch(Exception ex)
                {
                    Toast.makeText(getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
    public boolean Do_Menu_Item(MenuItem item) throws IOException {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        RadioButton rb_ffm = findViewById(R.id.rb_ffm);
        RadioButton rb_pt = findViewById(R.id.rb_pt);
        RadioButton rb_ffz = findViewById(R.id.rb_ffz);
        int id = item.getItemId();
        if (id == R.id.menu_search_tajhiz) {
            set_serach_dialog();

        }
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
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.RED);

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
        if (id == R.id.menu_tamirnashode) {


            int layerid = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            if (rb_ffm.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_M_LayerID),id_barnamezamani), Color.RED);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID),id_barnamezamani), Color.RED);
                get_element_by_mapcode(this.getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID),id_barnamezamani),Color.RED);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID),id_barnamezamani), Color.RED);

            return true;






        }


        if (id == R.id.menu_tamirshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            if (rb_ffm.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_H_M_LayerID),id_barnamezamani), Color.GREEN);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_T_H_M_LayerID),id_barnamezamani), Color.GREEN);
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID),id_barnamezamani), Color.GREEN);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_H_Z_LayerID),id_barnamezamani), Color.GREEN);



            return true;
        }


        if(id==R.id.menu_canceltamir)
        {
            if(id_barnamezamani!=-1)
            {
                show_Dialog_Adame_AnjameService();
                dialog_adameservice.show();
            }
            else
            {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.app_name);
                builder.setIcon(R.mipmap.ic_launcher);
                builder.setMessage("ابتدا یک برنامه زمانی را انتخاب کنید.")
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
        if(id==R.id.menu_update_chekclist)
        {
            if(StaticUtilities.isConnectingToInternet(getApplicationContext()))
            {
                Update_Checklist(0);
            }
            else {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.app_name);
                builder.setIcon(R.mipmap.ic_launcher);
                builder.setMessage("جهت به روز رسانی چک لیست حتما باید متصل به اینترنت باشید.")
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
        }

        return true;
    }
    private APIService mAPIService;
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
       // getMenuInflater().inflate(R.menu.android_action_bar_spinner_menu, menu);



    }*/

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


        return (Point) GeometryEngine.project(point, SpatialReference.create(3857));
    }

    private  void Generate_Geodatabase() throws IOException {
        try {
            // create a geodatabase sync task
            //String token = getResponseText("http://gis.yed.co.ir:2129/yazd/tokens/generateToken?username=pm&password=pm123456");
            mGeodatabaseSyncTask = new GeodatabaseSyncTask("http://10.150.145.35:6080/arcgis/rest/services/SAMAWMSservice/MapServer");

            mGeodatabaseSyncTask.loadAsync();
            mGeodatabaseSyncTask.addDoneLoadingListener(() -> {

                // generate the geodatabase sync task

                // show the progress layout
                //progressBar.setProgress(0);
                //mProgressLayout.setVisibility(View.VISIBLE);

                // clear any previous operational layers and graphics if button clicked more than once
                map.getOperationalLayers().clear();
                //graphicsOverlay.getGraphics().clear();

                // show the extent used as a graphic
                Envelope extent = mMapView.getVisibleArea().getExtent();
                //Graphic boundary = new Graphic(extent, boundarySymbol);
                //graphicsOverlay.getGraphics().add(boundary);

                // create generate geodatabase parameters for the current extent
                final ListenableFuture<GenerateGeodatabaseParameters> defaultParameters = mGeodatabaseSyncTask
                        .createDefaultGenerateGeodatabaseParametersAsync(extent);
                defaultParameters.addDoneListener(() -> {
                    try {
                        // set parameters and don't include attachments
                        GenerateGeodatabaseParameters parameters = defaultParameters.get();
                        parameters.setReturnAttachments(false);

                        // define the local path where the geodatabase will be stored
                        final String localGeodatabasePath =
                                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "mapx.geodatabase";

                        // create and start the job
                        final GenerateGeodatabaseJob generateGeodatabaseJob = mGeodatabaseSyncTask
                                .generateGeodatabase(parameters, localGeodatabasePath);
                        generateGeodatabaseJob.start();
                        //mProgressTextView.setText(getString(R.string.progress_started));

                        // update progress
                        generateGeodatabaseJob.addProgressChangedListener(() -> {
                            // progressBar.setProgress(generateGeodatabaseJob.getProgress());
                            //mProgressTextView.setText(getString(R.string.progress_fetching));
                        });

                        // get geodatabase when done
                        generateGeodatabaseJob.addJobDoneListener(() -> {
                            // mProgressLayout.setVisibility(View.INVISIBLE);
                            if (generateGeodatabaseJob.getStatus() == Job.Status.SUCCEEDED) {
                                mGeodatabase = generateGeodatabaseJob.getResult();
                                mGeodatabase.loadAsync();
                                mGeodatabase.addDoneLoadingListener(() -> {
                                    if (mGeodatabase.getLoadStatus() == LoadStatus.LOADED) {
                                        // mProgressTextView.setText(getString(R.string.progress_done));
                                        for (GeodatabaseFeatureTable geodatabaseFeatureTable : mGeodatabase
                                                .getGeodatabaseFeatureTables()) {
                                            geodatabaseFeatureTable.loadAsync();
                                            map.getOperationalLayers().add(new FeatureLayer(geodatabaseFeatureTable));
                                        }

                                        Log.i(TAG, "Local geodatabase stored at: " + localGeodatabasePath);
                                    } else {
                                        Log.e(TAG, "Error loading geodatabase: " + mGeodatabase.getLoadError().getMessage());
                                    }
                                });
                                // unregister since we're not syncing
                                ListenableFuture unregisterGeodatabase = mGeodatabaseSyncTask.unregisterGeodatabaseAsync(mGeodatabase);
                                unregisterGeodatabase.addDoneListener(() -> {
                                    Log.i(TAG, "Geodatabase unregistered since we wont be editing it in this sample.");
                                    Toast.makeText(MainActivity.this,
                                            "Geodatabase unregistered since we wont be editing it in this sample.",
                                            Toast.LENGTH_LONG).show();
                                });
                            } else if (generateGeodatabaseJob.getError() != null) {
                                Log.e(TAG, "Error generating geodatabase: " + generateGeodatabaseJob.getError().getMessage());
                            } else {
                                Log.e(TAG, "Unknown Error generating geodatabase");
                            }
                        });
                    } catch (InterruptedException | ExecutionException e) {
                        Log.e(TAG, "Error generating geodatabase parameters : " + e.getMessage());
                    }

                });
            });
        }
        catch(Exception ex)
        {
            int i=0;
        }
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
    private void add_localMap_to_localFeatureTables() {



        mGeodatabase = new Geodatabase(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "map.geodatabase");
        // load the mobile map package asynchronously
        mGeodatabase.loadAsync();


        // add done listener which will invoke when mobile map package has loaded
        mGeodatabase.addDoneLoadingListener(() -> {
            // check load status and that the mobile map package has maps
            if (mGeodatabase.getLoadStatus() == LoadStatus.LOADED ) {
                // add the map from the mobile map package to the MapView

                List<GeodatabaseFeatureTable> layers =mGeodatabase.getGeodatabaseFeatureTables();

                try {


                    int i=0;
                    for (GeodatabaseFeatureTable layer : layers) {
                        featureLayers[i]=new FeatureLayer(layer);
                        localFeatureTables[i]=layer;


                    }





                } catch (Exception ex) {
                    int z = 0;
                }


            } else {
                //String error = "Error loading mobile map package: " + mGeodatabase.getLoadError().getMessage();
                int s=0;

            }
        });


    }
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
            //query.setMaxFeatures(10);
            final int layerid = layer_id;
            noe_tajhiz = 3;
            final ListenableFuture<FeatureQueryResult> future;

            if (StaticUtilities.offlinemode)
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
                            String mapid_fieldname="";
                            if(!StaticUtilities.offlinemode)
                                mapid_fieldname=viewData.LayerFieldName_By_LayerId(layerid)+mapid_fieldname;
                            code_gis = attr.get(mapid_fieldname).toString();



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
            if (last<0)
                return;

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

            if (select == false && noe_tajhiz == 0) {
                if(last>0)
                    get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, select);
                else
                    return;
            } else {

                if (layerid < n) {

                    try {
                        //final ListenableFuture<FeatureQueryResult> future = featureLayers.selectFeaturesAsync(query, FeatureLayer.SelectionMode.NEW);
                        ListenableFuture<FeatureQueryResult> future;
                        if (StaticUtilities.offlinemode)
                            future = localFeatureTables[layerid].queryFeaturesAsync(query);
                        else
                            future = serviceFeatureTables[layerid].queryFeaturesAsync(query, ServiceFeatureTable.QueryFeatureFields.LOAD_ALL);
                        // add done loading listener to fire when the selection returns
                        future.addDoneListener(() -> {
                            try {
                                // call get on the future to get the result
                                FeatureQueryResult result = future.get();
                                // check there are some results
                                Iterator<Feature> resultIterator = result.iterator();
                                PointCollection points = new PointCollection(sr);
                                int cnt = 0;
                                String objectid = "objectid";
                                while (resultIterator.hasNext()) {
                                    cnt++;
                                    Feature feature = resultIterator.next();

                                    if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {

                                        if (StaticUtilities.offlinemode)

                                            objectid = "F11";
                                        else
                                            objectid = "EDS_SDE.EDS_VW_TBFC_MV_POLE.F11";
                                        noe_tajhiz = 3;
                                    } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)) {
                                        noe_tajhiz = 1;
                                        if (StaticUtilities.offlinemode)

                                            objectid = "F18";
                                        else
                                            objectid = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F18";
                                    } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
                                        noe_tajhiz = 2;
                                        if (StaticUtilities.offlinemode)

                                            objectid = "F34";
                                        else
                                            objectid = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F34";
                                    } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID)) {
                                        noe_tajhiz = 4;
                                    } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)) {
                                        noe_tajhiz = 5;
                                        if (StaticUtilities.offlinemode)

                                            objectid = "F11";
                                        else
                                            objectid = "EDS_SDE.EDS_VW_TBFC_LV_POLE.F11";
                                    } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID)) {
                                        noe_tajhiz = 6;
                                    } else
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
                                            String mapid_fieldname = getString(R.string.mapid_fieldname);
                                            if (!StaticUtilities.offlinemode)
                                                mapid_fieldname = viewData.LayerFieldName_By_LayerId(layerid) + mapid_fieldname;
                                            code_gis = attr.get(mapid_fieldname).toString();
                                            code_gis = code_gis.toUpperCase();
                                            if (!code_gis.startsWith("{"))
                                                code_gis = "{" + code_gis + "}";
                                            //oid=attr.get("objectid").toString();

                                        } catch (Exception ex) {
                                            String mess = ex.getMessage();
                                        }
                                        TajhizeBazdid tajhizeBazdid = new ViewData(getApplicationContext()).TajhizeBazdid_By_GisCode(code_gis, String.valueOf(noe_tajhiz));

                                        if (tajhizeBazdid != null) {
                                            try {
                                                tajhizeBazdid.setFeature(feature);


                                                //if(!offlinemode)
                                                //  objectid=viewData.LayerFieldName_By_LayerId(layerid)+objectid;


                                                tajhizeBazdid.setGps_x(String.valueOf(feature.getGeometry().getExtent().getXMin()));
                                                tajhizeBazdid.setGps_y(String.valueOf(feature.getGeometry().getExtent().getYMin()));
                                                StaticUtilities.objectid = attr.get(objectid).toString();
                                                tajhizeBazdid.setGisobjectid(attr.get(objectid).toString());

                                            } catch (Exception ex) {

                                            }
                                            tajhizeBazdids.add(tajhizeBazdid);
                                            StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid);

                                        } else {

                                            final TajhizeBazdid addedtajhizeBazdid = new TajhizeBazdid(code_gis, 0, noe_tajhiz);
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
                                            }


                                        }

                                    }


                                    // select the feature
                                    //mFeatureLayer.selectFeature(feature);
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

                            } catch (Exception e) {

                            }
                        });
                        // add done loading listener to fire when the selection returns
                    }
                    catch (Exception ex)
                    {
                        String s;
                        s=ex.getMessage();
                    }


                } else {
                    if(last>0)
                        get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, true);
                    else
                        return;
                }
            }
        } catch (Exception ex) {
            int z=0;
        }
    }
    ViewData viewData;
    private void get_element_by_query(final Context context, SpatialReference sr, int layerid, String where, final int color) {


        //query.setGeometry(featureLayers[0].getFullExtent());


        File mapfile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + "map.geodatabase");
        if (mapfile.exists()) {
            if(localFeatureTables[0]==null) {
                mGeodatabase = new Geodatabase(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "map.geodatabase");
                // load the mobile map package asynchronously
                mGeodatabase.loadAsync();


                // add done listener which will invoke when mobile map package has loaded
                mGeodatabase.addDoneLoadingListener(() -> {
                    // check load status and that the mobile map package has maps
                    if (mGeodatabase.getLoadStatus() == LoadStatus.LOADED ) {
                        // add the map from the mobile map package to the MapView

                        List<GeodatabaseFeatureTable> layers =mGeodatabase.getGeodatabaseFeatureTables();

                        try {


                            int i=0;
                            for (GeodatabaseFeatureTable layer : layers) {
                                localFeatureTables[i]=layer;
                                i++;

                            }

                            ListenableFuture<FeatureQueryResult> future;
                            QueryParameters query = new QueryParameters();

                            query.setOutSpatialReference(localFeatureTables[layerid].getSpatialReference());

                            query.setWhereClause(where);
                            query.setReturnGeometry(true);
                            future = localFeatureTables[layerid].queryFeaturesAsync(query);


                            // add done loading listener to fire when the selection returns
                            future.addDoneListener(() -> {
                                try {
                                    // call get on the future to get the result

                                    if (future.isDone()) {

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
                                            else if (geometry.getGeometryType() == GeometryType.POLYGON) {
                                                Polygon points1 = (Polygon) geometry;

                                                ImmutablePartCollection parts = points1.getParts();
                                                ImmutablePart part = parts.get(0);
                                                zoompoint = part.getPoint(0);
                                            } else {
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

                                            SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE, Color.RED, 10);
                                            Graphic graphic = new Graphic(zoompoint, buoyMarker);

                                            graphicsLayer.getGraphics().add(graphic);


                                            // select the feature
                                            //mFeatureLayer.selectFeature(feature);
                                        }
                                        Polygon geometry = new Polygon(points);
                                        if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                                            mMapView.getGraphicsOverlays().add(graphicsLayer);
                                        if(points.size()==1)
                                            mMapView.setViewpoint(new Viewpoint(points.get(0), 1000));
                                        else
                                            mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
                                    }
                                } catch (Exception e) {
                                    int z = 0;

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
            else
            {
                ListenableFuture<FeatureQueryResult> future;
                QueryParameters query = new QueryParameters();

                query.setOutSpatialReference(localFeatureTables[layerid].getSpatialReference());

                query.setWhereClause(where);
                query.setReturnGeometry(true);
                future = localFeatureTables[layerid].queryFeaturesAsync(query);


                // add done loading listener to fire when the selection returns
                future.addDoneListener(() -> {
                    try {
                        // call get on the future to get the result

                        if (future.isDone()) {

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
                                else if (geometry.getGeometryType() == GeometryType.POLYGON) {
                                    Polygon points1 = (Polygon) geometry;

                                    ImmutablePartCollection parts = points1.getParts();
                                    ImmutablePart part = parts.get(0);
                                    zoompoint = part.getPoint(0);
                                } else {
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

                                SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE, Color.RED, 10);
                                Graphic graphic = new Graphic(zoompoint, buoyMarker);

                                graphicsLayer.getGraphics().add(graphic);


                                // select the feature
                                //mFeatureLayer.selectFeature(feature);
                            }
                            Polygon geometry = new Polygon(points);
                            if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                                mMapView.getGraphicsOverlays().add(graphicsLayer);
                            if(points.size()==1)
                                mMapView.setViewpoint(new Viewpoint(points.get(0), 1000));
                            else
                                mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
                        }
                    } catch (Exception e) {
                        int z = 0;

                    }
                });

            }
        }
        else
        {
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle(R.string.app_name);
            builder.setIcon(R.mipmap.ic_launcher);
            builder.setMessage("نقشه آفلاین یافت نشد. جهت استفاده ازاین قابلیت ابتدا نقشه آفلاین را بارگذاری نمایید.")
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
        //query.setMaxFeatures(1000);

        //For now, max number of returned features is 10.




    }
    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final int color) {
        QueryParameters query = new QueryParameters();

        query.setOutSpatialReference(sr);
        if(!StaticUtilities.offlinemode)
            where=viewData.LayerFieldName_By_LayerId(layerid)+where;
        query.setWhereClause(where);

        //query.setGeometry(featureLayers[0].getFullExtent());

        query.setReturnGeometry(true);

        //query.setMaxFeatures(1000);

        //For now, max number of returned features is 10.

        ListenableFuture<FeatureQueryResult> future;
        if (StaticUtilities.offlinemode) {
            query.setGeometry(localFeatureTables[0].getExtent());
            future = localFeatureTables[layerid].queryFeaturesAsync(query);
        } else {



            future = serviceFeatureTables[layerid].queryFeaturesAsync(query);

        }
        // add done loading listener to fire when the selection returns
        future.addDoneListener(() -> {
            try {
                // call get on the future to get the result

                if (future.isDone()) {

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
                        else if (geometry.getGeometryType() == GeometryType.POLYGON) {
                            Polygon points1 = (Polygon) geometry;

                            ImmutablePartCollection parts = points1.getParts();
                            ImmutablePart part = parts.get(0);
                            zoompoint = part.getPoint(0);
                        } else {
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

                        SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE, color, 10);
                        Graphic graphic = new Graphic(zoompoint, buoyMarker);

                        graphicsLayer.getGraphics().add(graphic);


                        // select the feature
                        //mFeatureLayer.selectFeature(feature);
                    }
                    Polygon geometry = new Polygon(points);
                    if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                        mMapView.getGraphicsOverlays().add(graphicsLayer);
                    if(points.size()==1)
                        mMapView.setViewpoint(new Viewpoint(points.get(0),20));
                    else if(points.size()>1)
                        mMapView.setViewpoint(new Viewpoint(geometry.getExtent()));
                }
            } catch (Exception e) {
                int z = 0;

            }
        });


    }

    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final GraphicsOverlay graphicLayer, final PictureMarkerSymbol simpleMarkerSymbol, final boolean zoom) {

        QueryParameters query = new QueryParameters();
        query.setOutSpatialReference(sr);
        if(!StaticUtilities.offlinemode)
            where=viewData.LayerFieldName_By_LayerId(layerid)+where;
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        //query.setMaxFeatures(10000);
        ListenableFuture<FeatureQueryResult> future;
        if (StaticUtilities.offlinemode) {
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
                    else  if(geometry.getGeometryType() == GeometryType.POLYGON){
                        Polygon polygon1 = (Polygon) geometry;
                        zoompoint = polygon1.toPolyline().getParts().get(0).getPoint(0);
                    }
                    else
                    {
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
                int z=0;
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
    View contentHamburger;
    ConstraintLayout root;
    private static final long RIPPLE_DURATION = 250;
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
                StaticUtilities.location_x =String.valueOf( location.getLatitude());
                StaticUtilities.location_y = String.valueOf(location.getLongitude());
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
    Toolbar mToolbar;
    public DrawerLayout drawerLayout;
    public ActionBarDrawerToggle actionBarDrawerToggle;
    CompoundButton menu_search_place,menu_open_form,menu_bazdid_moredi;
    @Override
    protected void onResume() {
        super.onResume();
        //checkConnectivity();
    }
    @Override
    protected void onPause() {
        // if network is being moniterd then we will unregister the network callback
        if (monitoringConnectivity) {
            final ConnectivityManager connectivityManager
                    = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            connectivityManager.unregisterNetworkCallback(connectivityCallback);
            monitoringConnectivity = false;
        }
        super.onPause();
    }
    List<Zamanbandi> list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main_mojri);
            mHandler = new Handler();
            viewData=new ViewData(getApplicationContext());
            featureLayers = new FeatureLayer[10];
            serviceFeatureTables = new ServiceFeatureTable[10];
            localFeatureTables = new FeatureTable[10];
            startRepeatingTask();
            mToolbar = (Toolbar) findViewById(R.id.toolbar);
            setSupportActionBar(mToolbar);
            drawerLayout = findViewById(R.id.drawer_layout);

            actionBarDrawerToggle =new ActionBarDrawerToggle(this, drawerLayout, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
            drawerLayout.addDrawerListener(actionBarDrawerToggle);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
            NavigationView navigationView=findViewById(R.id.nav_view);
            MenuItem item = navigationView.getMenu().findItem(R.id.menu_barnameha);
            Spinner spinner = (Spinner) item.getActionView();
            list=new ViewData(getApplicationContext()).Barnamehaie_Zamani(getResources().getInteger(R.integer.P_H_M_LayerID));
            if(list.size()==1) {
                list = new ViewData(getApplicationContext()).Barnamehaie_Zamani(getResources().getInteger(R.integer.P_T_H_M_LayerID));
                if (list.size() == 1) {
                    list = new ViewData(getApplicationContext()).Barnamehaie_Zamani(getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                    if (list.size() == 1) {
                        list = new ViewData(getApplicationContext()).Barnamehaie_Zamani(getResources().getInteger(R.integer.P_H_Z_LayerID));

                    }
                }
            }
            ArrayAdapter<Zamanbandi> adapter = new ArrayAdapter<Zamanbandi>(getApplicationContext(), android.R.layout. simple_spinner_item, list);

            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            spinner.setAdapter(adapter);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Zamanbandi zamanbandi=(Zamanbandi)  list.get(position);
                    id_barnamezamani=zamanbandi.getId_barnamezamani();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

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
/*                    ArcGISTiledLayer arcGISTiledLayer=new ArcGISTiledLayer("tile.openstreetmap.org");
                    arcGISTiledLayer.addDoneLoadingListener(() ->{
                        if(arcGISTiledLayer.getLoadStatus()==LoadStatus.LOADED)
                        {
                            map.getOperationalLayers().add(arcGISTiledLayer);
                        }

                    });
                    arcGISTiledLayer.loadAsync();*/
                    WmsService wmsService=new WmsService("https://ows.terrestris.de/osm/service?");
                    wmsService.addDoneLoadingListener(() ->{
                        if(wmsService.getLoadStatus()==LoadStatus.LOADED)
                        {
                            //     List<WmsLayerInfo> wmsLayerInfos= wmsService.getServiceInfo().getLayerInfos();
                            //wmsLayerInfos= wmsLayerInfos.get(0).getSublayerInfos();

                            WmsLayer wmsLayer=new WmsLayer ("https://ows.terrestris.de/osm/service?", Collections.singleton("Dark"));
                            wmsLayer.addDoneLoadingListener(() ->{
                                if(wmsLayer.getLoadStatus()==LoadStatus.LOADED)
                                {
                                    map = new ArcGISMap();
                                    // map.setBasemap(new Basemap(wmsLayer));
                                    if(mMapView.getMap()!=null) {
                                        map = mMapView.getMap();
                                        map.getOperationalLayers().clear();
                                    }
                                    else
                                        mMapView.setMap(map);

                                    map.getOperationalLayers().add(wmsLayer);

                                    //map.setBasemap(new Basemap(wmsLayer));
                                    String desc= wmsLayer.getDescription();
                                    String name=wmsLayer.getName();
                                    Envelope env= wmsLayer.getFullExtent();





                                }
                                add_localMap();
                            });
                            wmsLayer.loadAsync();



                            //map.getOperationalLayers().add(wmsLayer);



                        }

                    });
                    //wmsService.loadAsync();
                    mWmtsService = new WmtsService("https://ows.terrestris.de/osm/service?SERVICE=WMS&VERSION=1.1.1&REQUEST=GetCapabilities");
                    mWmtsService.addDoneLoadingListener(() -> {
                        if (mWmtsService.getLoadStatus() == LoadStatus.LOADED) {
                            // get service info
                            WmtsServiceInfo wmtsServiceInfo = mWmtsService.getServiceInfo();

                            // get the first layer id
                            List<WmtsLayerInfo> layerInfoList = wmtsServiceInfo.getLayerInfos();
                            // create WMTS layer from layer info
                            WmtsLayer wmtsLayer = new WmtsLayer(layerInfoList.get(0));
                            // set the basemap of the map with WMTS layer
                            map = new ArcGISMap();
                            map.setBasemap(new Basemap(wmtsLayer));
                            mMapView = findViewById(R.id.map);
                            mMapView.setMap(map);



                        } else {
                            String error = "Error loading WMTS Service: " + mWmtsService.getLoadError();
                            Log.e(TAG, error);

                        }
                        add_electerical_map();
                    });
                    // mWmtsService.loadAsync();

                    BingMapsLayer bingMapsLayer=new BingMapsLayer(BingMapsLayer.Style.ROAD,"AnDbHnBQgiLFn1VJZf_WiNIwzfczPTNGdxCpdu-GI8dzGoy1xlYB5NcaTAF6v1y_");



                    bingMapsLayer.addDoneLoadingListener(() ->{
                        if(bingMapsLayer.getLoadStatus()==LoadStatus.LOADED)
                        {

                            map = new ArcGISMap();
                            if(mMapView.getMap()!=null) {
                                map = mMapView.getMap();
                                map.getOperationalLayers().clear();
                            }

                            //map.getOperationalLayers().add(bingMapsLayer);
                            map.setBasemap(new Basemap(bingMapsLayer));
                            mMapView = findViewById(R.id.map);

                            mMapView.setMap(map);
                        }
                        //add_localMap();
                    });
                    bingMapsLayer.loadAsync();
                    OpenStreetMapLayer openStreetMapLayer = new OpenStreetMapLayer();
                    openStreetMapLayer.addDoneLoadingListener(() -> {
                        if (openStreetMapLayer.getLoadStatus() == LoadStatus.LOADED) {


                            // set the basemap of the map with WMTS layer
                            //ArcGISRuntimeEnvironment.setApiKey("AAPKc8dfd8d21eb741de80b770fb6917079320qJD7vEzNzWFargXYl8-kJK8KYf6BB9_XHdSuFloLvCb4roUll8llIi7L8AMRsa");
                            map = new ArcGISMap();
                            if(mMapView.getMap()!=null) {
                                map = mMapView.getMap();
                                map.getOperationalLayers().clear();
                            }
                            map.setBasemap(new Basemap(openStreetMapLayer));
                            mMapView = findViewById(R.id.map);
                            mMapView.setMap(map);

                        }
                        //add_localMap();
                    });
                    //openStreetMapLayer.loadAsync();
                    //https://{subDomain}.tile.openstreetmap.org/{level}/{col}/{row}.png


                 /*   String provider = locationManager.getBestProvider(criteria, false);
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
                    Location location = locationManager.getLastKnownLocation(provider);
                makeUseOfNewLocation(location);*/
                    //show_in_current_location(location);
                }
            });


            Resources res = getResources();
            Drawable drawable;
            drawable = res.getDrawable(R.drawable.pin);
            mMapView = (MapView) findViewById(R.id.map);

            BitmapDrawable bazdid_shode_symbol = (BitmapDrawable) drawable;
            bazdidshode_MarkerSymbol = new PictureMarkerSymbol(bazdid_shode_symbol);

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
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle(R.string.app_name);
                            builder.setIcon(R.mipmap.ic_launcher);
                            builder.setMessage("شما به اینترنت متصل نیستید.")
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
                //Check_Checklist_for_Update();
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
                locationManager.requestLocationUpdates(3000, (float) 5, criteria, locationListener, null);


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
                    mapPoint = getAsPoint(mapPoint);

                    Envelope envelope = new Envelope(mapPoint, telorence, telorence);
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    StaticUtilities.tajhizeBazdidList.clear();
                    if (StaticUtilities.offlinemode)
                        n = 9;
                    else
                        n = 9;
                    get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), n, true);
                    return super.onSingleTapConfirmed(e);
                }

            });
/*
        mMapView.setOnSingleTapListener(new OnSingleTapListener() {
            @Override
            public void onSingleTap(float v, float v2) {

                //mMapView.removeLayer(1);

                Point mapPoint = mMapView.toMapPoint(v, v2);
                curx = v;
                cury = v2;
//02433157149-249
                Envelope envelope = new Envelope(mapPoint, telorence, telorence);

                if (editMode == EditMode.POLYLINE) {
                    get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
                } else {
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    StaticUtilities.tajhizeBazdidList.clear();


                    get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), 7, true);
                    int l = (int) v;
                    int t = (int) v2;
                    ib_delete_feature.layout(l + 50, t + 50, l + ib_delete_feature.getWidth(), t + ib_delete_feature.getHeight());
                    // ib_delete_feature.setVisibility(View.VISIBLE);
                }
            }
        });

        // Set a listener for map status changes; this will be called when switching basemaps.
        mMapView.setOnStatusChangedListener(new OnStatusChangedListener() {

            private static final long serialVersionUID = 1L;

            public void onStatusChanged(Object source, STATUS status) {
                // Set the map extent once the map has been initialized, and the basemap is added
                // or changed; this will be indicated by the layer initialization of the basemap layer. As there is only
                // a single layer, there is no need to check the source object.7

                if (STATUS.LAYER_LOADED == status) {
                    mMapView.setExtent(mCurrentMapExtent);
                }
                ;
            }
        });*/
        }
        catch(Exception ex)
        {
            int z=0;
        }
    }
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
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


