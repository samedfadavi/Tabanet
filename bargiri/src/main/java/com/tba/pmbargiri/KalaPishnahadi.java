package com.tba.pmbargiri;

import android.content.Context;

/**
 * Created by This on 12/26/2015.
 */
public class KalaPishnahadi {
    private String name_kala;
    private String fehrest_baha;
    private String code_kala;
    private String code_irad;
    private String code_rizirad;
    private  String Table_Name="DS_kalapishnahadi";
    private  String tedad;
    public KalaPishnahadi(String name_kala,String fehrest_baha,String code_kala,String code_irad,String code_rizirad)
    {
        this.name_kala=name_kala;
        this.fehrest_baha=fehrest_baha;
        this.code_kala=code_kala;
        this.code_irad=code_irad;
        this.code_rizirad=code_rizirad;
        this.tedad="0";
    }
    public  boolean Add(Context context) {
        Object Data[] = {code_kala, code_irad, code_rizirad,fehrest_baha};
        String Fields[] = {"code_kala", "code_irad", "code_rizirad","code_fehrestbaha"};
        new DatabaseHandler(context).insert(Table_Name, Fields, Data);

        return true;
    }
    public  boolean Delete(Context context) {
        String Data[] = {code_kala, code_irad,code_rizirad,fehrest_baha};
        String Fields[] = {"code_kala", "code_irad","code_rizirad","code_fehrestbaha"};
      return   new DatabaseHandler(context).delete(Table_Name, Fields, Data);

        //return true;
    }
    public  String getName_kala()
    {
        return  name_kala;
    }
    public String getFehrest_baha()
    {return  fehrest_baha;}
    public String getCode_kala()
    {return  code_kala;}
    public String getCode_irad()
    {return  code_irad;}
    public  String getCode_rizirad()
    {return  code_rizirad;}
    @Override
    public String toString()
    {
        return  name_kala+" - "+String.valueOf(code_kala);
    }
    public String getTedad() {
        return tedad;
    }

    public void setTedad(String tedad) {
        this.tedad = tedad;
    }

}
