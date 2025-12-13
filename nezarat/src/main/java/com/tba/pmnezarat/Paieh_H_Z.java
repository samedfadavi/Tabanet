package com.tba.pmnezarat;

import android.content.Context;

/**
 * Created by fff on 12/07/2016.
 */
public class Paieh_H_Z extends  TajhizeBazdid {
    private int ertefa;
    private int keshesh;
    private String code_paieh;
    private String jens_madar1;
    private int jemper;
    private int flag_secsioner;
    private int flag_katout;
    private String serial_sec;
    private String serial_katod;

    //////
    private String jens_paieh;
    private int code_jense_paieh;
    private int count_madar_vorodi;
    private int maghta_madar1;
    private int maghta_madar2;


    private String jens_madar2;
    private int code_JM1;
    private int code_JM2;
    private String tole_shabake_moshajjar;

    public Paieh_H_Z(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat, int ertefa, int keshesh, int sale_sakht, String code_paieh, int code_JM1, int code_JM2, int jemper, int flag_secsioner, int flag_katout, String serial_sec, String serial_katod, int code_jense_paieh, int count_madar_vorodi, int maghta_madar1, int maghta_madar2, String jense_payeh, String tole_shabake_moshajjar,int code_ffm,String gisobjectid,String gps_x,String gps_y,int projectid) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm,gisobjectid,gps_x,gps_y) ;

        // set_cod_jm1();
        //set_cod_jm2();
        //set_cod_jense_paieh();
        this.ertefa=ertefa;
        this.keshesh=keshesh;
        this.code_paieh=code_paieh;
        try {
            this.code_tajhiz = Integer.valueOf(code_paieh);
        }
        catch(Exception ex)
        {this.code_tajhiz=0;}
        this.code_JM1=code_JM1;
        this.code_JM2=code_JM2;
        this.jemper=jemper;
        this.flag_secsioner=flag_secsioner;
        this.flag_katout=flag_katout;
        this.serial_sec=serial_sec;
        this.serial_katod=serial_katod;
        this.code_jense_paieh = code_jense_paieh;
        this.count_madar_vorodi = count_madar_vorodi;
        this.maghta_madar1 = maghta_madar1;
        this.maghta_madar2 = maghta_madar2;
        this.jens_paieh=jense_payeh;
        this.tole_shabake_moshajjar=tole_shabake_moshajjar;
        setProjectid(projectid);
//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);

    }
    public Paieh_H_Z(String code_gis, int code_bazdid, int noe_tajhiz)
    {
        super(code_gis,code_bazdid,noe_tajhiz);


    }
    public Paieh_H_Z(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat, int ertefa, int keshesh, int sale_sakht, String code_paieh, int code_JM1, int code_JM2, int jemper, int flag_secsioner, int flag_katout, String serial_sec, String serial_katod, int code_jense_paieh, int count_madar_vorodi, int maghta_madar1, int maghta_madar2, String jense_payeh, String tole_shabake_moshajjar,int code_ffm,String gisobjectid,String gps_x,String gps_y,int tamirshode,int projectid) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm,gisobjectid,gps_x,gps_y,tamirshode) ;

        // set_cod_jm1();
        //set_cod_jm2();
        //set_cod_jense_paieh();
        this.ertefa=ertefa;
        this.keshesh=keshesh;
        this.code_paieh=code_paieh;
        try {
            this.code_tajhiz = Integer.valueOf(code_paieh);
        }
        catch(Exception ex)
        {this.code_tajhiz=0;}
        this.code_JM1=code_JM1;
        this.code_JM2=code_JM2;
        this.jemper=jemper;
        this.flag_secsioner=flag_secsioner;
        this.flag_katout=flag_katout;
        this.serial_sec=serial_sec;
        this.serial_katod=serial_katod;
        this.code_jense_paieh = code_jense_paieh;
        this.count_madar_vorodi = count_madar_vorodi;
        this.maghta_madar1 = maghta_madar1;
        this.maghta_madar2 = maghta_madar2;
        this.jens_paieh=jense_payeh;
        this.tole_shabake_moshajjar=tole_shabake_moshajjar;
        setProjectid(projectid);
//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);

    }


    private void set_cod_jm1(){
        switch (jens_madar1){

            case "Android":
                code_JM1=1;
                break;
            case "IOS":
                code_JM1=2;
                break;
        }
    }

    private void set_cod_jm2(){
        switch (jens_madar2){

            case "Android":
                code_JM2=1;
                break;
            case "IOS":
                code_JM2=2;
                break;
        }
    }


    private void set_cod_jense_paieh(){
        switch (jens_paieh){

            case "Android":
                code_jense_paieh=1;
                break;
            case "IOS":
                code_jense_paieh=2;
                break;
        }
    }


    public int getErtefa() {
        return ertefa;
    }

    public void setErtefa(int ertefa) {
        this.ertefa = ertefa;
    }

    public int getKeshesh() {
        return keshesh;
    }

    public void setKeshesh(int keshesh) {
        this.keshesh = keshesh;
    }
    public  int Edit(Context context) {
        try {
            Object Data[] = { name_tajhiz, address,ertefa,keshesh,getSale_sakht(),getCode_paieh(),getCode_JM1(),getCode_JM2(),getJemper(),getFlag_secsioner(),getFlag_katout(),getSerial_sec(),getSerial_katod(),getCode_jense_paieh(),getCount_madar_vorodi(),getMaghta_madar1(),getMaghta_madar2(),getTole_shabake_moshajjar()};
            String Fields[] = {"namepayeh", "address_payeh","ertefa","keshesh","sale_sakht","code_paieh","code_jm1","code_jm2","flag_jemper","flag_secsioner","falg_katod","serial_secsioner","serial_katod","code_jense_paieh","count_madar_vorodi","maghta_madar1","maghta_madar2","tole_shabake_moshajjar"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"code",String.valueOf(getCode_bazdid()));
        } catch (Exception ex)

        {
            return 0;
        }
    }

    public String getCode_paieh() {
        return code_paieh;
    }

    public void setCode_paieh(String code_paieh) {
        this.code_paieh = code_paieh;
    }

    public int getCode_JM1() {
        return code_JM1;
    }

    public void setCode_JM1(int code_JM1) {
        this.code_JM1 = code_JM1;
    }

    public int getCode_JM2() {
        return code_JM2;
    }

    public void setCode_JM2(int code_JM2) {
        this.code_JM2 = code_JM2;
    }

    public int getJemper() {
        return jemper;
    }

    public void setJemper(int jemper) {
        this.jemper = jemper;
    }


    public String getJens_madar1() {
        return jens_madar1;
    }

    public void setJens_madar1(String jens_madar1) {
        this.jens_madar1 = jens_madar1;
    }

    public String getJens_madar2() {
        return jens_madar2;
    }

    public void setJens_madar2(String jens_madar2) {
        this.jens_madar2 = jens_madar2;
    }

    public int getFlag_secsioner() {
        return flag_secsioner;
    }

    public void setFlag_secsioner(int flag_secsioner) {
        this.flag_secsioner = flag_secsioner;
    }

    public int getFlag_katout() {
        return flag_katout;
    }

    public void setFlag_katout(int flag_katout) {
        this.flag_katout = flag_katout;
    }

    public String getSerial_sec() {
        return serial_sec;
    }

    public void setSerial_sec(String serial_sec) {
        this.serial_sec = serial_sec;
    }

    public String getSerial_katod() {
        return serial_katod;
    }

    public void setSerial_katod(String serial_katod) {
        this.serial_katod = serial_katod;
    }

    public int getCode_jense_paieh() {
        return code_jense_paieh;
    }

    public void setCode_jense_paieh(int code_jense_paieh) {
        this.code_jense_paieh = code_jense_paieh;
    }


    public String getJens_paieh() {
        return jens_paieh;
    }

    public void setJens_paieh(String jens_paieh) {
        this.jens_paieh = jens_paieh;
    }


    public int getCount_madar_vorodi() {
        return count_madar_vorodi;
    }

    public void setCount_madar_vorodi(int count_madar_vorodi) {
        this.count_madar_vorodi = count_madar_vorodi;
    }

    public int getMaghta_madar1() {
        return maghta_madar1;
    }

    public void setMaghta_madar1(int maghta_madar1) {
        this.maghta_madar1 = maghta_madar1;
    }

    public int getMaghta_madar2() {
        return maghta_madar2;
    }

    public void setMaghta_madar2(int maghta_madar2) {
        this.maghta_madar2 = maghta_madar2;
    }

    public String getTole_shabake_moshajjar() {
        return tole_shabake_moshajjar;
    }

    public void setTole_shabake_moshajjar(String tole_shabake_moshajjar) {
        this.tole_shabake_moshajjar = tole_shabake_moshajjar;
    }

}
