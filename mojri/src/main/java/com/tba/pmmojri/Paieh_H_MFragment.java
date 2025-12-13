package com.tba.pmmojri;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by This on 01/04/2016.
 */
public class Paieh_H_MFragment extends Fragment {

  static   View view;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    Paieh_H_M tajhizeBazdid=null;
    private int jemper=0;
    private int flag_sec=0;
    private int flag_katod=0;
    private String Hoze="";
    private RadioButton rb_jT,rb_jf,rb_secT,rb_secF,rb_katodT,rb_katodF;
    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.view = view;

        tajhizeBazdid=(Paieh_H_M) StaticUtilities.tajhizeBazdidList.get(0);
        if(tajhizeBazdid.getCode_bazdid()==0)
        {
            final LinearLayout ll_add_to_project=(LinearLayout) view.findViewById(R.id.ll_add_to_project);
            ll_add_to_project.setVisibility(View.VISIBLE);
            Button btn_cancel_add_to_project=(Button) view.findViewById(R.id.btn_cancel_add_to_project);
            btn_cancel_add_to_project.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                }
            });
            Button btn_add_to_project=(Button) view.findViewById(R.id.btn_add_to_project);
            btn_add_to_project.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(StaticUtilities.offlinemode==false) {
                        if (StaticUtilities.isConnectingToInternet(getContext())) {
                            APIService mAPIService;
                            mAPIService = ApiUtils.getAPIService();
                            try {
                                if (tajhizeBazdid.getAddress() == null)
                                    tajhizeBazdid.setAddress(" ");
                                if (Hoze == null)
                                    Hoze = "0";
                            } catch (Exception ex) {
                            }

                            String query = tajhizeBazdid.code_gis + ";" + String.valueOf(StaticUtilities.user.getCode_zamanbandi()) + ";" + String.valueOf(tajhizeBazdid.getNoe_tajhiz()) + ";" + String.valueOf(StaticUtilities.user.getCode_ekip()) + ";" + new ShamsiCalender().getCurrentShamsidate() + ";" + Hoze + ";" + String.valueOf(tajhizeBazdid.getCode_ffm()) + ";" + tajhizeBazdid.getName_tajhiz() + ";" + tajhizeBazdid.getAddress() + ";" + tajhizeBazdid.getGisobjectid();
                            mAPIService.SabteTajhizejadid(query).enqueue(new Callback<String>() {
                                @Override
                                public void onResponse(Call<String> call, Response<String> response) {

                                    if (response.isSuccessful()) {
                                        String result = response.body();
                                        if (result.contains(";")) {
                                            String[] data = result.split(";");
                                            tajhizeBazdid.setCode_tajhiz(Integer.valueOf(data[0]));
                                            tajhizeBazdid.setCode_bazdid(Integer.valueOf(data[1]));
                                            if (tajhizeBazdid.Add(getActivity().getApplicationContext())) {
                                                Toast.makeText(getActivity().getApplicationContext(), "ثبت اطلاعات انجام شد.", Toast.LENGTH_LONG).show();
                                                ll_add_to_project.setVisibility(View.GONE);
                                            } else {
                                                Toast.makeText(getActivity().getApplicationContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                                            }
                                        } else {
                                            Toast.makeText(getContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                                        }
                                    }
                                }

                                @Override
                                public void onFailure(Call<String> call, Throwable t) {

                                }


                            });

                        }
                    } else
                    {
                        Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
                        try {
                            //tajhizeBazdid.setCode_tajhiz( Integer.valueOf(attr.get("OBJECTID").toString()));
                            //tajhizeBazdid.setCode_bazdid(tajhizeBazdid.getCode_tajhiz()*1000);
                            tajhizeBazdid.setCode_tajhiz(0);
                           // StaticUtilities.tajhizeBazdidList.get(0).setCode_tajhiz( Integer.valueOf(attr.get("OBJECTID").toString()));
                            //StaticUtilities.tajhizeBazdidList.get(0).setCode_bazdid(tajhizeBazdid.getCode_tajhiz()*1000);
                            StaticUtilities.tajhizeBazdidList.get(0).setCode_tajhiz(0);
                        }
                        catch(Exception ex)
                        {
                            int z=0;
                        }
                        if(tajhizeBazdid.Add(getActivity().getApplicationContext()))
                        {
                            StaticUtilities.tajhizeBazdidList.get(0).setCode_bazdid(tajhizeBazdid.getCode_bazdid());
                            Toast.makeText(getActivity().getApplicationContext(), "ثبت اطلاعات انجام شد.",Toast.LENGTH_LONG).show();
                            ll_add_to_project.setVisibility(View.GONE);
                        }
                        else
                        {
                            Toast.makeText(getActivity().getApplicationContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                        }
/*                            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                            builder.setTitle(R.string.app_name);
                            builder.setIcon(R.mipmap.ic_launcher);
                            builder.setMessage("ارتباط با سرور برقرار نمی باشد. از فعال بودن سرویس اینترنت خود مطمِن شوید.")
                                    .setCancelable(false)
                                    .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                            androidx.appcompat.app.AlertDialog alert = builder.create();
                            alert.show();*/

                    }






                }
            });
        }
        try {
            Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
            if(StaticUtilities.offlinemode)
            {
                tajhizeBazdid.setFfm(attr.get("FNAME").toString());
                try {
                    tajhizeBazdid.setCode_ffm(Double.valueOf(attr.get("FEEDER_ID").toString()).intValue());
                }
                catch(Exception ex)
                {
                    int z=0;
                }
                tajhizeBazdid.setName_tajhiz(attr.get("F11").toString());
                tajhizeBazdid.setCode_paieh(attr.get("F11").toString());
                try {
                    tajhizeBazdid.setErtefa(Integer.valueOf(attr.get("F9").toString()));
                }
                catch(Exception ex)
                {}
                try{
                    tajhizeBazdid.setKeshesh(Integer.valueOf( attr.get("EF8").toString()));
                }
                catch(Exception ex)
                {}
                try{
                    tajhizeBazdid.setSale_sakht(Integer.valueOf( attr.get("F7").toString()));
                }
                catch(Exception ex)
                {}
                tajhizeBazdid.setJens_paieh(attr.get("F5").toString());
                Hoze= attr.get("F1").toString();
            }
            else
            {
                tajhizeBazdid.setFfm(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.FNAME").toString());
                try {
                    tajhizeBazdid.setCode_ffm(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.FEEDER_ID").toString()).intValue());
                }
                catch(Exception ex)
                {
                    int z=0;
                }
                tajhizeBazdid.setName_tajhiz(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F11").toString());
                tajhizeBazdid.setCode_paieh(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F11").toString());
                try {
                    tajhizeBazdid.setErtefa(Integer.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F9").toString()));
                }
                catch(Exception ex)
                {}
                try{
                tajhizeBazdid.setKeshesh(Integer.valueOf( attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F8").toString()));
                }
                catch(Exception ex)
                {}
                try{
                tajhizeBazdid.setSale_sakht(Integer.valueOf( attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F7").toString()));
                }
                catch(Exception ex)
                {}
                tajhizeBazdid.setJens_paieh(attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F5").toString());
                Hoze= attr.get("EDS_SDE.EDS_VW_TBFC_MV_POLE.F1").toString();


            }

        }
        catch(Exception ex)
        {}
        ((TextView) view.findViewById(R.id.tv_pft)).setText(tajhizeBazdid.getPft());
        ((TextView) view.findViewById(R.id.tv_ffm)).setText(tajhizeBazdid.getFfm());
        ((TextView) view.findViewById(R.id.tv_address)).setText(tajhizeBazdid.getAddress());
        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());

        ((TextView) view.findViewById(R.id.tv_toleshabake_moshajjar)).setText(tajhizeBazdid.getTole_shabake_moshajjar());
        ((TextView) view.findViewById(R.id.code_paieh)).setText(tajhizeBazdid.getCode_paieh());
        ((TextView) view.findViewById(R.id.tv_objectid)).setText(tajhizeBazdid.getGisobjectid());
        Deg2UTM deg2UTM=new Deg2UTM(Double.parseDouble(StaticUtilities.location_x),Double.parseDouble(StaticUtilities.location_y));


        ((TextView) view.findViewById(R.id.tv_xy)).setText(String.valueOf( deg2UTM.Easting)+","+String.valueOf( deg2UTM.Northing));
        Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
        //  ((TextView) view.findViewById(R.id.tv_salesakht)).setText(String.valueOf( tajhizeBazdid.getSale_sakht()));
        Spinner sp_ertefa= ((Spinner) view.findViewById(R.id.sp_ertefa));
        sp_ertefa.setSelection(0);

        for (int i = 0; i < sp_ertefa.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_ertefa.getItemAtPosition(i).toString()) == tajhizeBazdid.getErtefa()) {
                    sp_ertefa.setSelection(i);
                }
            }
            catch(Exception ex){}
        }
        Spinner sp_keshesh= ((Spinner) view.findViewById(R.id.sp_keshesh));
        sp_keshesh.setSelection(0);
        for (int i = 0; i < sp_keshesh.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_keshesh.getItemAtPosition(i).toString()) == tajhizeBazdid.getKeshesh()) {
                    sp_keshesh.setSelection(i);
                }
            }
            catch(Exception ex){}

        }

        Spinner sp_JHM1= ((Spinner) view.findViewById(R.id.jens_madar1));
        sp_JHM1.setSelection(tajhizeBazdid.getCode_JM1());



        Spinner sp_JHM2= (Spinner) view.findViewById(R.id.jens_madar2);
        sp_JHM2.setSelection(tajhizeBazdid.getCode_JM2());




        Spinner sp_jense_paieh= (Spinner) view.findViewById(R.id.jens_paieh);

        String compareValue = tajhizeBazdid.getJens_paieh();
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this.getActivity().getApplicationContext(), R.array.jens_paieh_item, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_jense_paieh.setAdapter(adapter);

        if (compareValue!=null) {
            int spinnerPosition = adapter.getPosition(compareValue);
            if(spinnerPosition>=0)
                sp_jense_paieh.setSelection(spinnerPosition);
            else {
                try {
                    adapter.add(compareValue);
                    sp_jense_paieh.setAdapter(adapter);
                    spinnerPosition = adapter.getPosition(compareValue);
                    sp_jense_paieh.setSelection(spinnerPosition);
                }
                catch(Exception ex)
                {
                    int z;
                    z=0;
                }
            }
        }



        Spinner sp_maghta_madar1= (Spinner) view.findViewById(R.id.sp_maghta1);
        sp_maghta_madar1.setSelection(0);
        for (int i=0;i<sp_maghta_madar1.getCount();i++){
            try {
                if (Integer.valueOf(sp_maghta_madar1.getItemAtPosition(i).toString()) == tajhizeBazdid.getMaghta_madar1()) {
                    sp_maghta_madar1.setSelection(i);
                }
            }
            catch(Exception ex){}
        }


        Spinner sp_maghta_madar2= (Spinner) view.findViewById(R.id.sp_maghta2);
        sp_maghta_madar2.setSelection(0);
        for (int i=0;i<sp_maghta_madar2.getCount();i++){
            try {
                if (Integer.valueOf(sp_maghta_madar2.getItemAtPosition(i).toString()) == tajhizeBazdid.getMaghta_madar2()) {
                    sp_maghta_madar2.setSelection(i);
                }
            }
            catch(Exception ex){}
        }


        Spinner sp_count_madar_vorodi= (Spinner) view.findViewById(R.id.tedad_madar_vorodi);
        sp_count_madar_vorodi.setSelection(0);
        for (int i=0;i<sp_count_madar_vorodi.getCount();i++){
            try {
                if (Integer.valueOf(sp_count_madar_vorodi.getItemAtPosition(i).toString()) == tajhizeBazdid.getCount_madar_vorodi()) {
                    sp_count_madar_vorodi.setSelection(i);
                }
            }
            catch(Exception ex){}
        }




        rb_jT= (RadioButton) view.findViewById(R.id.jemper_d);
        rb_jf= (RadioButton) view.findViewById(R.id.jemper_n);
        rb_secT= (RadioButton) view.findViewById(R.id.flag_sec_T);
        rb_secF= (RadioButton) view.findViewById(R.id.flag_sec_f);
        rb_katodT= (RadioButton) view.findViewById(R.id.flag_katod_T);
        rb_katodF= (RadioButton) view.findViewById(R.id.flag_katod_F);
        rb_jT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jemper=1;
            }
        });
        rb_jf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jemper=0;
            }
        });
        rb_secT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flag_sec=1;
            }
        });

        rb_secF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flag_sec=0;
            }
        });

        rb_katodT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flag_katod=1;
            }
        });
        rb_katodF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flag_katod=0;
            }
        });

    }
    private void Update_PayehFeatures() throws JSONException {





        Map<String, Object> jsonParams = new HashMap<>();
        JsonObject jsonObject=new JsonObject();
//put something inside the map, could be null
        jsonParams.put("Token", StaticUtilities.GisToken);
        jsonObject.addProperty("Token", StaticUtilities.GisToken);
        String  uniqueID = UUID.randomUUID().toString();

        jsonParams.put("GISTableCode", "MV_POLE");
        jsonObject.addProperty("GISTableCode", "MV_POLE");
        jsonParams.put("GISCode", tajhizeBazdid.getGisobjectid());
        jsonObject.addProperty("GISCode", tajhizeBazdid.getGisobjectid());
        jsonParams.put("TemporaryCode", "");
        jsonObject.addProperty("TemporaryCode", "");
        jsonParams.put("RequestCode", uniqueID);
        jsonObject.addProperty("RequestCode", uniqueID);
        jsonParams.put("ActionType", 3);
        jsonObject.addProperty("ActionType", 3);
        jsonParams.put("EPSG", 4326);
        jsonObject.addProperty("EPSG", 4326);
        jsonParams.put("ZoneID", Hoze);
        jsonObject.addProperty("ZoneID", Hoze);
        jsonParams.put("Geometry", "");
        jsonObject.addProperty("Geometry", "");

        JsonArray jsonElements=new JsonArray();


        LayerProperties layerProperties=new LayerProperties();
        layerProperties.EnglishName="";
        layerProperties.PersianName="";
        layerProperties.PropertyValue="";
        try{
            if(tajhizeBazdid.getJens_paieh()!=(((Spinner) view.findViewById(R.id.jens_paieh)).getSelectedItem().toString())) {
                tajhizeBazdid.setJens_paieh((((Spinner) view.findViewById(R.id.jens_paieh)).getSelectedItem().toString()));
                JsonObject  jsonObject1=new JsonObject();
                jsonObject1.addProperty("EnglishName","Type");
                jsonObject1.addProperty("PersianName","جنس و شکل");
                jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getJens_paieh()));
                jsonElements.add(jsonObject1);
            }
        }
        catch(Exception ex)
        {}

        try {
            if(tajhizeBazdid.getErtefa()!=Integer.valueOf(((Spinner) view.findViewById(R.id.sp_ertefa)).getSelectedItem().toString())) {
                tajhizeBazdid.setErtefa(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_ertefa)).getSelectedItem().toString()));
                JsonObject  jsonObject1=new JsonObject();
                jsonObject1.addProperty("EnglishName","Pole_Hght");
                jsonObject1.addProperty("PersianName","ارتفاع پایه");
                jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getErtefa()));
                jsonElements.add(jsonObject1);
            }
        }
        catch(Exception ex)
        {}
        try{
            if(tajhizeBazdid.getKeshesh()!=Integer.valueOf(((Spinner) view.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()))
                {
                    tajhizeBazdid.setKeshesh(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()));
                    JsonObject  jsonObject1=new JsonObject();
                    jsonObject1.addProperty("EnglishName","Atr_Pw");
                    jsonObject1.addProperty("PersianName","قدرت کشش");
                    jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getKeshesh()));
                    jsonElements.add(jsonObject1);
                }
        }
        catch(Exception ex)
        {}
        try{
            if(tajhizeBazdid.getSale_sakht()!=Integer.valueOf(((TextView) view.findViewById(R.id.tv_salesakht)).getText().toString())) {
                tajhizeBazdid.setSale_sakht(Integer.valueOf(((TextView) view.findViewById(R.id.tv_salesakht)).getText().toString()));
                JsonObject  jsonObject1=new JsonObject();
                jsonObject1.addProperty("EnglishName","Mnfctrd_Yr");
                jsonObject1.addProperty("PersianName","سال ساخت");
                jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getSale_sakht()));
                jsonElements.add(jsonObject1);
            }
        }
        catch(Exception ex)
        {}
        //سایر فیلدها
        /*
        tajhizeBazdid.setAddress(((TextView) view.findViewById(R.id.tv_address)).getText().toString());
        tajhizeBazdid.setCode_paieh((((EditText)view.findViewById(R.id.code_paieh)).getText().toString()));
        tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());



        try{
            tajhizeBazdid.setCode_JM1((((Spinner)view.findViewById(R.id.jens_madar1)).getSelectedItemPosition()));
        }
        catch(Exception ex)
        {tajhizeBazdid.setCode_JM1(0);}
        try{
            tajhizeBazdid.setCode_JM2((((Spinner)view.findViewById(R.id.jens_madar2)).getSelectedItemPosition()));
        }
        catch(Exception ex)
        {tajhizeBazdid.setCode_JM2(0);}
        tajhizeBazdid.setJemper(jemper);
        tajhizeBazdid.setFlag_secsioner(flag_sec);
        tajhizeBazdid.setFlag_katout(flag_katod)
        tajhizeBazdid.setSerial_sec((((EditText)view.findViewById(R.id.serial_sec)).getText().toString()));
        tajhizeBazdid.setSerial_katod((((EditText)view.findViewById(R.id.serial_katod)).getText().toString()));
        try{
            tajhizeBazdid.setCode_jense_paieh((((Spinner)view.findViewById(R.id.jens_paieh)).getSelectedItemPosition()));
        }
        catch(Exception ex)
        {tajhizeBazdid.setCode_jense_paieh(0);}
        //tajhizeBazdid.setCount_madar_vorodi(Integer.valueOf(((EditText)view.findViewById(R.id.tedad_madar_vorodi)).getText().toString()));
        try{
            tajhizeBazdid.setCount_madar_vorodi(Integer.valueOf ((((Spinner)view.findViewById(R.id.tedad_madar_vorodi)).getSelectedItem().toString())));
        }
        catch(Exception ex)
        {tajhizeBazdid.setCount_madar_vorodi(0);}
        try{
            tajhizeBazdid.setMaghta_madar1(Integer.valueOf (((Spinner)view.findViewById(R.id.sp_maghta1)).getSelectedItem().toString()));
        }
        catch(Exception ex)
        {tajhizeBazdid.setMaghta_madar1(0);}
        try {
            tajhizeBazdid.setMaghta_madar2(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_maghta2)).getSelectedItem().toString()));
        }
        catch(Exception ex)
        {tajhizeBazdid.setMaghta_madar2(0);}

        */

Date date=new Date();

String strDate=String.valueOf( date.getYear())+"-"+String.valueOf(date.getMonth())+"-"+String.valueOf(date.getDay());
ShamsiCalender shamsiCalender=new ShamsiCalender();

        JsonArray jsonElements1=new JsonArray();
        jsonParams.put("Properties",jsonElements);
        jsonObject.add("Properties",jsonElements);
        jsonParams.put("Updatedate", strDate);
        jsonObject.addProperty("Updatedate",strDate   );
        jsonParams.put("UpdateBy","pmuser");
        jsonObject.addProperty("UpdateBy","pmuser");

        JSONObject jsonObject2=new JSONObject(jsonParams);
        jsonObject2.put("Properties",jsonElements);

        String inp=jsonObject2.toString();

        RequestBody body = RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"),jsonObject2.toString());
//serviceCaller is the interface initialized with retrofit.create...




        GisAPIService mAPIService;
        mAPIService = GisApiUtils.getAPIService();
        try {
            mAPIService.SetGeoData(jsonObject).enqueue(new Callback<JsonObject>() {
                @Override
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                    if (response.isSuccessful()) {
                        JsonObject tokrn = response.body();


                        try {

                            int z=0;

                        }

                        catch (Exception ex)
                        {
                            int x=0;
                        }
                        Toast.makeText(getContext(), "اطلاعات به سرویس جی آی اس ارسال شد", Toast.LENGTH_LONG).show();
                        //localquery = String.format(localquery, flag_enteghal);


                        //showResponse(response.body().toString());
                        //Log.i(TAG, "post submitted to API." + response.body().toString());
                    }
                }

                @Override
                public void onFailure(Call<JsonObject> call, Throwable t) {

                    int x = 0;
                    Toast.makeText(getContext(), "ارسال اطلاعات با خطا مواجه شد", Toast.LENGTH_LONG).show();
                }


            });
        }
        catch (Exception ex)
        {
            int z=0;
        }
    }
    public void show_DeleteDialog() throws Exception
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());

        builder.setMessage("تجهیز انتخاب شده حذف شود؟");

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                getActivity().setResult(getResources().getInteger( R.integer.P_H_M_LayerID));
                getActivity().finish();
                dialog.dismiss();
            }
        });

        builder.setNegativeButton("خیر", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.dismiss();
            }
        });

        builder.show();
    }
    @Nullable
    @Override

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment2_paieh_h_m_mojri, container, false);
        this.view=view;

        ImageButton  im_deletetajhiz=(ImageButton) view.findViewById(R.id.im_deletetajhiz);
        im_deletetajhiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    show_DeleteDialog();
                }
                catch(Exception ex)
                {}
            }
        });
        ImageButton  im_edittajhiz=(ImageButton) view.findViewById(R.id.im_edittajhiz);
        im_edittajhiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {



                //tajhizeBazdid.setTole_shabake_moshajjar(((TextView) view.findViewById(R.id.tv_toleshabake_moshajjar)).getText().toString());
   try{
       if (StaticUtilities.isConnectingToInternet(getContext())) {
           Update_PayehFeatures();
       }
       else
       {
           androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
           builder.setTitle(R.string.app_name);
           builder.setIcon(R.mipmap.ic_launcher);
           builder.setMessage("ارتباط با سرور برقرار نمی باشد. از فعال بودن سرویس اینترنت خود مطمِن شوید.")
                   .setCancelable(false)
                   .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                       public void onClick(DialogInterface dialog, int id) {
                           dialog.cancel();
                       }
                   });
           androidx.appcompat.app.AlertDialog alert = builder.create();
           alert.show();
       }
   }
   catch(Exception ex)
   {

   }
            }
        });
        return view;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


}
