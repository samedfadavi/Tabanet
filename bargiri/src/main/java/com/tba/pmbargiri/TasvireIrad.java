package com.tba.pmbargiri;

import android.content.ContentValues;
import android.content.Context;

/**
 * Created by This on 01/07/2016.
 */
public class TasvireIrad {

    private int code_tasvir;
    private  int flag_enteghal;
    private int code_iradetajhiz;
    private  byte[] tasvire_irad;

    private  String Table_Name="tbl_tasvireirad";
    public  boolean Add(Context context) {

        ContentValues cv = new ContentValues();

        cv.put("code_iradetajhiz", code_iradetajhiz);
        cv.put("tasvire_irad", tasvire_irad);
        new DatabaseHandler(context).insert(Table_Name, "code_iradetajhiz", cv);
        new ViewData(context).copyFile();
        return true;
    }
    public  boolean Delete(Context context) {
        DatabaseHandler handler=  new DatabaseHandler(context);
        String Data[] = {String.valueOf( code_tasvir),String.valueOf( code_iradetajhiz)};
        String Fields[] = {"code_tasvir", "code_iradetajhiz"};
        handler.delete(Table_Name, Fields, Data);
        if(flag_enteghal!=0) {

            handler.ExecuteSql("insert into tbl_deleted values('delete from Tbl_Tasvireirad where code_iradetajhiz="+flag_enteghal+"')");

        }
        return true;
    }
    public TasvireIrad()
    {

    }
    public TasvireIrad(int code_tasvir,int code_iradetajhiz,byte[] tasvire_irad,int flag_enteghal)
    {
        this.code_tasvir = code_tasvir;
        this.code_iradetajhiz =code_iradetajhiz;
        this.tasvire_irad=tasvire_irad;
        this.flag_enteghal=flag_enteghal;
    }
    public int getCode_tasvir()
    {return code_tasvir;}
    public int getCode_iradetajhiz()
    {return code_iradetajhiz;}
    public  byte[] get_tasvireirad()
    {return  tasvire_irad;}
    @Override
    public String toString()
    {
        return  "";
    }
    public String getTable_Name(){return Table_Name;}

    public int getFlag_enteghal() {
        return flag_enteghal;
    }

    public void setFlag_enteghal(int flag_enteghal) {
        this.flag_enteghal = flag_enteghal;
    }
}
