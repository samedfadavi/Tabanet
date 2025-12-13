package com.tba.pm;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Application;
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
import com.esri.arcgisruntime.geometry.AngularUnit;
import com.esri.arcgisruntime.geometry.AngularUnitId;
import com.esri.arcgisruntime.geometry.Envelope;
import com.esri.arcgisruntime.geometry.GeodeticCurveType;
import com.esri.arcgisruntime.geometry.GeodeticDistanceResult;
import com.esri.arcgisruntime.geometry.Geometry;
import com.esri.arcgisruntime.geometry.GeometryEngine;
import com.esri.arcgisruntime.geometry.GeometryType;
import com.esri.arcgisruntime.geometry.ImmutablePart;
import com.esri.arcgisruntime.geometry.ImmutablePartCollection;
import com.esri.arcgisruntime.geometry.LinearUnit;
import com.esri.arcgisruntime.geometry.Multipoint;
import com.esri.arcgisruntime.geometry.Point;
import com.esri.arcgisruntime.geometry.PointCollection;
import com.esri.arcgisruntime.geometry.Polygon;
import com.esri.arcgisruntime.geometry.Polyline;
import com.esri.arcgisruntime.geometry.SpatialReference;
import com.esri.arcgisruntime.geometry.Unit;
import com.esri.arcgisruntime.internal.jni.CoreMobileBasemapLayer;
import com.esri.arcgisruntime.layers.ArcGISTiledLayer;
import com.esri.arcgisruntime.layers.BingMapsLayer;
import com.esri.arcgisruntime.layers.FeatureLayer;

import com.esri.arcgisruntime.layers.Layer;
import com.esri.arcgisruntime.layers.MobileBasemapLayer;
import com.esri.arcgisruntime.layers.OpenStreetMapLayer;
import com.esri.arcgisruntime.loadable.LoadStatus;
import com.esri.arcgisruntime.mapping.ArcGISMap;
import com.esri.arcgisruntime.mapping.Basemap;
import com.esri.arcgisruntime.mapping.MobileMapPackage;
import com.esri.arcgisruntime.mapping.Viewpoint;
import com.esri.arcgisruntime.mapping.view.DefaultMapViewOnTouchListener;
import com.esri.arcgisruntime.mapping.view.Graphic;
import com.esri.arcgisruntime.mapping.view.GraphicsOverlay;
import com.esri.arcgisruntime.mapping.view.LocationDisplay;
import com.esri.arcgisruntime.mapping.view.MapView;
import com.esri.arcgisruntime.mapping.view.SketchCreationMode;
import com.esri.arcgisruntime.mapping.view.SketchEditor;
import com.esri.arcgisruntime.mapping.view.SketchGeometryChangedEvent;
import com.esri.arcgisruntime.mapping.view.SketchGeometryChangedListener;
import com.esri.arcgisruntime.ogc.wmts.WmtsLayerInfo;
import com.esri.arcgisruntime.ogc.wmts.WmtsService;
import com.esri.arcgisruntime.symbology.LineSymbol;
import com.esri.arcgisruntime.symbology.PictureMarkerSymbol;
import com.esri.arcgisruntime.symbology.SimpleFillSymbol;
import com.esri.arcgisruntime.symbology.SimpleLineSymbol;
import com.esri.arcgisruntime.symbology.SimpleMarkerSymbol;
import com.esri.arcgisruntime.tasks.geodatabase.GenerateGeodatabaseJob;
import com.esri.arcgisruntime.tasks.geodatabase.GenerateGeodatabaseParameters;
import com.esri.arcgisruntime.tasks.geodatabase.GeodatabaseSyncTask;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.material.navigation.NavigationView;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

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
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.esri.arcgisruntime.geometry.LinearUnitId.METERS;


public class MainActivity extends AppCompatActivity {
    private boolean clicked_new_element=false;
    private FloatingActionButton fab_select_elements;
    private FloatingActionButton fab_select_element;
    private FloatingActionButton fab_new_element;
    private FloatingActionButton fab_delete;
    private FloatingActionButton fab_edit;
    private FloatingActionButton fab_move;
    private FloatingActionButton fab_save;
    private FloatingActionButton fab_undo;
    private FloatingActionButton fab_redo;
    private Spinner sp_new_element;
    private TextView tv_select_element;
    private TextView tv_select_elements;
    public  enum  SaveMode
    {
        New_Geometry,
        Edit_Geometry,
        Move_Geometry,


    }
    int cnt=0;
    SaveMode edit_mode=SaveMode.New_Geometry;
    private SketchEditor mSketchEditor;
    private List<Feature> mSelectedFeatures;
    private MainActivity.EditState mCurrentEditState;
    protected static final String TAG = "OfflineEditorActivity";
    Dialog dialog_save;
    Dialog dialog_delete;
    boolean  havaee=true;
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
    int new_element_type=-1;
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
    private GraphicsOverlay movegraphicsLayer = new GraphicsOverlay();
    private GraphicsOverlay removegraphicsLayer = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_bazdidshode = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_tamirnashode = new GraphicsOverlay();
    private GraphicsOverlay graphicsLayer_location = new GraphicsOverlay();
    private GraphicsOverlay editedgraphicsLayer = new GraphicsOverlay();
    PictureMarkerSymbol bazdidshode_MarkerSymbol = null;


    private SpatialReference mMapSr = null;
    final static double ZOOM_BY = 20;
    private double telorence = 10;
    List<TajhizeBazdid> tajhizeBazdids;
    List<TajhizeGis> tajhizeGisList=new ArrayList<TajhizeGis>();;
    private boolean showform = false;
    Dialog dialog_selecttajhiz = null;
    Dialog dialog_search = null;
    Point newPoint = null;
    private boolean search_location = true;
    private boolean open_form = false;
    private boolean bazdid_moredi = true;
    private boolean in_serach_mode = true;
    private  boolean in_move_mode=false;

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
    Criteria criteria = null;

    String localquery = "";
    String deleted = "";

    private int mInterval = 60000;
    Graphic edited_object;
    String GISTableCode;
    String GISCode;
    Point point1;
    Point point2;
    private void selectFeaturesAt(Point point, int tolerance) {
        // define the tolerance for identifying the feature
        final double mapTolerance = tolerance * mMapView.getUnitsPerDensityIndependentPixel();
        // create objects required to do a selection with a query
        Envelope envelope = new Envelope(point.getX() - mapTolerance, point.getY() - mapTolerance,
                point.getX() + mapTolerance, point.getY() + mapTolerance, mMapView.getSpatialReference());
        QueryParameters query = new QueryParameters();
        query.setGeometry(envelope);
        mSelectedFeatures = new ArrayList<>();
        // select features within the envelope for all features on the map
        for (Layer layer : mMapView.getMap().getOperationalLayers()) {
            final FeatureLayer featureLayer = (FeatureLayer) layer;
            final ListenableFuture<FeatureQueryResult> featureQueryResultFuture = featureLayer
                    .selectFeaturesAsync(query, FeatureLayer.SelectionMode.NEW);
            // add done loading listener to fire when the selection returns
            featureQueryResultFuture.addDoneListener(() -> {
                // Get the selected features
                final ListenableFuture<FeatureQueryResult> featureQueryResultFuture1 = featureLayer.getSelectedFeaturesAsync();
                featureQueryResultFuture1.addDoneListener(() -> {
                    try {
                        FeatureQueryResult layerFeatures = featureQueryResultFuture1.get();
                        for (Feature feature : layerFeatures) {
                            // Only select points for editing
                            if (feature.getGeometry().getGeometryType() == GeometryType.POLYGON) {
                                mSelectedFeatures.add(feature);
                            }
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "Select feature failed: " + e.getMessage());
                    }
                });
                // set current edit state to editing
                mCurrentEditState = EditState.Editing;
            });
        }
    }

    /**
     * Moves selected features to the given point.
     *
     * @param point contains an ArcGIS map point
     */
    private void moveSelectedFeatureTo(Point point) {
        for (Feature feature : mSelectedFeatures) {
            feature.setGeometry(point);
            feature.getFeatureTable().updateFeatureAsync(feature);
        }
        mSelectedFeatures.clear();
        mCurrentEditState = MainActivity.EditState.Ready;

    }

    /**
     * Converts motion event to an ArcGIS map point.
     *
     * @param motionEvent containing coordinates of an Android screen point
     * @return a corresponding map point in the place
     */
    private Point mapPointFrom(MotionEvent motionEvent) {
        // get the screen point
        android.graphics.Point screenPoint = new android.graphics.Point(Math.round(motionEvent.getX()),
                Math.round(motionEvent.getY()));
        // return the point that was clicked in map coordinates
        return mMapView.screenToLocation(screenPoint);
    }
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
                List<TajhizeBazdid> tajhizeBazdidListffz2 = viewData.List_Tajhiz_NotSended2("5");
                List<TajhizeBazdid> tajhizeBazdidListpt2 = viewData.List_Tajhiz_NotSended2("2");
                List<TajhizeBazdid> tajhizeBazdidListffm2 = viewData.List_Tajhiz_NotSended2("3");
                List<TajhizeBazdid> tajhizeBazdidList2=new ArrayList<TajhizeBazdid>() ;
                tajhizeBazdidList2.addAll(tajhizeBazdidListffz2);
                tajhizeBazdidList2.addAll(tajhizeBazdidListffm2);
                tajhizeBazdidList2.addAll(tajhizeBazdidListpt2);
                for (TajhizeBazdid tajhizeBazdid : tajhizeBazdidList2)
                {
                    localquery = "";
                    try {
                        String table="",filed="";
                        switch (tajhizeBazdid.getNoe_tajhiz())
                        {
                            //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                            case 3://"P_H_M
                            case 4:
                                table="tbl_list_qffm";

                                break;
                            case 1:
                            case 2:
                                table="tbl_list_pt";


                                break;
                            case 5://"P_H_M
                            case 6:
                                table="tbl_list_ffz";

                                break;

                        }
                        String query = "begin transaction\n" +
                                " begin try ";
                        query += "declare @pk_id int= "+tajhizeBazdid.getCode_bazdid()+" UPDATE Tbl_jozeiatezamanbandibazdid set vaziat = 2,tarikh_ejra='"+new ShamsiCalender().getCurrentShamsidate() +"' WHERE vaziat<>2 and code =" + tajhizeBazdid.getCode_bazdid();
                        localquery += "update "+table+" set flag_Enteghal= code where code=" + tajhizeBazdid.getCode_bazdid() + ";";

                        query += "commit\n" +
                                "end try\n" +
                                "begin catch\n" +
                                "rollback\n" +
                                "set @pk_id=0\n" +
                                "end catch\n" +
                                "\n" +
                                "select @pk_id";

                        RequestBody pk_id = RequestBody.create(MediaType.parse("text/plain"), query);
                        List<MultipartBody.Part> bodys = new ArrayList<MultipartBody.Part>();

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
                                query += " declare @pk_id int=0 set @pk_id= (select top 1 pk_id from TBL_Bazdid_Shode where Code_Bazdid="+iradeTajhiz.getCode_bazdid()+"and olaviat="+iradeTajhiz.getCode_ellate_irad()+" and kharabi="+iradeTajhiz.getCode_irad()+" and Code_rizIrad="+iradeTajhiz.getCode_rizirad()+"  ) if   @pk_id is null  begin INSERT INTO TBL_Bazdid_Shode(Code_Bazdid, olaviat, KHamoshi, Dorbin, Kharabi, no, payeh, Tarikh, GPS_X, GPS_Y, Tedad, zaman, Flag, Code_rizIrad, Olaviat_Khamoshi, flag_enteghal, ElateAdamSevice, Tozihat, adad_olaviat,Sathe_AsibePayeh,khate_garm,kanone_khatar) VALUES   (" + iradeTajhiz.getCode_bazdid() + ", " + iradeTajhiz.getCode_ellate_irad() + ", " + iradeTajhiz.getKhamoshi() + ", " + iradeTajhiz.getTermo() + ", " + iradeTajhiz.getCode_irad() + ", " + iradeTajhiz.getNoe_tajhiz() + ", '0', '" + iradeTajhiz.getTarikh() + "', '" + iradeTajhiz.getX() + "', '" + iradeTajhiz.getY() + "', " + iradeTajhiz.getTedad() + ", '" + iradeTajhiz.getSaat() + "', 0, " + iradeTajhiz.getCode_rizirad() + ", 0, 1, 0, '" + iradeTajhiz.getTozihat() + "', " + iradeTajhiz.getOlaviat() + "," + iradeTajhiz.getNahve_tashkhis() + ","+iradeTajhiz.getKhategarm()+","+iradeTajhiz.getKanonekhatar()+") set @pk_id = @@IDENTITY end  ";
                                query += " UPDATE Tbl_jozeiatezamanbandibazdid set vaziat = 2,tarikh_ejra='"+new ShamsiCalender().getCurrentShamsidate() +"' WHERE vaziat <>2 and  code =" + iradeTajhiz.getCode_bazdid();
                                localquery += "update TBL_Bazdid_Shode set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            } else
                                query += "declare @pk_id int=" + iradeTajhiz.getFlag_enteghal();

                            List<OlaviateIrad> olaviateIradList = iradeTajhiz.List_Olaviat_NotSend();
                            for (OlaviateIrad olaviateIrad : olaviateIradList) {
                                query += " begin try INSERT INTO tbl_Olaviat_ElaatKharabi (Code_Elaat, pk_id, Olaviat, Code_Bazdid) VALUES     (" + olaviateIrad.get_code_Olaviat() + ", @pk_id, " + olaviateIrad.getOlaviat() + ", " + iradeTajhiz.getCode_bazdid() + ") end try begin catch end catch";

                                localquery += "update Tbl_Olaviat_ElaatKharabi set flag_Enteghal= xyz where pk_id=" + iradeTajhiz.get_code_Iradetajhiz() + ";";
                            }
                            List<KalaIrad> kalaIradList = iradeTajhiz.List_Kala_NotSend();

                            for (KalaIrad kalaIrad : kalaIradList) {
                                query += " begin try INSERT INTO DS_KharabiKala (KharabiID, CO_KA, Tedad)VALUES (@pk_id, '" + kalaIrad.getCode_kala() + "', " + kalaIrad.getTedad() + ")  end try begin catch end catch ";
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

                List<TajhizeGis> tajhizeGisList = viewData.List_Tajhizate_Gis_Not_Sended();
                for(TajhizeGis tajhizeGis:tajhizeGisList)
                {
                    GisAPIService gisAPIService;
                    gisAPIService = GisApiUtils.getAPIService();

                    JsonObject jsonObject=new JsonParser().parse(tajhizeGis.getJsonobect()).getAsJsonObject();
                    try {
                        gisAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                            @Override
                            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                if (response.isSuccessful()) {
                                    JsonObject result = response.body();
                                    JsonPrimitive jsonArray = jsonObject.getAsJsonPrimitive("Data");
                                    String giscode = jsonArray.getAsString();
                                    if(giscode!="")
                                    {
                                        viewData.executesql("update Tbl_Darkhaste_Berozresani set flag_enteghal=1 ,Code_Tajhiz='"+giscode+"' where flag_enteghal<>2 and Shomare_Darkhast='"+tajhizeGis.getShomaredarkhast()+"'");
                                    }
                                    else
                                    {
                                        viewData.executesql("update Tbl_Darkhaste_Berozresani set flag_enteghal=1  where flag_enteghal<>2 and Shomare_Darkhast='"+tajhizeGis.getShomaredarkhast()+"'");
                                    }


                                    try {

                                        int z = 0;

                                    } catch (Exception ex) {
                                        int x = 0;
                                    }
                                    //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<JsonObject> call, Throwable t) {

                                int x = 0;

                            }


                        });
                    } catch (Exception ex) {
                        int z = 0;
                    }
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
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F11";
                            Addres_Tajhiz = "F11";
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
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F18";
                            Addres_Tajhiz = "F17";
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
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F34";
                            Addres_Tajhiz = "F32";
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
                            Code_Tajhiz = "OBJECTID";
                            Name_Tajhiz = "F11";
                            Addres_Tajhiz = "F11";
                        }
                        else
                        {
                            Code_Tajhiz = "OBJECTID";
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

                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID,"COMPANYID ='"+StaticUtilities.user.getOmoor()+"' and "+ Code_Tajhiz+"=" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"", Color.GREEN);
                        break;
                    case 1:
                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID,"COMPANYID ='"+StaticUtilities.user.getOmoor()+"' and "+Name_Tajhiz+ " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"%'", Color.GREEN);

                        break;
                    case 2:
                        get_element_by_query(getApplicationContext(), mMapView.getSpatialReference(), LayerID, "COMPANYID ='"+StaticUtilities.user.getOmoor()+"' and "+Addres_Tajhiz+ " like '%" + ((TextView) dialog_search.findViewById(R.id.tv_fieldvalue)).getText().toString()+"%'", Color.GREEN);
                        break;
                    case 3:
                        try {
                            UTM2Deg utm2Deg = new UTM2Deg("38 s " + ((TextView) dialog_search.findViewById(R.id.tv_x)).getText().toString() + " " + ((TextView) dialog_search.findViewById(R.id.tv_y)).getText().toString());
                            Point p = new Point(utm2Deg.longitude, utm2Deg.latitude);
                            SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE, Color.RED, 20);
                            p = (Point) GeometryEngine.project(p, SpatialReference.create(4326));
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
                        }
                        catch (Exception ex)
                        {}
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
                dialog_selecttajhiz.setContentView(R.layout.tajhizebazdid_item_bazdid);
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

                            //      get_element_in_currentlocation_as_bazdidshode(getApplicationContext(), envelope2, mMapView.getSpatialReference(), getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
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
            graphicsLayer_bazdidshode.getGraphics().clear();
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
            graphicsLayer_bazdidshode.getGraphics().clear();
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
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.RED);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.RED);
                get_element_by_mapcode(this.getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)),Color.RED);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.RED);

            return true;






        }


        if (id == R.id.menu_tamirshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            if (rb_ffm.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_H_M_LayerID)), Color.GREEN);


            if (rb_pt.isChecked()) {
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), Color.GREEN);
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), Color.GREEN);
            }

            if (rb_ffz.isChecked())
                get_element_by_mapcode(this.getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_Z_LayerID), new ViewData(getApplicationContext()).Tamir_shode(getResources().getInteger(R.integer.P_H_Z_LayerID)), Color.GREEN);



            return true;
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

   /* @Override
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

        try {
            return (Point) GeometryEngine.project(point, SpatialReference.create(3857));

        }
        catch (Exception ex)
        {
            return null;
        }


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

                //if(mMapView.getMap()==null)
                mMapView.setMap(map);
                //else
                //   mMapView.getMap().getOperationalLayers().clear();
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
    private void createProgressDialog(Job job) {

        ProgressDialog syncProgressDialog = new ProgressDialog(this);
        syncProgressDialog.setTitle("Sync geodatabase job");
        syncProgressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        syncProgressDialog.setCanceledOnTouchOutside(false);
        syncProgressDialog.show();

        job.addProgressChangedListener(() -> syncProgressDialog.setProgress(job.getProgress()));

        job.addJobDoneListener(syncProgressDialog::dismiss);
    }
    private void generateGeodatabase() {
        // define geodatabase sync task
        mGeodatabaseSyncTask = new GeodatabaseSyncTask("http://10.150.129.64:6080/arcgis/rest/services/SAMAWFSservice/MapServer");
        mGeodatabaseSyncTask.loadAsync();
        mGeodatabaseSyncTask.addDoneLoadingListener(() -> {
            final SimpleLineSymbol boundarySymbol = new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID, Color.RED, 5);
            // show the extent used as a graphic
            final Envelope extent = mMapView.getVisibleArea().getExtent();
            Graphic boundary = new Graphic(extent, boundarySymbol);

            // create generate geodatabase parameters for the current extent
            final ListenableFuture<GenerateGeodatabaseParameters> defaultParameters = mGeodatabaseSyncTask
                    .createDefaultGenerateGeodatabaseParametersAsync(extent);
            defaultParameters.addDoneListener(() -> {
                try {
                    // set parameters and don't include attachments
                    GenerateGeodatabaseParameters parameters = defaultParameters.get();
                    parameters.setReturnAttachments(false);
                    // define the local path where the geodatabase will be stored
                    final String localGeodatabasePath = getCacheDir() + "/wildfire.geodatabase";
                    // create and start the job
                    final GenerateGeodatabaseJob generateGeodatabaseJob = mGeodatabaseSyncTask
                            .generateGeodatabase(parameters, localGeodatabasePath);
                    generateGeodatabaseJob.start();
                    createProgressDialog(generateGeodatabaseJob);
                    // get geodatabase when done
                    generateGeodatabaseJob.addJobDoneListener(() -> {
                        if (generateGeodatabaseJob.getStatus() == Job.Status.SUCCEEDED) {
                            mGeodatabase = generateGeodatabaseJob.getResult();
                            mGeodatabase.loadAsync();
                            mGeodatabase.addDoneLoadingListener(() -> {
                                if (mGeodatabase.getLoadStatus() == LoadStatus.LOADED) {
                                    // get only the first table which, contains points
                                    GeodatabaseFeatureTable pointsGeodatabaseFeatureTable = mGeodatabase
                                            .getGeodatabaseFeatureTables().get(0);
                                    pointsGeodatabaseFeatureTable.loadAsync();
                                    FeatureLayer geodatabaseFeatureLayer = new FeatureLayer(pointsGeodatabaseFeatureTable);
                                    // add geodatabase layer to the map as a feature layer and make it selectable
                                    mMapView.getMap().getOperationalLayers().add(geodatabaseFeatureLayer);

                                    Log.i(TAG, "Local geodatabase stored at: " + localGeodatabasePath);
                                } else {
                                    Log.e(TAG, "Error loading geodatabase: " + mGeodatabase.getLoadError().getMessage());
                                }
                            });
                            // set edit state to ready

                        } else if (generateGeodatabaseJob.getError() != null) {
                            Log.e(TAG, "Error generating geodatabase: " + generateGeodatabaseJob.getError().getMessage());
                            Toast.makeText(this,
                                    "Error generating geodatabase: " + generateGeodatabaseJob.getError().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        } else {
                            Log.e(TAG, "Unknown Error generating geodatabase");
                            Toast.makeText(this, "Unknown Error generating geodatabase", Toast.LENGTH_LONG).show();
                        }
                    });
                } catch (InterruptedException | ExecutionException e) {
                    Log.e(TAG, "Error generating geodatabase parameters : " + e.getMessage());
                    Toast.makeText(this, "Error generating geodatabase parameters: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            });
        });
    }


    String mapserverlink="http://10.150.145.35:6080/arcgis/rest/services/SAMAWMSService/MapServer/";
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
                mMapView.getMap().getOperationalLayers().add(featureLayers[i]);
            }
            mMapView.getMap().loadAsync();
            mMapView.getMap().addDoneLoadingListener(() -> {
                String stats=mMapView.getMap().getLoadStatus().toString();
                if (mMapView.getMap().getLoadStatus() == LoadStatus.LOADED) {

                    mMapSr = mMapView.getMap().getSpatialReference();

                    // mMapView.setViewpoint(new Viewpoint(featureLayers[0].getFullExtent()));
                }



            });
            featureLayers[0].addDoneLoadingListener(() -> {
                String stats= featureLayers[0].getLoadStatus().toString();

                //String msg= featureLayers[4].getLoadError().getCause().getMessage();


                if (featureLayers[0].getLoadStatus() == LoadStatus.LOADED) {

                    mMapView.setViewpoint(new Viewpoint(featureLayers[0].getFullExtent()));
                }
                else
                {
                  String err=  featureLayers[0].getLoadError().getCause().getMessage().toString();
                    try {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle(" خطا")
                                //.setMessage(featureLayers[1].getLoadError().getMessage())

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
                    catch (Exception ex)
                    {
                        String msg1=ex.getMessage();
                        int z=0;
                    }
                }


            });
            mMapView.getGraphicsOverlays().add(graphicsLayer);
            mMapView.getGraphicsOverlays().add(graphicsLayer_location);
            mMapView.getGraphicsOverlays().add(graphicsLayer_bazdidshode);
            mMapView.getGraphicsOverlays().add(graphicsLayer_tamirnashode);
            mMapView.getGraphicsOverlays().add(movegraphicsLayer);
            mMapView.getGraphicsOverlays().add(removegraphicsLayer);
            mMapView.getGraphicsOverlays().add(editedgraphicsLayer);
            graphicsLayer.getGraphics().clear();
        } catch (Exception ex) {
            int i=0;
        }

       /* get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)), graphicsLayer_bazdidshode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_H_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);
        get_element_by_mapcode(getApplicationContext(), mMapSr, getResources().getInteger(R.integer.P_T_Z_M_LayerID), new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)), graphicsLayer_tamirnashode, bazdidshode_MarkerSymbol, true);*/
    }
    private  void add_graphic_toeditedlayer(Geometry geometry,int noe_darkhast,int noe_tajhiz)
    {
        if (!mMapView.getGraphicsOverlays().contains(editedgraphicsLayer))
            mMapView.getGraphicsOverlays().add(editedgraphicsLayer);
        int color=Color.rgb(65,235,218);
        int with=10;
        SimpleLineSymbol.Style style= SimpleLineSymbol.Style.SOLID;

        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.F_H_M_LayerID))
        {
            color=Color.rgb(84,62,210);
            style= SimpleLineSymbol.Style.DASH;
            with=7;
        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.F_Z_M_LayerID))
        {
            color=Color.rgb(228,62,44);
            style= SimpleLineSymbol.Style.DASH;
            with=7;
        }

        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.F_H_Z_LayerID))
        {
            color=Color.rgb(84,62,210);
            style= SimpleLineSymbol.Style.DOT;
            with=4;
        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.F_Z_M_LayerID))
        {
            color=Color.rgb(228,62,44);
            style= SimpleLineSymbol.Style.DOT;
            with=4;
        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.P_H_M_LayerID))
        {
            color=Color.rgb(84,62,210);

        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.P_H_Z_LayerID))
        {
            color=Color.rgb(240,240,0);

        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.P_T_H_M_LayerID))
        {
            color=Color.rgb(103,72,168);
        }
        if(noe_tajhiz==getApplication().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
        {
            color=Color.rgb(165,218,171);
        }
        LineSymbol lineSymbol1=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.TRANSPARENT,1);
        SimpleLineSymbol simpleLineSymbol1=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.WHITE,10);
        SimpleFillSymbol simpleFillSymbol1=new SimpleFillSymbol(SimpleFillSymbol.Style.SOLID,Color.WHITE,lineSymbol1);
        LineSymbol lineSymbol=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.BLACK,1);
        SimpleMarkerSymbol simpleMarkerSymbol1=new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE,Color.WHITE,with);
        SimpleLineSymbol simpleLineSymbol=new SimpleLineSymbol(style,color,10);
        SimpleFillSymbol simpleFillSymbol=new SimpleFillSymbol(SimpleFillSymbol.Style.SOLID,color,lineSymbol);
        SimpleMarkerSymbol simpleMarkerSymbol=new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CIRCLE,color,with);
        Graphic graphic=new Graphic(geometry);
        if(geometry.getGeometryType()==GeometryType.POLYGON)
        {
            if(noe_darkhast==0)
                graphic=new Graphic(geometry,simpleFillSymbol1);
            else
                graphic=new Graphic(geometry,simpleFillSymbol) ;
        }
        else if(geometry.getGeometryType()==GeometryType.POLYLINE)
        {
            if(noe_darkhast==0)
                graphic=new Graphic(geometry,simpleLineSymbol1);
            else
                graphic=new Graphic(geometry,simpleLineSymbol) ;
        }
        else if(geometry.getGeometryType()==GeometryType.POINT)
        {
            if(noe_darkhast==0)
                graphic=new Graphic(geometry,simpleMarkerSymbol1);
            else
                graphic=new Graphic(geometry,simpleMarkerSymbol) ;
        }

        editedgraphicsLayer.getGraphics().add(graphic);


    }
    private  void add_editedlayer() {
        if (!mMapView.getGraphicsOverlays().contains(editedgraphicsLayer))
            mMapView.getGraphicsOverlays().add(editedgraphicsLayer);
        tajhizeGisList = new ViewData(getApplicationContext()).List_Tajhizate_Gis();

        for (TajhizeGis tajhizeGis : tajhizeGisList
        ) {
            add_graphic_toeditedlayer(tajhizeGis.getGeometry(), tajhizeGis.getNoe_darkhast(),tajhizeGis.noe_tajhiz);
        }
    }
    int noe_tajhiz = 0;
    int layer_id = 0;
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
    private  String GetObjectId(int layerid)
    {
        String objectid="";
        if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F11";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_MV_POLE.F11";
            noe_tajhiz = 3;
        } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F18";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F18";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F34";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F34";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID)) {

        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F11";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_LV_POLE.F11";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F8";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_OV_HDMVL.F8";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F14";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_OVHDLV_L.F14";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F11";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_U_GRDMVL.F11";
        }
        else if (layerid == getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID)) {

            if(StaticUtilities.offlinemode)

                objectid = "F17";
            else
                objectid = "EDS_SDE.EDS_VW_TBFC_UGRD_LV_L.F17";
        }
        return  objectid;
    }
    private void get_element_in_currentlocation(final Context context, final Envelope env_v, SpatialReference sr, final int last, final boolean select) {
        try {
            if (last<0 )
                return;
            if(last>0 && last != getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID) && last!=getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)  && last!=getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)  && last!=getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
                get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, select);
                return;
            }
            if(last==getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID) && StaticUtilities.ffz==false)
            {
                get_element_in_currentlocation(context, env_v, mMapView.getSpatialReference(), last - 1, select);
                return;
            }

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

                if (layerid < n ) {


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
                            int cnt=0;
                            String objectid="objectid";
                            while (resultIterator.hasNext()) {
                                cnt++;
                                Feature feature = resultIterator.next();
                                objectid=GetObjectId(layerid);
                                if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {
                                    noe_tajhiz = 3;
                                } else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)) {
                                    noe_tajhiz = 1;

                                }
                                else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
                                    noe_tajhiz = 2;
                                }
                                else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID)) {
                                    noe_tajhiz = 4;
                                }
                                else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)) {
                                    noe_tajhiz = 5;

                                }

                                else if (layerid == getApplicationContext().getResources().getInteger(R.integer.P_Z_M_LayerID)) {
                                    noe_tajhiz = 6;
                                }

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
                                    String oid="";
                                    Map<String, Object> attr = feature.getAttributes();

                                    Set<String> keys = attr.keySet();
                                    try {
                                        String  mapid_fieldname=getString(R.string.mapid_fieldname);
                                        if(!StaticUtilities.offlinemode)
                                            mapid_fieldname=viewData.LayerFieldName_By_LayerId(layerid)+mapid_fieldname;
                                        code_gis = attr.get(mapid_fieldname).toString();
                                        code_gis=code_gis.toUpperCase();
                                        if(!code_gis.startsWith("{"))
                                            code_gis="{"+code_gis+"}";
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




                                            tajhizeBazdid.setGps_x(String.valueOf( feature.getGeometry().getExtent().getXMin()));
                                            tajhizeBazdid.setGps_y(String.valueOf( feature.getGeometry().getExtent().getYMin()));
                                            StaticUtilities.objectid = attr.get(objectid).toString();
                                            tajhizeBazdid.setGisobjectid(attr.get(objectid).toString());

                                        }
                                        catch(Exception ex)
                                        {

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
    private List<Feature> get_element_from_geometry(final Context context, final Geometry env_v, SpatialReference sr, final int layerid) {
        try {

            List<Feature> features=new ArrayList<Feature>();
            QueryParameters query = new QueryParameters();
            query.setOutSpatialReference(sr);

            query.setGeometry(env_v);
            query.setReturnGeometry(true);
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

            else  if (layerid == getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID))
                noe_tajhiz = 7;

            if ( noe_tajhiz == 0) {

                return null;
            } else {


                //final ListenableFuture<FeatureQueryResult> future = featureLayers.selectFeaturesAsync(query, FeatureLayer.SelectionMode.NEW);
                ListenableFuture<FeatureQueryResult> future;
                if (StaticUtilities.offlinemode)
                    future = localFeatureTables[layerid].queryFeaturesAsync(query);

                else
                    future = serviceFeatureTables[layerid].queryFeaturesAsync(query, ServiceFeatureTable.QueryFeatureFields.LOAD_ALL);




                // add done loading listener to fire when the selection returns

                //future.addDoneListener(() -> {
                try {
                    // call get on the future to get the result
                    FeatureQueryResult result = future.get();
                    // check there are some results
                    Iterator<Feature> resultIterator = result.iterator();
                    PointCollection points = new PointCollection(sr);
                    int cnt=0;
                    String objectid="objectid";

                    while (resultIterator.hasNext()) {
                        cnt++;
                        Feature feature = resultIterator.next();
                        features.add(feature);


                    }



                } catch (Exception e) {

                }
                //});
                // add done loading listener to fire when the selection returns

                return  features;

            }
        } catch (Exception ex) {
            int z=0;
            return  null;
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
                                        PointCollection points = new PointCollection(localFeatureTables[layerid].getSpatialReference());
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
                            PointCollection points = new PointCollection(localFeatureTables[layerid].getSpatialReference());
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

//4206200000010002135007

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
                        try {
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
                        }
                        catch (Exception ex)
                        {

                        }


                        // select the feature
                        //mFeatureLayer.selectFeature(feature);
                    }
                    Polygon geometry = new Polygon(points);
                    if (!mMapView.getGraphicsOverlays().contains(graphicsLayer))
                        mMapView.getGraphicsOverlays().add(graphicsLayer);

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
                    try {
                        // get the extent of the first feature in the result to zoom to
                        Feature feature = resultIterator.next();
                        Geometry geometry = feature.getGeometry();
                        Point zoompoint;
                        cnt++;
                        if (geometry.getGeometryType() == GeometryType.POINT)
                            zoompoint = (Point) geometry;
                        else if (geometry.getGeometryType() == GeometryType.POLYGON) {
                            Polygon polygon1 = (Polygon) geometry;
                            zoompoint = polygon1.toPolyline().getParts().get(0).getPoint(0);
                        } else {
                            Multipoint points1 = (Multipoint) geometry;
                            zoompoint = points1.getPoints().get(0);

                        }
                        points.add(zoompoint);
                        Envelope envelope = feature.getGeometry().getExtent();

                        Graphic campsiteGraphic = new Graphic(zoompoint, simpleMarkerSymbol);

                        graphicLayer.getGraphics().add(campsiteGraphic);

                    }
                    catch (Exception e) {
                        int z=0;
                    }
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
                map = new ArcGISMap();

                //map.getOperationalLayers().add(bingMapsLayer);
                mMapView = findViewById(R.id.map);
                mMapView.setMap(map);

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

/*            WmsLayer wmsLayer=new WmsLayer ("https://ows.terrestris.de/osm/service?", Collections.singleton("OSM-WMS"));
            wmsLayer.addDoneLoadingListener(() ->{
                map = new ArcGISMap();



            });*/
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
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_main_bazdid);
            dialog_save=new Dialog(this);
            dialog_delete=new Dialog(this);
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
            fab_delete = (FloatingActionButton) findViewById(R.id.fab_delete);
            fab_edit = (FloatingActionButton) findViewById(R.id.fab_edit);
            fab_move = (FloatingActionButton) findViewById(R.id.fab_move);
            fab_move.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Geometry geometry = mSketchEditor.getGeometry();
                    mSketchEditor.stop();

                    //mSketchEditor.start(geometry);
                    List<Feature> features_oh_mv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_M_LayerID));
                    List<Feature> features_ug_mv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_M_LayerID));
                    List<Feature> features_mvpole = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_M_LayerID));
                    List<Feature> features_plmdsub = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_H_M_LayerID));
                    List<Feature> features_pdmdsub = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                    List<Feature> features_lvpole = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_Z_LayerID));
                    List<Feature> features_oh_lv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_Z_LayerID));
                    List<Feature> features_ug_lv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_Z_LayerID));
                    int cnt = features_oh_mv.size() + features_ug_mv.size() + features_mvpole.size() + features_plmdsub.size() + features_pdmdsub.size() + features_lvpole.size() + features_ug_lv.size() + features_oh_lv.size();
                    if (cnt > 0) {
                        in_move_mode=true;
                        edit_mode=SaveMode.Move_Geometry;
                        fab_delete.setVisibility(View.INVISIBLE);
                        fab_move.setVisibility(View.INVISIBLE);
                        fab_edit.setVisibility(View.INVISIBLE);
                        fab_save.setVisibility(View.VISIBLE);
                        movegraphicsLayer.getGraphics().clear();
                        if (!mMapView.getGraphicsOverlays().contains(movegraphicsLayer))
                            mMapView.getGraphicsOverlays().add(movegraphicsLayer);
                        if (!mMapView.getGraphicsOverlays().contains(removegraphicsLayer))
                            mMapView.getGraphicsOverlays().add(removegraphicsLayer);
                        Graphic editedgraphic = new Graphic();
                        LineSymbol lineSymbol1=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.WHITE,1);
                        SimpleLineSymbol simpleLineSymbol1=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.WHITE,10);
                        SimpleFillSymbol simpleFillSymbol1=new SimpleFillSymbol(SimpleFillSymbol.Style.SOLID,Color.WHITE,lineSymbol1);
                        LineSymbol lineSymbol=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.rgb(65,235,218),1);
                        SimpleLineSymbol simpleLineSymbol=new SimpleLineSymbol(SimpleLineSymbol.Style.SOLID,Color.rgb(65,235,218),10);
                        SimpleFillSymbol simpleFillSymbol=new SimpleFillSymbol(SimpleFillSymbol.Style.SOLID,Color.rgb(65,235,218),lineSymbol);
                        for (Feature feature : features_plmdsub) {
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol1);

                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                        }
                        for (Feature feature : features_pdmdsub) {
                            //delete  element
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                            //delete  element
                            //editedgraphic.getGraphicsOverlay().getGraphics().add(graphic);
                        }
                        for (Feature feature : features_mvpole) {
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);

                            movegraphicsLayer.getGraphics().add(graphic);
                        }
                        for (Feature feature : features_lvpole) {
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleFillSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                        }
                        for (Feature feature : features_oh_mv) {
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                        }

                        for (Feature feature : features_ug_mv) {
                            //delete  element
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol);
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID));
                        }

                        for (Feature feature : features_oh_lv) {
                            //delete  element
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                        }

                        for (Feature feature : features_ug_lv) {
                            //delete  element
                            Graphic graphic1 = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol1);
                            Graphic graphic = new Graphic(feature.getGeometry(),feature.getAttributes(),simpleLineSymbol);
                            graphic.setZIndex( getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID));
                            removegraphicsLayer.getGraphics().add(graphic1);
                            movegraphicsLayer.getGraphics().add(graphic);
                        }
                        //mSketchEditor.start(editedgraphic.getGeometry());

                    }
                }

            });

            fab_edit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if(edited_object!=null)
                    {
                        if(layer_id==getApplication().getResources().getInteger(R.integer.P_H_M_LayerID))
                        {
                            dialog_save.setContentView(R.layout.fragment2_paieh_h_m_bazdid);
                            dialog_save.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
                            LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                            ll_feeder_info.setVisibility(View.GONE);
                            String attrname="";
                            Spinner  jens_paieh=((Spinner) dialog_save.findViewById(R.id.jens_paieh));
                            attrname="F10";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_MV_POLE."+attrname;
                            String jens=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(jens_paieh,jens);

                            Spinner sp_ertefa= ((Spinner) dialog_save.findViewById(R.id.sp_ertefa));
                            attrname="F9";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_MV_POLE."+attrname;
                            String ertefa=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_ertefa,ertefa);

                            Spinner sp_keshesh= ((Spinner) dialog_save.findViewById(R.id.sp_keshesh));
                            attrname="F8";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_MV_POLE."+attrname;
                            String keshesh=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_keshesh,keshesh);
                            attrname="F7";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_MV_POLE."+attrname;
                            String salesakht=edited_object.getAttributes().get(attrname).toString();
                            ((EditText) dialog_save.findViewById(R.id.tv_salesakht)).setText(salesakht);

                            attrname="F11";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_MV_POLE."+attrname;
                            String onvan=edited_object.getAttributes().get(attrname).toString();
                            ((EditText) dialog_save.findViewById(R.id.tv_nametajhiz)).setText(onvan);
                            ((EditText) dialog_save.findViewById(R.id.code_paieh)).setText(onvan);
                            ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);
                            im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    dialog_save.dismiss();
                                    String uniqueID = UUID.randomUUID().toString();
                                    //add element
                                    JsonObject jsonObject = new JsonObject();
                                    jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                    jsonObject.addProperty("GISTableCode", "MV_POLE");
                                    jsonObject.addProperty("GISCode", GISCode);
                                    jsonObject.addProperty("TemporaryCode", "");
                                    jsonObject.addProperty("RequestCode", uniqueID);
                                    jsonObject.addProperty("ActionType", 3);
                                    jsonObject.addProperty("EPSG", 4326);
                                    jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                    jsonObject.addProperty("Geometry", "");

                                    JsonArray jsonElements = new JsonArray();


                                    LayerProperties layerProperties = new LayerProperties();
                                    layerProperties.EnglishName = "";
                                    layerProperties.PersianName = "";
                                    layerProperties.PropertyValue = "";
                                    boolean edited = false;
                                    try {
                                        if (!jens.equals (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Type");
                                            jsonObject1.addProperty("PersianName", "جنس و شکل");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }

                                    try {

                                        if (!ertefa.equals(((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Pole_Hght");
                                            jsonObject1.addProperty("PersianName", "ارتفاع پایه");
                                            jsonObject1.addProperty("PropertyValue", String.valueOf(((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }
                                    try {

                                        if (!keshesh.equals (((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Atr_Pw");
                                            jsonObject1.addProperty("PersianName", "قدرت کشش");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }
                                    try {

                                        if (!salesakht.equals (((EditText) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                            jsonObject1.addProperty("PersianName", "سال ساخت");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }

                                    if (edited) {
                                        Date date = new Date();

                                        String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                        ShamsiCalender shamsiCalender = new ShamsiCalender();
                                        jsonObject.add("Properties", jsonElements);
                                        jsonObject.addProperty("Updatedate", date.toLocaleString());
                                        jsonObject.addProperty("UpdateBy", "pmuser");
                                        Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID), uniqueID, 3, edited_object.getGeometry(), GISCode, true);
                                    }

                                }


                            });
                            dialog_save.show();

                        }
                        else if(layer_id==getApplication().getResources().getInteger(R.integer.P_T_H_M_LayerID) || layer_id==getApplication().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                        {
                            dialog_save.setContentView(R.layout.fragment2_post_h_m_bazdid);
                            if (layer_id == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                                havaee = false;
                            LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                            ll_feeder_info.setVisibility(View.GONE);

                            String attrname="";
                            if (havaee)
                                attrname="F14";
                            else
                                attrname="F30";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB" + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121" + attrname;
                            }

                            Spinner sp_noekarbari= (((Spinner) dialog_save.findViewById(R.id.sp_noekarbari)));
                            String noekarbari=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_noekarbari,noekarbari);

                            if (havaee)
                                attrname="F15";
                            else
                                attrname="F31";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB" + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121" + attrname;
                            }

                            Spinner sp_noemalekiat= (((Spinner) dialog_save.findViewById(R.id.sp_noemalekiat)));
                            String noemalekiat=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_noemalekiat,noemalekiat);

                            if (havaee)
                                attrname="A3";
                            else
                                attrname="F13";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB." + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW__PD_MDSUB121." + attrname;
                            }

                            EditText tv_salesakht= (((EditText) dialog_save.findViewById(R.id.tv_salesakht)));
                            String salesakht=edited_object.getAttributes().get(attrname).toString();
                            tv_salesakht.setText(salesakht);

                            if (havaee)
                                attrname="F16";
                            else
                                attrname="F32";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB." + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121." + attrname;
                            }

                            EditText tv_address= (((EditText) dialog_save.findViewById(R.id.tv_address)));
                            String address=edited_object.getAttributes().get(attrname).toString();
                            tv_address.setText(address);

                            if (havaee)
                                attrname="F17";
                            else
                                attrname="F33";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB." + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB121." + attrname;
                            }

                            EditText tv_nametajhiz= (((EditText) dialog_save.findViewById(R.id.tv_nametajhiz)));
                            String nametajhiz=edited_object.getAttributes().get(attrname).toString();
                            tv_nametajhiz.setText(nametajhiz);
                            EditText code_post_tozi= (((EditText) dialog_save.findViewById(R.id.code_post_tozi)));
                            code_post_tozi.setText(GISCode);
                            if (havaee)
                                attrname="CAPACITY";
                            else
                                attrname="CAPACITY";
                            if(StaticUtilities.offlinemode==false) {
                                if(havaee)
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PL_MDSUB." + attrname;
                                else
                                    attrname = "EDS_SDE.EDS_VW_TBFC_PD_MDSUB." + attrname;
                            }
                            try {
                                Spinner sp_zarfiat = (((Spinner) dialog_save.findViewById(R.id.sp_zarfiat)));
                                String zarfiat =String.valueOf((int) Float.parseFloat(edited_object.getAttributes().get(attrname).toString()));
                                selectSpinnerItemByValue(sp_zarfiat, zarfiat);
                            }
                            catch (Exception ex)
                            {}
                            ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);

                            im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    try {

                                        //add element
                                        boolean edited = false;
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                        String uniqueID = UUID.randomUUID().toString();
                                        if (havaee)//پست هوایی
                                        {
                                            jsonObject.addProperty("GISTableCode", "PL_MDSUB");
                                        } else {
                                            jsonObject.addProperty("GISTableCode", "PD_MDSUB");
                                        }
                                        jsonObject.addProperty("GISCode", "");
                                        jsonObject.addProperty("TemporaryCode", "");
                                        jsonObject.addProperty("RequestCode", uniqueID);
                                        jsonObject.addProperty("ActionType", 1);
                                        jsonObject.addProperty("EPSG", 4326);
                                        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                        jsonObject.addProperty("Geometry", edited_object.getGeometry().toJson());
                                        JsonArray jsonElements = new JsonArray();


                                        LayerProperties layerProperties = new LayerProperties();
                                        layerProperties.EnglishName = "";
                                        layerProperties.PersianName = "";
                                        layerProperties.PropertyValue = "";
                                        try {
                                            if (!noekarbari.equals((((Spinner) dialog_save.findViewById(R.id.sp_noekarbari)).getSelectedItem().toString()))) {
                                                edited = true;
                                                JsonObject jsonObject1 = new JsonObject();
                                                if (havaee) {
                                                    jsonObject1.addProperty("EnglishName", "Oper_Type Con_Type");
                                                    jsonObject1.addProperty("PersianName", "نوع مصرف");
                                                } else {
                                                    jsonObject1.addProperty("EnglishName", "Oper_Type");
                                                    jsonObject1.addProperty("PersianName", "نوع مصرف");
                                                }
                                                jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_noekarbari)).getSelectedItem().toString()));
                                                jsonElements.add(jsonObject1);
                                            }

                                        } catch (Exception ex) {
                                        }
                                        try {

                                            if (!noemalekiat.equals(((Spinner) dialog_save.findViewById(R.id.sp_noemalekiat)).getSelectedItem().toString())) {
                                                edited = true;
                                                JsonObject jsonObject1 = new JsonObject();

                                                jsonObject1.addProperty("EnglishName", "Post_Type");
                                                jsonObject1.addProperty("PersianName", " مالکیت پست");

                                                jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_noemalekiat)).getSelectedItem().toString()));
                                                jsonElements.add(jsonObject1);
                                            }

                                        } catch (Exception ex) {
                                        }


                                        try {

                                            if (!salesakht.equals(((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString())) {
                                                edited = true;
                                                JsonObject jsonObject1 = new JsonObject();
                                                jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                                jsonObject1.addProperty("PersianName", "سال ساخت");
                                                jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                                jsonElements.add(jsonObject1);
                                            }

                                        } catch (Exception ex) {
                                        }
                                        //سایر فیلدها

                                        if (!address.equals(((TextView) dialog_save.findViewById(R.id.tv_address)).getText().toString())) {
                                            edited = true;

                                            JsonObject jsonObject1 = new JsonObject();
                                            if (havaee)
                                                jsonObject1.addProperty("EnglishName", "Loc_Adres");
                                            else
                                                jsonObject1.addProperty("EnglishName", "Loc_Adr");
                                            jsonObject1.addProperty("PersianName", "آدرس محلی");

                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_address)).getText().toString());

                                            jsonElements.add(jsonObject1);
                                        }
                                        if (!nametajhiz.equals(((TextView) dialog_save.findViewById(R.id.tv_nametajhiz)).getText().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            if (havaee) {
                                                jsonObject1.addProperty("EnglishName", "Pl_MDS_Nam");
                                                jsonObject1.addProperty("PersianName", "نام محلی پست");
                                                jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_nametajhiz)).getText().toString());
                                                jsonElements.add(jsonObject1);
                                            }
                                        }

                                        if (edited) {
                                            Date date = new Date();

                                            String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                            ShamsiCalender shamsiCalender = new ShamsiCalender();
                                            JsonArray jsonElements1 = new JsonArray();
                                            jsonObject.add("Properties", jsonElements);
                                            jsonObject.addProperty("Updatedate", date.toLocaleString());
                                            jsonObject.addProperty("UpdateBy", "pmuser");
                                            if (havaee)
                                                Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID), uniqueID, 3, edited_object.getGeometry(), GISCode, true);
                                            else
                                                Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID), uniqueID, 3, edited_object.getGeometry(), GISCode, true);
                                        }
                                    } catch (Exception ex) {
                                    }

                                }


                            });
                            dialog_save.show();

                        }
                        else if(layer_id==getApplication().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                        {}
                        else if(layer_id==getApplication().getResources().getInteger(R.integer.P_H_Z_LayerID))
                        {
                            dialog_save.setContentView(R.layout.fragment2_paieh_h_z_bazdid);
                            dialog_save.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
                            LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                            ll_feeder_info.setVisibility(View.GONE);
                            String attrname="";
                            Spinner  jens_paieh=((Spinner) dialog_save.findViewById(R.id.jens_paieh));
                            attrname="F10";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_LV_POLE."+attrname;
                            String jens=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(jens_paieh,jens);

                            Spinner sp_ertefa= ((Spinner) dialog_save.findViewById(R.id.sp_ertefa));
                            attrname="F9";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_LV_POLE."+attrname;
                            String ertefa=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_ertefa,ertefa);

                            Spinner sp_keshesh= ((Spinner) dialog_save.findViewById(R.id.sp_keshesh));
                            attrname="F8";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_LV_POLE."+attrname;
                            String keshesh=edited_object.getAttributes().get(attrname).toString();
                            selectSpinnerItemByValue(sp_keshesh,keshesh);
                            attrname="F7";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_LV_POLE."+attrname;
                            String salesakht=edited_object.getAttributes().get(attrname).toString();
                            ((EditText) dialog_save.findViewById(R.id.tv_salesakht)).setText(salesakht);

                            attrname="F11";
                            if(StaticUtilities.offlinemode==false)
                                attrname="EDS_SDE.EDS_VW_TBFC_LV_POLE."+attrname;
                            String onvan=edited_object.getAttributes().get(attrname).toString();
                            ((EditText) dialog_save.findViewById(R.id.tv_nametajhiz)).setText(onvan);
                            ((EditText) dialog_save.findViewById(R.id.code_paieh)).setText(onvan);
                            ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);
                            im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    dialog_save.dismiss();
                                    String uniqueID = UUID.randomUUID().toString();
                                    //add element
                                    JsonObject jsonObject = new JsonObject();
                                    jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                    jsonObject.addProperty("GISTableCode", "LV_POLE");
                                    jsonObject.addProperty("GISCode", GISCode);
                                    jsonObject.addProperty("TemporaryCode", "");
                                    jsonObject.addProperty("RequestCode", uniqueID);
                                    jsonObject.addProperty("ActionType", 3);
                                    jsonObject.addProperty("EPSG", 4326);
                                    jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                    jsonObject.addProperty("Geometry", "");

                                    JsonArray jsonElements = new JsonArray();


                                    LayerProperties layerProperties = new LayerProperties();
                                    layerProperties.EnglishName = "";
                                    layerProperties.PersianName = "";
                                    layerProperties.PropertyValue = "";
                                    boolean edited = false;
                                    try {
                                        if (!jens.equals (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();

                                            jsonObject1.addProperty("EnglishName", "Type");

                                            jsonObject1.addProperty("PersianName", "جنس و شکل");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }

                                    try {

                                        if (!ertefa.equals(((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Pole_Hght");
                                            jsonObject1.addProperty("PersianName", "ارتفاع پایه");
                                            jsonObject1.addProperty("PropertyValue", String.valueOf(((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }
                                    try {

                                        if (!keshesh.equals (((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Atr_Pw");
                                            jsonObject1.addProperty("PersianName", "قدرت کشش");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }
                                    try {

                                        if (!salesakht.equals (((EditText) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString())) {
                                            edited = true;
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                            jsonObject1.addProperty("PersianName", "سال ساخت");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                            jsonElements.add(jsonObject1);
                                        }

                                    } catch (Exception ex) {
                                    }

                                    if (edited) {
                                        Date date = new Date();

                                        String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                        ShamsiCalender shamsiCalender = new ShamsiCalender();
                                        jsonObject.add("Properties", jsonElements);
                                        jsonObject.addProperty("Updatedate", date.toLocaleString());
                                        jsonObject.addProperty("UpdateBy", "pmuser");
                                        Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID), uniqueID, 3, edited_object.getGeometry(), GISCode, true);
                                    }

                                }


                            });
                            dialog_save.show();

                        }
                    }
                    //mSketchEditor.start(editedgraphic.getGeometry());

                }

            });
            fab_delete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (edit_mode == SaveMode.Edit_Geometry) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                        builder.setTitle(R.string.app_name);
                        builder.setIcon(R.mipmap.ic_launcher);
                        builder.setMessage("تجهیز انتخاب شده حإف شود؟")
                                .setCancelable(true)
                                .setPositiveButton("بلی", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        mSketchEditor.stop();
                                        Delete_Feature(GISTableCode, GISCode, layer_id, edited_object.getGeometry(),true);
                                        fab_delete.setVisibility(View.INVISIBLE);
                                        fab_save.setVisibility(View.INVISIBLE);
                                        fab_redo.setVisibility(View.INVISIBLE);
                                        fab_undo.setVisibility(View.INVISIBLE);
                                        fab_edit.setVisibility(View.INVISIBLE);
                                        dialog.cancel();
                                    }

                                })
                                .setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.cancel();
                                    }
                                });

                        AlertDialog alert = builder.create();
                        alert.show();

                    } else {
                        if (mSketchEditor.isSketchValid()) {


                            Geometry geometry=mSketchEditor.getGeometry();
                            mSketchEditor.stop();
                            List<Feature> features_oh_mv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_M_LayerID));
                            List<Feature> features_ug_mv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_M_LayerID));
                            List<Feature> features_mvpole = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_M_LayerID));
                            List<Feature> features_plmdsub = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_H_M_LayerID));
                            List<Feature> features_pdmdsub = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                            List<Feature> features_lvpole = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_Z_LayerID));
                            List<Feature> features_oh_lv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_Z_LayerID));
                            List<Feature> features_ug_lv = get_element_from_geometry(getApplicationContext(), geometry, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_Z_LayerID));

                            int cnt = features_oh_mv.size() + features_ug_mv.size() + features_mvpole.size() + features_plmdsub.size() + features_pdmdsub.size() + features_lvpole.size() + features_ug_lv.size() + features_oh_lv.size();
                            if (cnt > 0) {
                                dialog_delete.setTitle("حذف آیتمهای انتخابی");
                                dialog_delete.setContentView(R.layout.tajhiz_item_bazdid);
                                dialog_delete.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
                                CheckBox cb_plmdsub = (CheckBox) dialog_delete.findViewById(R.id.cb_plmdsub);
                                if (features_plmdsub.size() > 0) {
                                    cb_plmdsub.setChecked(true);
                                    cb_plmdsub.setText(" پست توزیع هوایی " + "(" + String.valueOf(features_plmdsub.size()) + ")");
                                } else {
                                    cb_plmdsub.setVisibility(View.GONE);
                                }
                                CheckBox cb_pdmdsub = (CheckBox) dialog_delete.findViewById(R.id.cb_pdmdsub);
                                if (features_pdmdsub.size() > 0) {
                                    cb_pdmdsub.setChecked(true);
                                    cb_pdmdsub.setText(" پست توزیع زمینی " + "(" + String.valueOf(features_pdmdsub.size()) + ")");
                                } else {
                                    cb_pdmdsub.setVisibility(View.GONE);
                                }
                                CheckBox cb_mvpole = (CheckBox) dialog_delete.findViewById(R.id.cb_mvpole);
                                if (features_mvpole.size() > 0) {
                                    cb_mvpole.setChecked(true);
                                    cb_mvpole.setText(" پایه فشار متوسط " + "(" + String.valueOf(features_mvpole.size()) + ")");
                                } else {
                                    cb_mvpole.setVisibility(View.GONE);
                                }
                                CheckBox cb_lvpole = (CheckBox) dialog_delete.findViewById(R.id.cb_lvpole);
                                if (features_lvpole.size() > 0) {
                                    cb_lvpole.setChecked(true);
                                    cb_lvpole.setText(" پایه فشار ضعیف " + "(" + String.valueOf(features_lvpole.size()) + ")");
                                } else {
                                    cb_lvpole.setVisibility(View.GONE);
                                }
                                CheckBox cb_oh_mv = (CheckBox) dialog_delete.findViewById(R.id.cb_oh_mv);
                                if (features_oh_mv.size() > 0) {
                                    cb_oh_mv.setChecked(true);
                                    cb_oh_mv.setText(" شبکه فشار متوسط هوایی " + "(" + String.valueOf(features_oh_mv.size()) + ")");
                                } else {
                                    cb_oh_mv.setVisibility(View.GONE);
                                }
                                CheckBox cb_ug_mv = (CheckBox) dialog_delete.findViewById(R.id.cb_ug_mv);
                                if (features_ug_mv.size() > 0) {
                                    cb_ug_mv.setChecked(true);
                                    cb_ug_mv.setText(" شبکه فشار متوسط زمینی " + "(" + String.valueOf(features_ug_mv.size()) + ")");
                                } else {
                                    cb_ug_mv.setVisibility(View.GONE);
                                }

                                CheckBox cb_oh_lv = (CheckBox) dialog_delete.findViewById(R.id.cb_oh_lv);
                                if (features_oh_lv.size() > 0) {
                                    cb_oh_lv.setChecked(true);
                                    cb_oh_lv.setText(" شبکه فشار ضعیف هوایی " + "(" + String.valueOf(features_oh_lv.size()) + ")");
                                } else {
                                    cb_oh_lv.setVisibility(View.GONE);
                                }
                                CheckBox cb_ug_lv = (CheckBox) dialog_delete.findViewById(R.id.cb_ug_lv);
                                if (features_ug_lv.size() > 0) {
                                    cb_ug_lv.setChecked(true);
                                    cb_ug_lv.setText(" شبکه فشار ضعیف زمینی " + "(" + String.valueOf(features_ug_lv.size()) + ")");
                                } else {
                                    cb_ug_lv.setVisibility(View.GONE);
                                }
                                ImageButton im_cancel = (ImageButton) dialog_delete.findViewById(R.id.im_cancel);
                                im_cancel.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        dialog_delete.dismiss();
                                    }
                                });
                                ImageButton im_taeed = (ImageButton) dialog_delete.findViewById(R.id.im_taeed);
                                im_taeed.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        dialog_delete.dismiss();
                                        mSketchEditor.stop();
                                        try {
                                            String objectid = "";
                                            boolean first = true;
                                            if (cb_plmdsub.isChecked() && features_plmdsub.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID));
                                                for (Feature feature : features_plmdsub) {

                                                    //delete  element
                                                    Delete_Feature("PL_MDSUB", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_pdmdsub.isChecked() && features_pdmdsub.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                                                for (Feature feature : features_pdmdsub) {
                                                    //delete  element
                                                    Delete_Feature("PD_MDSUB", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_mvpole.isChecked() && features_mvpole.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID));
                                                for (Feature feature : features_mvpole) {
                                                    //delete  element
                                                    Delete_Feature("MV_POLE", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_lvpole.isChecked() && features_lvpole.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID));
                                                for (Feature feature : features_lvpole) {
                                                    //delete  element
                                                    Delete_Feature("LV_POLE", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_oh_mv.isChecked() && features_oh_mv.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID));
                                                for (Feature feature : features_oh_mv) {
                                                    //delete  element
                                                    Delete_Feature("Ov_HdMVL", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_ug_mv.isChecked() && features_ug_mv.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID));
                                                for (Feature feature : features_ug_mv) {
                                                    //delete  element
                                                    Delete_Feature("U_GRDMVL", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_oh_lv.isChecked() && features_oh_lv.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID));
                                                for (Feature feature : features_oh_lv) {
                                                    //delete  element
                                                    Delete_Feature("OVHDLV_L", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                            if (cb_ug_lv.isChecked() && features_ug_lv.size() > 0) {
                                                objectid = GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID));
                                                for (Feature feature : features_ug_lv) {
                                                    //delete  element
                                                    Delete_Feature("UGRD_LV_L", feature.getAttributes().get(objectid).toString(), getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID),feature.getGeometry(), first);
                                                    first = false;
                                                }
                                            }
                                        } catch (Exception ex) {
                                            int z = 0;
                                        }
                                    }
                                });

                                dialog_delete.show();

                            }


                        }
                    }
                }
            });
            fab_undo = (FloatingActionButton) findViewById(R.id.fab_undo);
            fab_undo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mSketchEditor.undo();
                }
            });
            fab_redo = (FloatingActionButton) findViewById(R.id.fab_redo);
            fab_redo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mSketchEditor.redo();
                }
            });
            fab_select_elements = (FloatingActionButton) findViewById(R.id.fab_select_elements);
            fab_select_elements.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mMapView.setSketchEditor(mSketchEditor);
                    mSketchEditor.start(SketchCreationMode.FREEHAND_POLYGON);
                    fab_delete.setVisibility(View.VISIBLE);
                    fab_edit.setVisibility(View.INVISIBLE);
                    fab_save.setVisibility(View.INVISIBLE);
                    fab_move.setVisibility(View.VISIBLE);
                    fab_redo.setVisibility(View.INVISIBLE);
                    fab_undo.setVisibility(View.INVISIBLE);
                    removegraphicsLayer.getGraphics().clear();
                    movegraphicsLayer.getGraphics().clear();
                    in_move_mode=false;

                }
            });
            fab_save = (FloatingActionButton) findViewById(R.id.fab_save);

            fab_save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        fab_save.setVisibility(View.INVISIBLE);

                        if(edit_mode==SaveMode.New_Geometry) {
                            dialog_save.setTitle("ویرایش اطلاعات توصیفی");

                            Geometry geometry = mSketchEditor.getGeometry();
                            mSketchEditor.stop();
                            int noe_tajhiz=0;
                            String uniqueID = UUID.randomUUID().toString();
                            if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID)) {

                                dialog_save.dismiss();
                                //add element
                                JsonObject jsonObject = new JsonObject();

                                jsonObject.addProperty("Token", StaticUtilities.GisToken);

                                jsonObject.addProperty("GISTableCode", "OH_MV_Line");
                                jsonObject.addProperty("GISCode", "");
                                jsonObject.addProperty("TemporaryCode", uniqueID);
                                jsonObject.addProperty("RequestCode", uniqueID);
                                jsonObject.addProperty("ActionType", 1);
                                jsonObject.addProperty("EPSG", 4326);
                                jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                jsonObject.addProperty("Geometry", geometry.toJson());
                                Date date = new Date();
                                String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                ShamsiCalender shamsiCalender = new ShamsiCalender();
                                JsonArray jsonElements = new JsonArray();


                                LayerProperties layerProperties = new LayerProperties();
                                layerProperties.EnglishName = "";
                                layerProperties.PersianName = "";
                                layerProperties.PropertyValue = "";

                                try {

                                    JsonObject jsonObject1 = new JsonObject();
                                    jsonObject1.addProperty("EnglishName", "Util_Year");
                                    jsonObject1.addProperty("PersianName", "سال احداث خط");
                                    jsonObject1.addProperty("PropertyValue", "0");
                                    jsonElements.add(jsonObject1);

                                } catch (Exception ex) {
                                }
                                jsonObject.add("Properties", jsonElements);
                                jsonObject.addProperty("Updatedate", date.toLocaleString());
                                jsonObject.addProperty("UpdateBy", "pmuser");
                                noe_tajhiz=getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID);
                                Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID), uniqueID, 1,geometry,"0",true);
                             /*   GisAPIService mAPIService;
                                mAPIService = GisApiUtils.getAPIService();
                                try {
                                    mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                        @Override
                                        public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                            if (response.isSuccessful()) {
                                                JsonObject result = response.body();
                                                Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID), uniqueID, 1,geometry,"0",true);

                                                try {

                                                    int z = 0;

                                                } catch (Exception ex) {
                                                    int x = 0;
                                                }
                                                //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                            } else
                                                Show_Error_Update();
                                        }

                                        @Override
                                        public void onFailure(Call<JsonObject> call, Throwable t) {

                                            int x = 0;
                                            Show_Error_Update();
                                        }


                                    });
                                } catch (Exception ex) {
                                    int z = 0;
                                }*/
                            }
                            if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID)) {

                                dialog_save.dismiss();
                                //add element
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                jsonObject.addProperty("GISTableCode", "U_GRDMVL");
                                jsonObject.addProperty("GISCode", "");
                                jsonObject.addProperty("TemporaryCode", uniqueID);
                                jsonObject.addProperty("RequestCode", uniqueID);
                                jsonObject.addProperty("ActionType", 1);
                                jsonObject.addProperty("EPSG", 4326);
                                jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                jsonObject.addProperty("Geometry", geometry.toJson());
                                Date date = new Date();
                                String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                ShamsiCalender shamsiCalender = new ShamsiCalender();
                                jsonObject.addProperty("Properties", "");
                                jsonObject.addProperty("Updatedate", date.toLocaleString());
                                jsonObject.addProperty("UpdateBy", "pmuser");
                                noe_tajhiz=getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID);
                                GisAPIService mAPIService;
                                mAPIService = GisApiUtils.getAPIService();
                                try {
                                    mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                        @Override
                                        public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                            if (response.isSuccessful()) {
                                                JsonObject result = response.body();
                                                Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID), uniqueID, 1,geometry,"0",true);

                                                try {

                                                    int z = 0;

                                                } catch (Exception ex) {
                                                    int x = 0;
                                                }
                                                //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                            } else
                                                Show_Error_Update();
                                        }

                                        @Override
                                        public void onFailure(Call<JsonObject> call, Throwable t) {

                                            int x = 0;
                                            Show_Error_Update();
                                        }


                                    });
                                } catch (Exception ex) {
                                    int z = 0;
                                }
                            }
                            if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID)) {

                                dialog_save.dismiss();
                                //add element
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                jsonObject.addProperty("GISTableCode", "OVHDLV_L");
                                jsonObject.addProperty("GISCode", "");
                                jsonObject.addProperty("TemporaryCode", uniqueID);
                                jsonObject.addProperty("RequestCode", uniqueID);
                                jsonObject.addProperty("ActionType", 1);
                                jsonObject.addProperty("EPSG", 4326);
                                jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                jsonObject.addProperty("Geometry", geometry.toJson());
                                Date date = new Date();
                                String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                ShamsiCalender shamsiCalender = new ShamsiCalender();
                                jsonObject.addProperty("Properties", "");
                                jsonObject.addProperty("Updatedate", date.toLocaleString());
                                jsonObject.addProperty("UpdateBy", "pmuser");
                                noe_tajhiz= getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID);
                                GisAPIService mAPIService;
                                mAPIService = GisApiUtils.getAPIService();
                                try {
                                    mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                        @Override
                                        public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                            if (response.isSuccessful()) {
                                                JsonObject result = response.body();
                                                Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID), uniqueID, 1,geometry,"0",true);

                                                try {

                                                    int z = 0;

                                                } catch (Exception ex) {
                                                    int x = 0;
                                                }
                                                //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                            } else
                                                Show_Error_Update();
                                        }

                                        @Override
                                        public void onFailure(Call<JsonObject> call, Throwable t) {

                                            int x = 0;
                                            Show_Error_Update();
                                        }


                                    });
                                } catch (Exception ex) {
                                    int z = 0;
                                }
                            }
                            if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID)) {

                                dialog_save.dismiss();
                                //add element
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                jsonObject.addProperty("GISTableCode", "UGRD_LV_L");
                                jsonObject.addProperty("GISCode", "");
                                jsonObject.addProperty("TemporaryCode", uniqueID);
                                jsonObject.addProperty("RequestCode", uniqueID);
                                jsonObject.addProperty("ActionType", 1);
                                jsonObject.addProperty("EPSG", 4326);
                                jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                jsonObject.addProperty("Geometry", geometry.toJson());
                                Date date = new Date();
                                String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                ShamsiCalender shamsiCalender = new ShamsiCalender();
                                jsonObject.addProperty("Properties", "");
                                jsonObject.addProperty("Updatedate", date.toLocaleString());
                                jsonObject.addProperty("UpdateBy", "pmuser");
                                noe_tajhiz= getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID);
                                Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID), uniqueID, 1,geometry,"0",true);
                                GisAPIService mAPIService;
                                mAPIService = GisApiUtils.getAPIService();
                               /* try {
                                    mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                        @Override
                                        public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                            if (response.isSuccessful()) {
                                                JsonObject result = response.body();
                                                Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID), uniqueID, 1,geometry,"0",true);

                                                try {

                                                    int z = 0;

                                                } catch (Exception ex) {
                                                    int x = 0;
                                                }
                                                //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                            } else
                                                Show_Error_Update();
                                        }

                                        @Override
                                        public void onFailure(Call<JsonObject> call, Throwable t) {

                                            int x = 0;
                                            Show_Error_Update();
                                        }


                                    });
                                } catch (Exception ex) {
                                    int z = 0;
                                }*/
                            }
                            if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {
                                dialog_save.setContentView(R.layout.fragment2_paieh_h_m_bazdid);
                                LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                                ll_feeder_info.setVisibility(View.GONE);
                                ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);
                                im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        dialog_save.dismiss();
                                        //add element
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                        jsonObject.addProperty("GISTableCode", "MV_POLE");
                                        jsonObject.addProperty("GISCode", "");
                                        jsonObject.addProperty("TemporaryCode", uniqueID);
                                        jsonObject.addProperty("RequestCode", uniqueID);
                                        jsonObject.addProperty("ActionType", 1);
                                        jsonObject.addProperty("EPSG", 4326);
                                        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                        jsonObject.addProperty("Geometry", geometry.toJson());

                                        JsonArray jsonElements = new JsonArray();


                                        LayerProperties layerProperties = new LayerProperties();
                                        layerProperties.EnglishName = "";
                                        layerProperties.PersianName = "";
                                        layerProperties.PropertyValue = "";

                                        try {

                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Type");
                                            jsonObject1.addProperty("PersianName", "جنس و شکل");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }

                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Pole_Hght");
                                            jsonObject1.addProperty("PersianName", "ارتفاع پایه");
                                            jsonObject1.addProperty("PropertyValue", String.valueOf(((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Atr_Pw");
                                            jsonObject1.addProperty("PersianName", "قدرت کشش");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                            jsonObject1.addProperty("PersianName", "سال ساخت");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }


                                        Date date = new Date();

                                        String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                        ShamsiCalender shamsiCalender = new ShamsiCalender();
                                        jsonObject.add("Properties", jsonElements);
                                        jsonObject.addProperty("Updatedate", date.toLocaleString());
                                        jsonObject.addProperty("UpdateBy", "pmuser");
                                        Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID), uniqueID, 1,geometry,"0",true);
                                /*        GisAPIService mAPIService;
                                        mAPIService = GisApiUtils.getAPIService();
                                        try {
                                            mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                                @Override
                                                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                                    if (response.isSuccessful()) {
                                                        JsonObject result = response.body();


                                                        try {

                                                            int z = 0;

                                                        } catch (Exception ex) {
                                                            int x = 0;
                                                        }
                                                        //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                                    } else
                                                        Show_Error_Update();
                                                }

                                                @Override
                                                public void onFailure(Call<JsonObject> call, Throwable t) {

                                                    int x = 0;
                                                    Show_Error_Update();
                                                }


                                            });
                                        } catch (Exception ex) {
                                            int z = 0;
                                        }*/
                                    }


                                });
                                dialog_save.show();

                            }
                            else if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID) || new_element_type == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
                                dialog_save.setContentView(R.layout.fragment2_post_h_m_bazdid);

                                LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                                ll_feeder_info.setVisibility(View.GONE);
                                ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);

                                im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {

                                        if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))
                                            havaee = false;
                                        //add element
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                        String uniqueID = UUID.randomUUID().toString();
                                        if (havaee)//پست هوایی
                                        {
                                            jsonObject.addProperty("GISTableCode", "PL_MDSUB");
                                        } else {
                                            jsonObject.addProperty("GISTableCode", "PD_MDSUB");
                                        }
                                        jsonObject.addProperty("GISCode", "");
                                        jsonObject.addProperty("TemporaryCode", "");
                                        jsonObject.addProperty("RequestCode", uniqueID);
                                        jsonObject.addProperty("ActionType", 1);
                                        jsonObject.addProperty("EPSG", 4326);
                                        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                        jsonObject.addProperty("Geometry", geometry.toJson());
                                        JsonArray jsonElements = new JsonArray();


                                        LayerProperties layerProperties = new LayerProperties();
                                        layerProperties.EnglishName = "";
                                        layerProperties.PersianName = "";
                                        layerProperties.PropertyValue = "";
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            if (havaee) {
                                                jsonObject1.addProperty("EnglishName", "Oper_Type Con_Type");
                                                jsonObject1.addProperty("PersianName", "نوع مصرف");
                                            } else {
                                                jsonObject1.addProperty("EnglishName", "Oper_Type");
                                                jsonObject1.addProperty("PersianName", "نوع مصرف");
                                            }
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_noekarbari)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();

                                            jsonObject1.addProperty("EnglishName", "Post_Type");
                                            jsonObject1.addProperty("PersianName", " مالکیت پست");

                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.sp_noemalekiat)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }


                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                            jsonObject1.addProperty("PersianName", "سال ساخت");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        //سایر فیلدها


                                        JsonObject jsonObject1 = new JsonObject();
                                        if (havaee)
                                            jsonObject1.addProperty("EnglishName", "Loc_Adres");
                                        else
                                            jsonObject1.addProperty("EnglishName", "Loc_Adr");
                                        jsonObject1.addProperty("PersianName", "آدرس محلی");

                                        jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_address)).getText().toString());

                                        jsonElements.add(jsonObject1);


                                        jsonObject1 = new JsonObject();
                                        if (havaee) {
                                            jsonObject1.addProperty("EnglishName", "Pl_MDS_Nam");
                                            jsonObject1.addProperty("PersianName", "نام محلی پست");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_nametajhiz)).getText().toString());
                                            jsonElements.add(jsonObject1);
                                        }


                                        Date date = new Date();

                                        String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                        ShamsiCalender shamsiCalender = new ShamsiCalender();
                                        JsonArray jsonElements1 = new JsonArray();
                                        jsonObject.add("Properties", jsonElements);
                                        jsonObject.addProperty("Updatedate", date.toLocaleString());
                                        jsonObject.addProperty("UpdateBy", "pmuser");
                                        if (havaee)
                                            Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID), uniqueID, 1,geometry,"0",true);
                                        else
                                            Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID), uniqueID, 1,geometry,"0",true);
//serviceCaller is the interface initialized with retrofit.create...
                                        GisAPIService mAPIService;
                                        mAPIService = GisApiUtils.getAPIService();
                                 /*       try {
                                            mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                                @Override
                                                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                                    if (response.isSuccessful()) {
                                                        JsonObject result = response.body();
                                                        if (havaee)
                                                            Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID), uniqueID, 1,geometry,"0",true);
                                                        else
                                                            Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID), uniqueID, 1,geometry,"0",true);

                                                        try {

                                                            int z = 0;

                                                        } catch (Exception ex) {
                                                            int x = 0;
                                                        }
                                                        //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                                    } else
                                                        Show_Error_Update();
                                                }

                                                @Override
                                                public void onFailure(Call<JsonObject> call, Throwable t) {

                                                    int x = 0;
                                                    Show_Error_Update();
                                                }


                                            });
                                        } catch (Exception ex) {
                                            int z = 0;
                                        }*/

                                    }


                                });
                                dialog_save.show();

                            }
                            else if (new_element_type == getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)) {
                                dialog_save.setContentView(R.layout.fragment2_paieh_h_z_bazdid);
                                LinearLayout ll_feeder_info = (LinearLayout) dialog_save.findViewById(R.id.ll_feeder_info);
                                ll_feeder_info.setVisibility(View.GONE);
                                ImageButton im_edittajhiz = (ImageButton) dialog_save.findViewById(R.id.im_edittajhiz);
                                im_edittajhiz.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        //add element

                                        JsonObject jsonObject = new JsonObject();
//put something inside the map, could be null

                                        jsonObject.addProperty("Token", StaticUtilities.GisToken);
                                        String uniqueID = UUID.randomUUID().toString();


                                        jsonObject.addProperty("GISTableCode", "LV_POLE");
                                        jsonObject.addProperty("GISCode", "");
                                        jsonObject.addProperty("TemporaryCode", uniqueID);
                                        jsonObject.addProperty("RequestCode", uniqueID);
                                        jsonObject.addProperty("ActionType", 1);
                                        jsonObject.addProperty("EPSG", 4326);
                                        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
                                        jsonObject.addProperty("Geometry", geometry.toJson());
                                        JsonArray jsonElements = new JsonArray();
                                        LayerProperties layerProperties = new LayerProperties();
                                        layerProperties.EnglishName = "";
                                        layerProperties.PersianName = "";
                                        layerProperties.PropertyValue = "";
                                        try {
                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Type");
                                            jsonObject1.addProperty("PersianName", "جنس و شکل");
                                            jsonObject1.addProperty("PropertyValue", (((Spinner) dialog_save.findViewById(R.id.jens_paieh)).getSelectedItem().toString()));
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }

                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Pole_Hght");
                                            jsonObject1.addProperty("PersianName", "ارتفاع پایه");
                                            jsonObject1.addProperty("PropertyValue", ((Spinner) dialog_save.findViewById(R.id.sp_ertefa)).getSelectedItem().toString());
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Atr_Pw");
                                            jsonObject1.addProperty("PersianName", "قدرت کشش");
                                            jsonObject1.addProperty("PropertyValue", ((Spinner) dialog_save.findViewById(R.id.sp_keshesh)).getSelectedItem().toString());
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        try {


                                            JsonObject jsonObject1 = new JsonObject();
                                            jsonObject1.addProperty("EnglishName", "Mnfctrd_Yr");
                                            jsonObject1.addProperty("PersianName", "سال ساخت");
                                            jsonObject1.addProperty("PropertyValue", ((TextView) dialog_save.findViewById(R.id.tv_salesakht)).getText().toString());
                                            jsonElements.add(jsonObject1);

                                        } catch (Exception ex) {
                                        }
                                        //سایر فیلدها


                                        Date date = new Date();

                                        String strDate = String.valueOf(date.getYear()) + "-" + String.valueOf(date.getMonth()) + "-" + String.valueOf(date.getDay());
                                        ShamsiCalender shamsiCalender = new ShamsiCalender();

                                        JsonArray jsonElements1 = new JsonArray();
                                        jsonObject.add("Properties", jsonElements);
                                        jsonObject.addProperty("Updatedate", date.toLocaleString());
                                        jsonObject.addProperty("UpdateBy", "pmuser");
                                        Get_Result_Update(jsonObject, getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID), uniqueID,1, geometry,"0",true);

//serviceCaller is the interface initialized with retrofit.create..
                                        GisAPIService mAPIService;
                                        mAPIService = GisApiUtils.getAPIService();
                                      /*  try {
                                            mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                                                @Override
                                                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                                                    if (response.isSuccessful()) {
                                                        JsonObject result = response.body();

                                                        Get_Result_Update(result, getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID), uniqueID,1, geometry,"0",true);

                                                        try {

                                                            int z = 0;

                                                        } catch (Exception ex) {
                                                            int x = 0;
                                                        }
                                                        //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                                                    } else
                                                        Show_Error_Update();
                                                }

                                                @Override
                                                public void onFailure(Call<JsonObject> call, Throwable t) {

                                                    int x = 0;
                                                    Show_Error_Update();
                                                }


                                            });
                                        } catch (Exception ex) {
                                            int z = 0;
                                        }*/
                                    }


                                });
                                dialog_save.show();

                            }
                        }
                        else if(edit_mode==SaveMode.Move_Geometry)
                        {
                            try {
                                String objectid="";
                                boolean first=true;
                                in_move_mode=false;
                                int i=0;
                                for (Graphic graphic:movegraphicsLayer.getGraphics()) {

                                    GISCode="0";

                                    if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID);
                                        GISTableCode = "PL_MDSUB";
                                    }
                                    else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
                                        GISTableCode = "PD_MDSUB";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID);
                                        GISTableCode = "MV_POLE";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
                                        GISTableCode = "LV_POLE";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID);
                                        GISTableCode = "Ov_HdMVL";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID);
                                        GISTableCode = "U_GRDMVL";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID);
                                        GISTableCode = "OVHDLV_L";
                                    } else if(graphic.getZIndex()== getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID)) {
                                        GISCode = graphic.getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID))).toString();
                                        layer_id = getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID);
                                        GISTableCode = "UGRD_LV_L";
                                    }
                                    if(GISCode!="0")
                                    {
                                        if(first) {
                                            Update_FeatureGeometry(GISTableCode, GISCode, layer_id, graphic.getGeometry(),removegraphicsLayer.getGraphics().get(i).getGeometry(), true);
                                            first=false;
                                        }
                                        else
                                            Update_FeatureGeometry(GISTableCode,GISCode,layer_id,graphic.getGeometry(),removegraphicsLayer.getGraphics().get(i).getGeometry(),false);
                                    }
                                    i++;




                                }
                                movegraphicsLayer.getGraphics().clear();
                                removegraphicsLayer.getGraphics().clear();
                            }
                            catch (Exception ex)
                            {
                                int z=0;
                            }
                        }
                        else if(edit_mode==SaveMode.Edit_Geometry)
                        {
                            Update_FeatureGeometry(GISTableCode,GISCode,layer_id,mSketchEditor.getGeometry(),edited_object.getGeometry(),true);
                            mSketchEditor.stop();

                            fab_delete.setVisibility(View.INVISIBLE);
                            fab_save.setVisibility(View.INVISIBLE);
                            fab_redo.setVisibility(View.INVISIBLE);
                            fab_undo.setVisibility(View.INVISIBLE);
                            fab_edit.setVisibility(View.INVISIBLE);
                        }

                    }
                    catch (Exception ex)
                    {

                    }
                }
            });
            fab_new_element = (FloatingActionButton) findViewById(R.id.fab_new_element);
            fab_new_element.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    fab_delete.setVisibility(View.INVISIBLE);
                    fab_edit.setVisibility(View.INVISIBLE);
                    fab_save.setVisibility(View.INVISIBLE);
                    fab_move.setVisibility(View.INVISIBLE);
                    fab_redo.setVisibility(View.INVISIBLE);
                    fab_undo.setVisibility(View.INVISIBLE);
                    in_move_mode=false;
                    if(sp_new_element.getSelectedItemPosition()==0)
                    {
                        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                        builder.setTitle(R.string.app_name);
                        builder.setIcon(R.mipmap.ic_launcher);
                        builder.setMessage("جهت ایجاد تجهیز جدید نوع تجهیز را از لیست انتخاب کنید.")
                                .setCancelable(false)
                                .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {

                                        dialog.cancel();


                                    }
                                });
                        AlertDialog alert = builder.create();
                        alert.show();
                        clicked_new_element=true;
                        sp_new_element.performClick();
                    }
                    else
                    {
                        int sel=sp_new_element.getSelectedItemPosition();
                        switch (sp_new_element.getSelectedItemPosition()) {
                            case 1:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYGON);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 2:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYLINE);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 3:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.getSketchStyle().setLineSymbol(new SimpleLineSymbol(SimpleLineSymbol.Style.DASH, 0xFFFF8800, 4));
                                mSketchEditor.start(SketchCreationMode.POLYLINE);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 4:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYGON);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 5:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYGON);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 6:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYGON);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            //09370286913
                            case 7:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.start(SketchCreationMode.POLYLINE);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            case 8:
                                mMapView.setSketchEditor(mSketchEditor);
                                mSketchEditor.getSketchStyle().setLineSymbol(new SimpleLineSymbol(SimpleLineSymbol.Style.DASH, 0xFFFF8800, 4));
                                mSketchEditor.start(SketchCreationMode.POLYLINE);
                                new_element_type= getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID);
                                fab_save.setVisibility(View.VISIBLE);
                                edit_mode=SaveMode.New_Geometry;
                                break;
                            default:
                                break;
                        }

                    }

                }
            });
            fab_select_element = (FloatingActionButton) findViewById(R.id.fab_select_element);
            fab_select_element.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("RestrictedApi")
                @Override
                public void onClick(View v) {
                    fab_delete.setVisibility(View.INVISIBLE);
                    fab_edit.setVisibility(View.INVISIBLE);
                    fab_save.setVisibility(View.INVISIBLE);
                    fab_move.setVisibility(View.INVISIBLE);
                    edit_mode=SaveMode.Edit_Geometry;
                    in_move_mode=false;
                    mSketchEditor.stop();
                }
            });
            sp_new_element= (Spinner) findViewById(R.id.sp_new_element);

            sp_new_element.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if(clicked_new_element==true)
                    {
                        if(position>0)
                        {
                            clicked_new_element=false;
                            fab_new_element.performClick();

                        }



                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            tv_select_element= (TextView) findViewById(R.id.tv_select_element);
            tv_select_elements= (TextView) findViewById(R.id.tv_select_elements);
            FloatingActionButton fab_track = (FloatingActionButton) findViewById(R.id.fab_track);
            fab_track.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("RestrictedApi")
                @Override
                public void onClick(View v) {
                    fab_delete.setVisibility(View.INVISIBLE);
                    fab_edit.setVisibility(View.INVISIBLE);
                    fab_save.setVisibility(View.INVISIBLE);
                    fab_move.setVisibility(View.INVISIBLE);
                    fab_redo.setVisibility(View.INVISIBLE);
                    fab_undo.setVisibility(View.INVISIBLE);
                    //create
                    if(fab_new_element.getVisibility()==View.GONE)
                    {
                        fab_new_element.setVisibility(View.VISIBLE);
                        fab_select_element.setVisibility(View.VISIBLE);
                        fab_select_elements.setVisibility(View.VISIBLE);
                        sp_new_element.setVisibility(View.VISIBLE);
                        tv_select_element.setVisibility(View.VISIBLE);
                        tv_select_elements.setVisibility(View.VISIBLE);
                    }
                    else
                    {
                        fab_new_element.setVisibility(View.GONE);
                        fab_select_element.setVisibility(View.GONE);
                        fab_select_elements.setVisibility(View.GONE);
                        sp_new_element.setVisibility(View.GONE);
                        tv_select_element.setVisibility(View.GONE);
                        tv_select_elements.setVisibility(View.GONE);
                        mSketchEditor.stop();
                        edit_mode=null;
                        edited_object=null;
                    }

                    //save button

                    Graphic graphic;


                 /*   try {
                        if(mCurrentEditState==EditState.Select)
                        {
                           Geometry geometry= mSketchEditor.getGeometry();
                           List<Feature> features= get_element_from_geometry(getApplicationContext(),geometry,mMapView.getSpatialReference(),getResources().getInteger(R.integer.F_H_M_LayerID));
                            PointCollection points=new PointCollection(mMapView.getSpatialReference());

for(int i=0;i<features.size();i++) {
    Feature feature = features.get(i);
    Polyline polyline = (Polyline) feature.getGeometry();
    ImmutablePartCollection parts = polyline.getParts();
    for  (ImmutablePart part : parts) {
        for (Point pt : part.getPoints()) {
            points.add(pt);
        }
    }


}
Polyline newpolyline=new Polyline(points);

//2003
                           mSketchEditor.stop();

                           mSketchEditor.start(newpolyline);

                            mCurrentEditState=EditState.Ready;

                        }
                        else {

                            mMapView.setSketchEditor(mSketchEditor);
                            mSketchEditor.start(SketchCreationMode.FREEHAND_POLYGON);
                            mCurrentEditState = EditState.Select;
                        }
                    } catch (Exception e) {
                        mCurrentEditState=EditState.Ready;
                        e.printStackTrace();
                    }

                    String provider = locationManager.getBestProvider(criteria, false);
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

            add_editedlayer();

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

            mSketchEditor=new SketchEditor();
            mSketchEditor.addGeometryChangedListener(new SketchGeometryChangedListener() {
                @Override
                public void geometryChanged(SketchGeometryChangedEvent sketchGeometryChangedEvent) {
                    if(mSketchEditor.isSketchValid()) {

                        int z = 0;
                        z=1;
                    }
                }
            });




            mMapView.setOnTouchListener(new DefaultMapViewOnTouchListener(this, mMapView) {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public boolean onTouch(View view, MotionEvent event) {
                    if(in_move_mode)
                    {




                        return super.onTouch(view, event);
                    }
                    else {

                        return super.onTouch(view, event);
                    }
                }

                @Override
                public boolean onDown(MotionEvent e) {

                    if(in_move_mode)
                    {
                        android.graphics.Point screenPoint = new android.graphics.Point(Math.round(e.getX()), Math.round(e.getY()));
// create a map point from screen point
                        point1 = mMapView.screenToLocation(screenPoint);
                        mMapView.getInteractionOptions().setPanEnabled(false);

                    }
                    return super.onDown(e);
                }
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public boolean onUp(MotionEvent e) {
                    if(in_move_mode)
                    {
                        //in_move_mode=false;
                        mMapView.getInteractionOptions().setPanEnabled(true);
                        android.graphics.Point screenPoint = new android.graphics.Point(Math.round(e.getX()), Math.round(e.getY()));
// create a map point from screen point
                        point2 = mMapView.screenToLocation(screenPoint);
                        GeodeticDistanceResult result=  GeometryEngine.distanceGeodetic(point1,point2,new LinearUnit(METERS),new AngularUnit(AngularUnitId.DEGREES), GeodeticCurveType.GEODESIC);
                        for (int i=0;i<movegraphicsLayer.getGraphics().size();i++)
                        {
                            Graphic graphic=movegraphicsLayer.getGraphics().get(i);
                            if(graphic.getGeometry().getGeometryType()==GeometryType.POLYGON)
                            {
                                Polygon polygon=(Polygon) graphic.getGeometry();

                                Iterable<Point> itpoints= polygon.getParts().getPartsAsPoints();
                                List<Point> points=new ArrayList<Point>();
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                    itpoints.forEach(points::add);
                                }
                                points= GeometryEngine.moveGeodetic(points,result.getDistance(),result.getDistanceUnit(),result.getAzimuth1(),result.getAzimuthUnit(),GeodeticCurveType.GEODESIC);

                                PointCollection pointCollection=new PointCollection(points,mMapView.getSpatialReference());
                                polygon=new Polygon(pointCollection);
                                movegraphicsLayer.getGraphics().get(i).setGeometry(polygon);
                            }
                            if(graphic.getGeometry().getGeometryType()==GeometryType.POLYLINE)
                            {
                                Polyline polyline=(Polyline) graphic.getGeometry();

                                Iterable<Point> itpoints= polyline.getParts().getPartsAsPoints();

                                List<Point> points=new ArrayList<Point>();
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                    itpoints.forEach(points::add);
                                }
                                points= GeometryEngine.moveGeodetic(points,result.getDistance(),result.getDistanceUnit(),result.getAzimuth1(),result.getAzimuthUnit(),GeodeticCurveType.GEODESIC);

                                PointCollection pointCollection=new PointCollection(points,mMapView.getSpatialReference());
                                polyline=new Polyline(pointCollection);
                                movegraphicsLayer.getGraphics().get(i).setGeometry(polyline);
                            }

                        }


                    }
                    return super.onUp(e);
                }
                @Override
                public boolean onSingleTapConfirmed(MotionEvent e) {
                    android.graphics.Point screenPoint = new android.graphics.Point(Math.round(e.getX()), Math.round(e.getY()));
// create a map point from screen point
                    Point mapPoint = mMapView.screenToLocation(screenPoint);
                    //if(offlinemode)
                    mapPoint = getAsPoint(mapPoint);

                    Envelope envelope = new Envelope(mapPoint, 5, 5);
                    if(edit_mode==SaveMode.Edit_Geometry)
                    {
                        if(mMapView.getSketchEditor()==null)
                            mMapView.setSketchEditor(mSketchEditor);
                        try {
                            List<Feature> features_mvpole = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_M_LayerID));
                            if (features_mvpole.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID);
                                GISCode = features_mvpole.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID))).toString();

                                GISTableCode = "MV_POLE";
                                edited_object = new Graphic(features_mvpole.get(0).getGeometry(), features_mvpole.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_plmdsub = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_H_M_LayerID));
                            if (features_plmdsub.size() >= 1) {
                                GISCode = features_plmdsub.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID))).toString();
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID);
                                GISTableCode = "PL_MDSUB";
                                edited_object = new Graphic(features_plmdsub.get(0).getGeometry(), features_plmdsub.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_pdmdsub = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_T_Z_M_LayerID));
                            if (features_pdmdsub.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID);
                                GISCode = features_pdmdsub.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID))).toString();
                                GISTableCode = "PD_MDSUB";
                                edited_object = new Graphic(features_pdmdsub.get(0).getGeometry(), features_pdmdsub.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_lvpole = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.P_H_Z_LayerID));
                            if (features_lvpole.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID);
                                GISCode = features_lvpole.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.P_H_Z_LayerID))).toString();
                                GISTableCode = "LV_POLE";
                                edited_object = new Graphic(features_lvpole.get(0).getGeometry(), features_lvpole.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());

                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_oh_mv = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_M_LayerID));
                            if (features_oh_mv.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID);
                                GISCode = features_oh_mv.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_M_LayerID))).toString();
                                GISTableCode = "Ov_HdMVL";
                                edited_object = new Graphic(features_oh_mv.get(0).getGeometry(), features_oh_mv.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_ug_mv = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_M_LayerID));
                            if (features_ug_mv.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID);
                                GISCode = features_ug_mv.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_M_LayerID))).toString();
                                GISTableCode = "U_GRDMVL";
                                edited_object = new Graphic(features_ug_mv.get(0).getGeometry(), features_ug_mv.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_oh_lv = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_H_Z_LayerID));
                            if (features_oh_lv.size() == 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID);
                                GISCode = features_oh_mv.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_H_Z_LayerID))).toString();
                                GISTableCode = "OVHDLV_L";
                                edited_object = new Graphic(features_oh_lv.get(0).getGeometry(), features_oh_lv.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                            List<Feature> features_ug_lv = get_element_from_geometry(getApplicationContext(), envelope, mMapView.getSpatialReference(), getResources().getInteger(R.integer.F_Z_Z_LayerID));
                            if (features_ug_lv.size() >= 1) {
                                layer_id = getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID);
                                GISCode = features_oh_mv.get(0).getAttributes().get(GetObjectId(getApplicationContext().getResources().getInteger(R.integer.F_Z_Z_LayerID))).toString();
                                GISTableCode = "UGRD_LV_L";
                                edited_object = new Graphic(features_ug_lv.get(0).getGeometry(), features_ug_lv.get(0).getAttributes());
                                mSketchEditor.start(edited_object.getGeometry());
                                edit_mode = SaveMode.Edit_Geometry;
                                fab_save.setVisibility(View.VISIBLE);
                                fab_delete.setVisibility(View.VISIBLE);
                                fab_edit.setVisibility(View.VISIBLE);
                                fab_redo.setVisibility(View.VISIBLE);
                                fab_undo.setVisibility(View.VISIBLE);
                                return super.onSingleTapConfirmed(e);
                            }
                        }
                        catch (Exception ex)
                        {
                            int z=0;
                        }
                        return super.onSingleTapConfirmed(e);
                    }
                    else {



                        tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                        StaticUtilities.tajhizeBazdidList.clear();
                        if (StaticUtilities.offlinemode)
                            n = 9;
                        else
                            n = 9;
                        get_element_in_currentlocation(getApplicationContext(), envelope, mMapView.getSpatialReference(), n, true);
                        return super.onSingleTapConfirmed(e);
                    }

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
    public  void Show_Error_Update()
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(R.string.app_name);
        builder.setIcon(R.mipmap.ic_launcher);
        builder.setMessage("خطا در بروز رسانی تجهیزات")
                .setCancelable(false)
                .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
    public  void Delete_Feature(String GISTableCode,String GISCode,int noe_tajhiz,Geometry geometry,boolean ShowResultMessage)
    {
        JsonObject jsonObject=new JsonObject();
        jsonObject.addProperty("Token", StaticUtilities.GisToken);
        String  uniqueID = UUID.randomUUID().toString();
        jsonObject.addProperty("GISTableCode", GISTableCode);
        jsonObject.addProperty("GISCode", GISCode);
        jsonObject.addProperty("TemporaryCode", "");
        jsonObject.addProperty("RequestCode", uniqueID);
        jsonObject.addProperty("ActionType", 0);
        jsonObject.addProperty("EPSG", 4326);
        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
        jsonObject.addProperty("Geometry","");
        Date date=new Date();

        String strDate=String.valueOf( date.getYear())+"-"+String.valueOf(date.getMonth())+"-"+String.valueOf(date.getDay());
        ShamsiCalender shamsiCalender=new ShamsiCalender();
        jsonObject.addProperty("Properties","");
        jsonObject.addProperty("Updatedate",date.toLocaleString()   );
        jsonObject.addProperty("UpdateBy","pmuser");
        Get_Result_Update(jsonObject,noe_tajhiz,uniqueID,0,geometry,GISCode,ShowResultMessage);
 /*   GisAPIService mAPIService;
    mAPIService = GisApiUtils.getAPIService();
    try {
        mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                if (response.isSuccessful()) {
                    JsonObject result = response.body();


                    try {

                        int z=0;

                    }

                    catch (Exception ex)
                    {
                        int x=0;
                    }
                    //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                }
                else
                    Show_Error_Update();
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {

                int x = 0;
                Show_Error_Update();
            }


        });
    }
    catch (Exception ex)
    {
        int z=0;
    }*/
    }
    public  void Update_FeatureGeometry(String GISTableCode,String GISCode,int noe_tajhiz,Geometry geometry,Geometry pregeometry,boolean ShowresultMessage )
    {
        JsonObject jsonObject=new JsonObject();
        jsonObject.addProperty("Token", StaticUtilities.GisToken);
        String  uniqueID = UUID.randomUUID().toString();
        jsonObject.addProperty("GISTableCode", GISTableCode);
        jsonObject.addProperty("GISCode", GISCode);
        jsonObject.addProperty("TemporaryCode", "");
        jsonObject.addProperty("RequestCode", uniqueID);
        jsonObject.addProperty("ActionType", 2);
        jsonObject.addProperty("EPSG", 4326);
        jsonObject.addProperty("ZoneID", StaticUtilities.user.getOmoor());
        jsonObject.addProperty("Geometry",geometry.toJson());
        Date date=new Date();

        String strDate=String.valueOf( date.getYear())+"-"+String.valueOf(date.getMonth())+"-"+String.valueOf(date.getDay());
        ShamsiCalender shamsiCalender=new ShamsiCalender();
        jsonObject.addProperty("Properties","");
        jsonObject.addProperty("Updatedate",date.toLocaleString()   );
        jsonObject.addProperty("UpdateBy","pmuser");
        Get_Result_Update(jsonObject,noe_tajhiz,uniqueID,2,geometry,GISCode,ShowresultMessage);
        Get_Result_Update(null,noe_tajhiz,uniqueID,0,pregeometry,GISCode,false);
     /*   GisAPIService mAPIService;
        mAPIService = GisApiUtils.getAPIService();
        try {
            mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                @Override
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                    if (response.isSuccessful()) {
                        JsonObject result = response.body();


                        try {

                            int z=0;

                        }

                        catch (Exception ex)
                        {
                            int x=0;
                        }
                        //show dialog
//                                                                Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                    }
                    else
                        Show_Error_Update();
                }

                @Override
                public void onFailure(Call<JsonObject> call, Throwable t) {

                    int x = 0;
                    Show_Error_Update();
                }


            });
        }
        catch (Exception ex)
        {
            int z=0;
        }*/
    }
    public void Get_Result_Update(JsonObject jsonObject, int noe_tajhiz,String code_darkhast,int noe_darkhast,Geometry geometry,String Code_Tajhiz,boolean Show_ResultMessage)
    {

        Date date = new Date();
        String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
        DatabaseHandler handler= new DatabaseHandler(getApplicationContext());
        if(jsonObject==null)
            handler.ExecuteSql( "INSERT INTO Tbl_Darkhaste_Berozresani (Shomare_Darkhast,Noe_Darkhast,Noe_Tajhiz,Tarikh,Saat,Geometry,Code_Tajhiz,jsonobject,flag_enteghal)VALUES('"+code_darkhast+"',"+String.valueOf(noe_darkhast)+","+noe_tajhiz+",'"+new ShamsiCalender().getCurrentShamsidate() +"','"+time+"','"+geometry.toJson()+"','"+Code_Tajhiz+"','0',2)");
        else
            handler.ExecuteSql( "INSERT INTO Tbl_Darkhaste_Berozresani (Shomare_Darkhast,Noe_Darkhast,Noe_Tajhiz,Tarikh,Saat,Geometry,Code_Tajhiz,jsonobject,flag_enteghal)VALUES('"+code_darkhast+"',"+String.valueOf(noe_darkhast)+","+noe_tajhiz+",'"+new ShamsiCalender().getCurrentShamsidate() +"','"+time+"','"+geometry.toJson()+"','"+Code_Tajhiz+"','"+jsonObject+"',0)");
        if(jsonObject!=null)
            tajhizeGisList.add(new TajhizeGis(code_darkhast,noe_darkhast,noe_tajhiz,new ShamsiCalender().getCurrentShamsidate(),time,geometry,Code_Tajhiz,jsonObject.toString()));
        else
            tajhizeGisList.add(new TajhizeGis(code_darkhast,noe_darkhast,noe_tajhiz,new ShamsiCalender().getCurrentShamsidate(),time,geometry,Code_Tajhiz,"0"));
        add_graphic_toeditedlayer(geometry,noe_darkhast,noe_tajhiz);
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setMessage("درخواست  بروز رسانی تجهیزات به شماره پیگیری " + "  " + code_darkhast + " ثبت شد ")
                .setCancelable(false)
                .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }

                });
        AlertDialog alert = builder.create();
        if(Show_ResultMessage)
            alert.show();
   /*    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
       builder.setTitle(R.string.app_name);
       builder.setIcon(R.mipmap.ic_launcher);
      boolean result= jsonObject.get("ResultState").getAsBoolean();
      if(result==false)
      {
          //خطا در بروز رسانی
          String message=jsonObject.get("ResultMessage").getAsString();
          builder.setMessage("خطا در بروز رسانی تجهیزات"+"  "+message)
                  .setCancelable(false)
                  .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                      public void onClick(DialogInterface dialog, int id) {
                          dialog.cancel();
                      }
                  });
          AlertDialog alert = builder.create();
          alert.show();
      }
      else
      {
          try {
              JsonPrimitive jsonArray = jsonObject.getAsJsonPrimitive("Data");
              String giscode = jsonArray.getAsString();
              Graphic graphic=new Graphic();
              handler.ExecuteSql( "insert into tbl_deleted values('INSERT INTO [dbo].[Tbl_Darkhaste_Berozresani] ([Shomare_Darkhast],[Noe_Darkhast],[Noe_Tajhiz],[Tarikh],[Saat],[Geometry],[Code_Tajhiz],[Code_Omoor])VALUES(''"+code_darkhast+"'',"+String.valueOf(noe_darkhast)+","+noe_tajhiz+",''"+new ShamsiCalender().getCurrentShamsidate() +"'',''"+time+"'',''"+geometry.toJson()+"'',''"+Code_Tajhiz+"'',"+StaticUtilities.user.getOmoor()+")')");
              builder.setMessage("درخواست  بروز رسانی تجهیزات به شماره پیگیری " + "  " + code_darkhast + " ثبت شد ")
                      .setCancelable(false)
                      .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                          public void onClick(DialogInterface dialog, int id) {
                              dialog.cancel();
                          }

                      });
              AlertDialog alert = builder.create();
              if(Show_ResultMessage)
                alert.show();

          }
          catch (Exception ex)
          {
              int z=0;
          }
      }*/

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



    public static void selectSpinnerItemByValue(Spinner spnr, String value) {
        for (int position = 0; position < spnr.getCount(); position++) {
            if(spnr.getItemAtPosition(position).toString().equals( value)) {
                spnr.setSelection(position);
                return;
            }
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
    enum EditState {
        Select,
        NotReady, // Geodatabase has not yet been generated
        Editing, // A feature is in the process of being moved
        Ready // The geodatabase is ready for synchronization or further edits
    }

}


