package com.tba.pmbargiri;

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
    private int tedad_feeder_khoroji;
    private  int valid;
    private String karbari;
    private String malekiat;
    public Post_H_M(String code_gis, int code_bazdid, int noe_tajhiz)
    {
        super(code_gis,code_bazdid,noe_tajhiz);


    }
    public Post_H_M(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat,int ghodrat_pt,int noe_karbari,int sale_sakht,
                    int count_tfz1,int code_post_tozi,String pelak,int code_ffm,int valid ) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm) ;
        this.ghodrat_pt=ghodrat_pt;
        this.noe_karbari=noe_karbari;

//        iradeTajhizs=(ArrayList<IradeTajhiz>) new ViewData(null).List_IradeTajhiz(code_bazdid);

        this.count_tfz1 = count_tfz1;

        this.code_post_tozi = code_post_tozi;
        try {
            this.code_tajhiz =code_post_tozi;
        }
        catch(Exception ex)
        {this.code_tajhiz=0;}
        this.valid=valid;
        this.pelak=pelak;

    }
    public Post_H_M(String code_gis, int code_bazdid, String pft, String ffm, int noe_tajhiz, String name_tajhiz, String address, String vaziat,int ghodrat_pt,int noe_karbari,int sale_sakht,
                    int count_tfz1,int jarian_nt1,int amperazh1,int count_fidr_fzt1,int jarian_nt2,int amperazh2,int count_fidr_fzt2,int code_post_tozi,String pelak,int code_ffm,int valid) {
        super( code_gis,  code_bazdid, pft, ffm,  noe_tajhiz, name_tajhiz, address, vaziat,sale_sakht,code_ffm) ;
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
this.valid=valid;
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
    public  boolean Get_Feeder_FFZ(int code_feeder,Context context)
    {
        return new  DatabaseHandler(context).Data_Exist("select code_fider from TBL_Bargiri_Fider_Post where no=2 and Code_Fider="+String.valueOf(code_feeder)+" and Code_Post="+code_tajhiz+"");
    }
    public  boolean Get_Feeder_FFM(Context context)
    {
        return new  DatabaseHandler(context).Data_Exist("select code_fider from TBL_Bargiri_Fider_Post where no=1 and Code_Fider=0 and Code_Post="+code_tajhiz+"");
    }
    public  int Edit(Context context) {
       DatabaseHandler databaseHandler=  new  DatabaseHandler(context);
        try {
            Object Data[] = { name_tajhiz, address, ghodrat_pt, noe_karbari,getSale_sakht(),getCount_tfz1(),getCode_post_tozi(),getCode_ffm()};
            String Fields[] = {"name_pt", "address_pt","ghodrat_pt","noe_karbari","sale_sakht","count_fidr_fz1","code_pt","qffm"};
            if(Get_Feeder_FFM(context)==false)
            {
                Object Data2[]={code_tajhiz,0,' ',1,1,0};
                String Fields2[]={"Code_Post","Code_Fider","Name_fider","No","Tedad_Madar","Flag_enteghal"};
                databaseHandler.insert("TBL_Bargiri_Fider_Post", Fields2, Data2);

            }
            for(int i=1;i<=count_tfz1;i++)
            {
                if(Get_Feeder_FFZ(i,context)==false)
                {
                    Object Data2[]={code_tajhiz,i,String.valueOf(2),2,1,0};
                    String Fields2[]={"Code_Post","Code_Fider","Name_fider","No","Tedad_Madar","Flag_enteghal"};
                    databaseHandler.insert("TBL_Bargiri_Fider_Post", Fields2, Data2);

                }
            }
            databaseHandler.ExecuteSql("insert into tbl_deleted values('update   tbl_pt set Ghodrat_PT=''"+String.valueOf( ghodrat_pt)+"'', count_tfz1="+String.valueOf( count_tfz1)+"   ,Address_PT=N''"+address+"'',Name_PT=N''"+name_tajhiz+"'',salsakht="+ String.valueOf(getSale_sakht()) +",pelak=''"+pelak+"'',Karbari_PT="+String.valueOf(noe_karbari)+"  where code_pt="+getCode_tajhiz()+"')");
            return databaseHandler.update(Table_Name, Fields, Data,"code",String.valueOf( code_bazdid));
        } catch (Exception ex)

        {
            return 0;
        }
    }
    public  int Edit2(Context context) {
        try {
            Object Data[] = { name_tajhiz, address, ghodrat_pt, noe_karbari,2};
            String Fields[] = {"name_pt", "address_pt","ghodrat_pt","noe_karbari","vaziat"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"code",String.valueOf( code_bazdid));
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

    public int getTedad_feeder_khoroji() {
        return tedad_feeder_khoroji;
    }

    public void setTedad_feeder_khoroji(int tedad_feeder_khoroji) {
        this.tedad_feeder_khoroji = tedad_feeder_khoroji;
    }

    public int getValid() {
        return valid;
    }

    public void setValid(int valid) {
        this.valid = valid;
    }
    public String getKarbari() {
        return karbari;
    }

    public void setKarbari(String karbari) {
        this.karbari = karbari;
    }

    public String getMalekiat() {
        return malekiat;
    }

    public void setMalekiat(String malekiat) {
        this.malekiat = malekiat;
    }
}
