package com.tba.pmnezarat;

import android.content.Context;

/**
 * Created by This on 12/26/2015.
 */
public class KalaIrad {
    private String name_kala;
    private String fehrest_baha;
    private String code_kala;
    private String code_iradetajhiz;
    private String code_rizirad;
    private float tedad;
    private  String Table_Name="DS_kharabikala";
    public  boolean Add(Context context) {
        try {
            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            Object Data[] = {code_kala, code_iradetajhiz, getTedad()};
            String Fields[] = {"co_ka", "kharabiid", "tedad"};
            databaseHandler.insert(Table_Name, Fields, Data);
            String flag_enteghal=   databaseHandler.Get_Scalervalue("select tbl_bazdid_shode.flag_enteghal from tbl_bazdid_shode where tbl_bazdid_shode.pk_id="+code_iradetajhiz);
            if(!flag_enteghal.equals("0")) {
                String flag_tamirat = databaseHandler.Get_Scalervalue("select tbl_bazdid_shode.Flag_NezareatBarBazdid from tbl_bazdid_shode where tbl_bazdid_shode.pk_id=" + code_iradetajhiz);


                int id = databaseHandler.getMaxValue("tbl_deleted", "id");
                if (flag_tamirat.equals("1"))
                    databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION  insert into DS_KharabiKala (KharabiID,CO_KA,no_amaliat,Tedad,Tedad_Bazdid,Tedad_Bahrebardar,Tedad_Mojri,Tedad_Nazer_Bazdid,Tedad_Nazer_Tamir) values (" + flag_enteghal + ",''" + code_kala + "'',1," + String.valueOf(getTedad()) + ",0,0," + String.valueOf(getTedad()) + "," + String.valueOf(getTedad()) + "," + String.valueOf(getTedad()) + ")  COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
                else
                    databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION  insert into DS_KharabiKala (KharabiID,CO_KA,no_amaliat,Tedad,Tedad_Bazdid,Tedad_Bahrebardar,Tedad_Mojri,Tedad_Nazer_Bazdid,Tedad_Nazer_Tamir) values (" + flag_enteghal + ",''" + code_kala + "'',1," + String.valueOf(getTedad()) + ",0,0,0,0," + String.valueOf(getTedad()) + ")  COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            }
            return true;
        }

        catch(Exception ex)
        {

            return  false;
        }
    }
    public  boolean Add(Context context,int ellat) {
        try {
            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            Object Data[] = {code_kala, code_iradetajhiz, getTedad(), ellat};
            String Fields[] = {"co_ka", "kharabiid", "tedad", "ID_ElaatHazf"};
            databaseHandler.insert("DS_kharabikala_hazfshode", Fields, Data);
            String flag_tamirat=   databaseHandler.Get_Scalervalue("select tbl_user.Flag_Tamirat from tbl_user inner join tbl_bazdid_shode on tbl_user.projectid=tbl_bazdid_shode.projectid where tbl_bazdid_shode.pk_id="+code_iradetajhiz);
            if(flag_tamirat=="0" || flag_tamirat=="1" || flag_tamirat=="2")
                flag_tamirat="2";
            else if (flag_tamirat=="3" || flag_tamirat=="4" )
                flag_tamirat="4";
            int id = databaseHandler.getMaxValue("tbl_deleted", "id");
            databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION insert into    DS_KharabiKala_Temp (KharabiID, CO_KA, Tedad, Tozihat_N,ID_ElaatHazf,FlagTamirat) values ("+code_iradetajhiz+",''"+ code_kala + "''," + String.valueOf(getTedad()) + ",'' '',"+ String.valueOf(ellat) +","+flag_tamirat+")  COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            return true;
        }
        catch(Exception ex)
        {

            return  false;
        }
    }
    public  boolean Delete(Context context,int Ellat) {
        Add(context,Ellat);
        String Data[] = {code_kala, code_iradetajhiz};
        String Fields[] = {"co_ka", "kharabiid"};
        new DatabaseHandler(context).delete(Table_Name, Fields, Data);

        return true;

        //return true;
    }
    public  boolean Delete(Context context) {
        String Data[] = {code_kala, code_iradetajhiz};
        String Fields[] = {"co_ka", "kharabiid"};
        new DatabaseHandler(context).delete(Table_Name, Fields, Data);

        return true;
    }
    public  KalaIrad()
    {}
    public KalaIrad(String name_kala,String fehrest_baha,String code_kala,String code_iradetajhiz,float tedad)
    {
        this.name_kala=name_kala;
        this.fehrest_baha=fehrest_baha;
        this.code_kala=code_kala;
        this.code_iradetajhiz =code_iradetajhiz;
        this.code_rizirad=code_rizirad;
        this.setTedad(tedad);
    }
    public  String getName_kala()
    {
        return  name_kala;
    }
    public String getFehrest_baha()
    {return  fehrest_baha;}
    public String getCode_kala()
    {return  code_kala;}
    public String getCode_iradetajhiz()
    {return code_iradetajhiz;}
    public  String getCode_rizirad()
    {return  code_rizirad;}
    public float getTedad(){return  tedad;}
    @Override
    public String toString()
    {
        return  name_kala;
    }
    public  String getTable_Name(){return    Table_Name;}

    public void setTedad(float tedad) {
        this.tedad = tedad;
    }
}




/*


int x=geodatabase.getGeodatabaseTables().size();
ArcGISLocalTiledLayer baseMap = new ArcGISLocalTiledLayer(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath()+"/map/basemap");
//mMapView.addLayer(baseMap);
ArcGISLocalTiledLayer ltl=new ArcGISLocalTiledLayer(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath()+"/map/basemap");
mMapView.addLayer(ltl,0);
        Envelope envelope;
        envelope = ltl.getFullExtent();
        mMapView.setExtent(envelope);
        //mMapView.setScale(1000000);
        geodatabaseFeatureTables=new GeodatabaseFeatureTable[x];
        featureLayers=new FeatureLayer[x];

        x=9;
        //for (int i =0; i < (geodatabase.getGeodatabaseTables().size()); i++) {
        for (int i =0; i < x; i++) {
        geodatabaseFeatureTables[i] = geodatabase.getGeodatabaseFeatureTableByLayerId(i);
        if(geodatabaseFeatureTables[i]!=null) {

        featureLayers[i] = new FeatureLayer(geodatabaseFeatureTables[i]);

//42264260-42264261
        //featureLayers.setSelectionColor(Color.YELLOW);
        //featureLayers.setSelectionWidth(10);
        SpatialReference sp1 = featureLayers[i].getSpatialReference();

        SpatialReference sp2 = mMapView.getSpatialReference();
//09375685443 شاه محمدی

        if (i == 0) {
        envelope = featureLayers[i].getFullExtent();
*/
/*                            Envelope env = new Envelope(envelope.getXMin()-100000, envelope.getYMin()-100000,
                                    envelope.getXMax()+100000, envelope.getYMax()+100000);
                            mMapView.setMaxExtent(env);*//*

//                            mMapView.setExtent(envelope);
        envelope2 = envelope;
        com.esri.core.geometry.Point p=new com.esri.core.geometry.Point((envelope.getXMax()-envelope.getXMin())/2,(envelope.getYMax()-envelope.getYMin())/2);
        //mMapView.zoomToResolution(p, (float) 3);
        }
        featureLayers[i].setEnableLabels(true);
        if (i == getApplicationContext().getResources().getInteger(R.integer.P_H_M_LayerID)) {
        //get_element_by_mapcode2(getApplicationContext(),mMapSr,i, new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)),0);
        //setrenderer(featureLayers[i], ids);
        }
        mMapView.addLayer(featureLayers[i]);
        }

        // mMapView.setScale(1000000);


        }

//09194181322
        //mFeatureLayer = new com.esri.android.map.ags.ArcGISFeatureLayer("http://192.168.42.18:6080/arcgis/rest/services/MyMapService/MapServer/0", com.esri.android.map.ags.ArcGISFeatureLayer.MODE.ONDEMAND);
//                mFeatureLayer = new com.esri.android.map.ags.ArcGISFeatureLayer("http://10.0.2.2:6080/arcgis/rest/services/MyMapService/MapServer/0", com.esri.android.map.ags.ArcGISFeatureLayer.MODE.ONDEMAND);
//                mMapView.setExtent(mFeatureLayer.getFullExtent());
//                mMapView.addLayer(mFeatureLayer);

//                mMapView.setExtent(bingMapsLayer.getFullExtent());
        mMapSr = mMapView.getSpatialReference();
        mMapView.addLayer(graphicsLayer);
        mMapView.addLayer(graphicsLayer_location);
        mMapView.addLayer(graphicsLayer_bazdidshode);
        mMapView.addLayer(graphicsLayer_tamirnashode);
        graphicsLayer.removeAll();

        //get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)),Color.GREEN);
        // Acquire a reference to the system Location Manager


        }
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_H_M_LayerID)),graphicsLayer_bazdidshode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_H_M_LayerID)),graphicsLayer_bazdidshode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Bazdid_Shode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)),graphicsLayer_bazdidshode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_H_M_LayerID)),graphicsLayer_tamirnashode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_H_M_LayerID),new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_T_Z_M_LayerID)),graphicsLayer_tamirnashode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_H_M_LayerID),new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_M_LayerID)),graphicsLayer_tamirnashode,bazdidshode_MarkerSymbol,true);
        get_element_by_mapcode(getApplicationContext(),mMapSr,getResources().getInteger(R.integer.P_T_Z_M_LayerID),new ViewData(getApplicationContext()).Tamir_nashode(getResources().getInteger(R.integer.P_H_Z_LayerID)),graphicsLayer_tamirnashode,bazdidshode_MarkerSymbol,true);*/
