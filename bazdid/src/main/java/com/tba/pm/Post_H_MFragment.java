package com.tba.pm;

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
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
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
import java.util.Random;
import java.util.UUID;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by This on 01/04/2016.
 */
public class Post_H_MFragment extends Fragment {

    static   View view;
    private String Hoze="";
    Post_H_M tajhizeBazdid=null;
    boolean havaee=true;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }


    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.view = view;
        tajhizeBazdid=(Post_H_M)StaticUtilities.tajhizeBazdidList.get(0);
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
                        }
                        catch (Exception ex)
                        {}
                        String query = tajhizeBazdid.code_gis + ";" + String.valueOf(StaticUtilities.user.getCode_zamanbandi()) + ";" + String.valueOf(tajhizeBazdid.getNoe_tajhiz()) + ";" + String.valueOf(StaticUtilities.user.getCode_ekip()) + ";" + new ShamsiCalender().getCurrentShamsidate()+";"+Hoze+";"+String.valueOf( tajhizeBazdid.getCode_ffm())+";"+tajhizeBazdid.getName_tajhiz()+";"+tajhizeBazdid.getAddress()+";"+tajhizeBazdid.getGisobjectid();
                        mAPIService.SabteTajhizejadid(query).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {

                                if (response.isSuccessful()) {
                                    String result = response.body();
                                    if (result.contains(";")) {
                                        String[] data = result.split(";");
                                        tajhizeBazdid.setCode_tajhiz(Integer.valueOf(data[0]));
                                        tajhizeBazdid.setCode_bazdid(Integer.valueOf(data[1]));
                                        if(tajhizeBazdid.Add(getActivity().getApplicationContext()))
                                        {
                                            Toast.makeText(getActivity().getApplicationContext(), "ثبت اطلاعات انجام شد.",Toast.LENGTH_LONG).show();
                                            ll_add_to_project.setVisibility(View.GONE);
                                        }
                                        else
                                        {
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


                    }} else
                    {
                        Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
                        try {

                            int code_tajhiz=0;
                            try {
                                code_tajhiz= Integer.valueOf(attr.get("OBJECTID").toString())*1000;
                            }
                            catch (Exception ex)
                            {
                                code_tajhiz=Math.abs( new Random().nextInt());
                            }
                            tajhizeBazdid.setCode_tajhiz(code_tajhiz);
                            tajhizeBazdid.setCode_bazdid(tajhizeBazdid.getCode_tajhiz());
                            tajhizeBazdid.setCode_tajhiz(0);
                            StaticUtilities.tajhizeBazdidList.get(0).setCode_tajhiz(code_tajhiz);
                            StaticUtilities.tajhizeBazdidList.get(0).setCode_bazdid(tajhizeBazdid.getCode_tajhiz());
                            StaticUtilities.tajhizeBazdidList.get(0).setCode_tajhiz(0);
                        }
                        catch(Exception ex)
                        {
                            int z=0;
                        }
                        if(tajhizeBazdid.Add(getActivity().getApplicationContext()))
                        {
                            Toast.makeText(getActivity().getApplicationContext(), "ثبت اطلاعات انجام شد.",Toast.LENGTH_LONG).show();
                            ll_add_to_project.setVisibility(View.GONE);
                        }
                        else
                        {
                            Toast.makeText(getActivity().getApplicationContext(), "ثبت تجهیز جدید با خطا مواجه شد", Toast.LENGTH_LONG).show();
                        }
                /*        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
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
            if (StaticUtilities.offlinemode) {

                try {
                    if (tajhizeBazdid.getGisobjectid().toLowerCase().contains("sp"))//پست هوایی
                    {
                        havaee=true;
                        tajhizeBazdid.setFfm(attr.get("FNAME").toString());
                        try{
                            tajhizeBazdid.setCode_ffm(Double.valueOf(attr.get("FEEDER_ID").toString()).intValue());
                        }
                        catch(Exception ex)
                        {
                            int z=0;
                        }
                        tajhizeBazdid.setName_tajhiz(attr.get("F17").toString());
                        tajhizeBazdid.setAddress(attr.get("F16").toString());
                        try {
                            tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("CAPACITY").toString()).intValue());
                        }
                        catch(Exception ex)
                        {}
                        try {
                            tajhizeBazdid.setSale_sakht(Integer.valueOf(attr.get("A3").toString()));
                        }
                        catch(Exception ex)
                        {
                            int x=0;
                        }
                        tajhizeBazdid.setKarbari(attr.get("F14").toString());
                        tajhizeBazdid.setMalekiat(attr.get("F15").toString());
                        Hoze= attr.get("F1").toString();
                    } else//پست زمینی
                    {
                        havaee=false;
                        tajhizeBazdid.setFfm(attr.get("FNAME").toString());
                        try {
                            tajhizeBazdid.setCode_ffm(Integer.valueOf(attr.get("FEEDER_ID").toString()));
                        }
                        catch(Exception ex)
                        {}

                        tajhizeBazdid.setName_tajhiz(attr.get("F33").toString());
                        tajhizeBazdid.setAddress(attr.get("F32").toString());
                        try {
                            tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("CAPACITY").toString()).intValue());
                        }
                        catch(Exception ex)
                        {}
                        try {
                            tajhizeBazdid.setSale_sakht(Integer.valueOf(attr.get("F13").toString()));
                        }
                        catch(Exception ex)
                        {}
                        tajhizeBazdid.setKarbari(attr.get("F30").toString());
                        tajhizeBazdid.setMalekiat(attr.get("F31").toString());
                        Hoze= attr.get("F1").toString();
                    }
                } catch (Exception ex) {
                    int x = 0;
                }

            } else {
                try {
                    if (tajhizeBazdid.getGisobjectid().toLowerCase().contains("sp"))//پست هوایی
                    {
                        havaee=true;
                        tajhizeBazdid.setFfm(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.FNAME").toString());
                        try{
                            tajhizeBazdid.setCode_ffm(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.FEEDER_ID").toString()).intValue());
                        }
                        catch(Exception ex)
                        {
                            int z=0;
                        }
                        tajhizeBazdid.setName_tajhiz(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F17").toString());
                        tajhizeBazdid.setAddress(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F16").toString());
                        try {
                            tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.CAPACITY").toString()).intValue());
                        }
                        catch(Exception ex)
                        {}
                        try {
                            tajhizeBazdid.setSale_sakht(Integer.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.A3").toString()));
                        }
                        catch(Exception ex)
                        {
                            int x=0;
                        }
                        tajhizeBazdid.setKarbari(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F14").toString());
                        tajhizeBazdid.setMalekiat(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F15").toString());
                        Hoze= attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.F1").toString();
                    } else//پست زمینی
                    {
                        havaee=false;
                        tajhizeBazdid.setFfm(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.FNAME").toString());
                        try {
                            tajhizeBazdid.setCode_ffm(Integer.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.FEEDER_ID").toString()));
                        }
                        catch(Exception ex)
                        {}

                        tajhizeBazdid.setName_tajhiz(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F33").toString());
                        tajhizeBazdid.setAddress(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F32").toString());
                        try {
                            tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB.121.CAPACITY").toString()).intValue());
                        }
                        catch(Exception ex)
                        {}
                        try {
                            tajhizeBazdid.setSale_sakht(Integer.valueOf(attr.get("EDS_SDE.EDS_VW__PD_MDSUB121.F13").toString()));
                        }
                        catch(Exception ex)
                        {}
                        tajhizeBazdid.setKarbari(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F30").toString());
                        tajhizeBazdid.setMalekiat(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB121.F31").toString());
                        Hoze= attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB.F1").toString();
                    }
                } catch (Exception ex) {
                    int x = 0;
                }
            }
        }
        catch(Exception ex){}
        ((TextView) view.findViewById(R.id.tv_pft)).setText(tajhizeBazdid.getPft());
        ((TextView) view.findViewById(R.id.tv_ffm)).setText(tajhizeBazdid.getFfm());
        ((TextView) view.findViewById(R.id.tv_address)).setText(tajhizeBazdid.getAddress());
        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());
        ((TextView) view.findViewById(R.id.tv_objectid)).setText(tajhizeBazdid.getGisobjectid());
        ((TextView) view.findViewById(R.id.code_post_tozi)).setText(tajhizeBazdid.getGisobjectid());
        Deg2UTM deg2UTM=new Deg2UTM(Double.parseDouble(StaticUtilities.location_x),Double.parseDouble(StaticUtilities.location_y));
        //Deg2UTM deg2UTM=new Deg2UTM(Double.parseDouble(tajhizeBazdid.getGps_y()),Double.parseDouble(tajhizeBazdid.getGps_x()));


        ((TextView) view.findViewById(R.id.tv_xy)).setText(String.valueOf( deg2UTM.Easting)+","+String.valueOf( deg2UTM.Northing));
        //((TextView) view.findViewById(R.id.tv_salesakht)).setText(String.valueOf( tajhizeBazdid.getSale_sakht()));

        // ((EditText)view.findViewById(R.id.count_tfz1)).setText(tajhizeBazdid.getCount_tfz1());


try {
    Spinner sp_noekarbari = ((Spinner) view.findViewById(R.id.sp_noekarbari));
    String compareValue = tajhizeBazdid.getKarbari();
    ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this.getActivity().getApplicationContext(), R.array.noe_karbari_paieh, android.R.layout.simple_spinner_item);
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    sp_noekarbari.setAdapter(adapter);

    if (compareValue != null) {
        int spinnerPosition = adapter.getPosition(compareValue);
        if (spinnerPosition >= 0)
            sp_noekarbari.setSelection(spinnerPosition);
        else {
            adapter.add(compareValue);
            sp_noekarbari.setAdapter(adapter);
            spinnerPosition = adapter.getPosition(compareValue);
            sp_noekarbari.setSelection(spinnerPosition);
        }
    }
    Spinner sp_noemalekiat = ((Spinner) view.findViewById(R.id.sp_noemalekiat));
    compareValue = tajhizeBazdid.getMalekiat();
    ArrayAdapter<CharSequence> adapter2 = ArrayAdapter.createFromResource(this.getActivity().getApplicationContext(), R.array.noe_malekiat, android.R.layout.simple_spinner_item);
    adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    sp_noemalekiat.setAdapter(adapter2);

    if (compareValue != null) {
        int spinnerPosition = adapter2.getPosition(compareValue);
        if (spinnerPosition >= 0)
            sp_noemalekiat.setSelection(spinnerPosition);
        else {
            adapter2.add(compareValue);
            sp_noemalekiat.setAdapter(adapter2);
            spinnerPosition = adapter2.getPosition(compareValue);
            sp_noemalekiat.setSelection(spinnerPosition);
        }
    }
}
catch(Exception ex)
{

}
        Spinner sp_zarfiat= ((Spinner) view.findViewById(R.id.sp_zarfiat));
        sp_zarfiat.setSelection(0);
        for (int i = 0; i < sp_zarfiat.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_zarfiat.getItemAtPosition(i).toString()) == tajhizeBazdid.getGhodrat_pt()) {
                    sp_zarfiat.setSelection(i);
                }
            }
            catch(Exception ex){}
        }

        Spinner sp_jarian_nami_t1= ((Spinner) view.findViewById(R.id.jarian_nt1));
        sp_jarian_nami_t1.setSelection(0);
        for (int i = 0; i < sp_jarian_nami_t1.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_jarian_nami_t1.getItemAtPosition(i).toString()) == tajhizeBazdid.getJarian_nt1()) {
                    sp_jarian_nami_t1.setSelection(i);
                }
            }
            catch(Exception ex){}
        }

        Spinner sp_jarian_nami_t2= ((Spinner) view.findViewById(R.id.jarian_nt2));
        sp_jarian_nami_t2.setSelection(0);
        for (int i = 0; i < sp_jarian_nami_t2.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_jarian_nami_t2.getItemAtPosition(i).toString()) == tajhizeBazdid.getJarian_nt2()) {
                    sp_jarian_nami_t2.setSelection(i);
                }
            }
            catch(Exception ex)
            {}
        }


        Spinner sp_amperazh1= ((Spinner) view.findViewById(R.id.amperazh1));
        sp_amperazh1.setSelection(0);
        for (int i = 0; i < sp_amperazh1.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_amperazh1.getItemAtPosition(i).toString()) == tajhizeBazdid.getAmperazh1()) {
                    sp_amperazh1.setSelection(i);
                }
            }
            catch(Exception ex)
            {}
        }



        Spinner sp_amperazh2= ((Spinner) view.findViewById(R.id.amperazh2));
        sp_amperazh2.setSelection(0);
        for (int i = 0; i < sp_amperazh2.getCount(); i++) {
            try {
                if (Integer.valueOf(sp_amperazh2.getItemAtPosition(i).toString()) == tajhizeBazdid.getAmperazh2()) {
                    sp_amperazh2.setSelection(i);
                }
            }
            catch(Exception ex){}
        }


    }
    public void show_DeleteDialog() throws Exception
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());

        builder.setMessage("تجهیز انتخاب شده حذف شود؟");

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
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
        final View view = inflater.inflate(R.layout.fragment2_post_h_m_bazdid, container, false);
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
        ImageButton im_edittajhiz=(ImageButton) view.findViewById(R.id.im_edittajhiz);
        im_edittajhiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tajhizeBazdid.setNoe_karbari(((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedItemPosition());
                tajhizeBazdid.setGhodrat_pt(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_zarfiat)).getSelectedItem().toString()));
                tajhizeBazdid.setSale_sakht(Integer.valueOf(((TextView) view.findViewById(R.id.tv_salesakht)).getText().toString()));
                tajhizeBazdid.setAddress(((TextView) view.findViewById(R.id.tv_address)).getText().toString());
                tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());

                ////////az in ghesmat
                try {
                    tajhizeBazdid.setCount_tfz1(Integer.valueOf(((EditText) view.findViewById(R.id.count_tfz)).getText().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setCount_tfz1(0);
                }
                try {
                    tajhizeBazdid.setJarian_nt1(Integer.valueOf(((Spinner) view.findViewById(R.id.jarian_nt1)).getSelectedItem().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setJarian_nt1(0);
                }

                try {
                    tajhizeBazdid.setAmperazh1(Integer.valueOf(((Spinner) view.findViewById(R.id.amperazh1)).getSelectedItem().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setAmperazh1(0);
                }
                try {
                    tajhizeBazdid.setCount_fidr_fzt1(Integer.valueOf(((EditText) view.findViewById(R.id.count_fidr_fzt1)).getText().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setCount_fidr_fzt1(0);
                }
                // tajhizeBazdid.setJarian_nt1( Integer.valueOf(((EditText)view.findViewById(R.id.jarian_nt1)).getText().toString()));
                // tajhizeBazdid.setAmperazh1( Integer.valueOf(((EditText)view.findViewById(R.id.amperazh1)).getText().toString()));


                // tajhizeBazdid.setCount_tablo_fz2( Integer.valueOf(((EditText)view.findViewById(R.id.count_tfz2)).getText().toString()));
                try {
                    tajhizeBazdid.setJarian_nt2(Integer.valueOf(((Spinner) view.findViewById(R.id.jarian_nt2)).getSelectedItem().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setJarian_nt2(0);
                }
                try {
                    tajhizeBazdid.setAmperazh2(Integer.valueOf(((Spinner) view.findViewById(R.id.amperazh2)).getSelectedItem().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setAmperazh2(0);
                }

                try {
                    tajhizeBazdid.setCount_fidr_fzt2(Integer.valueOf(((EditText) view.findViewById(R.id.count_fidr_fzt2)).getText().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setCount_fidr_fzt2(0);
                }

                // tajhizeBazdid.setJarian_nt2( Integer.valueOf(((EditText)view.findViewById(R.id.jarian_nt2)).getText().toString()));
                // tajhizeBazdid.setAmperazh2( Integer.valueOf(((EditText)view.findViewById(R.id.amperazh2)).getText().toString()));

                try {
                    tajhizeBazdid.setCode_post_tozi(Integer.valueOf(((EditText) view.findViewById(R.id.code_post_tozi)).getText().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setCode_post_tozi(0);
                }

                /////////ta inja
                try {
                    if (StaticUtilities.isConnectingToInternet(getContext())) {
                        Update_Post_HavaeeFeatures();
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

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (tajhizeBazdid.Edit(v.getContext()) == 1)
                    Toast.makeText(v.getContext(), "ویرایش اطلاعات انجام شد", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(v.getContext(), "ویرایش اطلاعات با خطا مواجه شد", Toast.LENGTH_LONG).show();
            }
        });

        return view;
    }

    private void Update_Post_HavaeeFeatures() throws JSONException {





        Map<String, Object> jsonParams = new HashMap<>();
        JsonObject jsonObject=new JsonObject();
//put something inside the map, could be null
        jsonParams.put("Token", StaticUtilities.GisToken);
        jsonObject.addProperty("Token", StaticUtilities.GisToken);
        String  uniqueID = UUID.randomUUID().toString();
        if (havaee)//پست هوایی
        {
            jsonParams.put("GISTableCode", "PL_MDSUB");
            jsonObject.addProperty("GISTableCode", "PL_MDSUB");
        }
        else
        {
            jsonParams.put("GISTableCode", "PD_MDSUB");
            jsonObject.addProperty("GISTableCode", "PD_MDSUB");
        }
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
            if(tajhizeBazdid.getKarbari()!=(((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedItem().toString())) {
                tajhizeBazdid.setKarbari((((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedItem().toString()));
                JsonObject  jsonObject1=new JsonObject();
                if(havaee) {
                    jsonObject1.addProperty("EnglishName", "Oper_Type Con_Type");
                    jsonObject1.addProperty("PersianName", "نوع مصرف");
                }
                else
                {
                    jsonObject1.addProperty("EnglishName", "Oper_Type");
                    jsonObject1.addProperty("PersianName", "نوع مصرف");
                }
                jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getKarbari()));
                jsonElements.add(jsonObject1);
            }
        }
        catch(Exception ex)
        {}
        try{
            if(tajhizeBazdid.getMalekiat()!=(((Spinner) view.findViewById(R.id.sp_noemalekiat)).getSelectedItem().toString())) {
                tajhizeBazdid.setMalekiat((((Spinner) view.findViewById(R.id.sp_noemalekiat)).getSelectedItem().toString()));
                JsonObject  jsonObject1=new JsonObject();

                    jsonObject1.addProperty("EnglishName", "Post_Type");
                    jsonObject1.addProperty("PersianName", " مالکیت پست");

                jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getMalekiat()));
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
        if(tajhizeBazdid.getAddress()!=((TextView) view.findViewById(R.id.tv_address)).getText().toString()) {
            tajhizeBazdid.setAddress(((TextView) view.findViewById(R.id.tv_address)).getText().toString());
            JsonObject  jsonObject1=new JsonObject();
            if(havaee)
            jsonObject1.addProperty("EnglishName","Loc_Adres");
            else
                jsonObject1.addProperty("EnglishName","Loc_Adr");
            jsonObject1.addProperty("PersianName","آدرس محلی");

            jsonObject1.addProperty("PropertyValue",String.valueOf( tajhizeBazdid.getAddress() ));

            jsonElements.add(jsonObject1);
        }

        if(tajhizeBazdid.getName_tajhiz()!=((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString()) {
            tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());
            JsonObject  jsonObject1=new JsonObject();
            if(havaee) {
                jsonObject1.addProperty("EnglishName", "Pl_MDS_Nam");
                jsonObject1.addProperty("PersianName", "نام محلی پست");
                jsonObject1.addProperty("PropertyValue", String.valueOf(tajhizeBazdid.getName_tajhiz()));
                jsonElements.add(jsonObject1);
            }
        }
        tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());

/*tajhizeBazdid.setCode_paieh((((EditText)view.findViewById(R.id.code_paieh)).getText().toString()));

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
        jsonObject.addProperty("Updatedate",date.toLocaleString()   );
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
