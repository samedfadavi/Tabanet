package com.tba.pmbargiri;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Created by This on 12/06/2015.
 */
public class ViewData extends  Application {
    private   String DATABASE_NAME = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/bargiri/pm_android.db";
    String tbl_zirgoroh="tbl_zirgoroh";
    String tbl_rizirad="tbl_iradatcheck";
    String tbl_irad="tbl_irad";
    String tbl_ellateirad="tbl_ellatteirad";
    String tbl_kalapishnahadi="Ds_kalapishnahadi";
    Context context=null;
    String tbl_feeder="tbl_feeder";
    SQLiteDatabase pm_db;
    public void renameFile() {
        try {
            String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.db";

            String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.bak";
            String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android2.bak";
            File fileorg = new File(inputPath);
            File filenew = new File(outputPath);
            File filenew2 = new File(outputPath2);

                if (filenew.exists()) {
                    if(filenew.length()>2000000)
                    filenew.renameTo(fileorg);
                    else if(filenew2.exists())
                    {
                        if(filenew2.length()>2000000)
                            filenew2.renameTo(fileorg);
                    }
                }
            else if(filenew2.exists())
            {
                if(filenew2.length()>2000000)
                    filenew2.renameTo(fileorg);
            }
        }
        catch (Exception e) {
            Log.e("tag", e.getMessage());
        }

    }
    public void copyFile() {
        String inputPath= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/bargiri/pm_android.db";

        String outputPath= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/bargiri/pm_android.bak";
        String outputPath2= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/bargiri/pm_android2.bak";
        InputStream in = null;
        OutputStream out = null;
        OutputStream out2 = null;
        try {




            in = new FileInputStream(inputPath);
            out = new FileOutputStream(outputPath);
            out2 = new FileOutputStream(outputPath2);
            File fileorg = new File(inputPath);
            if(fileorg.length()>2000000) {
                byte[] buffer = new byte[1024];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                    out2.write(buffer, 0, read);
                }
                in.close();
                in = null;

                // write the output file (You have now copied the file)
                out.flush();
                out.close();
                out = null;
                out2.flush();
                out2.close();
                out2 = null;
            }


        }  catch (FileNotFoundException fnfe1) {
            Log.e("tag", fnfe1.getMessage());
        }
        catch (Exception e) {
            Log.e("tag", e.getMessage());
        }

    }
    public String LayerFieldName_By_LayerId(int layer_id) {


        String table = "";

        try {
            //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
            if (context.getResources().getInteger(R.integer.P_H_M_LayerID) == layer_id)
                table = "sde.MV_POLE.";
            else if (context.getResources().getInteger(R.integer.P_T_H_M_LayerID) == layer_id)
                table = "SDE.pl_MDSub.";
            else if (context.getResources().getInteger(R.integer.P_T_Z_M_LayerID) == layer_id)
                table = "SDE.Pd_MDSub.";
            else if (context.getResources().getInteger(R.integer.P_H_Z_LayerID) == layer_id)
                table = "SDE.LV_Pole.";

//table="";
            return table;
        } catch (Exception ex) {

            return  "tbl_list_pt";
        }
    }
    private void OpenDataBaseReadOnly()
    {

        pm_db = SQLiteDatabase.openDatabase(DATABASE_NAME, null, SQLiteDatabase.OPEN_READONLY);

    }
    private void OpenDataBase()
    {

        pm_db = SQLiteDatabase.openDatabase(DATABASE_NAME, null, SQLiteDatabase.OPEN_READWRITE);

    }
    private void ClodeDataBase()
    {
        pm_db.close();
    }
    public ViewData(Context _context)
    {

        this.context=_context;
    }
    public ViewData(Context _context,String database_name)
    {

        this.context=_context;
        DATABASE_NAME=database_name;
    }
    public List<ZirGoroh> List_ZirGoroh(String Where)
    {
        List < ZirGoroh > list_zirgoroh = new ArrayList< ZirGoroh >();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_zirgoroh+" "+Where;
OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_zirgoroh.add ( new ZirGoroh ( cursor.getInt(0) , cursor.getString(1),cursor.getInt(2) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_zirgoroh;
    }
    public List<ZirGoroh> List_ZirGoroh(int code_goroh)
    {
        List < ZirGoroh > list_zirgoroh = new ArrayList< ZirGoroh >();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_zirgoroh +" Where code_list="+code_goroh;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_zirgoroh.add ( new ZirGoroh ( cursor.getInt(0) , cursor.getString(1),cursor.getInt(2) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_zirgoroh;
    }
    public long insert(String TableName,String Fields[],Object Values[]){


        try {
            /*StringBuilder sql = new StringBuilder();
            sql.append("INSERT");

            sql.append(" INTO ");
            sql.append(TableName);
            sql.append('(');


            for (int i=0;i<Fields.length;i++) {
                sql.append((i > 0) ? "," : "");
                sql.append(Fields[i]);
            }



            sql.append(')');
            sql.append(" VALUES (");
            for (int i = 0; i < Values.length; i++) {
                sql.append((i > 0) ? ",?" : "?");
            }
            sql.append(')');*/
            ContentValues cv=new ContentValues();
            for(int i=0;i<Fields.length;i++)
                cv.put(Fields[i],Values[i].toString());
OpenDataBase();
            long res=  pm_db.insert(TableName, Fields[0], cv);

ClodeDataBase();

            return  res;
        }
        catch(SQLiteDatabaseCorruptException ex){

            try {
                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.db";

                String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.bak";
                String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android2.bak";
                File fileorg = new File(inputPath);
                File filenew = new File(outputPath);
                File filenew2 = new File(outputPath2);

                if (filenew.exists()) {
                    if(filenew.length()>2000000)
                        filenew.renameTo(fileorg);
                    else if(filenew2.exists())
                    {
                        if(filenew2.length()>2000000)
                            filenew2.renameTo(fileorg);
                    }
                }
                else if(filenew2.exists())
                {
                    if(filenew2.length()>2000000)
                        filenew2.renameTo(fileorg);
                }
            }
            catch (Exception e) {
                Log.e("tag", e.getMessage());
            }
            return  1;}
        catch(Exception ex )
        {
            if(ex!=null) {
                int xx = 0;
                xx=0;
            }
            return -1;
        }

    }

    public int update(String TableName,String[] Fields,Object[] Values,  String KeyField,String KeyValue){


        ContentValues cv=new ContentValues();
        for(int i=0;i<Fields.length;i++)
            cv.put(Fields[i],Values[i].toString());

       int res=-1;
        Log.e("updated", "updated");
        try {
            OpenDataBase();
             res = pm_db.update(TableName, cv, KeyField + " = ?",
                    new String[]{KeyValue});

        }
        catch(Exception ex )
        {
            if(ex!=null)
            {
                int xx=0;
                xx=0;
            }

            res=0;
        }
finally {
            ClodeDataBase();
            return res;
        }
        // updating row


    }
    public long executesql(String query){

int res=0;
        try {

String[] querys=query.split(";");
            OpenDataBase();

            pm_db.beginTransaction();
            for (String qry:querys) {
                pm_db.execSQL(qry);
            }

            pm_db.setTransactionSuccessful();
           res=1;


        }

        catch(Exception ex )
        {
            if(ex!=null) {
                int xx = 0;
                xx=0;
            }
            res=-1;
        }
        finally { pm_db.endTransaction();
            ClodeDataBase();
        }
        return  res;
    }
    public long executesql(String TableName,String Fields[],Object Values[]){


        try {
            StringBuilder sql = new StringBuilder();
            sql.append("INSERT");

            sql.append(" INTO ");
            sql.append(TableName);
            sql.append('(');


            for (int i=0;i<Fields.length;i++) {
                sql.append((i > 0) ? "," : "");
                sql.append(Fields[i]);
            }



            sql.append(')');
            sql.append(" VALUES (");
            for (int i = 0; i < Values.length; i++) {
                sql.append((i > 0) ? ",?" : "?");
            }
            sql.append(')');

            OpenDataBase();
             pm_db.execSQL(sql.toString(), Values);

            ClodeDataBase();

            return  1;
        }
        catch(SQLiteDatabaseCorruptException ex){

            try {
                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.db";

                String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android.bak";
                String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_android2.bak";
                File fileorg = new File(inputPath);
                File filenew = new File(outputPath);
                File filenew2 = new File(outputPath2);

                if (filenew.exists()) {
                    if(filenew.length()>2000000)
                        filenew.renameTo(fileorg);
                    else if(filenew2.exists())
                    {
                        if(filenew2.length()>2000000)
                            filenew2.renameTo(fileorg);
                    }
                }
                else if(filenew2.exists())
                {
                    if(filenew2.length()>2000000)
                        filenew2.renameTo(fileorg);
                }
            }
            catch (Exception e) {
                Log.e("tag", e.getMessage());
            }
            return  1;}
        catch(Exception ex )
        {
            if(ex!=null) {
                int xx = 0;
                xx=0;
            }
            return -1;
        }

    }
    public List<Irad> List_Irad(String Where)
    {
        List < Irad > list_irad = new ArrayList<Irad>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_irad+" "+Where;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_irad.add ( new Irad ( cursor.getInt(0) , cursor.getString(1),cursor.getInt(3) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_irad;
    }
    public List<Irad> List_Irad(int code_zirgoroh)
    {
        List < Irad > list_irad = new ArrayList<Irad>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_irad+" where code_zirgoroh=" + code_zirgoroh;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_irad.add ( new Irad ( cursor.getInt(0) , cursor.getString(1),cursor.getInt(3) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_irad;
    }
    public List<RizIrad> List_RizIrad(String Where)
    {
        List < RizIrad > list_irad = new ArrayList<RizIrad>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_rizirad+" "+Where;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_irad.add ( new RizIrad ( cursor.getInt(0) , cursor.getInt(1),cursor.getString(2) ) );
            } while (cursor.moveToNext());
    }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_irad;
    }
    public List<RizIrad> List_RizIrad(int  code_irad)
    {
        List < RizIrad > list_irad = new ArrayList<RizIrad>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_rizirad+" where code_kharabi=" + code_irad;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_irad.add ( new RizIrad ( cursor.getInt(1) , cursor.getInt(0),cursor.getString(2) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_irad;
    }
    public List<EllateIrad> List_EllateIrad(int code_Irad,int TableId)
    {
        List < EllateIrad > list_ellateirad = new ArrayList<EllateIrad>();
        // Select All Query
        String selectQuery = "SELECT  tbl_olaviat_goroh.code_o,tbl_olaviat_goroh.name_o, FROM  tbl_irad Where tbl_olaviat_goroh inner jon ";
        if(TableId==0)
             selectQuery = "SELECT  tbl_olaviat_goroh.code_o,tbl_olaviat_goroh.name_o,tbl_olaviatRizKharabi.code_rizkharabi FROM   tbl_olaviat_goroh inner join tbl_olaviatRizKharabi on tbl_olaviat_goroh.code_o=tbl_olaviatRizKharabi.code_olaviat where tbl_olaviatRizKharabi.code_rizkharabi="+code_Irad;
        else
            selectQuery = "SELECT  tbl_olaviat_goroh.code_o,tbl_olaviat_goroh.name_o,tbl_olaviatRizKharabi2.code_rizkharabi FROM   tbl_olaviat_goroh inner join tbl_olaviatRizKharabi2 on tbl_olaviat_goroh.code_o=tbl_olaviatRizKharabi2.code_olaviat where tbl_olaviatRizKharabi2.code_rizkharabi="+code_Irad;

        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_ellateirad.add(new EllateIrad(cursor.getInt(0), cursor.getString(1), cursor.getInt(2)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_ellateirad;
    }
    public List<Kala> List_Kala(int code_irad,int code_rizirad,String name_kala)
    {
        List < Kala > list_kala = new ArrayList<Kala>();
        // Select All Query
        String selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,ds_kala.Code_kala from ds_kala where ds_kala.code_kala not in(select code_kala from ds_kalapishnahadi where code_irad="+code_irad+" and code_rizirad="+code_rizirad+") and ( ds_kala.name_kala like '%"+name_kala+"%' or ds_kala.name_amaliat like '%"+name_kala+"%' or ds_kala.code_kala like '%"+name_kala+"%')   order by ds_kala.name_kala+ds_kala.name_amaliat";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_kala.add(new Kala(cursor.getString(0)+"\n" + cursor.getString(1),"0", cursor.getString(2)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_kala;
    }
    public List<KalaPishnahadi> List_Kalapishnahadi(int code_Irad,int code_Rizirad,int code_iradetajhiz)
    {
        Cursor cursor=null;
        List < KalaPishnahadi > list_kalapishnahadi = new ArrayList<KalaPishnahadi>();
        // Select All Query
        String selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,ds_kalapishnahadi.code_fehrestbaha,ds_kalapishnahadi.Code_kala,ds_kalapishnahadi.code_irad,ds_kalapishnahadi.code_rizirad from ds_kala inner join ds_kalapishnahadi on ds_kala.Code_kala=ds_kalapishnahadi.Code_kala where ds_kalapishnahadi.code_irad="+code_Irad+" and ds_kalapishnahadi.code_rizirad="+code_Rizirad+" and ds_kalapishnahadi.Code_kala not in(select co_ka from ds_kharabikala where kharabiid="+code_iradetajhiz+") order by ds_kala.arzesh desc";
        OpenDataBaseReadOnly();
        try {
            cursor = pm_db.rawQuery(selectQuery, (null));
        }
        catch(Exception ex)
        {
             selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,ds_kalapishnahadi.code_fehrestbaha,ds_kalapishnahadi.Code_kala,ds_kalapishnahadi.code_irad,ds_kalapishnahadi.code_rizirad from ds_kala inner join ds_kalapishnahadi on ds_kala.Code_kala=ds_kalapishnahadi.Code_kala where ds_kalapishnahadi.code_irad="+code_Irad+" and ds_kalapishnahadi.code_rizirad="+code_Rizirad+" and ds_kalapishnahadi.Code_kala not in(select co_ka from ds_kharabikala where kharabiid="+code_iradetajhiz+") order by ds_kala.Name_kala+ds_kala.Name_amaliat";
            cursor = pm_db.rawQuery(selectQuery, (null));
        }
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_kalapishnahadi.add ( new KalaPishnahadi ( cursor.getString(0)+"\n" +cursor.getString(1) , cursor.getString(2),cursor.getString(3),cursor.getString(4),cursor.getString(5))  );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_kalapishnahadi;
    }



    public List<KalaPishnahadi> List_Kalapishnahadi(int code_Irad,int code_Rizirad,int code_iradetajhiz,String name_kala)
    {
        Cursor cursor=null;
        List < KalaPishnahadi > list_kalapishnahadi = new ArrayList<KalaPishnahadi>();
        // Select All Query
        String selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,ds_kalapishnahadi.code_fehrestbaha,ds_kalapishnahadi.Code_kala,ds_kalapishnahadi.code_irad,ds_kalapishnahadi.code_rizirad from ds_kala inner join ds_kalapishnahadi on ds_kala.Code_kala=ds_kalapishnahadi.Code_kala where ds_kalapishnahadi.code_irad="+code_Irad+" and ds_kalapishnahadi.code_rizirad="+code_Rizirad+" and ds_kalapishnahadi.Code_kala not in(select co_ka from ds_kharabikala where kharabiid="+code_iradetajhiz+") and ( ds_kala.name_kala like '%"+name_kala+"%' or ds_kala.name_amaliat like '%"+name_kala+"%' or ds_kala.code_kala like '%"+name_kala+"%')  order by ds_kala.arzesh desc";
        OpenDataBaseReadOnly();
        try {
            cursor = pm_db.rawQuery(selectQuery, (null));
        }
        catch(Exception ex)
        {
            selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,ds_kalapishnahadi.code_fehrestbaha,ds_kalapishnahadi.Code_kala,ds_kalapishnahadi.code_irad,ds_kalapishnahadi.code_rizirad from ds_kala inner join ds_kalapishnahadi on ds_kala.Code_kala=ds_kalapishnahadi.Code_kala where ds_kalapishnahadi.code_irad="+code_Irad+" and ds_kalapishnahadi.code_rizirad="+code_Rizirad+" and ds_kalapishnahadi.Code_kala not in(select co_ka from ds_kharabikala where kharabiid="+code_iradetajhiz+") order by ds_kala.Name_kala+ds_kala.Name_amaliat";
            cursor = pm_db.rawQuery(selectQuery, (null));
        }
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_kalapishnahadi.add ( new KalaPishnahadi ( cursor.getString(0)+"\n" +cursor.getString(1) , cursor.getString(2),cursor.getString(3),cursor.getString(4),cursor.getString(5))  );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_kalapishnahadi;
    }

    public List<KalaIrad> List_Kalairad(int code_Iradetajhiz)
    {
        List < KalaIrad > list_kalairad = new ArrayList<KalaIrad>();
        // Select All Query
        String selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,Ds_kharabikala.Co_ka,Ds_kharabikala.kharabiid,Ds_kharabikala.tedad,Ds_kharabikala.no_amaliat,Ds_kharabikala.flag_enteghal from ds_kala inner join Ds_kharabikala on ds_kala.Code_kala=Ds_kharabikala.Co_ka where Ds_kharabikala.kharabiid="+code_Iradetajhiz+"";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_kalairad.add(new KalaIrad(cursor.getString(0) +"\n" + cursor.getString(1),"",cursor.getString(2), cursor.getString(3), cursor.getFloat(4),cursor.getInt(5),cursor.getInt(6)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();
//netvision
        // returning labels
        return list_kalairad;
    }
    public List<IradePortekrar> List_Iradateportekrar(String Order,int noe_tajhiz)
    {
        int no=StaticUtilities.Tabdile_NoeTajhiz( StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());
  //      int no=noe_tajhiz;
        List < IradePortekrar > list_iradetajhiz = new ArrayList<IradePortekrar>();
        // Select All Query
        try {
            String selectQuery = "select  Tbl_Tekrarr.irad,Tbl_Tekrarr.rizirad,tbl_irad.onvan_irad,tbl_iradatcheck.name_irad," +
                    "Tbl_Tekrarr.ellat,Tbl_Tekrarr.khamoshi,Tbl_Tekrarr.dorbin,Tbl_Tekrarr.noe_tajhiz,Tbl_Tekrarr.tedad,Tbl_Tekrarr.olaviat1,Tbl_Tekrarr.olaviat2,Tbl_Tekrarr.olaviat3, tbl_olaviat_goroh.name_o,Tbl_Tekrarr.adad_olaviat from Tbl_Tekrarr  inner join tbl_irad on Tbl_Tekrarr.irad=tbl_irad.code_irad left join tbl_iradatcheck on Tbl_Tekrarr.rizirad=tbl_iradatcheck.code_irad inner join tbl_olaviat_goroh on Tbl_Tekrarr.ellat=tbl_olaviat_goroh.code_o where Tbl_Tekrarr.noe_tajhiz=" + no + " order by  Tbl_Tekrarr."+Order + " desc";
            OpenDataBaseReadOnly();
            Cursor cursor = pm_db.rawQuery(selectQuery, (null));
            //iraniansant
            // looping through all rows and adding to list
            int i = StaticUtilities.TedadeIradePortekrar;
            if (cursor.moveToFirst()) {
                do {

                    list_iradetajhiz.add(new IradePortekrar(cursor.getInt(0), cursor.getInt(1), cursor.getString(2) + "/" + cursor.getString(3) + "/" + cursor.getString(12), cursor.getInt(4), cursor.getInt(5), cursor.getInt(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9), cursor.getInt(10), cursor.getInt(11),cursor.getInt(13)));
                    i--;

                } while (cursor.moveToNext() && i > 0);
            }

            // closing connection
            cursor.close();
            ClodeDataBase();

            // returning labels
            return list_iradetajhiz;
        }
        catch(Exception ex)
        {
         int i=0;
            return  null;
        }
    }
    String  irade_tajhiz_query=" select  * from ";
    public List<IradeTajhiz> List_IradeTajhiz(int Code_Tajhiz,int Code_Bazdid)
    {
        List < IradeTajhiz > list_iradetajhiz = new ArrayList<IradeTajhiz>();
        // Select All Query
        String selectQuery =irade_tajhiz_query+" where (tbl_bazdid_shode.code_bazdid="+Code_Bazdid+" and tbl_bazdid_shode.code_bazdid<>0) or (tbl_bazdid_shode.code_tajhiz="+Code_Tajhiz +" and tbl_bazdid_shode.code_tajhiz<>0)";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                IradeTajhiz iradeTajhiz= new IradeTajhiz (cursor.getInt(0) , cursor.getInt(1),cursor.getInt(2),cursor.getString(3)+"/"+cursor.getString(4)+"/"+cursor.getString(16),cursor.getInt(5),cursor.getInt(6), cursor.getInt(7),cursor.getInt(8),cursor.getString(10),cursor.getString(11),cursor.getInt(15),cursor.getInt(12),cursor.getString(13),cursor.getString(14),cursor.getString(24),cursor.getString(25) ,cursor.getString(17),"0",cursor.getInt(18),cursor.getInt(19),Code_Tajhiz,cursor.getInt(20),cursor.getInt(21),cursor.getInt(22),cursor.getInt(23),cursor.getInt(26)) ;
                if(iradeTajhiz.getJadid()==0) {
                    //iradeTajhiz.setJadid(1);
                    iradeTajhiz.setCode_bazdid(Code_Bazdid);
                    Date date = new Date();
                    String saat = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
                    iradeTajhiz.setTarikh(new ShamsiCalender().getCurrentShamsidate());
                    iradeTajhiz.setSaat(saat);
                    //iradeTajhiz.Edit_Tarikh_Saat(context);
                }
                list_iradetajhiz.add (iradeTajhiz);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_iradetajhiz;
    }
    public List<TajhizeBazdid>  List_Tajhiz_NotSended2(String noe_Tajhiz) {
        TajhizeBazdid tajhizeBazdid = null;
        //lfu//khoroji
        //abr//kilid kol
        return  null;
    }
    public List<IradeTajhiz> List_IradeTajhiz_Not_Sended()
    {
        List < IradeTajhiz > list_iradetajhiz = new ArrayList<IradeTajhiz>();
        // Select All Query
        String selectQuery =irade_tajhiz_query+" where tbl_bazdid_shode.flag_enteghal=0 or pk_id in(select pk_id from Tbl_Olaviat_ElaatKharabi where flag_enteghal=0 or flag_enteghal is null) or pk_id in(select kharabiid from DS_kharabikala where flag_enteghal=0 or flag_enteghal is null) or pk_id in(select code_iradetajhiz from tbl_tasvireirad where flag_enteghal=0 or flag_enteghal is null) ";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                IradeTajhiz iradeTajhiz= new IradeTajhiz (cursor.getInt(0) , cursor.getInt(1),cursor.getInt(2),cursor.getString(3)+"/"+cursor.getString(4)+"/"+cursor.getString(16),cursor.getInt(5),cursor.getInt(6), cursor.getInt(7),cursor.getInt(8),cursor.getString(10),cursor.getString(11),cursor.getInt(15),cursor.getInt(12),cursor.getString(13),cursor.getString(14),cursor.getString(24),cursor.getString(25) ,cursor.getString(17),"0",cursor.getInt(18),cursor.getInt(19),0,cursor.getInt(20),cursor.getInt(21),cursor.getInt(22),cursor.getInt(23),0) ;
                list_iradetajhiz.add (iradeTajhiz);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_iradetajhiz;
    }
    public List<Feeder> List_Feeder_Not_Sended()
    {
        List < Feeder > list_feeder = new ArrayList<Feeder>();
        // Select All Query
        String selectQuery ="select  * from TBL_Bargiri_Fider_Post where (flag_enteghal=-1 or flag_enteghal=0 or edited=1) and (Amparj_FazNol_R+1<>1 and not Amparj_FazNol_R  is null )";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                Feeder feeder=  new Feeder ();
                feeder.setCode_pt(cursor.getInt(0));
                feeder.setCode_feeder(cursor.getInt(1));
                feeder.setName_feeder(cursor.getString(2));
                feeder.setNoe_fider(cursor.getInt(3));
                feeder.setTedade_madar(cursor.getInt(4));
                feeder.setGhodrate_kilid(cursor.getString(5));
                feeder.setTarikh(cursor.getString(6));
                feeder.setSaat(cursor.getString(7));
                feeder.setAm_f_m_r(cursor.getString(9));
                feeder.setAm_f_m_s(cursor.getString(10));
                feeder.setAm_f_m_t(cursor.getString(11));
                feeder.setAm_f_r(cursor.getString(12));
                feeder.setAm_f_s(cursor.getString(13));
                feeder.setAm_f_t(cursor.getString(14));
                feeder.setAm_f_n(cursor.getString(15));
                feeder.setV_f_r(cursor.getString(16));
                feeder.setV_f_s(cursor.getString(17));
                feeder.setV_f_t(cursor.getString(18));
                feeder.setV_l_r(cursor.getString(19));
                feeder.setV_l_s(cursor.getString(20));
                feeder.setV_l_t(cursor.getString(21));
                feeder.setNoe_kabl1(cursor.getString(22));
                feeder.setSathe_maghta1(cursor.getString(23));
                feeder.setNoe_kabl2(cursor.getString(24));
                feeder.setSathe_maghta2(cursor.getString(25));
                feeder.setNoe_kabl3(cursor.getString(26));
                feeder.setSathe_maghta3(cursor.getString(27));
                feeder.setNoe_kabl4(cursor.getString(28));
                feeder.setSathe_maghta4(cursor.getString(29));
                feeder.setId_feeder(cursor.getInt(30));
                feeder.setFlag_enteghal(cursor.getInt(31));
                feeder.setX(cursor.getString(33));
                feeder.setY(cursor.getString(34));
                feeder.setErtefa(cursor.getFloat(35));
                feeder.setDama(cursor.getFloat(36));
                feeder.setDama_ehsasi(cursor.getFloat(37));
                feeder.setRotobat(cursor.getFloat(38));
                feeder.setTarikhsaat(cursor.getString(40));
                list_feeder.add(feeder);

            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_feeder;
    }
    public List<Feeder> List_Feeder_Not_WeatherData()
    {
        List < Feeder > list_feeder = new ArrayList<Feeder>();
        // Select All Query
        String selectQuery ="select  * from TBL_Bargiri_Fider_Post where  dama is null and not x is null ";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                Feeder feeder=  new Feeder ();
                feeder.setCode_pt(cursor.getInt(0));
                feeder.setCode_feeder(cursor.getInt(1));
                feeder.setName_feeder(cursor.getString(2));
                feeder.setNoe_fider(cursor.getInt(3));
                feeder.setTedade_madar(cursor.getInt(4));
                feeder.setGhodrate_kilid(cursor.getString(5));
                feeder.setTarikh(cursor.getString(6));
                feeder.setSaat(cursor.getString(7));
                feeder.setAm_f_m_r(cursor.getString(9));
                feeder.setAm_f_m_s(cursor.getString(10));
                feeder.setAm_f_m_t(cursor.getString(11));
                feeder.setAm_f_r(cursor.getString(12));
                feeder.setAm_f_s(cursor.getString(13));
                feeder.setAm_f_t(cursor.getString(14));
                feeder.setAm_f_n(cursor.getString(15));
                feeder.setV_f_r(cursor.getString(16));
                feeder.setV_f_s(cursor.getString(17));
                feeder.setV_f_t(cursor.getString(18));
                feeder.setV_l_r(cursor.getString(19));
                feeder.setV_l_s(cursor.getString(20));
                feeder.setV_l_t(cursor.getString(21));
                feeder.setNoe_kabl1(cursor.getString(22));
                feeder.setSathe_maghta1(cursor.getString(23));
                feeder.setNoe_kabl2(cursor.getString(24));
                feeder.setSathe_maghta2(cursor.getString(25));
                feeder.setNoe_kabl3(cursor.getString(26));
                feeder.setSathe_maghta3(cursor.getString(27));
                feeder.setNoe_kabl4(cursor.getString(28));
                feeder.setSathe_maghta4(cursor.getString(29));
                feeder.setId_feeder(cursor.getInt(30));
                feeder.setFlag_enteghal(cursor.getInt(31));
                feeder.setX(cursor.getString(33));
                feeder.setY(cursor.getString(34));
                feeder.setTarikhsaat(cursor.getString(40));
                //feeder.setTarikhsaat(Date.parse( cursor.getString(40)));
                list_feeder.add(feeder);

            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_feeder;
    }
    public String List_DeletedQuery()
    {

        // Select All Query
        String selectQuery ="select * from tbl_deleted";
        String result="";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                result+=" "+cursor.getString(0)+" ";
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        if(result =="")
            return  "0";
        else
        return result;
    }
    public  List<OlaviateIrad> List_OlaviateIrad(int code_iradetajhiz,boolean not_send)
    {
        List < OlaviateIrad > olaviateIradList = new ArrayList<OlaviateIrad>();
        // Select All Query
        String selectQuery ="SELECT * FROM Tbl_Olaviat_ElaatKharabi where PK_ID="+code_iradetajhiz;
        if(not_send)
            selectQuery+=" and (flag_enteghal=0 or flag_enteghal is null)";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                OlaviateIrad olaviateIrad= new OlaviateIrad (0,cursor.getInt(0) , cursor.getInt(2),"",cursor.getInt(1));
                olaviateIradList.add (olaviateIrad);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return olaviateIradList;
    }
    public  List<KalaIrad> List_KalaIrad(int code_iradetajhiz,boolean not_send)
    {
        List < KalaIrad > kalaIradList = new ArrayList<KalaIrad>();
        // Select All Query
        String selectQuery ="SELECT * FROM DS_kharabikala where kharabiid="+code_iradetajhiz;
        if(not_send)
            selectQuery+=" and (flag_enteghal=0 or flag_enteghal is null)";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                KalaIrad kalaIrad= new KalaIrad ("","0",cursor.getString(1),cursor.getString(0),cursor.getFloat(2),0,0);
                kalaIradList.add (kalaIrad);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return kalaIradList;
    }
    public TajhizeBazdid  TajhizeBazdid_By_GisCode(String code_Gis,String noe_Tajhiz) {
        TajhizeBazdid tajhizeBazdid = null;
        if(code_Gis.startsWith("{"))
            code_Gis=code_Gis.substring(1,code_Gis.length()-2);
        try {
            //String selectQuery = "select code_bazdid from Tbl_bazdid_shode ";
            String table="",filed="";
            switch (noe_Tajhiz)
            {
                //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                case "3"://"P_H_M
                case "4":
                    table="tbl_list_qffm";
                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar,code_qffm";
                    break;
                case "1":
                case "2":
                    table="tbl_list_pt";
                    filed="code,name_pft,nmasir_qffm,name_pt,address_pt,vaziat,ghodrat_pt,noe_karbari,sale_sakht,count_fidr_fz1,code_pt,pelak,qffm,valid";
                    break;
                case "5"://"P_H_M
                case "6":
                    table="tbl_list_ffz";
                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar";
                    break;

            }
            String selectQuery = "select "+filed+" from "+table+" where GlobalID like '%" + code_Gis+"%'";
            OpenDataBaseReadOnly();
            Cursor cursor = pm_db.rawQuery(selectQuery, (null));

            if (cursor.moveToFirst()) {
                do {
                    switch (noe_Tajhiz)
                    {
                        //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                        case "3"://"P_H_M
                        case "4":

                            break;
                        case "1":
                        case "2":
                            tajhizeBazdid = new Post_H_M(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf(noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getInt(9),cursor.getInt(10),cursor.getString(11),cursor.getInt(12),cursor.getInt(13));
                            break;
                        case "5"://"P_H_M
                        case "6":
                            break;
                    }
                    //tajhizeBazdid = new TajhizeBazdid(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf( noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5));
                } while (cursor.moveToNext());
            }

            // closing connection
            cursor.close();
            ClodeDataBase();

            // returning labels
            return tajhizeBazdid;
        } catch (Exception ex) {
            DatabaseHandler databaseHandler= new DatabaseHandler(getApplicationContext());
            if (!databaseHandler.isTableExist("tbl_user")) {
                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_androidb.db";

                String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bargiri/pm_androidb.bak";
                File fileorg = new File(inputPath);
                File filenew = new File(outputPath);
                if(filenew.exists()) {
                    //fileorg.delete();
                    filenew.renameTo(fileorg);
                    copyFile();
                    return  TajhizeBazdid_By_GisCode( code_Gis, noe_Tajhiz) ;
                }
                else
                    return  null;
            }
            return null;
        }
    }

    public List<TasvireIrad> List_Tasvireirad(int code_iradetajhiz) throws IOException {
        List < TasvireIrad > list_tasvireirad = new ArrayList<TasvireIrad>();
        // Select All Query
        String selectQuery = "SELECT  * FROM tbl_tasvireirad where code_iradetajhiz="+code_iradetajhiz+"";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                byte[]  data= cursor.getBlob(2) ;
                //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
                list_tasvireirad.add(new TasvireIrad( cursor.getInt(0),cursor.getInt(1), data,cursor.getInt(3)));

            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();
//01133606977
        // returning labels
        return list_tasvireirad;
    }
    public String Title_By_Code(String table,String code,String title,int value) {
        String res="";
        // Select All Query
        String selectQuery = "SELECT  "+title +" FROM "+table+" where "+code+"="+value+"";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {

                res= cursor.getString(0) ;
                //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);


        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return res ;
    }
    public List<Olaviat> List_Olaviat()
    {
        List <Olaviat> list_olaviat = new ArrayList<Olaviat>();
        // Select All Query
        String selectQuery = "select * from Tbl_Elaat_Kharabi order by code_elaat";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_olaviat.add ( new Olaviat (cursor.getInt(0),cursor.getString(1))  );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_olaviat;
    }
    public List<Bitmap> get_pic(String Where) throws IOException {
        List < Bitmap > list_irad = new ArrayList<Bitmap>();
        // Select All Query
        String selectQuery = "SELECT  * FROM tbl_image";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                byte[]  data= cursor.getBlob(0) ;
                Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
                list_irad.add(photo);

            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_irad;
    }
    public String Bazdidhaie_Roz(String tarikh)
    {



        String map_code="";

        String selectQuery = "SELECT  GlobalID FROM tbl_list_qffm where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and tarikheshoro='"+tarikh+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                if(val.length()>16)
                    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";

            } while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Bazdidhaie_Roz(String tarikh,int LayerID)
    {



        String map_code="";
String table=TableName_By_LayerId(LayerID);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and tarikheshoro='"+tarikh+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                if(val.length()>16)
                    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                i++;

            } while (cursor.moveToNext()  );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Bazdid_Shode()
    {



        String map_code="";

        String selectQuery = "SELECT  GlobalID FROM tbl_list_qffm where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and vaziat='"+"بازدید شده"+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                try {
                    String val=cursor.getString(0);
                    if(val.length()>16)
                        val=val.substring(0,16);
                    map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            } while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }

    public String Manateghe_Bazdid_Shode()
    {



        String map_code="";

        String selectQuery = "SELECT  code_gis FROM tbl_tajhizate_bazdidshode order by tarikh desc";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                try {
                    String val=cursor.getString(0);
                    if(val.length()>16)
                        val=val.substring(0,16);
                    map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            } while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Akharin_Bazdid()
    {



        String map_code="";

        String selectQuery = "select  tbl_list_qffm.GlobalID from tbl_bazdid_shode inner join tbl_list_qffm on tbl_bazdid_shode.Code_Bazdid=tbl_list_qffm.Code    where tbl_list_qffm.code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"  order by tbl_bazdid_shode.Tarikh desc,tbl_bazdid_shode.Zaman desc";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            //do {
            try {
                String val=cursor.getString(0);
                if(val.length()>16)
                    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '" + val + "%' or ";
            }
            catch(Exception ex)
            {
                int x=0;
            }

            //} while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Akharin_Bazdid(int LayerID)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerID);
        String selectQuery = "select  "+ table+".GlobalID from tbl_bazdid_shode inner join "+table+" on tbl_bazdid_shode.Code_Bazdid="+table+".Code    where "+table+".code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"  order by tbl_bazdid_shode.Tarikh desc,tbl_bazdid_shode.Zaman desc";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            //do {
                try {
                    String val=cursor.getString(0);
                    if(val.length()>16)
                        val=val.substring(0,16);
                    map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            //} while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String TableName_By_LayerId(int layer_id) {


        String table = "";

        try {
            //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
            if (context.getResources().getInteger(R.integer.P_H_Z_LayerID) == layer_id)
                table = "tbl_list_ffz";
            if (context.getResources().getInteger(R.integer.P_H_M_LayerID) == layer_id)
                table = "tbl_list_qffm";
            else if (context.getResources().getInteger(R.integer.P_T_H_M_LayerID) == layer_id)
                table = "tbl_list_pt";
            else if (context.getResources().getInteger(R.integer.P_T_Z_M_LayerID) == layer_id)
                table = "tbl_list_pt";
            else if (context.getResources().getInteger(R.integer.P_H_Z_LayerID) == layer_id)
                table = "tbl_list_ffz";


            return table;
        } catch (Exception ex) {

            return  "tbl_list_pt";
        }
    }
    public String FieldName_By_LayerId(int layer_id) {


        String table = "";

        try {
            //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
            if (context.getResources().getInteger(R.integer.P_H_M_LayerID) == layer_id)
                table = "code_payeh";
            else if (context.getResources().getInteger(R.integer.P_T_H_M_LayerID) == layer_id)
                table = "code_pt";
            else if (context.getResources().getInteger(R.integer.P_T_Z_M_LayerID) == layer_id)
                table = "code_pt";
            else if (context.getResources().getInteger(R.integer.P_H_Z_LayerID) == layer_id)
                table = "code_payeh";


            return table;
        } catch (Exception ex) {

            return  "tbl_list_pt";
        }
    }
    public String Bazdid_Nashode()
    {



        String map_code="";

        String selectQuery = "SELECT  GlobalID FROM tbl_list_qffm where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and  vaziat<>'"+"بازدید شده"+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                if(val.length()>16)
                    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";


            } while (cursor.moveToNext() );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Bazdid_Shode(int LayerID)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerID);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and bazdid_shode=1 order by code";
        //String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and vaziat='"+"بازدید شده"+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                try {
                    String val=cursor.getString(0);

                    map_code +=  "'" + val + "' , ";
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            } while (cursor.moveToNext() );
        }
        map_code=map_code.substring(0,map_code.length()-2)+")";
        return  map_code;
    }

    public String Bazdid_Nashode(int LayerId)
    {
        String map_code = "";
try {



    String table = TableName_By_LayerId(LayerId);
    String selectQuery = "SELECT  GlobalID FROM " + table + " where code_ekip=" + String.valueOf(StaticUtilities.user.getCode_ekip()) + " and  (bazdid_shode is null or bazdid_shode=0) order by code";
    //String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and  vaziat<>'"+"بازدید شده"+"' order by code";
    OpenDataBaseReadOnly();
    Cursor cursor = pm_db.rawQuery(selectQuery, (null));

    // looping through all rows and adding to list
    int i = 0;
   map_code = context.getString(R.string.mapid_fieldname) + " in(";
  // if(LayerId==2 || LayerId==5)
    //  map_code =   "GlobalID_1 in('',";
    if (cursor.moveToFirst()) {
        do {
            String val = cursor.getString(0);
          if(val.contains("{"))
             val= val.substring(1,val.length()-1);


            //val=val.substring(1);
            //if(val.length()>16)
            //    val=val.substring(0,16);
//if(val.length()>5)
            map_code += "'" + val + "' , ";
            i++;

        } while (cursor.moveToNext());
    }
    map_code = map_code.substring(0, map_code.length() - 2) + ")";

}
catch(Exception ex)
{
    map_code="";
}
        return  map_code;
    }
    public String Bargiri_Nashode(int LayerID)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerID);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_pt  in(select code_post from TBL_Bargiri_Fider_Post  where  (Amparj_FazNol_R+1=1 or Amparj_FazNol_R is null) and (Amparj_FazNol_S+1=1 or Amparj_FazNol_S is null) and (Amparj_FazNol_T+1=1 or Amparj_FazNol_T is null) and (Amparj_FazNol_N+1=1 or Amparj_FazNol_N is null)   ) or code_pt not  in(select code_post from TBL_Bargiri_Fider_Post  )";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        String val="0";
        // looping through all rows and adding to list
        int i=0;
        int j=0;
        if ( cursor.moveToFirst () ) {
            do {
                j++;
                try {
                    val=cursor.getString(0);
                    if(StaticUtilities.offlinemode)
                    {
                        map_code += "'" + val + "' , ";
                    }
                    else {
                        if (i++ < 1000)
                            map_code += "'" + val + "' , ";
                    }
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            } while (cursor.moveToNext() );
        }
        map_code +=  "'" + val + "')";
        return  map_code;
    }
    public String Bargiri_Shode(int LayerID)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerID);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_pt not in(select code_post from TBL_Bargiri_Fider_Post  where (Amparj_FazNol_R+1=1  or Amparj_FazNol_R is null)  ) and code_pt  in(select code_post from TBL_Bargiri_Fider_Post  )";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="0";
        map_code= context.getString(R.string.mapid_fieldname)+" in(";

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                try {
                    val=cursor.getString(0);

                    map_code +=  "'" + val + "' , ";
                }
                catch(Exception ex)
                {
                    int x=0;
                }

            } while (cursor.moveToNext() );
        }
        map_code +=  "'" + val + "')";
        return  map_code;
    }
    public boolean Check_exist_bargiri(int code_bazdid, String tbl_name,int noe_bargiri){

        String query="select code_bazdid from "+tbl_name+" where code_bazdid="+code_bazdid+" and noe_bargiri="+noe_bargiri;
        OpenDataBaseReadOnly();
        Cursor cursor=pm_db.rawQuery(query,null);
        if (cursor.getCount() !=0){
            cursor.moveToFirst();
            cursor.close();
            ClodeDataBase();
            return true;
        }else {
            cursor.close();
            ClodeDataBase();
            return false;
        }
    }
    public Bargiri bargiri_display(int code_bazdid,int noe_bargiri){
        Bargiri bargiri;
        String query="select rang_kilid_asli,rang_fider_A,rang_fider_B,rang_fider_C,rang_fider_D,jarian_kilid_asli_Lr,jarian_kilid_asli_Ls,jarian_kilid_asli_Lt,jarian_kilid_asli_Ln,jarian_fider_A_Lr,jarian_fider_A_Ls,jarian_fider_A_Lt,jarian_fider_A_Ln,jarian_fider_B_Lr,jarian_fider_B_Ls,jarian_fider_B_Lt,jarian_fider_B_Ln,jarian_fider_C_Lr,jarian_fider_C_Ls,jarian_fider_C_Lt,jarian_fider_C_Ln,jarian_fider_D_Lr,jarian_fider_D_Ls,jarian_fider_D_Lt,jarian_fider_D_Ln,jarian_fider_E_Lr,jarian_fider_E_Ls,jarian_fider_E_Lt,jarian_fider_E_Ln,ebteda_ffz_Vt,ebteda_ffz_Vs,ebteda_ffz_Vr,enteha_feder_A_Vt,enteha_feder_A_Vs,enteha_feder_A_Vr,enteha_feder_B_Vt,enteha_feder_B_Vs,enteha_feder_B_Vr,enteha_feder_C_Vt,enteha_feder_C_Vs,enteha_feder_C_Vr,enteha_feder_D_Vt,enteha_feder_D_Vs,enteha_feder_D_Vr,enteha_feder_asli_Vt,enteha_feder_asli_Vs,enteha_feder_asli_Vr,ebteda_ffz2_Vt,ebteda_ffz2_Vs,ebteda_ffz2_Vr,enteha_feder_A2_Vt,enteha_feder_A2_Vs,enteha_feder_A2_Vr,enteha_feder_B2_Vt,enteha_feder_B2_Vs,enteha_feder_B2_Vr,enteha_feder_C2_Vt,enteha_feder_C2_Vs,enteha_feder_C2_Vr,enteha_feder_D2_Vt,enteha_feder_D2_Vs,enteha_feder_D2_Vr,enteha_feder_asli2_Vt,enteha_feder_asli2_Vs,enteha_feder_asli2_Vr,noe_kabl_asli,maghta_kabl_asli,noe_kabl_A,maghta_kabl_A,noe_kabl_B,maghta_kabl_B,noe_kabl_C,maghta_kabl_C,noe_kabl_D,maghta_kabl_D,noe_kabl_E,maghta_kabl_E from TBL_Bargiri where code_bazdid="+code_bazdid+" and noe_bargiri="+noe_bargiri;
        OpenDataBaseReadOnly();
        Cursor cursor=pm_db.rawQuery(query,null);
        if (cursor.moveToFirst()){
            bargiri=new Bargiri(code_bazdid,cursor.getString(0),cursor.getString(1),cursor.getString(2),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getString(6),cursor.getString(7),cursor.getString(8),cursor.getString(9),cursor.getString(10),cursor.getString(11),cursor.getString(12)
                    ,cursor.getString(13),cursor.getString(14),cursor.getString(15),cursor.getString(16),cursor.getString(17),cursor.getString(18),cursor.getString(19),cursor.getString(20),cursor.getString(21),cursor.getString(22),cursor.getString(23),cursor.getString(24),cursor.getString(25),cursor.getString(26),cursor.getString(27),cursor.getString(28),cursor.getString(29),cursor.getString(30),cursor.getString(31),cursor.getString(32),cursor.getString(33),cursor.getString(34),cursor.getString(35),cursor.getString(36),cursor.getString(37),cursor.getString(38),cursor.getString(39),cursor.getString(40),cursor.getString(41),cursor.getString(42),cursor.getString(43)
                    ,cursor.getString(44),cursor.getString(45),cursor.getString(46),cursor.getString(47),cursor.getString(48),cursor.getString(49),cursor.getString(50),cursor.getString(51),cursor.getString(52)
                    ,cursor.getString(53),cursor.getString(54)
                    ,cursor.getString(55),cursor.getString(56),cursor.getString(57),cursor.getString(58),cursor.getString(59),cursor.getString(60),cursor.getString(61),cursor.getString(62)
                    ,cursor.getString(63),cursor.getString(64),cursor.getString(65)
                    ,cursor.getString(66),cursor.getString(67),cursor.getString(68),cursor.getString(69),cursor.getString(70),cursor.getString(71),cursor.getString(72),cursor.getString(73),cursor.getString(74),cursor.getString(75),cursor.getString(76)

            );
            cursor.close();
            ClodeDataBase();
            return bargiri;

        }else {
            cursor.close();
            ClodeDataBase();
            return null;
        }

    }
    public List<String> Bazdid_Nashode2(int LayerId)
    {



        List<String> map_code=new ArrayList<String>();

        String table=TableName_By_LayerId(LayerId);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and  vaziat<>'"+"بازدید شده"+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                map_code.add(val);
                i++;

            } while (cursor.moveToNext() && i<100 );
        }

        return  map_code;
    }
    public int Darsade_nezarat() {
        int res=0;
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query

        OpenDataBaseReadOnly();

        String selectQuery = "SELECT  darsade_nezarat from tbl_user";
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            res= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return res;
    }
    public int Darsade_nezarat(int projectid) {
        int res=0;
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query

        OpenDataBaseReadOnly();

        String selectQuery = "SELECT  darsade_nezarat from tbl_user where projectid="+String.valueOf( projectid);
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            res= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return res;
    }
    public float Darsade_nezarat_shode() {
        String res="";
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query

        OpenDataBaseReadOnly();

        String selectQuery = "SELECT  count(*) from tbl_list_pt where tamirshode=2 or tamirshode=4 ";
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_qffm where tamirshode=2 or tamirshode=4 ";
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_ffz where tamirshode=2 or tamirshode=4 ";
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_pt ";
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_qffm ";
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_ffz ";
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        float darsad=0;
        try {
            darsad = (tamir_shode * 100) / tedade_tajhizat;
        }
        catch(Exception ex){
            darsad=0;
        }
        new DatabaseHandler(context).ExecuteSql("update tbl_user set darsad_nezarat_bazdid=" + String.valueOf(darsad) + "");
        if (darsad>Darsade_nezarat()) {
            new DatabaseHandler(context).ExecuteSql("update tbl_user set Flag_Tamirat=4 where Flag_Tamirat=3    ");
            new DatabaseHandler(context).ExecuteSql("update tbl_user set Flag_Tamirat=2 where Flag_Tamirat=0    ");


        }
        return (tamir_shode*100)/tedade_tajhizat ;
    }
    public float Darsade_nezarat_shode(int projectid) {
        String res="";
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query

        OpenDataBaseReadOnly();

        String selectQuery = "SELECT  count(*) from tbl_list_pt where (tamirshode=2 or tamirshode=4) and projectid="+String.valueOf( projectid);
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_qffm where (tamirshode=2 or tamirshode=4) and projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_ffz where (tamirshode=2 or tamirshode=4) and projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_pt where projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_qffm where projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_ffz where projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tedade_tajhizat+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        float darsad=0;
        try {
            darsad = (tamir_shode * 100) / tedade_tajhizat;
        }
        catch(Exception ex){
            darsad=0;
        }
        new DatabaseHandler(context).ExecuteSql("update tbl_user set darsad_nezarat_bazdid=" + String.valueOf(darsad) + " where  projectid="+String.valueOf( projectid));
        if (darsad>Darsade_nezarat()) {
            new DatabaseHandler(context).ExecuteSql("update tbl_user set Flag_Tamirat=4 where Flag_Tamirat=3  and projectid="+String.valueOf( projectid));
            new DatabaseHandler(context).ExecuteSql("update tbl_user set Flag_Tamirat=2 where Flag_Tamirat=0   and projectid="+String.valueOf( projectid));


        }
        return (tamir_shode*100)/tedade_tajhizat ;
    }
    public String Nezarat_Bazdid_shode(int LayerId)
    {


//update tbl_bazdid_shode set code_tajhiz=210204
        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".taeedshode_bazdid=1 or not "+table+".taeednashode_bazdid is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                i++;

            } while (cursor.moveToNext() && i<100 );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Nezarat_Bazdid_nashode(int LayerId)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".taeedshode_bazdid is null  and  "+table+".taeednashode_bazdid is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="";
        // looping through all rows and adding to list
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                if(! map_code.contains(val)) {
                    map_code += "'" + val + "' , ";
                    i++;
                }

            } while (cursor.moveToNext()  );
        }
        map_code+=" '"+val+"')";
        return  map_code;
    }
    public String Nezarat_Tamir_shode(int LayerId)
    {


//update tbl_bazdid_shode set code_tajhiz=210204
        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".taeedshode_tamir=1  or not   "+table+".taeednashode_tamir is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                i++;

            } while (cursor.moveToNext() && i<100 );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Nezarat_Tamir_nashode(int LayerId)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".taeedshode_tamir is null and   "+table+".taeednashode_tamir is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="";
        // looping through all rows and adding to list
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                if(! map_code.contains(val)) {
                    map_code += "'" + val + "' , ";
                    i++;
                }

            } while (cursor.moveToNext()  );
        }
        map_code+=" '"+val+"')";
        return  map_code;
    }
    public String Tamir_shode(int LayerId)
    {


//update tbl_bazdid_shode set code_tajhiz=210204
        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".tamirshode=1 or not "+table+".tamirshode is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                i++;

            } while (cursor.moveToNext() && i<100 );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public String Tamir_nashode(int LayerId)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".tamirnashode is null and   "+table+".tamirnashode is null  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="";
        // looping through all rows and adding to list
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                if(! map_code.contains(val)) {
                    map_code += "'" + val + "' , ";
                    i++;
                }

            } while (cursor.moveToNext()  );
        }
        map_code+=" '"+val+"')";
        return  map_code;
    }
    public List<NahveTashkhis> List_NahveTashkhis()
    {
        List < NahveTashkhis > list_nahvetashkhis = new ArrayList<NahveTashkhis>();
        // Select All Query
        String selectQuery = "SELECT  * FROM Tbl_NahveTashkhisekhata";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_nahvetashkhis.add(new NahveTashkhis(cursor.getInt(0), cursor.getString(1)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_nahvetashkhis;
    }
    public List<EllateAdameService> List_EllateAdameService()
    {
        List < EllateAdameService > list_ellateadameservice = new ArrayList<EllateAdameService>();
        // Select All Query
        String selectQuery = "SELECT  * FROM EP_ElateAdameService";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_ellateadameservice.add(new EllateAdameService(cursor.getInt(0), cursor.getString(1)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_ellateadameservice;
    }
    public User GetUser(String username,String password)
    {
        User user=null;

        // Select All Query
        String selectQuery = "select * from tbl_user where username='"+username+"' and password='"+password+"'";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery("select * from Tbl_ListZamanbandi",(null));
        int code_zamanbandi=0;
        try {
            if (cursor.moveToFirst()) {
                do {

                    code_zamanbandi= cursor.getInt(0);
                } while (cursor.moveToNext());
            }
        }
        catch (Exception ex)
        {}

        // closing connection
        cursor.close();
        cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                if(cursor.getColumnCount()>=6)
                     user=new User(cursor.getString(1),cursor.getString(2),cursor.getInt(0),cursor.getString(3),code_zamanbandi,cursor.getFloat(5));
                else
                    user=new User(cursor.getString(1),cursor.getString(2),cursor.getInt(0),cursor.getString(3),code_zamanbandi,0);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return user;
    }
    public  int Get_Code_By_Title(String Table_Name,String Code_Field,String TitleField,String Title_Value)
    {
        int code = 0;
        try {
            // Select All Query

            String selectQuery = "select " + Code_Field + " from " + Table_Name + " where " + TitleField + "like '%" + Title_Value + "%'";
            OpenDataBaseReadOnly();
            Cursor cursor = pm_db.rawQuery(selectQuery, (null));

            // looping through all rows and adding to list
            if (cursor.moveToFirst()) {
                    code=cursor.getInt(0);
            }

            // closing connection
            cursor.close();
            ClodeDataBase();
        }
        catch (Exception ex)
        {
            return  0;
        }
        // returning labels
        return code;
    }
    public List<NoAmaliat> List_NoAmaliat()
    {
        List < NoAmaliat > list_noamaliat= new ArrayList<NoAmaliat>();
        // Select All Query
        String selectQuery = "SELECT  * FROM EP_NoAmaliat" ;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_noamaliat.add ( new NoAmaliat ( cursor.getInt(0) , cursor.getString(1),cursor.getFloat(2) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_noamaliat;
    }
    public List<String> GetListZamanbandi()
    {


        // Select All Query
        List<String> ListZamanbandi=new ArrayList<String>();
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery("select * from Tbl_ListZamanbandi",(null));
        int code_zamanbandi=0;
        try {
            if (cursor.moveToFirst()) {
                do {

                    ListZamanbandi.add( cursor.getString(1));
                } while (cursor.moveToNext());
            }
        }
        catch (Exception ex)
        {}

        // closing connection
        cursor.close();



        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return ListZamanbandi;
    }
    public String Serach_Tajhiz_By_Query(int LayerId,String Where)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and "+ Where;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                if(val.length()>16)
                    val=val.substring(1,16);
                map_code += context.getString(R.string.mapid_fieldname) + " like '%" + val + "%' or ";
                i++;

            } while (cursor.moveToNext() && i<2000 );
        }
        map_code+=context.getString(R.string.mapid_fieldname)+" like '0'";
        return  map_code;
    }
    public List<Feeder> List_Feeder(String Where)
    {
        List < Feeder > list_feeder = new ArrayList< Feeder >();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + tbl_feeder+" "+Where+" order by name_feeder";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_feeder.add ( new Feeder ( cursor.getInt(0) , cursor.getString(1) ) );
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_feeder;
    }
    public int Get_ID_Feeder(int code_post,int code_feeder)
    {

        // Select All Query
        String selectQuery ="select id from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" and code_fider="+String.valueOf(code_feeder)+"";
        int result=0;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                result=cursor.getInt(0);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

            return result;
    }
    public int Get_Count_Feeder_Post(int code_post)
    {

        // Select All Query
        String selectQuery ="select count(id) from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" and no=2";
        int result=0;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                result=cursor.getInt(0);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        return result;
    }
    public int Get_Count_Feeder_Post_BargiriNashode(int code_post)
    {

        // Select All Query
        String selectQuery ="select count(id) from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" and (Amparj_FazNol_R+1=1 or Amparj_FazNol_R is null) and (Amparj_FazNol_S+1=1 or Amparj_FazNol_S is null) and (Amparj_FazNol_T+1=1 or Amparj_FazNol_T is null) and (Amparj_FazNol_N+1=1 or Amparj_FazNol_N is null)";
        int result=0;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                result=cursor.getInt(0);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        return result;
    }
    public List<Feeder> Get_Feeder_Post(int code_post)
    {
        List < Feeder > list_feeder = new ArrayList< Feeder >();
        // Select All Query
        String selectQuery ="select * from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" order by code_fider";

        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                Feeder feeder=  new Feeder ();
                feeder.setCode_pt(cursor.getInt(0));
                feeder.setCode_feeder(cursor.getInt(1));
                feeder.setName_feeder(cursor.getString(2));
                feeder.setNoe_fider(cursor.getInt(3));
                feeder.setTedade_madar(cursor.getInt(4));
                feeder.setGhodrate_kilid(cursor.getString(5));
                feeder.setTarikh(cursor.getString(6));
                feeder.setSaat(cursor.getString(7));
                feeder.setAm_f_m_r(cursor.getString(9));
                feeder.setAm_f_m_s(cursor.getString(10));
                feeder.setAm_f_m_t(cursor.getString(11));
                feeder.setAm_f_r(cursor.getString(12));
                feeder.setAm_f_s(cursor.getString(13));
                feeder.setAm_f_t(cursor.getString(14));
                feeder.setAm_f_n(cursor.getString(15));
                feeder.setV_f_r(cursor.getString(16));
                feeder.setV_f_s(cursor.getString(17));
                feeder.setV_f_t(cursor.getString(18));
                feeder.setV_l_r(cursor.getString(19));
                feeder.setV_l_s(cursor.getString(20));
                feeder.setV_l_t(cursor.getString(21));
                feeder.setNoe_kabl1(cursor.getString(23));
                feeder.setSathe_maghta1(cursor.getString(22));
                feeder.setNoe_kabl2(cursor.getString(25));
                feeder.setSathe_maghta2(cursor.getString(24));
                feeder.setNoe_kabl3(cursor.getString(27));
                feeder.setSathe_maghta3(cursor.getString(26));
                feeder.setNoe_kabl4(cursor.getString(29));
                feeder.setSathe_maghta4(cursor.getString(28));
                feeder.setId_feeder(cursor.getInt(30));
                feeder.setFlag_enteghal(cursor.getInt(31));
                try {
                    feeder.setErtefa(cursor.getFloat(35));
                    feeder.setDama(cursor.getFloat(36));
                    feeder.setDama_ehsasi(cursor.getFloat(37));
                    feeder.setRotobat(cursor.getFloat(38));
                    feeder.setTarikhsaat(cursor.getString(40));
                }
                catch (Exception ex)
                {}
                list_feeder.add(feeder);

            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        return list_feeder;
    }
    public Feeder Get_Feeder_Post(int code_post,int code_fider)
    {

        // Select All Query
        String selectQuery ="select * from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" and  code_fider="+ String.valueOf( code_fider);
        Feeder feeder= null;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                feeder=new Feeder();
                feeder.setCode_pt(cursor.getInt(0));
                feeder.setCode_feeder(cursor.getInt(1));
                feeder.setName_feeder(cursor.getString(2));
                feeder.setNoe_fider(cursor.getInt(3));
                feeder.setTedade_madar(cursor.getInt(4));
                feeder.setGhodrate_kilid(cursor.getString(5));
                feeder.setTarikh(cursor.getString(6));
                feeder.setSaat(cursor.getString(7));
                feeder.setAm_f_m_r(cursor.getString(9));
                feeder.setAm_f_m_s(cursor.getString(10));
                feeder.setAm_f_m_t(cursor.getString(11));
                feeder.setAm_f_r(cursor.getString(12));
                feeder.setAm_f_s(cursor.getString(13));
                feeder.setAm_f_t(cursor.getString(14));
                feeder.setAm_f_n(cursor.getString(15));
                feeder.setV_f_r(cursor.getString(16));
                feeder.setV_f_s(cursor.getString(17));
                feeder.setV_f_t(cursor.getString(18));
                feeder.setV_l_r(cursor.getString(19));
                feeder.setV_l_s(cursor.getString(20));
                feeder.setV_l_t(cursor.getString(21));
                feeder.setNoe_kabl1(cursor.getString(23));
                feeder.setSathe_maghta1(cursor.getString(22));
                feeder.setNoe_kabl2(cursor.getString(25));
                feeder.setSathe_maghta2(cursor.getString(24));
                feeder.setNoe_kabl3(cursor.getString(27));
                feeder.setSathe_maghta3(cursor.getString(26));
                feeder.setNoe_kabl4(cursor.getString(29));
                feeder.setSathe_maghta4(cursor.getString(28));
                feeder.setId_feeder(cursor.getInt(30));
                feeder.setFlag_enteghal(cursor.getInt(31));
                try {
                    feeder.setErtefa(cursor.getFloat(35));
                    feeder.setDama(cursor.getFloat(36));
                    feeder.setDama_ehsasi(cursor.getFloat(37));
                    feeder.setRotobat(cursor.getFloat(38));
                    feeder.setTarikhsaat(cursor.getString(40));
                }
                catch (Exception ex)
                {}


            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        return feeder;
    }
    public Feeder Get_First_Feeder_Post(int code_post)
    {

        // Select All Query
        String selectQuery ="select * from TBL_Bargiri_Fider_Post where code_post="+String.valueOf(code_post) +" and   (Amparj_FazNol_R+1=1 or Amparj_FazNol_R is null )     order by code_fider limit 1";
        Feeder feeder= null;
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                feeder=new Feeder();
                feeder.setCode_pt(cursor.getInt(0));
                feeder.setCode_feeder(cursor.getInt(1));
                feeder.setName_feeder(cursor.getString(2));
                feeder.setNoe_fider(cursor.getInt(3));
                feeder.setTedade_madar(cursor.getInt(4));
                feeder.setGhodrate_kilid(cursor.getString(5));
                feeder.setTarikh(cursor.getString(6));
                feeder.setSaat(cursor.getString(7));
                feeder.setAm_f_m_r(cursor.getString(9));
                feeder.setAm_f_m_s(cursor.getString(10));
                feeder.setAm_f_m_t(cursor.getString(11));
                feeder.setAm_f_r(cursor.getString(12));
                feeder.setAm_f_s(cursor.getString(13));
                feeder.setAm_f_t(cursor.getString(14));
                feeder.setAm_f_n(cursor.getString(15));
                feeder.setV_f_r(cursor.getString(16));
                feeder.setV_f_s(cursor.getString(17));
                feeder.setV_f_t(cursor.getString(18));
                feeder.setV_l_r(cursor.getString(19));
                feeder.setV_l_s(cursor.getString(20));
                feeder.setV_l_t(cursor.getString(21));
                feeder.setNoe_kabl1(cursor.getString(23));
                feeder.setSathe_maghta1(cursor.getString(22));
                feeder.setNoe_kabl2(cursor.getString(25));
                feeder.setSathe_maghta2(cursor.getString(24));
                feeder.setNoe_kabl3(cursor.getString(27));
                feeder.setSathe_maghta3(cursor.getString(26));
                feeder.setNoe_kabl4(cursor.getString(29));
                feeder.setSathe_maghta4(cursor.getString(28));
                feeder.setId_feeder(cursor.getInt(30));
                feeder.setFlag_enteghal(cursor.getInt(31));
                try {
                    feeder.setErtefa(cursor.getFloat(35));
                    feeder.setDama(cursor.getFloat(36));
                    feeder.setDama_ehsasi(cursor.getFloat(37));
                    feeder.setRotobat(cursor.getFloat(38));
                    feeder.setTarikhsaat(cursor.getString(40));
                }
                catch (Exception ex)
                {}


            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        return feeder;
    }
}
