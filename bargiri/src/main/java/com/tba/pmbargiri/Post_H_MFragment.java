package com.tba.pmbargiri;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;
import java.util.Map;


/**
 * Created by This on 01/04/2016.
 */
public class Post_H_MFragment extends Fragment {

    static   View view;
    private int code_feeder=0;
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
        try {
            Map<String, Object> attr = tajhizeBazdid.getFeature().getAttributes();
            if (StaticUtilities.offlinemode) {

                try {
                    if (tajhizeBazdid.getPelak().toLowerCase().contains("sp"))//پست هوایی
                    {



                        try {
                          //  tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("CAPACITY").toString()).intValue());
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

                    } else//پست زمینی
                    {

                        try {
                            //tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("CAPACITY").toString()).intValue());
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

                    }
                } catch (Exception ex) {
                    int x = 0;
                }

            } else {
                try {
                    if (tajhizeBazdid.getPelak().toLowerCase().contains("sp"))//پست هوایی
                    {

                        try {
                            //tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PL_MDSUB.CAPACITY").toString()).intValue());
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
                    } else//پست زمینی
                    {

                        try {
                           // tajhizeBazdid.setGhodrat_pt(Double.valueOf(attr.get("EDS_SDE.EDS_VW_TBFC_PD_MDSUB.121.CAPACITY").toString()).intValue());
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
                    }
                } catch (Exception ex) {
                    int x = 0;
                }
            }
        }
        catch(Exception ex){}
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

        }

        ((TextView) view.findViewById(R.id.tv_pft)).setText(tajhizeBazdid.getPft());

        ((TextView) view.findViewById(R.id.tv_address)).setText(tajhizeBazdid.getAddress());

        if(tajhizeBazdid.getAddress().length()==0)
            StaticUtilities.is_valid_pt=false;
        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());
        if(tajhizeBazdid.getName_tajhiz().length()==0)
            StaticUtilities.is_valid_pt=false;
        ((TextView) view.findViewById(R.id.tv_objectid)).setText(StaticUtilities.objectid);

        ((TextView) view.findViewById(R.id.tv_salesakht)).setText(String.valueOf( tajhizeBazdid.getSale_sakht()));
        ((TextView) view.findViewById(R.id.code_post_tozi)).setText(String.valueOf( tajhizeBazdid.getPelak()));
        CheckBox cb_bedone_code=(CheckBox) view.findViewById(R.id.cb_bedone_code);
        cb_bedone_code.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
               EditText code_post_tozi=   ((EditText) view.findViewById(R.id.code_post_tozi));
                if(isChecked)
                {
                    code_post_tozi.setEnabled(false);
                    code_post_tozi.setText("0");
                }
                else {
                    code_post_tozi.setEnabled(true);
                    code_post_tozi.setText(tajhizeBazdid.getPelak());
                }
            }
        });
        final Spinner sp_feeder=(Spinner) view.findViewById(R.id.sp_feeder);
        List<Feeder> list_feeder=null;

        list_feeder=new ViewData(this.getActivity().getApplicationContext()).List_Feeder("");

        ArrayAdapter<Feeder> feederArrayAdapter = new ArrayAdapter<Feeder>(view.getContext(),R.layout.spinner_item, list_feeder);
        feederArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
        sp_feeder.setAdapter(feederArrayAdapter);
        //sp_zirgoroh.setId(code_zirgoroh);
        sp_feeder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                code_feeder = ((Feeder) sp_feeder.getSelectedItem()).get_Code_feeder();

            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        for (int i = 0; i < sp_feeder.getCount(); i++) {

            if (((Feeder) sp_feeder.getItemAtPosition(i)).get_Code_feeder() == tajhizeBazdid.getCode_ffm()) {
                code_feeder=tajhizeBazdid.getCode_ffm();
                sp_feeder.setSelection(i);
            }

        }
        try {

            if (tajhizeBazdid.getCount_tfz1() ==0)
                tajhizeBazdid.setCount_tfz1( new ViewData(getContext()).Get_Count_Feeder_Post(tajhizeBazdid.getCode_post_tozi()));
                ((EditText) view.findViewById(R.id.count_tfz)).setText(String.valueOf(tajhizeBazdid.getCount_tfz1()));


        }
        catch (Exception ex)
        {}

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
                    adapter.add( compareValue);
                    sp_noekarbari.setAdapter(adapter);
                    spinnerPosition = adapter.getPosition(compareValue);
                    sp_noekarbari.setSelection(spinnerPosition);
                }
            }
        }
        catch(Exception ex)
        {
            int z=0;
        }
        try{
            Spinner sp_noemalekiat = ((Spinner) view.findViewById(R.id.sp_noemalekiat));
           String compareValue = tajhizeBazdid.getMalekiat();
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
int z=0;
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
        if(sp_zarfiat.getSelectedItemPosition()==0)
            StaticUtilities.is_valid_pt=false;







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
        final View view = inflater.inflate(R.layout.fragment2_post_h_m_bargiri, container, false);
        this.view=view;

        Button im_edittajhiz=(Button) view.findViewById(R.id.im_edittajhiz);

        if( ((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getValid()==1)
            StaticUtilities.is_valid_pt=true;
        else
            StaticUtilities.is_valid_pt=false;
        im_edittajhiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
try {

    tajhizeBazdid.setNoe_karbari(((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedItemPosition());
    if(((Spinner) view.findViewById(R.id.sp_zarfiat)).getSelectedItemPosition()==0) {
        ((TextView) (((Spinner) view.findViewById(R.id.sp_zarfiat)).getSelectedView())).setError("طرفیت پست را وارد کنید");
        StaticUtilities.is_valid_pt=false;
        return;
    }
    if(((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedItemPosition()==0) {
        //((TextView) (((Spinner) view.findViewById(R.id.sp_noekarbari)).getSelectedView())).setError("کاربری پست را وارد کنید");
        //StaticUtilities.is_valid_pt=false;
        //return;
    }

    tajhizeBazdid.setGhodrat_pt(Integer.valueOf(((Spinner) view.findViewById(R.id.sp_zarfiat)).getSelectedItem().toString()));

    tajhizeBazdid.setSale_sakht(Integer.valueOf(((TextView) view.findViewById(R.id.tv_salesakht)).getText().toString()));
}
catch (Exception ex)
{}
                try {
                    if(((TextView) view.findViewById(R.id.tv_nametajhiz)).length()==0) {
                        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setError("نام پست را اوارد کنید");
                        StaticUtilities.is_valid_pt=false;
                        return;
                    }
                    if(((TextView) view.findViewById(R.id.tv_address)).length()==0) {
                        ((TextView) view.findViewById(R.id.tv_address)).setError("آدرس پست را اوارد کنید");
                        StaticUtilities.is_valid_pt=false;
                        return;
                    }

                    if(((TextView) view.findViewById(R.id.code_post_tozi)).length()==0) {
                        ((TextView) view.findViewById(R.id.code_post_tozi)).setError(" کد پست را اوارد کنید");
                        StaticUtilities.is_valid_pt=false;
                        return;
                    }
                    if(((TextView) view.findViewById(R.id.count_tfz)).getText().toString().equals("0")) {

                        ((TextView) view.findViewById(R.id.count_tfz)).setError("تعداد فیدر  خروجی را اوارد کنید");
                        StaticUtilities.is_valid_pt=false;
                        return;
                    }
                    if(((TextView) view.findViewById(R.id.count_tfz)).getText().toString().length()>0) {
                        try {
                            if(Integer.valueOf(((TextView) view.findViewById(R.id.count_tfz)).getText().toString())>20) {
                                ((TextView) view.findViewById(R.id.count_tfz)).setError("تعداد فیدر  خروجی نمیتواند بیشتر از 20 باشد ");
                                StaticUtilities.is_valid_pt = false;
                                return;
                            }
                        }
                        catch (Exception ex)
                        {}
                    }
                    tajhizeBazdid.setAddress(((TextView) view.findViewById(R.id.tv_address)).getText().toString());

                    tajhizeBazdid.setName_tajhiz(((TextView) view.findViewById(R.id.tv_nametajhiz)).getText().toString());
                }
                catch (Exception ex)
                {}
                ////////az in ghesmat
                try {
                    tajhizeBazdid.setCount_tfz1(Integer.valueOf(((EditText) view.findViewById(R.id.count_tfz)).getText().toString()));
                } catch (Exception ex) {
                    tajhizeBazdid.setCount_tfz1(0);
                }


                // tajhizeBazdid.setJarian_nt2( Integer.valueOf(((EditText)view.findViewById(R.id.jarian_nt2)).getText().toString()));
                // tajhizeBazdid.setAmperazh2( Integer.valueOf(((EditText)view.findViewById(R.id.amperazh2)).getText().toString()));

                try {
                    tajhizeBazdid.setPelak(((EditText) view.findViewById(R.id.code_post_tozi)).getText().toString());
                } catch (Exception ex) {

                }


                /////////ta inja
                tajhizeBazdid.setCode_ffm(code_feeder);
                if (tajhizeBazdid.Edit(v.getContext()) == 1) {

                     Toast.makeText(v.getContext(), "ویرایش اطلاعات انجام شد", Toast.LENGTH_LONG).show();
                Feeder feeder=   new ViewData(getContext()).Get_First_Feeder_Post(tajhizeBazdid.getCode_post_tozi());
                if(feeder==null)
                {
                    androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                    builder.setTitle(R.string.app_name);
                    builder.setIcon(R.mipmap.ic_launcher);
                    builder.setMessage(" اطلاعات  بارگیری  کامل شده است ")
                            .setCancelable(false)
                            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                    return;
                                }
                            });
                    androidx.appcompat.app.AlertDialog alert = builder.create();
                    alert.show();
                }
                else {
                    new Sabte_bar().prepare_Dialog(Noe_Sabte_Bar.edit_all_feeder, feeder.get_Code_feeder(), feeder, v.getContext(),null);
                }
                }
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
