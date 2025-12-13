package com.tba.pmbargiri;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Resources;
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
import com.esri.arcgisruntime.geoanalysis.LocationDistanceMeasurement;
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
import com.esri.arcgisruntime.ogc.wmts.WmtsLayerInfo;
import com.esri.arcgisruntime.ogc.wmts.WmtsService;
import com.esri.arcgisruntime.symbology.PictureMarkerSymbol;
import com.esri.arcgisruntime.symbology.SimpleMarkerSymbol;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.provider.Settings;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.Toast;


import com.google.android.material.navigation.NavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import static com.google.android.gms.location.LocationServices.getSettingsClient;


public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_COARSE_LOCATION = 1;
    private static final int REQUEST_CODE_CHECK_SETTINGS =0 ;


    protected class ReadWeatherInfo extends AsyncTask<Void, Void, JSONObject>
    {
        public  Feeder feeder;
        @Override
        protected JSONObject doInBackground(Void... params) {
            List<Feeder> feeders = new ViewData(getApplicationContext()).List_Feeder_Not_WeatherData();


            String str = "http://api.weatherapi.com/v1/history.json?key=f0f4ae13ee8948648c1120247231505&q="+feeder.getX()+","+feeder.getY()+"&dt="+feeder.getTarikhsaat()+"";
            URLConnection urlConn = null;
            BufferedReader bufferedReader = null;
            try {
                URL url = new URL(str);
                urlConn = url.openConnection();
                bufferedReader = new BufferedReader(new InputStreamReader(urlConn.getInputStream()));

                StringBuffer stringBuffer = new StringBuffer();
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    stringBuffer.append(line);
                }

                return new JSONObject(stringBuffer.toString());
            } catch (Exception ex) {
                Log.e("App", "yourDataTask", ex);
                return null;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

        }

        @Override
        protected void onPostExecute(JSONObject response)
        {
            if(response != null)
            {
                try {

                    JSONArray jsonhours= response.getJSONObject("forecast").getJSONArray("forecastday").getJSONObject(0).getJSONArray("hour");
                    for(int i=0;i<jsonhours.length();i++)
                    {
                        String hour= jsonhours.getJSONObject(i).get("hour").toString();
                        if(hour.substring(0,2).equals(feeder.getSaat().substring(0,2))) {
                            String temp = jsonhours.getJSONObject(i).get("temp_c").toString();
                            String humidity = jsonhours.getJSONObject(i).get("humidity").toString();
                            String feelslike_c = jsonhours.getJSONObject(i).get("feelslike_c").toString();
                            feeder.setDama(Float.parseFloat(temp));
                            feeder.setDama_ehsasi(Float.parseFloat(feelslike_c));
                            feeder.setRotobat(Float.parseFloat(humidity));
                            feeder.Edit_WeatherInfo(getApplicationContext());
                            i=jsonhours.length();
                        }


                    }
                } catch (JSONException ex) {
                    Log.e("App", "Failure", ex);
                }
            }
        }



    }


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
    private LocationDistanceMeasurement distanceMeasurement;
    private final String[] reqPermissions = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission
            .ACCESS_COARSE_LOCATION};
    Criteria criteria = null;

    String localquery = "";
    String deleted = "";
    int cnt = 0;
    private int mInterval = 60000;
    Toolbar mToolbar;
    public DrawerLayout drawerLayout;
    public ActionBarDrawerToggle actionBarDrawerToggle;
    CompoundButton menu_search_place, menu_open_form, menu_bazdid_moredi;
    Switch sw_online=null;
    Runnable mStatusChecker = new Runnable() {
        @Override
        public void run() {
            try {
      /*          if(StaticUtilities.base_url.contains("10.150.129.33"))
                {
                    List<Feeder> feeders = new ViewData(getApplicationContext()).List_Feeder_Not_WeatherData();
                    if (feeders.size() > 0) {
                        for (int i = 0; i < feeders.size(); i++) {
                            if (!feeders.get(i).getX().equals("-1"))
                            {
                                ReadWeatherInfo readWeatherInfo = new ReadWeatherInfo();
                                readWeatherInfo.feeder = feeders.get(i);

                                readWeatherInfo.execute();
                            }
                        }
                    }
                }*/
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

    private void Send_Data_ToServer() {
        ViewData viewData = new ViewData(getApplicationContext());

        if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {

            List<Feeder> feeders = viewData.List_Feeder_Not_Sended();
            deleted = viewData.List_DeletedQuery();
            // localquery = "BEGIN TRANSACTION;";
            localquery = "";
            cnt = 0;
            APIService mAPIService;
            mAPIService = ApiUtils.getAPIService();

            for (Feeder feeder : feeders) {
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
                        if (feeder.getFlag_enteghal() <= 0) {
                            query += " declare @pk_id int=0 set @pk_id= (select top 1 id_fider from TBL_Bargiri_Fider_Post where Code_Post="+feeder.getCode_pt()+" and Code_Fider="+feeder.getCode_feeder()+"  ) if   @pk_id is null  begin INSERT INTO TBL_Bargiri_Fider_Post(Code_Post, Code_Fider, Name_fider, No, Tedad_Madar, Ghodrat_Kilid, Amparj_Fiuz_Mansobe_R, Amparj_Fiuz_Mansobe_S, Amparj_Fiuz_Mansobe_T,SathMaghta1,Noe_Kabl1,SathMaghta2,Noe_Kabl2,SathMaghta3,Noe_Kabl3,SathMaghta4,Noe_Kabl4) VALUES   (" + feeder.getCode_pt() + ", " + feeder.getCode_feeder() + ", '" + feeder.getName_feeder() + "', " + feeder.getNoe_fider()+ ", " + feeder.getTedade_madar() + ", " + feeder.getGhodrate_kilid() + ", " + feeder.getAm_f_m_r() + "," + feeder.getAm_f_m_s()+"," + feeder.getAm_f_m_t()+",'"+feeder.getSathe_maghta1()+"','"+feeder.getNoe_kabl1()+"','"+feeder.getSathe_maghta2()+"','"+feeder.getNoe_kabl2()+"','"+feeder.getSathe_maghta3()+"','"+feeder.getNoe_kabl3()+"','"+feeder.getSathe_maghta4()+"','"+feeder.getNoe_kabl4()+"' ) set @pk_id = @@IDENTITY end else begin update  TBL_Bargiri_Fider_Post set  Name_fider='"+feeder.getName_feeder()+"',  Tedad_Madar="+feeder.getTedade_madar()    +", Ghodrat_Kilid="+feeder.getGhodrate_kilid()+",  Amparj_Fiuz_Mansobe_R="+feeder.getAm_f_m_r()+", Amparj_Fiuz_Mansobe_S="+feeder.getAm_f_m_s()+", Amparj_Fiuz_Mansobe_T="+feeder.getAm_f_m_t()+",SathMaghta1='"+feeder.getSathe_maghta1()+"',Noe_Kabl1='"+feeder.getNoe_kabl1()+"',SathMaghta2='"+feeder.getSathe_maghta2()+"',Noe_Kabl2='"+feeder.getNoe_kabl2()+"',SathMaghta3='"+feeder.getSathe_maghta3()+"',Noe_Kabl3='"+feeder.getNoe_kabl3()+"',SathMaghta4='"+feeder.getSathe_maghta4()+"',Noe_Kabl4='"+feeder.getNoe_kabl4()+"' where   id_fider=@pk_id  end "+
                                    " INSERT INTO TBL_Bargiri(Code_ZamanBandi, id_fider, Tarikh_Bargiri, Saat_Bargiri, Code_EkipBargiri, Amparj_FazNol_R, Amparj_FazNol_S, Amparj_FazNol_T, Amparj_FazNol_N, Voltaj_Faz_R, Voltaj_Faz_S, Voltaj_Faz_T,Voltaj_Khat_RS,Voltaj_Khat_ST,Voltaj_Khat_TR,x,y,ertefa,dama,dama_ehsasi,rotobat,roz,tarikh_miladi) VALUES   ("+ String.valueOf( StaticUtilities.user.getCode_zamanbandi())+",@pk_id,  '" + feeder.getTarikh() + "', '" + feeder.getSaat() + "', " + StaticUtilities.user.code_ekip + ", " + feeder.getAm_f_r()+","+feeder.getAm_f_s()+","+feeder.getAm_f_t()+"," + feeder.getAm_f_n()+","+feeder.getV_f_r()+","+feeder.getV_f_s()+","+feeder.getV_f_t()+","+feeder.getV_l_r()+","+feeder.getV_l_s()+","+feeder.getV_l_t()+",'"+feeder.getX()+"','"+feeder.getY()+"',"+String.valueOf(feeder.getErtefa())+","+String.valueOf(feeder.getDama())+","+String.valueOf(feeder.getDama_ehsasi())+","+String.valueOf(feeder.getRotobat())+",1,'"+feeder.getTarikhsaat()+"' ) set @pk_id = @@IDENTITY";
                            localquery += " update TBL_Bargiri_Fider_Post set flag_Enteghal= xyz where Code_Post="+feeder.getCode_pt()+" and Code_Fider="+feeder.getCode_feeder();
                        } else {

                            query += "declare @pk_id int=" + feeder.getFlag_enteghal();
                            query += " update  TBL_Bargiri_Fider_Post set  Name_fider='"+feeder.getName_feeder()+"',  Tedad_Madar="+feeder.getTedade_madar()    +", Ghodrat_Kilid="+feeder.getGhodrate_kilid()+",  Amparj_Fiuz_Mansobe_R="+feeder.getAm_f_m_r()+", Amparj_Fiuz_Mansobe_S="+feeder.getAm_f_m_s()+", Amparj_Fiuz_Mansobe_T="+feeder.getAm_f_m_t()+",SathMaghta1='"+feeder.getSathe_maghta1()+"',Noe_Kabl1='"+feeder.getNoe_kabl1()+"',SathMaghta2='"+feeder.getSathe_maghta2()+"',Noe_Kabl2='"+feeder.getNoe_kabl2()+"',SathMaghta3='"+feeder.getSathe_maghta3()+"',Noe_Kabl3='"+feeder.getNoe_kabl3()+"',SathMaghta4='"+feeder.getSathe_maghta4()+"',Noe_Kabl4='"+feeder.getNoe_kabl4()+"' where   Code_Post="+feeder.getCode_pt()+" and Code_Fider="+feeder.getCode_feeder()   ;
                            query+=" update   TBL_Bargiri  set Tarikh_Bargiri='"+feeder.getTarikh()+"', Saat_Bargiri='"+feeder.getSaat()+"',  Amparj_FazNol_R="+feeder.getAm_f_r()+", Amparj_FazNol_S="+feeder.getAm_f_s()+", Amparj_FazNol_T="+feeder.getAm_f_t()+", Amparj_FazNol_N="+feeder.getAm_f_n()+", Voltaj_Faz_R="+feeder.getV_l_r()+", Voltaj_Faz_S="+feeder.getV_l_s()+", Voltaj_Faz_T="+feeder.getV_f_t()+",Voltaj_Khat_RS="+feeder.getV_l_r()+",Voltaj_Khat_ST="+feeder.getV_l_s()+",Voltaj_Khat_TR="+feeder.getV_l_t()+" where Code_bargiri= @pk_id ";
                            localquery += " update TBL_Bargiri_Fider_Post set edited= 0 where Code_Post="+feeder.getCode_pt()+" and Code_Fider="+feeder.getCode_feeder();

                        }

                        List<MultipartBody.Part> bodys = new ArrayList<MultipartBody.Part>();
                        query += " commit\n" +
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
                                    int flag_enteghal = Integer.parseInt(response.body());

                                    //localquery = String.format(localquery, flag_enteghal);
                                    String tempquery = local_query.replaceAll("xyz", String.valueOf(flag_enteghal));

                                    //localquery= localquery.replaceAll("xyz",String.valueOf(flag_enteghal));
                                    viewData.executesql(tempquery);


                                    //showResponse(response.body().toString());
                                    //Log.i(TAG, "post submitted to API." + response.body().toString());
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                int z=0;

                            }


                        });
                    } catch (Exception ex) {
                        int z = 0;
                    }

                }
            }

            if (deleted != "0" && feeders.size() == 0) {


                mAPIService.HazfeIradat(deleted).enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {

                        if (response.isSuccessful()) {
                            String res = response.body();
                            if (res != "-1")
                                viewData.executesql("delete from tbl_deleted;");
                        }
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {

                    }


                });
            }
        }
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (REQUEST_CODE_CHECK_SETTINGS == requestCode) {
            if(Activity.RESULT_OK == resultCode){
                //user clicked OK, you can startUpdatingLocation(...);

            }else{
                //user clicked cancel: informUserImportanceOfLocationAndPresentRequestAgain();
            }
        }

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
    protected void enableLocationSettings() {
        try {
            LocationRequest locationRequest = LocationRequest.create()
                    .setInterval(10 * 1000)
                    .setFastestInterval(2 * 1000)
                    .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

            LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                    .addLocationRequest(locationRequest);

            LocationServices
                    .getSettingsClient(getApplicationContext())
                    .checkLocationSettings(builder.build())
                    .addOnSuccessListener(this, (LocationSettingsResponse response) -> {
                        // startUpdatingLocation(...);
                    })
                    .addOnFailureListener(this, ex -> {
                        if (ex instanceof ResolvableApiException) {
                            // Location settings are NOT satisfied,  but this can be fixed  by showing the user a dialog.
                            try {
                                // Show the dialog by calling startResolutionForResult(),  and check the result in onActivityResult().
                                ResolvableApiException resolvable = (ResolvableApiException) ex;
                                resolvable.startResolutionForResult(MainActivity.this, REQUEST_CODE_CHECK_SETTINGS);
                            } catch (IntentSender.SendIntentException sendEx) {
                                // Ignore the error.
                            }
                        }
                    });
        }
        catch ( Exception ex)
        {
            int z=0;
        }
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
                    if (location != null) {
                        Point mapPoint = getAsPoint(location);
                        StaticUtilities.location_x = String.valueOf(location.getLatitude());
                        StaticUtilities.location_y = String.valueOf(location.getLongitude());
                        StaticUtilities.location_h = String.valueOf(location.getAltitude());
                    } else {
                        StaticUtilities.location_x = "-1";
                        StaticUtilities.location_y = "-1";
                    }

                }
                //if (StaticUtilities.user.getFaselemojaz() > 0)
                {
                    if (new ViewData(getApplicationContext()).Get_Count_Feeder_Post_BargiriNashode(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz()) > 0) {
                        Point startPoint = null;
                        Feature feature = StaticUtilities.tajhizeBazdidList.get(0).getFeature();
                        if (feature.getGeometry().getGeometryType() == GeometryType.POINT)
                            startPoint = (Point) feature.getGeometry();
                        else if (feature.getGeometry().getGeometryType() == GeometryType.POLYGON) {
                            Polygon points1 = (Polygon) feature.getGeometry();
                            startPoint = points1.getParts().get(0).getPoint(0);
                        } else {
                            Multipoint points1 = (Multipoint) feature.getGeometry();
                            startPoint = points1.getPoints().get(0);
                        }
                        startPoint = getAsPoint2(startPoint);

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
                        if (locationManager.isProviderEnabled(provider)) {
                            Location userLocation = locationManager.getLastKnownLocation(provider);
                            if (userLocation == null) {
                                StaticUtilities.location_x = "-1";
                                StaticUtilities.location_y = "-1";

                            } else {
                                Location featureLocation = new Location(provider);
                                featureLocation.setLongitude(startPoint.getX());
                                featureLocation.setLatitude(startPoint.getY());
                                StaticUtilities.location_x = String.valueOf(location.getLatitude());
                                StaticUtilities.location_y = String.valueOf(location.getLongitude());
                                StaticUtilities.location_h = String.valueOf(userLocation.getAltitude());

/*                                float dist = userLocation.distanceTo(featureLocation);
                                //dist = 1;

                                if (dist > StaticUtilities.user.getFaselemojaz()) {
                                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                                    builder.setTitle(R.string.app_name);
                                    builder.setIcon(R.mipmap.ic_launcher);
                                    builder.setMessage("امکان ثبت ایراد در این فاصله وجود ندارد.حد اکثر فاصله مجاز شما در این زمان بندی " + String.valueOf(StaticUtilities.user.getFaselemojaz()) + "متر می باشد. ")
                                            .setCancelable(false)
                                            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int id) {
                                                    dialog.cancel();
                                                    return;
                                                }
                                            })
                                    ;
                                    AlertDialog alert = builder.create();
                                    alert.show();
                                    return;
                                }*/

                            }
                        } else {
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle(R.string.app_name);
                            builder.setIcon(R.mipmap.ic_launcher);
                            builder.setMessage("از روشن بودن مکان یاب دستگاه مطمئن شوید.")
                                    .setCancelable(false)
                                    .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                            Intent intent = new Intent(
                                                    Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                                            startActivity(intent);
                                            return;
                                        }
                                    })
                            ;
                            AlertDialog alert = builder.create();
                            alert.show();
                            return;

                        }
                    }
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
                dialog_selecttajhiz.setContentView(R.layout.tajhizebazdid_item_bargiri);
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




        if (id == R.id.menu_bazdidnashode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();

            get_element_by_mapcode(this.getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_H_M_LayerID),new ViewData(getApplicationContext()).Bargiri_Nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)),Color.RED);
            get_element_by_mapcode(this.getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Bargiri_Nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)),Color.RED);
            return true;
        }
        if (id == R.id.menu_bazdidshode) {
            graphicsLayer.getGraphics().clear();
            mMapSr = mMapView.getSpatialReference();
            get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_H_M_LayerID),new ViewData(getApplicationContext()).Bargiri_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)),Color.GREEN);
            get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Bargiri_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)),Color.GREEN);

            return true;


        }






        if (id == R.id.menu_search_place) {
            menu_search_place.setChecked(!menu_bazdid_moredi.isChecked());

            in_serach_mode = menu_bazdid_moredi.isChecked();

            //showEditTemplatePicker();
            //createofflinedatabase createdatabase=new createofflinedatabase(mMapView);
            // createdatabase.downloadData("http://192.168.1.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            //createdatabase.downloadData("http://10.0.2.2:6080/arcgis/rest/services/MyMapService/FeatureServer");
            return true;
        }




        return true;
    }

    Point currentLocation = null;

    private void makeUseOfNewLocation(Location location) {
        try {

            mMapSr = mMapView.getSpatialReference();
            float dist = 0;
            if (prelocation != null) {
                dist = location.distanceTo(prelocation);
            }


            if (mMapSr != null) {
                Point mapPoint = getAsPoint(location);
                currentLocation = mapPoint;

                Point maploc;

                Unit mapUnit = mMapSr.getUnit();
                double x = location.getLongitude();
                double y = location.getLatitude();
                double x1, y1;
                StaticUtilities.location_x = String.valueOf(mapPoint.getX());
                StaticUtilities.location_y = String.valueOf(mapPoint.getY());
                StaticUtilities.location_h =String.valueOf( location.getAltitude());

                //SimpleMarkerSymbol simpleMarkerSymbol = new SimpleMarkerSymbol(Color.RED, 30, SimpleMarkerSymbol.STYLE.CIRCLE);
                Resources res = getResources();
                Drawable drawable = res.getDrawable(R.drawable.location);
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                PictureMarkerSymbol pictureMarkerSymbol = new PictureMarkerSymbol(bitmapDrawable);
                Graphic graphic = new Graphic(mapPoint, pictureMarkerSymbol);
                graphicsLayer_location.getGraphics().clear();
                graphicsLayer_location.getGraphics().add(graphic);
                if (!mMapView.getGraphicsOverlays().contains(graphicsLayer_location))
                    mMapView.getGraphicsOverlays().add(graphicsLayer_location);
                mMapView.setViewpoint(new Viewpoint(mapPoint, 1000));
                //mMapView.centerAndZoom(x, y, (float) 0.01);
                try {
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    mapPoint = getAsPoint(mapPoint);
                    Envelope envelope = new Envelope(mapPoint, telorence, telorence);

                    Envelope envelope2 = new Envelope(mapPoint, 50, 50);
                    tajhizeBazdids = new ArrayList<TajhizeBazdid>();
                    StaticUtilities.tajhizeBazdidList.clear();
                    {
                        if (open_form) {
                            if (Math.abs(prelocation.distanceTo(location)) > 5) {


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


        return (Point) GeometryEngine.project(point, SpatialReference.create(3857));
    }

    private Point getAsPoint2(Point point) {


        return (Point) GeometryEngine.project(point, SpatialReference.create(4326));
    }
    //10861736062
    //4000,000,0000
    //1402/04/14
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
                        if(i==0)
                            mMapView.getMap().getOperationalLayers().get(i).setOpacity(0.01f);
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
            featureLayers[4].addDoneLoadingListener(() -> {
                String stats= featureLayers[4].getLoadStatus().toString();




                if (featureLayers[4].getLoadStatus() == LoadStatus.LOADED) {

                    mMapView.setViewpoint(new Viewpoint(featureLayers[4].getFullExtent()));
                }
                else
                {
                    try {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle(" خطا")
                                .setMessage(featureLayers[1].getLoadError().getMessage())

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
    int n = 6;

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
    ViewData viewData;
    @RequiresApi(api = Build.VERSION_CODES.P)
    private void get_element_in_currentlocation(final Context context, final Envelope env_v, SpatialReference sr, final int last, final boolean select) {
        try {
            if (last<0 )
                return;
            if(last>0   && last!=getApplicationContext().getResources().getInteger(R.integer.P_T_H_M_LayerID)  && last!=getApplicationContext().getResources().getInteger(R.integer.P_T_Z_M_LayerID)) {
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

    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final int color) {
        QueryParameters query = new QueryParameters();

        query.setOutSpatialReference(sr);
        if(!StaticUtilities.offlinemode)
            where=viewData.LayerFieldName_By_LayerId(layerid)+where;
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        //query.setMaxFeatures(100000);
        ListenableFuture<FeatureQueryResult> future;
        if (StaticUtilities.offlinemode) {
            query.setGeometry(localFeatureTables[0].getExtent());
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
                PointCollection points = new PointCollection(sr);
                while (resultIterator.hasNext()) {
                    // get the extent of the first feature in the result to zoom to
                    Feature feature = resultIterator.next();
                    Geometry geometry = feature.getGeometry();
                    Object m= feature.getAttributes().get("T_MapID");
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

                    SimpleMarkerSymbol buoyMarker = new SimpleMarkerSymbol(SimpleMarkerSymbol.Style.CROSS, color, 20);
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

    private void get_element_by_mapcode(final Context context, SpatialReference sr, int layerid, String where, final GraphicsOverlay graphicLayer, final PictureMarkerSymbol simpleMarkerSymbol, final boolean zoom) {

        QueryParameters query = new QueryParameters();
        query.setOutSpatialReference(sr);
        query.setWhereClause(where);

        query.setReturnGeometry(true);
        //For now, max number of returned features is 10.
        query.setMaxFeatures(10000);
        ListenableFuture<FeatureQueryResult> future;
        if (StaticUtilities.offlinemode) {
            query.setGeometry(localFeatureTables[layerid].getExtent());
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
                StaticUtilities.location_h = String.valueOf(location.getAltitude());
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
            setContentView(R.layout.activity_main_bargiri);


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
                @RequiresApi(api = Build.VERSION_CODES.P)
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

                @Override
                public void onLongPress(MotionEvent e) {
                    //Feature feature= featureLayers[2].getFeatureTable().createFeature();
                    //android.graphics.Point screenPoint = new android.graphics.Point(Math.round(e.getX()), Math.round(e.getY()));
// create a map point from screen point
                    //Point mapPoint = mMapView.screenToLocation(screenPoint);
                    //if(offlinemode)
                    // mapPoint=getAsPoint(mapPoint);
                    //feature.setGeometry(mapPoint);

                    //if(featureLayers[2].getFeatureTable().canAdd()==true)

                    //featureLayers[2].getFeatureTable().addFeatureAsync(feature).addDoneListener(new );

                    super.onLongPress(e);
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

}



