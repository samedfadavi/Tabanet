package com.tba.pm;

import android.content.Context;

import com.esri.arcgisruntime.data.Feature;
import com.esri.arcgisruntime.geometry.Geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by This on 02/02/2016.
 */
public class TajhizeGis {
    private String code_tajhiz;
    protected int noe_tajhiz;
    protected String Table_Name="";
    protected String NameTajhiz_Field_Name="";
    private  String shomaredarkhast;
    private  int noe_darkhast;
    private Geometry geometry;
    private String saat;
    private  String tarikh;
    private  String jsonobect;
    public  TajhizeGis(String shomaredarkhast,int noe_darkhast,int noe_tajhiz,String tarikh,String saat,Geometry geometry,String code_tajhiz,String jsonobect)
    {
        this.saat=saat;
        this.tarikh=tarikh;
        this.noe_darkhast=noe_darkhast;
        this.noe_tajhiz=noe_tajhiz;
        this.code_tajhiz=code_tajhiz;
        this.geometry=geometry;
        this    .shomaredarkhast=shomaredarkhast;
        this    .jsonobect=jsonobect;
    }
    protected  ArrayList<IradeTajhiz> iradeTajhizs=null;



    private  void set_tablename()
    {
        switch (noe_tajhiz) {
            case 1:
            case 2:
                Table_Name = "tbl_list_pt";
                NameTajhiz_Field_Name="name_pt";
                break;
            case 3:
            case 4:
                Table_Name = "tbl_list_qffm";
                NameTajhiz_Field_Name="namepayeh";
                break;
            case 5:
            case 6:
                Table_Name = "tbl_list_ffz";
                NameTajhiz_Field_Name="namepayeh";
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

    public String getCode_tajhiz() {
        return code_tajhiz;
    }

    public void setCode_tajhiz(String code_tajhiz) {
        this.code_tajhiz = code_tajhiz;
    }

    public String getShomaredarkhast() {
        return shomaredarkhast;
    }

    public void setShomaredarkhast(String shomaredarkhast) {
        this.shomaredarkhast = shomaredarkhast;
    }

    public int getNoe_darkhast() {
        return noe_darkhast;
    }

    public void setNoe_darkhast(int noe_darkhast) {
        this.noe_darkhast = noe_darkhast;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public String getSaat() {
        return saat;
    }

    public void setSaat(String saat) {
        this.saat = saat;
    }

    public String getTarikh() {
        return tarikh;
    }

    public void setTarikh(String tarikh) {
        this.tarikh = tarikh;
    }

    public String getJsonobect() {
        return jsonobect;
    }

    public void setJsonobect(String jsonobect) {
        this.jsonobect = jsonobect;
    }
}
