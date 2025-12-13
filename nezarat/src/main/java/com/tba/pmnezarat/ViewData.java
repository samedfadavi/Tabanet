package com.tba.pmnezarat;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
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

import static com.tba.pmnezarat.StaticUtilities.DATABASE_NAME;

/**
 * Created by This on 12/06/2015.
 */
public class ViewData extends  Application {

    String tbl_zirgoroh="tbl_zirgoroh";
    String tbl_rizirad="tbl_iradatcheck";
    String tbl_irad="tbl_irad";
    String tbl_ellateirad="tbl_ellatteirad";
    String tbl_kalapishnahadi="Ds_kalapishnahadi";
    Context context=null;
    SQLiteDatabase pm_db;
    public void renameFile() {
        try {
            String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.db";

            String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.bak";
            String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android2.bak";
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
        String inputPath= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/pm_android.db";

        String outputPath= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/pm_android.bak";
        String outputPath2= Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)+"/pm_android2.bak";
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
                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.db";

                String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.bak";
                String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android2.bak";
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
                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.db";

                String outputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android.bak";
                String outputPath2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/pm_android2.bak";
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
        String selectQuery = "select ds_kala.Name_kala,ds_kala.Name_amaliat,Ds_kharabikala.Co_ka,Ds_kharabikala.kharabiid,Ds_kharabikala.tedad from ds_kala inner join Ds_kharabikala on ds_kala.Code_kala=Ds_kharabikala.Co_ka where Ds_kharabikala.kharabiid="+code_Iradetajhiz+"";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                list_kalairad.add(new KalaIrad(cursor.getString(0) +"\n" + cursor.getString(1),"",cursor.getString(2), cursor.getString(3), cursor.getFloat(4)));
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
    String  irade_tajhiz_query=" select  tbl_bazdid_shode.Code_Bazdid,tbl_bazdid_shode.Kharabi,tbl_bazdid_shode.Code_rizirad,tbl_irad.onvan_irad,tbl_iradatcheck.name_irad,tbl_bazdid_shode.pk_id,tbl_bazdid_shode.olaviat,tbl_bazdid_shode.khamoshi,tbl_bazdid_shode.dorbin,tbl_bazdid_shode.no,tbl_bazdid_shode.tarikh,tbl_bazdid_shode.zaman,tbl_bazdid_shode.tedad,tbl_bazdid_shode.name_payeh,tbl_bazdid_shode.codefehrestbaha,tbl_bazdid_shode.no,tbl_olaviat_goroh.name_o,tbl_bazdid_shode.tozihat,tbl_bazdid_shode.jadid,tbl_bazdid_shode.nahve_tashkhis,tbl_bazdid_shode.tamirshode,tbl_bazdid_shode.tamirnashode,tbl_bazdid_shode.adad_olaviat,tbl_bazdid_shode.flag_enteghal,tbl_bazdid_shode.gps_x,tbl_bazdid_shode.gps_y,tbl_bazdid_shode.projectid,tbl_bazdid_shode.flag from tbl_bazdid_shode  inner join tbl_irad on tbl_bazdid_shode.kharabi=tbl_irad.code_irad left join tbl_iradatcheck on tbl_bazdid_shode.Code_rizirad=tbl_iradatcheck.code_irad inner join tbl_olaviat_goroh on tbl_bazdid_shode.olaviat=tbl_olaviat_goroh.code_o ";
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
                IradeTajhiz iradeTajhiz= new IradeTajhiz (cursor.getInt(0) , cursor.getInt(1),cursor.getInt(2),cursor.getString(3)+"/"+cursor.getString(4)+"/"+cursor.getString(16),cursor.getInt(5),cursor.getInt(6), cursor.getInt(7),cursor.getInt(8),cursor.getString(10),cursor.getString(11),cursor.getInt(15),cursor.getInt(12),cursor.getString(13),cursor.getString(14),cursor.getString(24),cursor.getString(25) ,cursor.getString(17),"0",cursor.getInt(18),cursor.getInt(19),Code_Tajhiz,cursor.getInt(20),cursor.getInt(21),cursor.getInt(cursor.getColumnIndex("Flag")),cursor.getInt(cursor.getColumnIndex("projectid"))) ;
                if(iradeTajhiz.getJadid()==0) {
                    iradeTajhiz.setJadid(1);
                    iradeTajhiz.setCode_bazdid(Code_Bazdid);
                    Date date = new Date();
                    String saat = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
                    iradeTajhiz.setTarikh(new ShamsiCalender().getCurrentShamsidate());
                    iradeTajhiz.setSaat(saat);
                    iradeTajhiz.Edit_Tarikh_Saat(context);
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
    public String GetProjectName()
    {


        // Select All Query
        String Onvan="";
        List<String> ListZamanbandi=new ArrayList<String>();
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery("select name from tbl_user",(null));
        int code_zamanbandi=0;
        try {
            if (cursor.moveToFirst()) {
                do {

                    Onvan= cursor.getString(0);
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
        return Onvan;
    }
    public List<String> GetListZamanbandi()
    {


        // Select All Query
        List<String> ListZamanbandi=new ArrayList<String>();
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery("select name from tbl_listzamanbandi",(null));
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
    public List<TajhizeBazdid>  List_Tajhiz_NotSended(String noe_Tajhiz) {
        TajhizeBazdid tajhizeBazdid = null;
        List < TajhizeBazdid > list_tajhizeBazdid = new ArrayList<TajhizeBazdid>();
        try {
            //String selectQuery = "select code_bazdid from Tbl_bazdid_shode ";
            String table="",filed="";
            switch (noe_Tajhiz)
            {
                //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                case "3"://"P_H_M
                case "4":
                    table="tbl_list_qffm";

                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar,code_qffm,gisobjectid,gps_x,gps_y,globalid";
                    break;
                case "1":
                case "2":
                    table="tbl_list_pt";

                    filed="code,name_pft,nmasir_qffm,name_pt,address_pt,vaziat,ghodrat_pt,noe_karbari,sale_sakht,count_tfz1,jarian_nt1,amperazh1,count_fidr_fz1,jarian_nt2,amperazh2,count_fidr_fz2,code_pt,pelak,qffm,gisobjectid,gps_x,gps_y,globalid";
                    break;
                case "5"://"P_H_M
                case "6":
                    table="tbl_list_ffz";

                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar,gisobjectid,gps_x,gps_y,globalid";
                    break;

            }
            String selectQuery = "select "+filed+" from "+table+" where flag_enteghal=0  ";
            OpenDataBaseReadOnly();
            Cursor cursor = pm_db.rawQuery(selectQuery, (null));
            if (cursor.moveToFirst()) {
                do {
                    switch (noe_Tajhiz)
                    {



                        //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                        case "3"://"P_H_M
                        case "4":
                            tajhizeBazdid = new Paieh_H_M(cursor.getString(cursor.getColumnIndex("GlobalID")), cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf(noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getString(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getString(15),cursor.getString(16),cursor.getInt(17),cursor.getInt(18),cursor.getInt(19),cursor.getInt(20),cursor.getString(21),cursor.getString(22),cursor.getInt(23),cursor.getString(24),cursor.getString(25),cursor.getString(26),0);
                            break;
                        case "1":
                        case "2":
                            tajhizeBazdid = new Post_H_M(cursor.getString(cursor.getColumnIndex("GlobalID")), cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf(noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getInt(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getInt(15),cursor.getInt(16),cursor.getString(17),cursor.getInt(18),cursor.getString(19),cursor.getString(20),cursor.getString(21),0);
                            break;
                        case "5"://"P_H_M
                        case "6":
                            tajhizeBazdid = new Paieh_H_Z(cursor.getString(cursor.getColumnIndex("GlobalID")), cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf( noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getString(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getString(15),cursor.getString(16),cursor.getInt(17),cursor.getInt(18),cursor.getInt(19),cursor.getInt(20),cursor.getString(21),cursor.getString(22),0,cursor.getString(23),cursor.getString(24),cursor.getString(25),0);
                            break;
                    }
                    list_tajhizeBazdid.add(tajhizeBazdid);
                    //tajhizeBazdid = new TajhizeBazdid(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf( noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5));
                } while (cursor.moveToNext());
            }

            // closing connection
            cursor.close();
            ClodeDataBase();

            // returning labels
            return list_tajhizeBazdid;
        } catch (Exception ex) {

            return null;
        }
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
                IradeTajhiz iradeTajhiz= new IradeTajhiz (cursor.getInt(0) , cursor.getInt(1),cursor.getInt(2),cursor.getString(3)+"/"+cursor.getString(4)+"/"+cursor.getString(16),cursor.getInt(5),cursor.getInt(6), cursor.getInt(7),cursor.getInt(8),cursor.getString(10),cursor.getString(11),cursor.getInt(15),cursor.getInt(12),cursor.getString(13),cursor.getString(14),cursor.getString(24),cursor.getString(25) ,cursor.getString(17),"0",cursor.getInt(18),cursor.getInt(19),0,cursor.getInt(20),cursor.getInt(21),cursor.getInt(22),cursor.getInt(23)) ;
                list_iradetajhiz.add (iradeTajhiz);
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list_iradetajhiz;
    }
    public List<String> List_DeletedQuery2()
    {

        // Select All Query
        String selectQuery ="select qry from tbl_deleted where sended=0";
        List<String> result=new ArrayList<String>();
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        //iraniansant
        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {
                result.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels

        return result;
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
                result+=" "+cursor.getString(1)+" ";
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
                kalaIradList.add(new KalaIrad(cursor.getString(0) +"\n" + cursor.getString(1),"",cursor.getString(2), cursor.getString(3), cursor.getFloat(4)));
            } while (cursor.moveToNext());
        }

        // closing connection
        cursor.close();
        ClodeDataBase();
//netvision
        // returning labels


        return kalaIradList;
    }
    public TajhizeBazdid  TajhizeBazdid_By_GisCode(String code_Gis,String noe_Tajhiz) {
        TajhizeBazdid tajhizeBazdid = null;
        String code=code_Gis;
       // if(code_Gis.startsWith("{"))
        //    code_Gis=code_Gis.substring(1,code_Gis.length()-2);
        try {
            //String selectQuery = "select code_bazdid from Tbl_bazdid_shode ";
            String table="",filed="";
            switch (noe_Tajhiz)
            {
                //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                case "3"://"P_H_M
                case "4":
                    table="tbl_list_qffm";
                    //tajhizeBazdid = new Paieh_H_M(code,0,Integer.valueOf( noe_Tajhiz));
                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar,code_qffm,0,0,0,tamirshode,projectID";
                    break;
                case "1":
                case "2":
                    table="tbl_list_pt";
                    //tajhizeBazdid = new Post_H_M(code,0,Integer.valueOf( noe_Tajhiz));
                    filed="code,name_pft,nmasir_qffm,name_pt,address_pt,vaziat,ghodrat_pt,noe_karbari,sale_sakht,count_tfz1,jarian_nt1,amperazh1,count_fidr_fz1,jarian_nt2,amperazh2,count_fidr_fz2,code_pt,pelak,qffm,0,0,0,tamirshode,projectID";
                    break;
                case "5"://"P_H_M
                case "6":
                    table="tbl_list_ffz";
                    //tajhizeBazdid = new Paieh_H_Z(code,0,Integer.valueOf( noe_Tajhiz));
                    filed="code,name_pft,nmasir_qffm,namepayeh,address_payeh,vaziat,ertefa,keshesh,sale_sakht,code_payeh,code_jm1,code_jm2,flag_jemper,flag_secsioner,falg_katod,serial_secsioner,serial_katod,code_jense_paieh,count_madar_vorodi,maghta_madar1,maghta_madar2,noe_payeh,tole_shabake_moshajjar,0,0,0,tamirshode,projectid";
                    break;

            }
            String selectQuery = "select "+filed+" from "+table+" where code_ekip="+String.valueOf(StaticUtilities.user.getCode_ekip())+" and  GlobalID like  '%" + code_Gis+"%'";
            OpenDataBaseReadOnly();
            Cursor cursor = pm_db.rawQuery(selectQuery, (null));
            if (cursor.moveToFirst()) {
                do {
                    switch (noe_Tajhiz)
                    {



                        //String code_gis, int code_bazdid,String pft,String ffm, int noe_tajhiz,String name_tajhiz,String address,String vaziat)
                        case "3"://"P_H_M
                        case "4":
                            tajhizeBazdid = new Paieh_H_M(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf(noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getString(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getString(15),cursor.getString(16),cursor.getInt(17),cursor.getInt(18),cursor.getInt(19),cursor.getInt(20),cursor.getString(21),cursor.getString(22),cursor.getInt(23),cursor.getString(24),cursor.getString(25),cursor.getString(26),cursor.getInt(cursor.getColumnIndex("tamirshode")),cursor.getInt(cursor.getColumnIndex("projectID")));
                            break;
                        case "1":
                        case "2":
                            tajhizeBazdid = new Post_H_M(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf(noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getInt(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getInt(15),cursor.getInt(16),cursor.getString(17),cursor.getInt(18),cursor.getString(19),cursor.getString(20),cursor.getString(21),cursor.getInt(cursor.getColumnIndex("tamirshode")),cursor.getInt(cursor.getColumnIndex("projectID")));
                            break;
                        case "5"://"P_H_M
                        case "6":
                            tajhizeBazdid = new Paieh_H_Z(code_Gis, cursor.getInt(0),cursor.getString(1),cursor.getString(2),Integer.valueOf( noe_Tajhiz),cursor.getString(3),cursor.getString(4),cursor.getString(5),cursor.getInt(6),cursor.getInt(7),cursor.getInt(8),cursor.getString(9),cursor.getInt(10),cursor.getInt(11),cursor.getInt(12),cursor.getInt(13),cursor.getInt(14),cursor.getString(15),cursor.getString(16),cursor.getInt(17),cursor.getInt(18),cursor.getInt(19),cursor.getInt(20),cursor.getString(21),cursor.getString(22),0,cursor.getString(23),cursor.getString(24),cursor.getString(25),cursor.getInt(cursor.getColumnIndex("tamirshode")),cursor.getInt(cursor.getColumnIndex("projectID")));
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



        String map_code="";
String table=TableName_By_LayerId(LayerId);
        String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and  (bazdid_shode is null or bazdid_shode=0) order by code";
        //String selectQuery = "SELECT  GlobalID FROM "+table+" where code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+" and  vaziat<>'"+"بازدید شده"+"' order by code";
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));

        // looping through all rows and adding to list
        int i=0;
       map_code= context.getString(R.string.mapid_fieldname)+" in(";
        if ( cursor.moveToFirst () ) {
            do {
                String val=cursor.getString(0);
                //val=val.substring(1);
                //if(val.length()>16)
                //    val=val.substring(0,16);
                map_code +=  "'" + val + "' , ";
                i++;

            } while (cursor.moveToNext() );
        }
        map_code=map_code.substring(0,map_code.length()-2)+")";

        return  map_code;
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
    public List<Project> List_Project() {
        int res=0;
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query
        List<Project> list =new ArrayList<Project>();
        OpenDataBaseReadOnly();
        int i=0;


        String selectQuery = "SELECT  projectid, darsad_nezaratbazdid,name,mozo,darsad_nezarat_bazdid from tbl_user";

        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        cursor.moveToFirst () ;
        if(cursor.moveToFirst()) {
            do {
                Project project = new Project(cursor.getInt(0), cursor.getString(2), cursor.getFloat(1), cursor.getInt(4), " ", "", "", cursor.getString(3));
                Resources rs = context.getResources();
                int r=0, g=0, b=0;
                switch (i % 20) {
                    case 0:
                        r=175;g=7;b=7;
                        break;
                    case 1:
                        r=77;g=163;b=21;
                        break;
                    case 2:
                        r=0;g=151;b=221;
                        break;
                    case 3:
                        r=228;g=198;b=40;
                        break;
                    case 4:
                        r=121;g=47;b=158;
                        break;
                    case 5:
                        r=140;g=72;b=12;
                        break;
                    case 6:
                        r=60;g=87;b=49;
                        break;
                    case 7:
                        r=12;g=115;b=177;
                        break;
                    case 8:
                        r=228;g=131;b=92;
                        break;
                    case 9:
                        r=18;g=66;b=60;
                        break;
                    case 10:
                        r=221;g=58;b=130;
                        break;
                    case 11:
                        r=243;g=242;b=61;
                        break;
                    case 12:
                        r=26;g=6;b=106;
                        break;
                    case 13:
                        r=44;g=234;b=234;
                        break;
                    case 14:
                        r=164;g=143;b=211;
                        break;
                    case 15:
                        r=130;g=119;b=23;
                        break;
                    case 16:
                        r=6;g=50;b=42;
                        break;
                    case 17:
                        r=253;g=8;b=8;
                        break;
                    case 18:
                        r=8;g=255;b=33;
                        break;
                    case 19:
                        r=2;g=9;b=50;
                        break;
                    default:
                        break;
                }

                project.setColor(Color.rgb(r, g, b));
                list.add(project);
                i++;
                //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
            } while (cursor.moveToNext());
        }
        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list;
    }
    public ArrayList<String> List_Project2() {
        int res=0;
        int tamir_shode=0;
        int tedade_tajhizat=0;
        // Select All Query
        ArrayList<String> list =new ArrayList<String>();
        OpenDataBaseReadOnly();
        int i=1;
        String selectQuery = "SELECT  projectid, darsad_nezarattamir,name,mozo,darsad_nezarat_tamir from tbl_user";
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        cursor.moveToFirst () ;
        if(cursor.moveToFirst()) {
            do{
                list.add(String.valueOf(i++)+" - "+ cursor.getString(2) + " - " + String.valueOf(cursor.getFloat(1)) + " در صد از " + String.valueOf(cursor.getFloat(0)) + " نظارت شده است ");

                //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
            }while (cursor.moveToNext());
        }
        // closing connection
        cursor.close();
        ClodeDataBase();

        // returning labels
        return list;
    }
    public String Nezarat_shode(int LayerId)
    {


//update tbl_bazdid_shode set code_tajhiz=210204
        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".tamirshode=2 or "+table+".tamirshode=4  order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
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

    public String Nezarat_nashode(int LayerId)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where ("+table+".tamirshode is null or "+table+".tamirshode=0 or "+table+".tamirshode=3)    order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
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
    public String Nezarat_shode(int LayerId,int projectid)
    {


//update tbl_bazdid_shode set code_tajhiz=210204
        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where "+table+".tamirshode=2 or "+table+".tamirshode=4  and tbl_bazdid_shode.projectid="+String.valueOf(projectid)+" order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="";
        // looping through all rows and adding to list
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        // looping through all rows and adding to list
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

    public String Nezarat_nashode(int LayerId,int projectid)
    {



        String map_code="";
        String table=TableName_By_LayerId(LayerId);
        String field=FieldName_By_LayerId(LayerId);
        String selectQuery = "SELECT  "+table+".GlobalID FROM "+table+" inner join tbl_bazdid_shode on "+table+"."+field+"=tbl_bazdid_shode.code_tajhiz where ("+table+".tamirshode is null or "+table+".tamirshode=0 or "+table+".tamirshode=3) and tbl_bazdid_shode.projectid="+String.valueOf(projectid)+"    order by "+table+".code";//code_ekip="+String.valueOf( StaticUtilities.user.getCode_ekip())+"
        OpenDataBaseReadOnly();
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        String val="";
        // looping through all rows and adding to list
        map_code= context.getString(R.string.mapid_fieldname)+" in(";
        int i=0;
        if ( cursor.moveToFirst () ) {
            do {
                val=cursor.getString(0);
                //if(val.contains("{"))
                //   val= val.substring(1,val.length()-1);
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

        String selectQuery = "SELECT  count(*) from tbl_list_pt where ( tamirshode=1 or tamirshode=2 or tamirshode=4 )  and projectid="+String.valueOf( projectid);
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        // closing connection
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_qffm where ( tamirshode=1 or tamirshode=2 or tamirshode=4 ) and projectid="+String.valueOf( projectid);
        cursor = pm_db.rawQuery(selectQuery,(null));
        if ( cursor.moveToFirst () ) {

            tamir_shode+= cursor.getInt(0) ;
            //Bitmap photo=BitmapFactory.decodeByteArray(data,0,data.length);
        }
        cursor.close();
        selectQuery = "SELECT  count(*) from tbl_list_ffz where ( tamirshode=1 or tamirshode=2 or tamirshode=4 ) and projectid="+String.valueOf( projectid);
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
            if(tedade_tajhizat>0)
                darsad = (tamir_shode * 100) / tedade_tajhizat;
        }
        catch(Exception ex){
            darsad=0;
        }
        DatabaseHandler databaseHandler = new DatabaseHandler(context);
        databaseHandler.ExecuteSql("update tbl_user set darsad_nezarat_bazdid=" + String.valueOf(darsad) + " where  projectid="+String.valueOf( projectid));
        if (darsad>Darsade_nezarat()) {
            int id = databaseHandler.getMaxValue("tbl_deleted", "id");
            databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION  UPDATE ds_project SET darsad_nezaratShode_NB="+ String.valueOf(darsad) +", Tarikh_Enteghal_NB=''" + new ShamsiCalender().getCurrentShamsidate() + "'',ID_VaziatEnteghalPro=3 WHERE (Flag_NezareatBarTamir is null or Flag_NezareatBarTamir=0) and  (projectID =" +String.valueOf( projectid)+ ") UPDATE ds_project SET darsad_nezaratShode_NT="+ String.valueOf(darsad) +", Tarikh_Enteghal_NT=''" + new ShamsiCalender().getCurrentShamsidate() + "'',ID_VaziatEnteghalPro=7 WHERE Flag_NezareatBarTamir=1 and  (projectID =" +String.valueOf( projectid)+ ") COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            databaseHandler.ExecuteSql("update tbl_user set Flag_Tamirat=4 where Flag_Tamirat=3  and projectid="+String.valueOf( projectid));
            databaseHandler.ExecuteSql("update tbl_user set Flag_Tamirat=2 where Flag_Tamirat=0   and projectid="+String.valueOf( projectid));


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
        Cursor cursor = pm_db.rawQuery(selectQuery,(null));


        // closing connection



        // looping through all rows and adding to list
        if ( cursor.moveToFirst () ) {
            do {

                     user=new User(cursor.getString(1),cursor.getString(2),cursor.getInt(0),cursor.getString(3),0,cursor.getInt(4));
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
    public  int getChecklistversion()
    {
        String selectQuery = "SELECT  ver_num FROM tbl_checklist_version" ;
        OpenDataBaseReadOnly();
        int max = 0;
        try {
            Cursor cursor = pm_db.rawQuery(selectQuery,(null));
            // looping through all rows and adding to list

            if (cursor.moveToFirst()) {
                max = cursor.getInt(0);
            }
        }
        catch(Exception ex)
        {}
        finally {

            ClodeDataBase();
        }





        return  max;
    }
}
