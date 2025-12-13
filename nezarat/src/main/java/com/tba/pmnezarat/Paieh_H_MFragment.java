package com.tba.pmnezarat;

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
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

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

                    if (StaticUtilities.isConnectingToInternet(getContext())) {
                        APIService mAPIService;
                        mAPIService = ApiUtils.getAPIService();

                        String query = tajhizeBazdid.code_gis + ";" + String.valueOf(StaticUtilities.user.getCode_zamanbandi()) + ";" + String.valueOf(tajhizeBazdid.getNoe_tajhiz()) + ";" + String.valueOf(StaticUtilities.user.getCode_ekip()) + ";" + new ShamsiCalender().getCurrentShamsidate();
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


                    } else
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
            });
        }
        ((TextView) view.findViewById(R.id.tv_pft)).setText(tajhizeBazdid.getPft());
        ((TextView) view.findViewById(R.id.tv_ffm)).setText(tajhizeBazdid.getFfm());
        ((TextView) view.findViewById(R.id.tv_address)).setText(tajhizeBazdid.getAddress());
        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());
        ((TextView) view.findViewById(R.id.tv_toleshabake_moshajjar)).setText(tajhizeBazdid.getTole_shabake_moshajjar());
        ((TextView) view.findViewById(R.id.code_paieh)).setText(tajhizeBazdid.getCode_paieh());
        ((TextView) view.findViewById(R.id.tv_objectid)).setText(StaticUtilities.objectid);
        ((TextView) view.findViewById(R.id.tv_xy)).setText(tajhizeBazdid.getGps_x()+","+tajhizeBazdid.getGps_y());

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
                adapter.add(compareValue);
                sp_jense_paieh.setAdapter(adapter);
                spinnerPosition = adapter.getPosition(compareValue);
                sp_jense_paieh.setSelection(spinnerPosition);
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
        final View view = inflater.inflate(R.layout.fragment2_paieh_h_m_nezarat, container, false);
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
            public void onClick(View v) {
                try {
                    tajhizeBazdid.setErtefa(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_ertefa)).getSelectedItem().toString()));
                }
                catch(Exception ex)
                {tajhizeBazdid.setErtefa(0);}
                try{
                tajhizeBazdid.setKeshesh(Integer.valueOf (((Spinner)view.findViewById(R.id.sp_keshesh)).getSelectedItem().toString()));
                }
                catch(Exception ex)
                {tajhizeBazdid.setKeshesh(0);}
                try{
                tajhizeBazdid.setSale_sakht(Integer.valueOf (((TextView) view.findViewById(R.id.tv_salesakht)).getText().toString()));
                }
                catch(Exception ex)
                {tajhizeBazdid.setSale_sakht(0);}
                tajhizeBazdid.setAddress(((TextView) view.findViewById(R.id.tv_address)).getText().toString());
                tajhizeBazdid.setCode_paieh((((EditText)view.findViewById(R.id.code_paieh)).getText().toString()));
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
                tajhizeBazdid.setFlag_katout(flag_katod);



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



                tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());
                tajhizeBazdid.setTole_shabake_moshajjar(((TextView) view.findViewById(R.id.tv_toleshabake_moshajjar)).getText().toString());
                if(tajhizeBazdid.Edit(v.getContext())==1)
                    Toast.makeText(v.getContext(),"ویرایش اطلاعات انجام شد",Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(v.getContext(),"ویرایش اطلاعات با خطا مواجه شد",Toast.LENGTH_LONG).show();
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
