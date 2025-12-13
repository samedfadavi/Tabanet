package com.tba.pmnezarat;

import android.content.Context;

/**
 * Created by fff on 12/07/2016.
 */
public class Post_H_M extends  TajhizeBazdid {
    private int ghodrat_pt;
    private int noe_karbari;
    private int count_tfz1;
    private int jarian_nt1;
    private int amperazh1;
    private  int count_fidr_fzt1;
    private int jarian_nt2;
    private int amperazh2;
    private  int count_fidr_fzt2;
    private int code_post_tozi;
    private String pelak;

    public Post_H_M(String code_gis, int code_bazdid, int noe_tajhiz)
    {
        super(code_gis,code_bazdid,noe_tajhiz);


    }
    public Post_H_M(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat,int ghodrat_pt,int noe_karbari,int sale_sakht,
                    int count_tfz1,int jarian_nt1,int amperazh1,int count_fidr_fzt1,int jarian_nt2,int amperazh2,int count_fidr_fzt2,int code_post_tozi,String pelak,int code_ffm,String gisobjectid,String gps_x,String gps_y,int projectid) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm,gisobjectid,gps_x,gps_y) ;
        this.ghodrat_pt=ghodrat_pt;
        this.noe_karbari=noe_karbari;

//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);

        this.count_tfz1 = count_tfz1;
        this.jarian_nt1 = jarian_nt1;
        this.amperazh1 = amperazh1;
        this.count_fidr_fzt1 = count_fidr_fzt1;
        this.jarian_nt2 = jarian_nt2;
        this.amperazh2 = amperazh2;
        this.count_fidr_fzt2 = count_fidr_fzt2;
        this.code_post_tozi = code_post_tozi;
        try {
            this.code_tajhiz =code_post_tozi;
        }
        catch(Exception ex)
        {this.code_tajhiz=0;}
        this.pelak=pelak;
        setProjectid(projectid);
    }
    public Post_H_M(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat,int ghodrat_pt,int noe_karbari,int sale_sakht,
                    int count_tfz1,int jarian_nt1,int amperazh1,int count_fidr_fzt1,int jarian_nt2,int amperazh2,int count_fidr_fzt2,int code_post_tozi,String pelak,int code_ffm,String gisobjectid,String gps_x,String gps_y,int tamirshode,int projectid) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm,gisobjectid,gps_x,gps_y,tamirshode) ;
        this.ghodrat_pt=ghodrat_pt;
        this.noe_karbari=noe_karbari;

//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);

        this.count_tfz1 = count_tfz1;
        this.jarian_nt1 = jarian_nt1;
        this.amperazh1 = amperazh1;
        this.count_fidr_fzt1 = count_fidr_fzt1;
        this.jarian_nt2 = jarian_nt2;
        this.amperazh2 = amperazh2;
        this.count_fidr_fzt2 = count_fidr_fzt2;
        this.code_post_tozi = code_post_tozi;
        try {
            this.code_tajhiz =code_post_tozi;
        }
        catch(Exception ex)
        {this.code_tajhiz=0;}
        this.pelak=pelak;
        setProjectid(projectid);
    }

    public int getGhodrat_pt() {
        return ghodrat_pt;
    }

    public void setGhodrat_pt(int ghodrat_pt) {
        this.ghodrat_pt = ghodrat_pt;
    }

    public int getNoe_karbari() {
        return noe_karbari;
    }

    public void setNoe_karbari(int noe_karbari) {
        this.noe_karbari = noe_karbari;
    }
    public  int Edit(Context context) {
        try {
            Object Data[] = { name_tajhiz, address, ghodrat_pt, noe_karbari,getSale_sakht(),getCount_tfz1(),getJarian_nt1(),getAmperazh1(),getCount_fidr_fzt1(),getJarian_nt2(),getAmperazh2(),getCount_fidr_fzt2(),getCode_post_tozi(),getCode_ffm()};
            String Fields[] = {"name_pt", "address_pt","ghodrat_pt","noe_karbari","sale_sakht","count_tfz1","jarian_nt1","amperazh1","count_fidr_fz1","jarian_nt2","amperazh2","count_fidr_fz2","code_post_tozi","qffm"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"code",String.valueOf(getCode_bazdid()));
        } catch (Exception ex)

        {
            return 0;
        }
    }

    public int getCount_tfz1() {
        return count_tfz1;
    }

    public void setCount_tfz1(int count_tfz1) {
        this.count_tfz1 = count_tfz1;
    }

    public int getJarian_nt1() {
        return jarian_nt1;
    }

    public void setJarian_nt1(int jarian_nt1) {
        this.jarian_nt1 = jarian_nt1;
    }

    public int getAmperazh1() {
        return amperazh1;
    }

    public void setAmperazh1(int amperazh1) {
        this.amperazh1 = amperazh1;
    }

    public int getCount_fidr_fzt1() {
        return count_fidr_fzt1;
    }

    public void setCount_fidr_fzt1(int count_fidr_fzt1) {
        this.count_fidr_fzt1 = count_fidr_fzt1;
    }

    public int getJarian_nt2() {
        return jarian_nt2;
    }

    public void setJarian_nt2(int jarian_nt2) {
        this.jarian_nt2 = jarian_nt2;
    }

    public int getAmperazh2() {
        return amperazh2;
    }

    public void setAmperazh2(int amperazh2) {
        this.amperazh2 = amperazh2;
    }

    public int getCount_fidr_fzt2() {
        return count_fidr_fzt2;
    }

    public void setCount_fidr_fzt2(int count_fidr_fzt2) {
        this.count_fidr_fzt2 = count_fidr_fzt2;
    }

    public int getCode_post_tozi() {
        return code_post_tozi;
    }

    public void setCode_post_tozi(int code_post_tozi) {
        this.code_post_tozi = code_post_tozi;
    }

    public String getPelak() {
        return pelak;
    }

    public void setPelak(String pelak) {
        this.pelak = pelak;
    }

}
