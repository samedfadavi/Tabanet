package com.tba.pmnezarat;

import android.content.Context;

import com.esri.arcgisruntime.data.Feature;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by This on 02/02/2016.
 */
public class TajhizeBazdid  {
    protected String code_gis;
    private int code_bazdid;
    protected int code_tajhiz;
    protected int noe_tajhiz;
    protected  String address;
    protected  String name_tajhiz;
    protected String featureclass;
    protected String Table_Name="";
    protected String NameTajhiz_Field_Name="";
    protected  String vaziat="";
    protected String pft;
    protected  String ffm;
    protected String code_ekip;
    private int code_ffm;
    private int sale_sakht;
    private String gisobjectid;
    private String gps_x;
    private String gps_y;
    private Feature feature;
    private int tamirshode;
    private int projectid;
    protected String CodeTajhiz_Field_Name="";
    protected  ArrayList<IradeTajhiz> iradeTajhizs=null;
    public TajhizeBazdid(String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat,int sale_sakht,int code_ffm,String gisobjectid,String gps_x,String gps_y) {
        this.code_gis = code_gis;
        this.setCode_bazdid(code_bazdid);
        this.noe_tajhiz = noe_tajhiz;
        this.address = address;
        this.vaziat = vaziat;
        this.setPft(pft);
        this.setFfm(ffm);
        this.name_tajhiz = name_tajhiz;
        set_tablename();
        this.sale_sakht=sale_sakht;
        this.code_ffm=code_ffm;
        this.gps_x=gps_x;
        this.gps_y=gps_y;
        this.gisobjectid=gisobjectid;
//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);


    }
    public int SetSended(Context context,String flag_enteghal,String code)
    {
        try {


            DatabaseHandler handler= new DatabaseHandler(context);
            handler.ExecuteSql( "update "+ Table_Name+ " set flag_enteghal='"+flag_enteghal+"',code='"+code+"' where code="+String.valueOf(getCode_bazdid()));
            handler.ExecuteSql( "update tbl_bazdid_shode set code_bazdid='"+code+"',code_tajhiz='"+flag_enteghal+"' where code_bazdid="+String.valueOf(getCode_bazdid()));



            return 1;

        } catch (Exception ex)

        {
            return 0;
        }

    }
    public void setPft(String pft) {
        this.pft = pft;
    }

    public void setFfm(String ffm) {
        this.ffm = ffm;
    }
    public TajhizeBazdid(String code_gis, int code_bazdid, int noe_tajhiz)
    {
        this.code_gis = code_gis;
        this.setCode_bazdid(code_bazdid);
        this.noe_tajhiz = noe_tajhiz;
ffm="0";
        pft="0";
        set_tablename();

//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);


    }
    public  boolean TaeedeNazer(Context context,int projectid) {
        try {
            int tamir_shode=0;
            set_tablename();
            setGps_x(StaticUtilities.location_x);
            setGps_y(StaticUtilities.location_y);
            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            if(getTamirshode()==0)
            {
                databaseHandler.ExecuteSql("update " + Table_Name + " set gps_x='"+getGps_x()+"',gps_y='"+getGps_y()+"', tamirshode=2 where projectid="+String.valueOf(projectid)+" and (tamirshode=0 or tamirshode is null)  and " + CodeTajhiz_Field_Name + "=" + String.valueOf(code_tajhiz));
                tamir_shode=2;

            }
            else if (getTamirshode()==3)
            {
                databaseHandler.ExecuteSql("update " + Table_Name + " set gps_x="+getGps_x()+",gps_y="+getGps_y()+",tamirshode=4 where projectid="+String.valueOf(projectid)+" and tamirshode=3 and " + CodeTajhiz_Field_Name + "=" + String.valueOf(code_tajhiz));

                tamir_shode=4;
            }
            if(tamir_shode!=0)
            {
                setTamirshode(tamir_shode);
               int id= databaseHandler.getMaxValue("tbl_deleted","id");
                databaseHandler.ExecuteSql("insert ino tbl_deleted(id,sended,qry) values("+ String.valueOf(id) +",0,'DECLARE @id int set @id="+String.valueOf(id)+" BEGIN TRY BEGIN TRANSACTION  INSERT INTO DS_TajhizBazdidShode_Nazer (TajhizID,ProjectID, ID_NoBazdid,GPX,GPY)  VALUES  ('" + String.valueOf( getCode_tajhiz()) + "','"+String.valueOf( projectid)+"','"+ String.valueOf(tamir_shode)+"','" + getGps_x()+"','" +getGps_y() +"') COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            }


            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        } catch (Exception ex) {
            return false;
        }
    }
    public void   Set_Feader(String feader_name, Context context)
    {
        ViewData viewData=new ViewData(context);
        this.setCode_ffm(viewData.Get_Code_By_Title(Table_Name, "code_qffm", "nmasir_qffm", feader_name));
        this.ffm=feader_name;
        if(getCode_ffm() ==0) {

            this.pft="";
            this.ffm="";
        }
        else {
            this.ffm = feader_name;
            this.pft=viewData.Title_By_Code(Table_Name,"code_qffm","name_pft", getCode_ffm());
        }
    }
    public int BazdidShode(Context context)
    {
        try {
            Object Data[] = {"بازدید شده","1"};
            String Fields[] = {"Vaziat","bazdid_shode"};
            ViewData viewData = new ViewData(context);
            DatabaseHandler handler= new DatabaseHandler(context);
            handler.ExecuteSql( "update "+ Table_Name+ " set bazdid_shode=1 where code="+String.valueOf(getCode_bazdid()));
            handler.ExecuteSql( "insert into tbl_deleted values('UPDATE Tbl_jozeiatezamanbandibazdid set vaziat = 2 WHERE code="+String.valueOf(getCode_bazdid())+"')");


            return 1;

        } catch (Exception ex)

        {
            return 0;
        }

    }

    public  int Edit(Context context) {
        try {
            Object Data[] = { name_tajhiz, address};
            String Fields[] = {"namepayeh", "address_payeh"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"code",String.valueOf(getCode_bazdid()));
        } catch (Exception ex)

        {
            return 0;
        }
    }
    public boolean Add(Context context)
    {
        try{
            DatabaseHandler databaseHandler =new DatabaseHandler(context);
            int max=databaseHandler.getMaxValue("tbl_list_qffm","code");
            int temp=databaseHandler.getMaxValue("tbl_list_pt","code");
            if(temp>max)
                max=temp;
            temp=databaseHandler.getMaxValue("tbl_list_ffz","code");
            if(temp>max)
                max=temp;
            this.setCode_bazdid(max);
            //this.code_bazdid=max-Integer.MAX_VALUE;
            Object Data[] = {getCode_bazdid(), code_gis,StaticUtilities.user.getCode_ekip(),0, getCode_ffm(),ffm,pft,1,name_tajhiz};
            String Fields[] = {"code", "globalid","code_ekip","code_zamanbandi","code_qffm","nmasir_qffm","name_pft","jadid",NameTajhiz_Field_Name};

            long res= databaseHandler.insert(Table_Name, Fields, Data);
            return  true;
        }
        catch (Exception ex)
        {
            int i=0;
            return  false;
        }
    }
    public TajhizeBazdid(String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat,int sale_sakht,int code_ffm,String gisobjectid,String gps_x,String gps_y,int tamirshode) {
        this.code_gis = code_gis;
        this.setCode_bazdid(code_bazdid);
        this.noe_tajhiz = noe_tajhiz;
        this.address = address;
        this.vaziat = vaziat;
        this.pft = pft;
        this.ffm = ffm;
        this.name_tajhiz = name_tajhiz;
        set_tablename();
        this.sale_sakht=sale_sakht;
        this.code_ffm=code_ffm;
        this.gps_x=gps_x;
        this.gps_y=gps_y;
        this.gisobjectid=gisobjectid;
        this.tamirshode=tamirshode;

//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);


    }
    public int getTamirshode() {
        return tamirshode;
    }

    public void setTamirshode(int tamirshode) {
        this.tamirshode = tamirshode;
    }


    private  void set_tablename()
    {
        switch (noe_tajhiz) {
            case 1:
            case 2:
                Table_Name = "tbl_list_pt";
                NameTajhiz_Field_Name="name_pt";
                CodeTajhiz_Field_Name="code_pt";
                break;
            case 3:
            case 4:
                Table_Name = "tbl_list_qffm";
                NameTajhiz_Field_Name="namepayeh";
                CodeTajhiz_Field_Name="code_Payeh";
                break;
            case 5:
            case 6:
                Table_Name = "tbl_list_ffz";
                NameTajhiz_Field_Name="namepayeh";
                CodeTajhiz_Field_Name="code_Payeh";
                break;

        }
    }

    public  boolean isvalid() {
        try {

            return true;
        } catch (Exception ex) {
            return false;
        }
    }
    public  int getCode_tajhiz()
    {
        return code_tajhiz;
    }
    public String getVaziat()
    {
        return  vaziat;
    }
    public  int getCode_bazdid()
    {
        return code_bazdid;
    }
    public String getCode_gis() {
        return code_gis;
    }
    public int getNoe_tajhiz()
    {
        return  noe_tajhiz;
    }
    public  String getAddress(){return  address;}
    @Override
    //02333435181
    public  String toString() {
        String title = "";
        switch (noe_tajhiz) {
            case 3:
                title =StaticUtilities.appcontext.getResources().getString(R.string.P_H_M);
                break;
            case 4:
                title =StaticUtilities.appcontext.getResources().getString(R.string.F_Z_M);
                break;
            case 1:
                title =StaticUtilities.appcontext.getResources().getString(R.string.P_T_H_M);
                //sakhteman=new Goroh(8);
                break;
            case 2:
                title =StaticUtilities.appcontext.getResources().getString(R.string.P_T_Z_M);
                break;
            case 5:
                title =StaticUtilities.appcontext.getResources().getString(R.string.P_H_Z);
                break;
            case 6:
                title =StaticUtilities.appcontext.getResources().getString(R.string.P_H_Z);
                break;
            case 7:
                title =StaticUtilities.appcontext.getResources().getString(R.string.R_M);
                break;
        }
        return  title;
    }
    public List<IradeTajhiz> getIradeTajhizs()
    {
        return  iradeTajhizs;
    }
    public  String getPft()
    {return  pft;}
    public  String getFfm()
    {return ffm;}
    public  String getName_tajhiz()
    {return   name_tajhiz;}
    public  void setAddress(String value)
    {address=value;}
    public  void setName_tajhiz(String value)
    {name_tajhiz=value;}


    public int getSale_sakht() {
        return sale_sakht;
    }

    public void setSale_sakht(int sale_sakht) {

        this.sale_sakht = sale_sakht;
    }
    public void setCode_tajhiz(int code_tajhiz) {

        this.code_tajhiz = code_tajhiz;
    }

    public int getCode_ffm() {
        return code_ffm;
    }

    public void setCode_ffm(int code_ffm) {
        this.code_ffm = code_ffm;
    }
    public String getGisobjectid() {
        return gisobjectid;
    }

    public void setGisobjectid(String gisobjectid) {
        this.gisobjectid = gisobjectid;
    }

    public String getGps_x() {
        return gps_x;
    }

    public void setGps_x(String gps_x) {
        this.gps_x = gps_x;
    }

    public String getGps_y() {
        return gps_y;
    }

    public void setGps_y(String gps_y) {
        this.gps_y = gps_y;
    }

    public void setCode_bazdid(int code_bazdid) {
        this.code_bazdid = code_bazdid;
    }
    public Feature getFeature() {
        return feature;
    }

    public void setFeature(Feature feature) {
        this.feature = feature;
    }
    public int getProjectid() {
        return projectid;
    }

    public void setProjectid(int projectid) {
        this.projectid = projectid;
    }
}
