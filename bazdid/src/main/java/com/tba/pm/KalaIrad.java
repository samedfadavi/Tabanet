package com.tba.pm;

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
    private int no_amaliat;
    private int flag_enteghal;
    private  String Table_Name="DS_kharabikala";
public  boolean Add(Context context) {
    try {
        Object Data[] = {code_kala, code_iradetajhiz, tedad, getNo_amaliat()};
        String Fields[] = {"co_ka", "kharabiid", "tedad","no_amaliat"};
        new DatabaseHandler(context).insert(Table_Name, Fields, Data);
       // new ViewData(context).copyFile();
        return true;
    }

    catch(Exception ex)
    {
        new ViewData(context).renameFile();
        return  false;
    }
}
    public  boolean Edit(Context context)
    {
        try {
            DatabaseHandler handler=  new DatabaseHandler(context);
            handler.ExecuteSql("update " + Table_Name + " set tedad=" + String.valueOf( getTedad()) + " where kharabiid=" + code_iradetajhiz + " and co_ka='" + code_kala + "'");
            if(flag_enteghal!=0)
              handler.ExecuteSql("insert into tbl_deleted values('update  DS_KharabiKala set Tedad=" + String.valueOf( getTedad()) + ",Tedad_Bahrebardar=" + String.valueOf( getTedad()) + ",Tedad_Bazdid=" + String.valueOf( getTedad()) + ",Tedad_Nazer_Bazdid=" + String.valueOf( getTedad()) + ",Tedad_Nazer_Tamir=" + String.valueOf( getTedad()) + ",Tedad_Mojri=" + String.valueOf( getTedad()) + "  where KharabiID="+String.valueOf(flag_enteghal)+" and co_ka=''"+ getCode_kala()+"''')");
            return  true;
        }
        catch(Exception ex){return  false;}
    }
    public  boolean Delete(Context context) {
        DatabaseHandler handler=  new DatabaseHandler(context);
        String Data[] = {code_kala, code_iradetajhiz};
        String Fields[] = {"co_ka", "kharabiid"};
        handler.delete(Table_Name, Fields, Data);
        if(flag_enteghal!=0) {
            handler.ExecuteSql("insert into tbl_deleted values('delete from DS_KharabiKala where KharabiID="+String.valueOf( flag_enteghal)+" and co_ka=''"+ getCode_kala()+"''')");
        }

        return true;
    }
    public  KalaIrad()
    {}
    public KalaIrad(String name_kala,String fehrest_baha,String code_kala,String code_iradetajhiz,float tedad,int no_amaliat,int flag_enteghal)
    {
        this.name_kala=name_kala;
        this.fehrest_baha=fehrest_baha;
        this.code_kala=code_kala;
        this.code_iradetajhiz =code_iradetajhiz;
        this.code_rizirad=code_rizirad;
        this.tedad=tedad;
        this.setNo_amaliat(no_amaliat);
        this.flag_enteghal=flag_enteghal;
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

    public int getNo_amaliat() {
        return no_amaliat;
    }

    public void setNo_amaliat(int no_amaliat) {
        this.no_amaliat = no_amaliat;
    }

    public int getFlag_enteghal() {
        return flag_enteghal;
    }

    public void setFlag_enteghal(int flag_enteghal) {
        this.flag_enteghal = flag_enteghal;
    }
    public void setTedad(float tedad) {
        this.tedad = tedad;
    }
}
