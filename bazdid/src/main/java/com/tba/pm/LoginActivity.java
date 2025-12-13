package com.tba.pm;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.LoaderManager.LoaderCallbacks;
import android.app.ProgressDialog;
import android.content.CursorLoader;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.Loader;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.ContactsContract;

import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.inputmethod.EditorInfo;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonObject;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * A login screen that offers login via email/password.
 */
public class LoginActivity extends AppCompatActivity implements LoaderCallbacks<Cursor> {

    /**
     * A dummy authentication store containing known user names and passwords.
     * TODO: remove after connecting to a real authentication system.
     */
    private static final String[] DUMMY_CREDENTIALS = new String[]{
            "foo@example.com:hello", "bar@example.com:world"
    };
    /**
     * Keep track of the login task to ensure we can cancel it if requested.
     */

    private EditText mUserNameView;
    private EditText mPasswordView;
    private View mProgressView;
    private View mLoginFormView;
    Dialog dialog_iradateportekrar;
    private ImageView sherkat_logo;
    private ImageView tba_logo;
    private ImageView text1;
    private ImageView text2;
    private APIService mAPIService;
    private static final int CAMERA_REQUEST = 0;
    private static final int MY_CAMERA_REQUEST_CODE = 100;
 /*   private  void set_connection()
    {
        if(tv_apn.isChecked())
        {
            StaticUtilities.base_url = "http://172.30.83.104:8080";
        }
        else
        {
            StaticUtilities.base_url = "http://10.150.129.33:8080";
        }
    }*/
    AppCompatRadioButton tv_vpn,tv_apn;
    private boolean login()
    {

        try {
            String mUserName = mUserNameView.getText().toString().trim();
            String mPassword = mPasswordView.getText().toString().trim();


            User user =new ViewData(getApplicationContext()).GetUser(mUserName, mPassword);

            if (user != null) {

                StaticUtilities.user = user;

                StaticUtilities.ffz= new  DatabaseHandler(getApplicationContext()).Data_Exist("select  * from tbl_list_ffz  limit 1  ");
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                finish();
                startActivity(intent);
                //animatedStartActivity();



                return true;
            } else {
                mPasswordView.setError(getString(R.string.error_incorrect_password));
                mPasswordView.requestFocus();
                return false;
            }
        }
        catch (Exception ex)
        {


            return  false;}
    }
    private boolean login(String mUserName,String mPassword   )
    {

        try {
            Spinner sp_zamanbandi=(Spinner ) findViewById(R.id.sp_zamanbandi);
            Zamanbandi zamanbandi=(Zamanbandi) sp_zamanbandi.getSelectedItem();
            if(sp_zamanbandi.getSelectedItemPosition()==0 && zamanbandi.getFile_zamanbandi()=="0")
            {
                mPasswordView.setError("ابتدا برنامه بازدید را انتخاب کنید");
                mPasswordView.requestFocus();
                return false;
            }


            User user =new ViewData(getApplicationContext(),zamanbandi.getFile_zamanbandi()).GetUser(mUserName, mPassword);

            if (user != null) {

                StaticUtilities.user = user;
                if(sp_zamanbandi.getSelectedItemPosition()!=0)
                {
                    Zamanbandi zamanbandi1=(Zamanbandi) sp_zamanbandi.getItemAtPosition(0);
                    File file=new File(zamanbandi1.getFile_zamanbandi());
                    Date date=new Date();


                    String path=  Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bazdid/pm_android_"+String.valueOf( date.getYear())+String.valueOf( date.getMonth())+String.valueOf( date.getDay())+String.valueOf( date.getHours())+String.valueOf( date.getMinutes())+String.valueOf( date.getSeconds())+".db";
                    File newfile= new File(path);
                    boolean  res= file.renameTo(newfile);

                    File file_temp=new File(zamanbandi.getFile_zamanbandi());
                    path=  Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bazdid/pm_android.db";
                    newfile= new File(path);
                    file_temp.renameTo(newfile);

                }
                StaticUtilities.ffz= new  DatabaseHandler(getApplicationContext()).Data_Exist("select  * from tbl_list_ffz  limit 1  ");
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                finish();
                startActivity(intent);
                //animatedStartActivity();



                return true;
            } else {
                mPasswordView.setError(getString(R.string.error_incorrect_password));
                mPasswordView.requestFocus();
                return false;
            }
        }
        catch (Exception ex)
        {


            return  false;}
    }

    int bytes_downloaded=0;
    private void Download_BazdidFile(String url)
    {
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        // this will request forfor permission when permission is not true{
        // Download code here
        try {
            final ProgressDialog progressBarDialog= new ProgressDialog(this);
            progressBarDialog.setTitle("در حال دریافت برنامه بازدید");
            //progressBarDialog.setTitle("در حال دریافت برنامه بازدید");
            progressBarDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            progressBarDialog.setButton(DialogInterface.BUTTON_POSITIVE, "تایید",new DialogInterface.OnClickListener(){
                public void onClick(DialogInterface dialog,
                                    int whichButton){
                    // Toast.makeText(getBaseContext(),
                    //       "OK clicked!", Toast.LENGTH_SHORT).show();
                }
            });
            progressBarDialog.setProgress(0);
            //FileDownloadTask fileDownloadTask = new FileDownloadTask(new File( Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator + "pm_android.db"));
            // fileDownloadTask.execute(url);

            new Thread(new Runnable() {

                @SuppressLint("Range")
                @Override
                public void run() {

                    HttpURLConnection conn = null;
                    try {
                        URL uri = new URL(url);
                        conn = (HttpURLConnection) uri.openConnection();
                        conn.setDoInput(true);
                        conn.connect();

                        File destination = new File( Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)  + File.separator +"bazdid"+File.separator+ "pm_android.db");

                        InputStream is = conn.getInputStream();

                        FileOutputStream fos = new FileOutputStream(destination);
                        int bytes_total= conn.getContentLength();
                        bytes_downloaded=0;


                        byte[] bytes = new byte[1024];

                        int count = 0;
                        int read=0;

                        while ((read=is.read(bytes))!=-1) {
                            bytes_downloaded+=read;
                            fos.write(bytes,0,read);
                            final int dl_progress = (int) ((count) / 100);
                            count++;
                            runOnUiThread(new Runnable() {

                                @Override
                                public void run() {
                                    final int dl_progress = (int) ((bytes_downloaded * 100) / bytes_total);
                                    progressBarDialog.setProgress((int) dl_progress);

                                }
                            });
                        }

                        fos.flush();
                        fos.close();
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        if (conn != null) {
                            conn.disconnect();
                        }
                    }









                /*                        boolean downloading = true;
                        DownloadManager manager = (DownloadManager) getSystemService(getApplicationContext().DOWNLOAD_SERVICE);

                        Uri uri = Uri.parse(url);

                        DownloadManager.Request request = new DownloadManager.Request(uri);

                       request.setTitle("download");

                        request.setDescription("Downloading");//request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "pm_android.db");

                        long DownloadManagerId = manager.enqueue(request);

                        while (downloading) {

                            DownloadManager.Query q = new DownloadManager.Query();
                            q.setFilterById(DownloadManagerId); //filter by id which you have receieved when reqesting download from download manager
                            Cursor cursor = manager.query(q);
                            cursor.moveToFirst();
                            @SuppressLint("Range") int bytes_downloaded = cursor.getInt(cursor
                                    .getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR));
                            int col=cursor.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES);
                            int bytes_total = cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES));
                            if (cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_STATUS)) == DownloadManager.STATUS_SUCCESSFUL) {
                                downloading = false;
                            }

                            final int dl_progress = (int) ((bytes_downloaded * 100l) / bytes_total);

                            runOnUiThread(new Runnable() {

                                @Override
                                public void run() {

                                    progressBarDialog.setProgress((int) dl_progress);

                                }
                            });

                            // Log.d(Constants.MAIN_VIEW_ACTIVITY, statusMessage(cursor));
                            cursor.close();
                        }*/
                    progressBarDialog.cancel();
                    try {
                        Edit_local_database();
                        Reset_Flag_Enteghal();

                        String userName = mUserNameView.getText().toString().trim();
                        String password = mPasswordView.getText().toString().trim();
                        runOnUiThread(new Runnable() {

                            @Override
                            public void run() {
                                login();

                            }
                        });


                    } catch (Exception ex) {
                    }
                    finally {

                    }

                }
            }).start();


            //show the dialog
            progressBarDialog.show();




        }
        catch (Exception ex) {
            int z = 0;
        }

    }
    String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bazdid/pm_android.db";
    private void Reset_Flag_Enteghal()
    {

        DatabaseHandler databaseHandler= new DatabaseHandler(getApplicationContext());
        databaseHandler.ExecuteSql("update tbl_bazdid_shode set flag_enteghal=pk_id");
        databaseHandler.ExecuteSql("update Ds_kharabikala set flag_enteghal=kharabiid");
        databaseHandler.ExecuteSql("update Tbl_Olaviat_ElaatKharabi set flag_enteghal=pk_id");
        databaseHandler.ExecuteSql("UPDATE tbl_bazdid_shode SET code_bazdid = (SELECT code FROM tbl_list_qffm  WHERE code_payeh = tbl_bazdid_shode.code_tajhiz) where EXISTS (SELECT code FROM tbl_list_qffm WHERE code_payeh = tbl_bazdid_shode.code_tajhiz and tbl_bazdid_shode.no=2 )");
        databaseHandler.ExecuteSql("UPDATE tbl_bazdid_shode SET code_bazdid = (SELECT code FROM tbl_list_pt  WHERE code_pt = tbl_bazdid_shode.code_tajhiz) where EXISTS (SELECT code FROM tbl_list_pt WHERE code_pt = tbl_bazdid_shode.code_tajhiz and tbl_bazdid_shode.no=1 )");
        databaseHandler.ExecuteSql("UPDATE tbl_bazdid_shode SET code_bazdid = (SELECT code FROM tbl_list_ffz  WHERE code_payeh = tbl_bazdid_shode.code_tajhiz) where EXISTS (SELECT code FROM tbl_list_ffz WHERE code_payeh = tbl_bazdid_shode.code_tajhiz and tbl_bazdid_shode.no=3 )");
        //databaseHandler.ExecuteSql("update tbl_bazdid_shode set tamirshode=0 where  tamirshode is null");
    }
    private void Edit_local_database()
    {

        DatabaseHandler databaseHandler= new DatabaseHandler(getApplicationContext());
        try {

            if (!databaseHandler.isTableExist("tbl_user")) {
                new ViewData(getApplicationContext()).renameFile();
            }
            else
                new ViewData(getApplicationContext()).copyFile();

        }
        catch (Exception e) {
            Log.e("tag", e.getMessage());
        }
        databaseHandler.AddField("TBL_Bazdid_Shode","khategarm","INTEGER");
        databaseHandler.AddField("TBL_Bazdid_Shode","kanonekhatar","INTEGER");
        databaseHandler.AddField("TBL_Bazdid_Shode","Tozihat","nvarchar(200)");
        databaseHandler.AddField("tbl_list_qffm","tole_shabake_moshajjar","nvarchar(5)");
        databaseHandler.AddField("tbl_list_qffm","noe_payeh","nvarchar(60)");
        //databaseHandler.AddField("tbl_list_qffm","tarikh_bazdid","nvarchar(12)");
        databaseHandler.AddField("tbl_list_qffm","bazdid_shode","boolean");
        databaseHandler.AddField("tbl_list_pt","bazdid_shode","boolean");
        databaseHandler.AddField("tbl_list_ffz","bazdid_shode","boolean");
        databaseHandler.AddField("tbl_list_ffz","NamePayeh","NVARCHAR(100)");
        databaseHandler.AddField("tbl_list_ffz","Code_Payeh","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","Address_Payeh","NVARCHAR(100)");
        databaseHandler.AddField("tbl_list_ffz","ertefa","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","keshesh","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","sale_sakht","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","code_paieh","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","code_qffm","INTEGER");

        databaseHandler.AddField("tbl_list_qffm","flag_enteghal","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","flag_enteghal","INTEGER");
        databaseHandler.AddField("tbl_list_pt","flag_enteghal","INTEGER");

        databaseHandler.AddField("tbl_list_qffm","off_line","boolean");
        databaseHandler.AddField("tbl_list_ffz","off_line","boolean");
        databaseHandler.AddField("tbl_list_pt","off_line","boolean");

        databaseHandler.AddField("tbl_list_ffz","code_jm1","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","code_jm1","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","code_jm1","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","code_jm2","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","flag_jemper","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","flag_secsioner","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","falg_katod","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","serial_secsioner","nvarchar(20)");
        databaseHandler.AddField("tbl_list_ffz","serial_katod","nvarchar(20)");
        databaseHandler.AddField("tbl_list_ffz","code_jense_paieh","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","count_madar_vorodi","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","maghta_madar1","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","maghta_madar2","INTEGER");
        databaseHandler.AddField("tbl_list_ffz","tole_shabake_moshajjar","nvarchar(5)");
        databaseHandler.AddField("tbl_list_ffz","noe_payeh","nvarchar(60)");
        databaseHandler.AddField("TBL_Bazdid_Shode","Nahve_Tashkhis","INTEGER");
        databaseHandler.AddField("TBL_Bazdid_Shode","jadid","INTEGER");
        databaseHandler.AddField("TBL_Bazdid_Shode","code_tajhiz","INTEGER");
        databaseHandler.AddField("TBL_Bazdid_Shode","tamirshode","BOOLEAN");
        databaseHandler.AddField("TBL_Bazdid_Shode","tamirnashode","int");
        databaseHandler.AddField("tbl_list_qffm","jadid","boolean");
        databaseHandler.AddField("tbl_list_pt","jadid","boolean");
        databaseHandler.AddField("tbl_list_ffz","jadid","boolean");
        databaseHandler.AddField("tbl_list_pt","qffm","int");
        databaseHandler.AddField("tbl_user","projectid","int");
        databaseHandler.AddField("DS_KALA","Arzesh","int");
        databaseHandler.AddField("tbl_list_qffm","GPS_X","nvarchar(50)");
        databaseHandler.AddField("tbl_list_qffm","GPS_Y","nvarchar(50)");
        databaseHandler.AddField("tbl_list_qffm","GISOBJECTID","nvarchar(50)");

        databaseHandler.AddField("tbl_list_ffz","GPS_X","nvarchar(50)");
        databaseHandler.AddField("tbl_list_ffz","GPS_Y","nvarchar(50)");
        databaseHandler.AddField("tbl_list_ffz","GISOBJECTID","nvarchar(50)");

        databaseHandler.AddField("tbl_list_pt","GPS_X","nvarchar(50)");
        databaseHandler.AddField("tbl_list_pt","GPS_Y","nvarchar(50)");
        databaseHandler.AddField("tbl_list_pt","GISOBJECTID","nvarchar(50)");
        databaseHandler.AddField("TBL_Bazdid_Shode","adad_olaviat","INTEGER");
        databaseHandler.AddField("TBL_tekrarr","adad_olaviat","INTEGER");
        databaseHandler.AddField("TBL_tekrarr","khategarm","INTEGER");
        databaseHandler.AddField("TBL_tekrarr","kanonekhatar","INTEGER");
        databaseHandler.AddField("Tbl_Olaviat_ElaatKharabi","flag_enteghal","INTEGER");
        databaseHandler.AddField("DS_kharabikala","flag_enteghal","INTEGER");
        databaseHandler.AddField("tbl_tasvireirad","flag_enteghal","INTEGER");
        databaseHandler.CreateTable("CREATE TABLE IF NOT EXISTS  [tbl_checklist_version] (\n" +
                "[ver_num] intEGER DEFAULT '0' NULL\n" +
                ")");
        databaseHandler.CreateTable("CREATE TABLE IF NOT EXISTS  [tbl_feeder] (\n" +
                "[code_feeder]int  NULL,\n" +
                "[name_feeder] NVARCHAR(200)  NULL\n" +
                ")");
        databaseHandler.CreateTable("CREATE TABLE IF NOT EXISTS  [tbl_tajhizate_bazdidshode] (\n" +
                "[code_gis] nvarchar(50)  NULL,\n" +
                "[tarikh] NVARCHAR(12)  NULL\n" +
                ")");
        databaseHandler.CreateTable("CREATE TABLE IF NOT EXISTS  [EP_NoAmaliat] (\n" +
                "[ID] INTEGER  NULL,\n" +
                "[Onvan] NVARCHAR(100)  NULL,\n" +
                "[Zarib] FLOAT  NULL\n" +
                ")");
        databaseHandler.CreateTable(        "CREATE TABLE `TBL_Bargiri` (\n" +
                "\t`Code_bargiri`\tINTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "\t`code_bazdid`\tINTEGER,\n" +
                "\t`rang_kilid_asli`\tTEXT,\n" +
                "\t`rang_fider_A`\tTEXT,\n" +
                "\t`rang_fider_B`\tTEXT,\n" +
                "\t`rang_fider_C`\tTEXT,\n" +
                "\t`rang_fider_D`\tTEXT,\n" +
                "\t`jarian_kilid_asli_Lr`\tTEXT,\n" +
                "\t`jarian_kilid_asli_Ls`\tTEXT,\n" +
                "\t`jarian_kilid_asli_Lt`\tTEXT,\n" +
                "\t`jarian_kilid_asli_Ln`\tTEXT,\n" +
                "\t`jarian_fider_A_Lr`\tTEXT,\n" +
                "\t`jarian_fider_A_Ls`\tTEXT,\n" +
                "\t`jarian_fider_A_Lt`\tTEXT,\n" +
                "\t`jarian_fider_A_Ln`\tTEXT,\n" +
                "\t`jarian_fider_B_Lr`\tTEXT,\n" +
                "\t`jarian_fider_B_Ls`\tTEXT,\n" +
                "\t`jarian_fider_B_Lt`\tTEXT,\n" +
                "\t`jarian_fider_B_Ln`\tTEXT,\n" +
                "\t`jarian_fider_C_Lr`\tTEXT,\n" +
                "\t`jarian_fider_C_Ls`\tTEXT,\n" +
                "\t`jarian_fider_C_Lt`\tTEXT,\n" +
                "\t`jarian_fider_C_Ln`\tTEXT,\n" +
                "\t`jarian_fider_D_Lr`\tTEXT,\n" +
                "\t`jarian_fider_D_Ls`\tTEXT,\n" +
                "\t`jarian_fider_D_Lt`\tTEXT,\n" +
                "\t`jarian_fider_D_Ln`\tTEXT,\n" +
                "\t`ebteda_ffz_Vt`\tTEXT,\n" +
                "\t`ebteda_ffz_Vs`\tTEXT,\n" +
                "\t`ebteda_ffz_Vr`\tTEXT,\n" +
                "\t`enteha_feder_A_Vt`\tTEXT,\n" +
                "\t`enteha_feder_A_Vs`\tTEXT,\n" +
                "\t`enteha_feder_A_Vr`\tTEXT,\n" +
                "\t`enteha_feder_B_Vt`\tTEXT,\n" +
                "\t`enteha_feder_B_Vs`\tTEXT,\n" +
                "\t`enteha_feder_B_Vr`\tTEXT\n" +
                ")");

        databaseHandler.CreateTable("        CREATE TABLE IF NOT EXISTS [Tbl_Darkhaste_Berozresani] (\n" +
                "            [Shomare_Darkhast] NVARCHAR(50)  NULL,\n" +
                "[Noe_Darkhast] intEGER  NULL,\n" +
                "[noe_tajhiz] intEGER  NULL,\n" +
                "[Tarikh] nvaRCHAR(12)  NULL,\n" +
                "[Saat] intEGER  NULL,\n" +
                "[Geometry] TEXT  NULL,\n" +
                "[Code_Tajhiz] NVARCHAR(50)  NULL, \n"+
                "[jsonobject] TEXT  NULL,\n" +
                "[flag_enteghal] intEGER  NULL\n" +
                ")");

        databaseHandler.AddField("Ds_kharabikala","no_amaliat","int");
        databaseHandler.AddField("Tbl_Darkhaste_Berozresani","jsonobject","TEXT");
        databaseHandler.AddField("Tbl_Darkhaste_Berozresani","Code_Tajhiz","NVARCHAR(50)");
        databaseHandler.AddField("Tbl_Darkhaste_Berozresani","flag_enteghal","INTEGER");
        //databaseHandler.ExecuteSql("update tbl_bazdid_shode set tamirshode=0 where  tamirshode is null");
    }
    private  void Check_And_Download(String userName,String password)
    {
        if (StaticUtilities.isConnectingToInternet(getApplicationContext())) {
            mAPIService = ApiUtils.getAPIService();

            mAPIService.GetEkipInfo(userName, password).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (response.isSuccessful()) {
                        boolean has_error=false;
                        String errormessage="";
                        if(response.body().equals("-2"))
                        {
                            has_error=true;
                            errormessage="اکیپ بازدید با این مشخصات تعریف نشده است.";

                        }
                        if(response.body().equals("-1"))
                        {
                            has_error=true;
                            errormessage="برای این اکیپ برنامه بازدید فعالی وجود ندارد.";

                        }
                        if(response.body().equals("0"))
                        {
                            has_error=true;
                            errormessage="خطا در برقراری ارتباط با سرور";

                        }
                        if(has_error)
                        {
                            AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);


                            builder.setMessage(errormessage);

                            builder.setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {

                                }
                            });



                            builder.show();
                        }
                        else {
                            File fileorg = new File(inputPath);
                            if (fileorg.exists()) {
                                try {
                                    new AlertDialog.Builder(LoginActivity.this)
                                            .setTitle(" هشدار")
                                            .setMessage("شما قبلا برنامه بازدید را دریافت کردید. برنامه جایگزین شود؟")

                                            // Specifying a listener allows you to take an action before dismissing the dialog.
                                            // The dialog is automatically dismissed when a dialog button is clicked.
                                            .setPositiveButton("بلی", new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int which) {
                                                    Date date = new Date();
                                                    String path=  Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/bazdid/pm_android_"+String.valueOf( date.getYear())+String.valueOf( date.getMonth())+String.valueOf( date.getDay())+String.valueOf( date.getHours())+String.valueOf( date.getMinutes())+String.valueOf( date.getSeconds())+".db";
                                                    File newfile= new File(path);
                                                    fileorg.renameTo(newfile);
                                                    Download_BazdidFile(response.body());
                                                }
                                            })
                                            .setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int which) {
                                                    dialog.cancel();
                                                }
                                            })
                                            // A null listener allows the button to dismiss the dialog and take no further action.

                                            .setIcon(android.R.drawable.ic_dialog_alert)
                                            .show();
                                } catch (Exception ex) {
                                    int z = 0;

                                }
                            } else
                                Download_BazdidFile(response.body());
                        }
                        //showResponse(response.body().toString());
                        //Log.i(TAG, "post submitted to API." + response.body().toString());
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    new AlertDialog.Builder(LoginActivity.this)
                            .setTitle(" خطا")
                            .setMessage("خطا در بارگذاری برنامه بازدید ")

                            // Specifying a listener allows you to take an action before dismissing the dialog.
                            // The dialog is automatically dismissed when a dialog button is clicked.
                            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    // Continue with delete operation
                                }
                            })

                            // A null listener allows the button to dismiss the dialog and take no further action.

                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show();
                }
            });
        } else {
            try {
                new AlertDialog.Builder(LoginActivity.this)
                        .setTitle(" خطا")
                        .setMessage(" شما متصل به اینترنت نمی باشید. ")

                        // Specifying a listener allows you to take an action before dismissing the dialog.
                        // The dialog is automatically dismissed when a dialog button is clicked.
                        .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Continue with delete operation
                            }
                        })

                        // A null listener allows the button to dismiss the dialog and take no further action.

                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
            }
            catch(Exception ex)
            {
                int z=0;

            }                    }
    }
    List<Zamanbandi> ListZamanbandi=new ArrayList<Zamanbandi>();
    Spinner sp_zamanbandi;
    private void show_list_zamanbandi()
    {
        List<String> NameZamanbandis=new ArrayList<String>();
        ListZamanbandi=new ArrayList<Zamanbandi>();
        File file=new File(inputPath);
        if(file.exists()) {
            ViewData viewData = new ViewData(getApplicationContext(), inputPath);
            NameZamanbandis = viewData.GetListZamanbandi();
            for (String namezamanbandi : NameZamanbandis) {
                Zamanbandi zamanbandi=new Zamanbandi(namezamanbandi,inputPath);
                ListZamanbandi.add(zamanbandi);

            }
        }
        else
        {
            Zamanbandi zamanbandi=new Zamanbandi("انتخاب کنید","0");
            ListZamanbandi.add(zamanbandi);
        }

        String inpupath_temp=String.valueOf(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS))+File.separator + "bazdid";
        file=new File(inpupath_temp);
        File[] files= file.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return  name.toLowerCase().startsWith("pm_android") && name.toLowerCase().endsWith("db") && ! name.toLowerCase().endsWith("pm_android.db");
            }
        });
        Arrays.sort(files, new Comparator<File>() {
            @Override
            public int compare(File f1, File f2) {
                return -Long.compare(f1.lastModified(), f2.lastModified());
                // For descending
                // return -Long.compare(f1.lastModified(), f2.lastModified());
            }
        });
        String[] datafiles= file.list(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return  name.toLowerCase().startsWith("pm_android") && name.toLowerCase().endsWith("db") && ! name.toLowerCase().endsWith("pm_android.db");
            }
        });
        for (File file1 :files
        ) {
            if(file1.getName()!="pm_android.db")
            {
                try {
                    NameZamanbandis = new ViewData(getApplicationContext(), inpupath_temp + File.separator + file1.getName()).GetListZamanbandi();
                    for (String namezamanbandi : NameZamanbandis) {
                        Zamanbandi zamanbandi = new Zamanbandi(namezamanbandi, inpupath_temp + File.separator + file1.getName());
                        ListZamanbandi.add(zamanbandi);

                    }
                }
                catch (Exception ex)
                {}

            }

        }
        ArrayAdapter<Zamanbandi> dataAdapter = new ArrayAdapter<Zamanbandi>(this.getApplicationContext(),R.layout.spinner_item2,ListZamanbandi );

        sp_zamanbandi=(Spinner) findViewById(R.id.sp_zamanbandi);
        sp_zamanbandi.setAdapter(dataAdapter);
        try {
            sp_zamanbandi.setSelection(0);
/*
        spinner1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                return true;
            }
        });
        spinner1.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                String s="";
                return false;
            }
        });*/
        }
        catch (Exception ex)
        {
            String s=ex.getMessage();
            int z=0;
        }


    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        generate_token();
        SharedPreferences prefs = this.getSharedPreferences(
                "com.tba.pm", getApplicationContext().MODE_PRIVATE);
        boolean daytip1= prefs.getBoolean("com.tba.pm.daytip1",false);
        daytip1=true;
        prefs.edit().putBoolean("com.tba.pm.daytip1",daytip1).apply();
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_NETWORK_STATE) != PackageManager.PERMISSION_GRANTED)
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.ACCESS_NETWORK_STATE}, 1);
        if (Build.VERSION.SDK_INT >= 17)
            getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        try {
            setContentView(R.layout.activity_login_bazdid);

            StaticUtilities.appcontext = getApplicationContext();
            Typeface mtypeface = Typeface.createFromAsset(getApplicationContext().getAssets(),
                    "fonts/YEKAN.ttf");

            TextView et_sherkat = (TextView) findViewById(R.id.et_sherkat);
            et_sherkat.setTypeface(mtypeface);
            TextView et_appname = (TextView) findViewById(R.id.et_appname);
            et_appname.setTypeface(mtypeface);
            Button btn_login = (Button) findViewById(R.id.btn_login);
            btn_login.setTypeface(mtypeface);
        } catch (Exception ex) {
            int z = 0;
        }
        Button mEmailSignInButton = (Button) findViewById(R.id.btn_login);
        String currentDateTimeString = DateFormat.getDateTimeInstance().format(new Date());


        File fileorg = new File(inputPath);
        if (!fileorg.exists()) {
            mEmailSignInButton.setEnabled(false);
        } else {
            Edit_local_database();
        }
        // show_iradateportekrar("Dates");


        // Set up the login form.
        mUserNameView = (EditText) findViewById(R.id.username);
        //populateAutoComplete();

        mPasswordView = (EditText) findViewById(R.id.password);
        mPasswordView.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView textView, int id, KeyEvent keyEvent) {
                if (id == EditorInfo.IME_NULL) {
                    attemptLogin();
                    return true;
                }
                return false;
            }
        });
        TextView tv_get_bazdid_file = (TextView) findViewById(R.id.tv_get_bazdid_file);
        tv_get_bazdid_file.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {


               // try {
                    File photo;
               // set_connection();

              //  }
                //catch(Exception ex)
                //{
                  //  Toast.makeText(getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                //}




               String userName = mUserNameView.getText().toString().trim();
                String password = mPasswordView.getText().toString().trim();

                boolean cancel = false;
                View focusView = null;

                if (TextUtils.isEmpty(password)) {
                    mPasswordView.setError(getString(R.string.error_field_required));
                    focusView = mPasswordView;
                    cancel = true;
                }
                if (TextUtils.isEmpty(userName)) {
                    mUserNameView.setError(getString(R.string.error_field_required));
                    focusView = mUserNameView;
                    cancel = true;
                }
                if (cancel) {
                    // There was an error; don't attempt login and focus the first
                    // form field with an error.
                    focusView.requestFocus();
                } else {
                    Check_And_Download(userName, password);
                }
            }
        });


        mEmailSignInButton.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
               // set_connection();
                attemptLogin();
            }
        });


        try {
            show_list_zamanbandi();
            ImageView btn_delete=findViewById(R.id.btn_delete);
            btn_delete.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);


                    builder.setMessage("فایل زمان بندی حذف شود؟");

                    builder.setPositiveButton("بلی", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Zamanbandi zamanbandi = ListZamanbandi.get(sp_zamanbandi.getSelectedItemPosition());
                            //File  zamanbandi.getFile_zamanbandi();
                            File file=new File(zamanbandi.getFile_zamanbandi());
                            file.delete();
                            show_list_zamanbandi();

                        }
                    });
                    builder.setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();

                        }
                    });
                    builder.show();
                }
            });
        } catch (Exception e) {
            int z=0;
        }
        //attemptLogin();
    }
    LinearLayout login_panel;
    /*    private void startAnimation() {

            ViewPropertyAnimator viewPropertyAnimator = sherkat_logo.animate();
            viewPropertyAnimator.translationXBy(-200f);

            viewPropertyAnimator.translationYBy(-400f);
            viewPropertyAnimator.setDuration(1000);
            viewPropertyAnimator.setListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    Animation animation1 = new TranslateAnimation(0, 0,0, -250);
                    animation1.setDuration(1000);
                    animation1.setFillAfter(true);
                    text1.startAnimation(animation1);
                    Animation fadeIn = new AlphaAnimation(0, 1);
                    fadeIn.setInterpolator(new DecelerateInterpolator());
                    fadeIn.setDuration(3000);
                    login_panel.setVisibility(View.GONE);
                    login_panel.setAnimation(fadeIn);
                    login_panel.setVisibility(View.VISIBLE);
                    text2.setVisibility(View.GONE);
                    text2.setAnimation(fadeIn);
                    text2.setVisibility(View.VISIBLE);



                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });


            ViewPropertyAnimator viewPropertyAnimator1 = tba_logo.animate();
            viewPropertyAnimator1.translationXBy(200f);

            viewPropertyAnimator1.translationYBy(-400f);
            viewPropertyAnimator1.setDuration(1000);
            viewPropertyAnimator1.setListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {




                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }*/
    private void populateAutoComplete() {
        getLoaderManager().initLoader(0, null, this);
    }


    /**
     * Attempts to sign in or register the account specified by the login form.
     * If there are form errors (invalid email, missing fields, etc.), the
     * errors are presented and no actual login attempt is made.
     */
    private void generate_token() {

        Map<String, Object> jsonParams = new ArrayMap<>();
//put something inside the map, could be null
        jsonParams.put("UserName", "pmuser");
        jsonParams.put("Password", "v9ChTgQqFjE=");
        //jsonParams.put("Password", "xwgddTQnudyGCqVdokQraA==");



        RequestBody body = RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"),(new JSONObject(jsonParams)).toString());
//serviceCaller is the interface initialized with retrofit.create...




        GisAPIService mAPIService;
        mAPIService = GisApiUtils.getAPIService();
        try {
            mAPIService.GenerateToken(body).enqueue(new Callback<JsonObject>() {
                @Override
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                    if (response.isSuccessful()) {
                        JsonObject tokrn = response.body();


                        try {
                            String tokn= tokrn.get("Token").getAsString();
                            StaticUtilities.GisToken= tokn;
                            //StaticUtilities.GisToken= tokn.split("&")[2].split("=")[1];
                            int z=0;

                        }

                        catch (Exception ex)
                        {
                            int x=0;
                        }

                        //localquery = String.format(localquery, flag_enteghal);


                        //showResponse(response.body().toString());
                        //Log.i(TAG, "post submitted to API." + response.body().toString());
                    }
                }

                @Override
                public void onFailure(Call<JsonObject> call, Throwable t) {
                    int x = 0;
                }


            });
        }
        catch (Exception ex)
        {
            int z=0;
        }
    }



    public void attemptLogin() {


        // Reset errors.
        mUserNameView.setError(null);
        mPasswordView.setError(null);

        // Store values at the time of the login attempt.
        String userName = mUserNameView.getText().toString().trim();
        String password = mPasswordView.getText().toString().trim();
//userName="s-vakili";
//password="1";

        boolean cancel = false;
        View focusView = null;
//userName="a-zarei";

//password="1";
        // Check for a valid password, if the user entered one.
        if (TextUtils.isEmpty(password) ) {
            mPasswordView.setError(getString(R.string.error_field_required));
            focusView = mPasswordView;
            cancel = true;
        }

        // Check for a valid email address.
        if (TextUtils.isEmpty(userName)) {
            mUserNameView.setError(getString(R.string.error_field_required));
            focusView = mUserNameView;
            cancel = true;
        }

        if (cancel) {
            // There was an error; don't attempt login and focus the first
            // form field with an error.
            focusView.requestFocus();
        } else {
            // Show a progress spinner, and kick off a background task to
            login(userName,password);
        }
    }

    private boolean isEmailValid(String email) {
        //TODO: Replace this with your own logic
        return email.contains("@");
    }

    private boolean isPasswordValid(String password) {
        //TODO: Replace this with your own logic
        return password.length() > 4;
    }

    /**
     * Shows the progress UI and hides the login form.
     */
    @TargetApi(Build.VERSION_CODES.HONEYCOMB_MR2)
    public void showProgress(final boolean show) {

    }

    @Override
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        return new CursorLoader(this,
                // Retrieve data rows for the device user's 'profile' contact.
                Uri.withAppendedPath(ContactsContract.Profile.CONTENT_URI,
                        ContactsContract.Contacts.Data.CONTENT_DIRECTORY), ProfileQuery.PROJECTION,

                // Select only email addresses.
                ContactsContract.Contacts.Data.MIMETYPE +
                        " = ?", new String[]{ContactsContract.CommonDataKinds.Email
                .CONTENT_ITEM_TYPE},

                // Show primary email addresses first. Note that there won't be
                // a primary email address if the user hasn't specified one.
                ContactsContract.Contacts.Data.IS_PRIMARY + " DESC");
    }

    @Override
    public void onLoadFinished(Loader<Cursor> cursorLoader, Cursor cursor) {
        List<String> emails = new ArrayList<String>();
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            emails.add(cursor.getString(ProfileQuery.ADDRESS));
            cursor.moveToNext();
        }

        //addEmailsToAutoComplete(emails);
    }

    @Override
    public void onLoaderReset(Loader<Cursor> cursorLoader) {

    }

    private interface ProfileQuery {
        String[] PROJECTION = {
                ContactsContract.CommonDataKinds.Email.ADDRESS,
                ContactsContract.CommonDataKinds.Email.IS_PRIMARY,
        };

        int ADDRESS = 0;
        int IS_PRIMARY = 1;
    }




}



