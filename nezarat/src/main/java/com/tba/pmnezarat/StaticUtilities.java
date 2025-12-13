package com.tba.pmnezarat;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Environment;
import android.view.View;
import android.widget.AdapterView;

import java.util.ArrayList;

/**
 * Created by This on 12/21/2015.
 */
public class StaticUtilities {

    public static   Context appcontext;
    public static Typeface TypeFace1(Context mCnxt) {
        Typeface mtypeface = Typeface.createFromAsset(mCnxt.getAssets(),
                "fonts/irsans_sans.ttf");
        return mtypeface;
    }
    public static boolean isConnectingToInternet(Context applicationContext) {

        return new NetWorkInfoUtility().isNetWorkAvailableNow(applicationContext);
    }
    public   static void change_rowstyle(AdapterView<?> parent, View view)
    {
        for(int a = 0; a < parent.getChildCount(); a++)
        {

            parent.getChildAt(a).setBackgroundResource(R.drawable.grid_selector);
        }

        view.setBackgroundResource(R.drawable.cell_shape);
    }
    public  static  int Tabdile_NoeTajhiz(int noe_tajhiz)
    {

        int no=noe_tajhiz;
        switch (no) {
            case 1:
            case 2:
                no = 1;
                break;
            case 3:
            case 4:
                no = 2;
                break;
            case 5:
            case 6:
                no=3;
                break;

        }
        return  no;
    }
    public  static IradeTajhiz iradeTajhiz=null;
    public  static User user=null;
    public  static int app_type=1;//1=bazdid 2=tamir 3=nezarat_bazdid 4=nezarat_tamir
    public  static int TedadeIradePortekrar=10;
    public  static ArrayList<TajhizeBazdid> tajhizeBazdidList=new ArrayList<TajhizeBazdid>();
    public  static boolean  add_kalairad=true;
    public static String location_x="-1";
    public static String location_y="-1";
public  static  String objectid="";
    public  static  String Hoze="";
    public static  String DATABASE_NAME = Environment.getExternalStoragePublicDirectory( Environment.DIRECTORY_DOWNLOADS)+"/pm_android.db";
    public static boolean offlinemode = false;
    public  static String base_url="0";
}
