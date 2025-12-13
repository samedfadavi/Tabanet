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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by This on 01/04/2016.
 */
public class Post_H_MFragment extends Fragment {

    static   View view;

    Post_H_M tajhizeBazdid=null;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }


    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.view = view;
        tajhizeBazdid=(Post_H_M)StaticUtilities.tajhizeBazdidList.get(0);
        Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
        try {

            tajhizeBazdid.setGhodrat_pt(Integer.valueOf((String) attr.get("total_capa")));
        }
        catch (Exception ex)
        {}
        try {

            tajhizeBazdid.setSale_sakht(Integer.valueOf((String) attr.get("year")));
        }
        catch (Exception ex)
        {}

        try {
            tajhizeBazdid.setCode_post_tozi(Integer.valueOf((String) attr.get("local_code")));
        }
        catch (Exception ex)
        {}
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
        ((TextView) view.findViewById(R.id.tv_objectid)).setText(StaticUtilities.objectid);
        ((TextView) view.findViewById(R.id.tv_xy)).setText(tajhizeBazdid.getGps_x()+","+tajhizeBazdid.getGps_y());
        ((TextView) view.findViewById(R.id.tv_salesakht)).setText(String.valueOf( tajhizeBazdid.getSale_sakht()));
        ((TextView) view.findViewById(R.id.code_post_tozi)).setText(String.valueOf( tajhizeBazdid.getCode_post_tozi()));

        // ((EditText)view.findViewById(R.id.count_tfz1)).setText(tajhizeBazdid.getCount_tfz1());

        Spinner sp_noekarbari= ((Spinner) view.findViewById(R.id.sp_noekarbari));
        sp_noekarbari.setSelection(tajhizeBazdid.getNoe_karbari());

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
        final View view = inflater.inflate(R.layout.fragment2_post_h_m_nezarat, container, false);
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

                if (tajhizeBazdid.Edit(v.getContext()) == 1)
                    Toast.makeText(v.getContext(), "ویرایش اطلاعات انجام شد", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(v.getContext(), "ویرایش اطلاعات با خطا مواجه شد", Toast.LENGTH_LONG).show();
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
