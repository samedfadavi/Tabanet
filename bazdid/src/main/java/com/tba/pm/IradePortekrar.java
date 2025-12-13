package com.tba.pm;

import android.content.Context;

import java.util.Calendar;

/**
 * Created by This on 12/08/2015.
 */
public class IradePortekrar {
    private int code_irad;
    private int code_zirgoroh;
    private String name_irad;
    private int code_rizirad;
    private  int khategarm;
    private int kanonekhatar;
    private int code_ellate_irad;
    private int khamoshi;
    private int termo;
    private int noe_tajhiz;
    private String tarikh;
    private String saat;
    private String Table_Name = "tbl_tekrar";
    private int tedad;
    private int olaviat1;
    private int olaviat2;
    private int olaviat3;
private  int olaviat;
    public  int get_code_Zirgoroh(Context context)
    {
        code_zirgoroh=   new ViewData(context).get_irad_zirgoroh(get_code_Irad());
        return code_zirgoroh;
    }

    public boolean Sabte_Amar(Context context) {
        DatabaseHandler db = new DatabaseHandler(context);
        db.CreateTable("CREATE TABLE IF NOT EXISTS  [Tbl_Tekrar] (\n" +
                "[Irad] integer  NULL,\n" +
                "[RizIrad] INTEGER  NULL,\n" +
                "[Ellat] INTEGER  NULL,\n" +
                "[Olaviat1] INTEGER  NULL,\n" +
                "[Olaviat2] INTEGER  NULL,\n" +
                "[Olaviat3] INTEGER  NULL,\n" +
                "[Noe_Tajhiz] INTEGER  NULL,\n" +
                "[Tedad] NUMERIC  NULL,\n" +
                "[Dorbin] BOOLEAN  NULL,\n" +
                "[Khamoshi] BOOLEAN  NULL,\n" +
                "[Counter] NUMERIC  NULL,\n" +
                "[Dates] DATE  NULL," +
                "PRIMARY KEY ([Goroh],[ZirGoroh],[Irad],[RizIrad],[Olaviat1],[Olaviat2],[Olaviat3])\n" +
                ")");
        return db.ExecuteSql("INSERT OR REPLACE INTO tbl_tekrar (Irad, RizIrad,Ellat, Olaviat1,Olaviat2,Olaviat3,Tedad,Dormin,Khamoshi,Counter,Dates)    \n" +
                "VALUES (  " + code_irad + ", " + code_rizirad + ","+code_ellate_irad+"," + olaviat1 + "," + olaviat2 + "," + olaviat3 + "," + tedad + "," + termo + "," + khamoshi + ",\n" +
                "          coalesce((select Counters + 1 from tbl_tekrar \n" +
                "                   where irad=" + code_irad + " and rizirad=" + code_rizirad + " and ellat="+code_ellate_irad+" and olaviat1=" + olaviat1 + " and olaviat2=" + olaviat2 + " olaviat3=" + olaviat3 + ")\n" +
                "                   ,1)\n" +
                "," + Calendar.getInstance().getTime() + ")");
    }


    public IradePortekrar() {
    }


    public IradePortekrar(int code_irad, int code_rizirad, String name_Irad, int code_ellate_irad, int khamoshi, int termo, int noe_tajhiz, int tedad, int olaviat1, int olaviat2, int olaviat3,int olaviat,int khategarm,int kanonekhatar) {

        this.tedad = tedad;
        this.code_irad = code_irad;
        this.name_irad = name_Irad;
        this.code_rizirad = code_rizirad;
        this.code_ellate_irad = code_ellate_irad;
        this.termo = termo;
        this.khamoshi = khamoshi;
        this.noe_tajhiz = noe_tajhiz;
        this.olaviat1 = olaviat1;
        this.olaviat2 = olaviat2;
        this.olaviat3 = olaviat3;
this.olaviat=olaviat;
this.khategarm=khategarm;
this.kanonekhatar=kanonekhatar;
    }

    @Override
    public String toString() {
        return name_irad;
    }

    public int get_code_Irad() {
        return code_irad;
    }

    public String getName_irad() {
        return name_irad;
    }

    public int getCode_rizirad() {
        return code_rizirad;
    }

    public void setTedad(int value) {
        tedad = value;

    }

    public void setTermo(int value) {
        termo = value;
    }

    public void setKhamoshi(int value) {
        khamoshi = value;

    }
public  int getCode_ellate_irad()
{return     code_ellate_irad;}
    public int getTermo() {
        return termo;
    }

    public int getKhamoshi() {
        return khamoshi;
    }

    public int getTedad() {
        return tedad;
    }

    public int getOlaviat1() {
        return olaviat1;
    }

    public int getOlaviat2() {
        return olaviat2;
    }

    public int getOlaviat3() {
        return olaviat3;
    }

    public int getOlaviat() {
        return olaviat;
    }

    public void setOlaviat(int olaviat) {
        this.olaviat = olaviat;
    }
    public int getKhategarm() {
        return khategarm;
    }

    public void setKhategarm(int khategarm) {
        this.khategarm = khategarm;
    }

    public int getKanonekhatar() {
        return kanonekhatar;
    }

    public void setKanonekhatar(int kanonekhatar) {
        this.kanonekhatar = kanonekhatar;
    }
}


