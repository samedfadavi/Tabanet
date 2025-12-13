package com.tba.pmbargiri;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.Group;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
/*import com.kwabenaberko.openweathermaplib.constant.Units;
import com.kwabenaberko.openweathermaplib.implementation.OpenWeatherMapHelper;
import com.kwabenaberko.openweathermaplib.implementation.callback.CurrentWeatherCallback;
import com.kwabenaberko.openweathermaplib.model.currentweather.CurrentWeather;*/

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Sabte_bar2 {
  /*  Dialog dialog_sabteIrad;
    Spinner     sp_noe_feeder=null;
    Group group_madar2 ;
    Group group_madar3 ;
    Group group_madar4 ;
    public void prepare_Dialog(Noe_Sabte_Bar noe_sabt, int code_feeder, Feeder feeder, Context context, GridView gridView) {


        if (dialog_sabteIrad == null) {
            dialog_sabteIrad = new Dialog(context);
            dialog_sabteIrad.setContentView(R.layout.fragment_sabteirad);
            sp_noe_feeder=(Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_feeder);
            EditText a_f_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fr));
            EditText a_f_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fs));
            EditText a_f_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_ft));
            EditText a_f_n = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fn));
            a_f_r.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5)
                    {
                        String sp_ghdrate_kelid=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItem().toString();
                        if(!TextUtils.isDigitsOnly(sp_ghdrate_kelid))
                            sp_ghdrate_kelid="100000";
                        String am_f_r=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_r)).getSelectedItem().toString();
                        if(a_f_r.length()==0) {
                            a_f_r.setError("اطلاعات را کامل کنید");
                            return false;
                        }

                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_r.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_r.getText().toString()) > Integer.valueOf(am_f_r) *2) {
                                a_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });
            a_f_s.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5)
                    {
                        String sp_ghdrate_kelid=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItem().toString();
                        if(!TextUtils.isDigitsOnly(sp_ghdrate_kelid))
                            sp_ghdrate_kelid="100000";
                        String am_f_s=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_s)).getSelectedItem().toString();
                        if(a_f_s.length()==0) {
                            a_f_s.setError("اطلاعات را کامل کنید");
                            return false;
                        }

                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_s.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_s.getText().toString()) > Integer.valueOf(am_f_s) *2) {
                                a_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });
            a_f_t.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5)
                    {
                        String sp_ghdrate_kelid=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItem().toString();
                        if(!TextUtils.isDigitsOnly(sp_ghdrate_kelid))
                            sp_ghdrate_kelid="100000";
                        String am_f_t=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_t)).getSelectedItem().toString();
                        if(a_f_t.length()==0) {
                            a_f_t.setError("اطلاعات را کامل کنید");
                            return false;
                        }

                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_t.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_t.getText().toString()) > Integer.valueOf(am_f_t) *2) {
                                a_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });
            a_f_n.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5)
                    {

                        String sp_ghdrate_kelid=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItem().toString();
                        if(!TextUtils.isDigitsOnly(sp_ghdrate_kelid))
                            sp_ghdrate_kelid="100000";
                        int zarfiat=((Post_H_M)StaticUtilities.tajhizeBazdidList.get(0)).getGhodrat_pt();

                        if(a_f_n.length()==0) {
                            a_f_n.setError("اطلاعات را کامل کنید");
                            return false;
                        }

                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_n.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_n.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_n.getText().toString()) > zarfiat*1.44*5) {
                                a_f_n.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });
            EditText v_f_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_r));
            EditText v_f_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_s));
            EditText v_f_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_t));
            EditText v_l_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lr));
            EditText v_l_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_ls));
            EditText v_l_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lt));
            v_f_r.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5) {
                        if (sp_noe_feeder.getSelectedItemPosition() == 0) {
                            if (v_f_r.length() == 0) {
                                v_f_r.setError("اطلاعات را کامل کنید");
                                return false;
                            }
                            if (Float.valueOf(v_f_r.getText().toString()) > 270) {
                                v_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });

            v_f_s.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5) {
                        if (sp_noe_feeder.getSelectedItemPosition() == 0) {
                            if (v_f_s.length() == 0) {
                                v_f_s.setError("اطلاعات را کامل کنید");
                                return false;
                            }
                            if (Float.valueOf(v_f_s.getText().toString()) > 270) {
                                v_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });

            v_f_t.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if(actionId==5) {
                        if (sp_noe_feeder.getSelectedItemPosition() == 0) {
                            if (v_f_t.length() == 0) {
                                v_f_t.setError("اطلاعات را کامل کنید");
                                return false;
                            }
                            if (Float.valueOf(v_f_t.getText().toString()) > 270) {
                                v_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return false;
                            }
                        }
                    }
                    return false;
                }
            });




            //if (Build.VERSION.SDK_INT >= 17)
            //dialog_sabteIrad.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            FloatingActionButton fab_ok=dialog_sabteIrad.findViewById(R.id.fab_ok);
            Spinner et_tedade_madar=(Spinner) dialog_sabteIrad.findViewById(R.id.et_tedade_madar);
            et_tedade_madar.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int tedad = position+1;

           *//*         Group group_madar2 = (Group) dialog_sabteIrad.findViewById(R.id.group_madar2);
                    Group group_madar3 = (Group) dialog_sabteIrad.findViewById(R.id.group_madar3);
                    Group group_madar4 = (Group) dialog_sabteIrad.findViewById(R.id.group_madar4);
                    group_madar2.setVisibility(View.GONE);
                    group_madar3.setVisibility(View.GONE);
                    group_madar4.setVisibility(View.GONE);
                    if (tedad >= 4)
                        group_madar4.setVisibility(View.VISIBLE);
                    if (tedad >= 3)
                        group_madar3.setVisibility(View.VISIBLE);
                    if (tedad >= 2)
                        group_madar2.setVisibility(View.VISIBLE);*//*
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            fab_ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String sp_ghdrate_kelid=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItem().toString();
                    if(!TextUtils.isDigitsOnly(sp_ghdrate_kelid))
                        sp_ghdrate_kelid=String.valueOf (((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid)).getSelectedItemPosition()+10000);
                    String am_f_r=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_r)).getSelectedItem().toString();
                    String am_f_s=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_s)).getSelectedItem().toString();
                    String am_f_t=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_t)).getSelectedItem().toString();
                    EditText et_code_feeder=dialog_sabteIrad.findViewById(R.id.et_code_feeder);
                    EditText et_code_feeder2=dialog_sabteIrad.findViewById(R.id.et_code_feeder2);
                    if(et_code_feeder.length()==0 && sp_noe_feeder.getSelectedItemPosition()>0)
                    {
                        et_code_feeder.setError("ورود کد فیدر الزامی است");
                        return;
                    }
                    EditText et_name_feeder=dialog_sabteIrad.findViewById(R.id.et_name_feeder);
                    if(et_name_feeder.length()==0 && sp_noe_feeder.getSelectedItemPosition()>0)
                    {
                        et_name_feeder.setError("ورود نام فیدر الزامی است");
                        return;
                    }
                    Spinner et_tedade_madar=(Spinner) dialog_sabteIrad.findViewById(R.id.et_tedade_madar);

                    {
                        EditText a_f_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fr));
                        if(a_f_r.length()==0) {
                            a_f_r.setError("اطلاعات را کامل کنید");
                            return;
                        }
                        int zarfiat=((Post_H_M)StaticUtilities.tajhizeBazdidList.get(0)).getGhodrat_pt();
                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_r.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_r.getText().toString()) > Integer.valueOf(am_f_r) *2) {
                                a_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        EditText a_f_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fs));
                        if(a_f_s.length()==0) {
                            a_f_s.setError("اطلاعات را کامل کنید");
                            return;
                        }
                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_s.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_s.getText().toString()) > Integer.valueOf(am_f_s) *2) {
                                a_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        EditText a_f_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_ft));
                        if(a_f_t.length()==0) {
                            a_f_t.setError("اطلاعات را کامل کنید");
                            return;
                        }
                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            if (Float.valueOf(a_f_t.getText().toString()) > Integer.valueOf(sp_ghdrate_kelid) * 2) {
                                a_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        else
                        {
                            if (Float.valueOf(a_f_t.getText().toString()) > Integer.valueOf(am_f_t) *2) {
                                a_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                        }
                        EditText a_f_n = ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fn));
                        if(a_f_n.length()==0) {
                            a_f_n.setError("اطلاعات را کامل کنید");
                            return;
                        }
                        if(Float.valueOf(a_f_n.getText().toString())>zarfiat*1.44*5 ) {
                            a_f_n.setError("اطلاعات ورودی نامعتبر است");
                            return;
                        }
                        if(sp_noe_feeder.getSelectedItemPosition()==0) {
                            EditText v_f_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_r));
                            if (v_f_r.length() == 0) {
                                v_f_r.setError("اطلاعات را کامل کنید");
                                return;
                            }
                            if (Float.valueOf(v_f_r.getText().toString()) > 270) {
                                v_f_r.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                            EditText v_f_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_s));
                            if (v_f_s.length() == 0) {
                                v_f_s.setError("اطلاعات را کامل کنید");
                                return;
                            }
                            if (Float.valueOf(v_f_s.getText().toString()) > 270) {
                                v_f_s.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                            EditText v_f_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_t));
                            if (v_f_t.length() == 0) {
                                v_f_t.setError("اطلاعات را کامل کنید");
                                return;
                            }
                            if (Float.valueOf(v_f_t.getText().toString()) > 270) {
                                v_f_t.setError("اطلاعات ورودی نامعتبر است");
                                return;
                            }
                            EditText v_l_r = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lr));


                            EditText v_l_s = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_ls));

                            EditText v_l_t = ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lt));

                        }
                        else
                        {

                        }
                    }
                    String sathe_maghta=((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta)).getSelectedItem().toString();

                    String a_f_r=((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fr)).getText().toString();
                    String a_f_s=((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fs)).getText().toString();
                    String a_f_t=((EditText) dialog_sabteIrad.findViewById(R.id.et_am_ft)).getText().toString();
                    String a_f_n=((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fn)).getText().toString();
                    String v_f_r=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_r)).getText().toString();
                    String v_f_s=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_s)).getText().toString();
                    String v_f_t=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_t)).getText().toString();
                    String v_l_r=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lr)).getText().toString();
                    String v_l_s=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_ls)).getText().toString();
                    String v_l_t=((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lt)).getText().toString();
                    if(v_f_r.length()==0)
                        v_f_r="0";
                    if(v_f_s.length()==0)
                        v_f_s="0";
                    if(v_f_t.length()==0)
                        v_f_t="0";
                    if(v_l_r.length()==0)
                        v_l_r="0";
                    if(v_l_s.length()==0)
                        v_l_s="0";
                    if(v_l_t.length()==0)
                        v_l_t="0";
                    //khat 450
                    //faz 270
                    //jarian 1.5 barabar
                    Feeder feeder=new Feeder(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(),Integer.valueOf(et_code_feeder.getText().toString()),et_name_feeder.getText().toString(),sp_noe_feeder.getSelectedItemPosition()+1,Integer.valueOf( et_tedade_madar.getSelectedItem().toString()),sp_ghdrate_kelid,am_f_r    ,am_f_s,am_f_t,a_f_r,a_f_s,a_f_t,a_f_n,v_f_r,v_f_s,v_f_t,v_l_r,v_l_s,v_l_t,"","");
                    int tedad_madar=(Integer.valueOf(et_tedade_madar.getSelectedItem().toString()));
                    feeder.setNoe_kabl1(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl)).getSelectedItem().toString());
                    feeder.setSathe_maghta1(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta)).getSelectedItem().toString());
                    feeder.setNoe_kabl2("0");
                    feeder.setSathe_maghta2("0");
                    feeder.setNoe_kabl3("0");
                    feeder.setSathe_maghta3("0");
                    feeder.setNoe_kabl4("0");
                    feeder.setSathe_maghta4("0");
                    Date date = new Date();
                    String time = String.format(Locale.ENGLISH, "%1$02d:%2$02d", date.getHours(), date.getMinutes());
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    String  datemiladi= simpleDateFormat.format(date);
                    feeder.setTarikhsaat(datemiladi);
                    feeder.setSaat(time);
                    feeder.setTarikh(new ShamsiCalender().getCurrentShamsidate());
                    if(tedad_madar>=2) {
                        feeder.setNoe_kabl2(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl2)).getSelectedItem().toString());
                        feeder.setSathe_maghta2(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta2)).getSelectedItem().toString());
                    }
                    if(tedad_madar>=3) {
                        feeder.setNoe_kabl3(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl3)).getSelectedItem().toString());
                        feeder.setSathe_maghta3(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta3)).getSelectedItem().toString());
                    }
                    if(tedad_madar>=4) {
                        feeder.setNoe_kabl4(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl4)).getSelectedItem().toString());
                        feeder.setSathe_maghta4(((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta4)).getSelectedItem().toString());
                    }
                    if(noe_sabt==Noe_Sabte_Bar.add_feeder) {
                        feeder.Add(context);
                        if (gridView != null) {
                            List<Feeder> list = new ViewData(context).Get_Feeder_Post(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz());
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
                            //gv_iradetajhiz.setAdapter(dataAdapter);
                            gridView.setAdapter(new BarAdapter(context, list));
                        }
                        dialog_sabteIrad.dismiss();

                    }
                    else if(noe_sabt==Noe_Sabte_Bar.edit_all_feeder)
                    {
                        feeder.Edit(context);
                        if(new ViewData(context).Get_ID_Feeder(feeder.getCode_pt(),feeder.get_Code_feeder()+1)>0)
                        {
                            Toast.makeText(context," اطلاعات خروجی بعدی را ثبت نمایید",Toast.LENGTH_LONG).show();
                            sp_noe_feeder.setSelection(1);
                            et_name_feeder.requestFocus();
                            Group group_a_f_m = dialog_sabteIrad.findViewById(R.id.group_a_f_m);
                            TextView tbaTextView26=dialog_sabteIrad.findViewById(R.id.tbaTextView26);
                            TextView tbaTextView28=dialog_sabteIrad.findViewById(R.id.tbaTextView28);
                            if(sp_noe_feeder.getSelectedItemPosition()==0) {
                                visible_amperazh(false);
                                tbaTextView26.setText("فازها");
                                tbaTextView28.setText("خط");
                            }
                            else {
                                visible_amperazh(true);
                                tbaTextView26.setText("فازانتهای فیدر");
                                tbaTextView28.setText("خط انتهای فیدر");
                            }
                            ((Spinner) dialog_sabteIrad.findViewById(R.id.et_tedade_madar)).setSelection(0);
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fr)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fs)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_ft)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fn)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_r)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_s)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_t)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lr)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_ls)).setText("");
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lt)).setText("");

                            et_code_feeder.setText(String.valueOf(feeder.get_Code_feeder()+1));
                            if(feeder.getCode_feeder()==0)
                                et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak());
                            else
                                et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak()+"-"+String.valueOf(feeder.get_Code_feeder()));
                            et_name_feeder.setText("");
                            Feeder feeder1=new ViewData(context).Get_Feeder_Post(feeder.getCode_pt(),feeder.get_Code_feeder()+1);
                            show_info(feeder1,noe_sabt);

                        }
                        else {
                            dialog_sabteIrad.dismiss();
                            StaticUtilities.is_valid_pt=true;
                            DatabaseHandler databaseHandler= new DatabaseHandler(context);
                            databaseHandler.ExecuteSql("Update tbl_list_pt set valid=1  where code_pt="+ String.valueOf( feeder.getCode_pt()));
                            databaseHandler.ExecuteSql("insert into tbl_deleted values('update   Tbl_jozeiatezamanbandibazdid set vaziat=2   where code_tajhiz="+String.valueOf( feeder.getCode_pt())+" and code_zamanbandi="+ String.valueOf(StaticUtilities.user.getCode_zamanbandi())+" ')");
                            Toast.makeText(context," اطلاعات با موفقیت ثبت شد",Toast.LENGTH_LONG).show();
                        }



                    }
                    else if(noe_sabt==Noe_Sabte_Bar.edit_bar || noe_sabt==Noe_Sabte_Bar.edit_feeder) {
                        feeder.Edit(context);
                        try {
                            if (gridView != null) {
                                List<Feeder> list = new ViewData(context).Get_Feeder_Post(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz());
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
                                //gv_iradetajhiz.setAdapter(dataAdapter);
                                gridView.setAdapter(new BarAdapter(context, list));
                            }
                        }
                        catch (Exception ex)
                        {}

                        Toast.makeText(context," اطلاعات با موفقیت ثبت شد",Toast.LENGTH_LONG).show();
                        dialog_sabteIrad.dismiss();
                    }
                }
            });
            FloatingActionButton fab_cancel=dialog_sabteIrad.findViewById(R.id.fab_cancel);
            fab_cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_sabteIrad.dismiss();
                }
            });
            sp_noe_feeder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Group group_a_f_m=dialog_sabteIrad.findViewById(R.id.group_a_f_m);
                    Group group_noe_feeder=dialog_sabteIrad.findViewById(R.id.group_noe_feeder);

              *//*      if(position>0) {
                        group_a_f_m.setVisibility(View.GONE);
                        group_noe_feeder.setVisibility(View.VISIBLE);
                    }
                    else {
                        group_a_f_m.setVisibility(View.VISIBLE);
                        group_noe_feeder.setVisibility(View.GONE);

                    }*//*
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        if(noe_sabt==Noe_Sabte_Bar.add_feeder)
        {
            sp_noe_feeder.setSelection(1);
        }
        Group group_a_f_m = dialog_sabteIrad.findViewById(R.id.group_a_f_m);
        TextView tbaTextView26=dialog_sabteIrad.findViewById(R.id.tbaTextView26);
        TextView tbaTextView28=dialog_sabteIrad.findViewById(R.id.tbaTextView28);

        if(code_feeder==0) {
            visible_amperazh(false);
            tbaTextView26.setText("فازها");
            tbaTextView28.setText("خط");
        }
        else {
            visible_amperazh(true);
            tbaTextView26.setText("فازانتهای فیدر");
            tbaTextView28.setText("خط انتهای فیدر");
        }
        group_madar2.setVisibility(View.GONE);
        group_madar3.setVisibility(View.GONE);
        group_madar4.setVisibility(View.GONE);
        if(code_feeder==0)
        {
            sp_noe_feeder.setSelection(0);
            EditText et_name_feeder=dialog_sabteIrad.findViewById(R.id.et_name_feeder);
            et_name_feeder.setText("کلید کل");

        }
        else
            sp_noe_feeder.setSelection(1);


        ((EditText) dialog_sabteIrad.findViewById(R.id.et_code_feeder)).setText(String.valueOf(code_feeder));
        EditText et_code_feeder2=(EditText)  dialog_sabteIrad.findViewById(R.id.et_code_feeder2);
        try {
            if(feeder==null)
            {
                et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak() + "-" + String.valueOf(code_feeder));
            }
            else {
                if (feeder.getCode_feeder() == 0)
                    et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak());
                else
                    et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak() + "-" + String.valueOf(feeder.get_Code_feeder()));
            }

        }
        catch (Exception ex)
        {}
        if(feeder==null) {
            Feeder feeder1 = new ViewData(context).Get_Feeder_Post(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(), code_feeder);
            if (feeder1 != null)
                show_info(feeder1, noe_sabt);
        }

        if (StaticUtilities.isConnectingToInternet(context)) {
            OpenWeatherMapHelper helper = new OpenWeatherMapHelper("13c646ec785442961dbd0952f23cc4e8");
            helper.setUnits(Units.METRIC);

            helper.getCurrentWeatherByGeoCoordinates(Double.parseDouble(StaticUtilities.location_x), Double.parseDouble(StaticUtilities.location_y), new CurrentWeatherCallback() {
                @Override
                public void onSuccess(CurrentWeather currentWeather) {

                    try {
                        if (feeder==null || feeder.getDama() == 0) {

                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_ertefa)).setText(String.valueOf (Float.valueOf(StaticUtilities.location_h).longValue()));
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_dama)).setText(String.valueOf(currentWeather.getMain().getTemp()));
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_damaehsasi)).setText(String.valueOf(currentWeather.getMain().getFeelsLike()));
                            ((EditText) dialog_sabteIrad.findViewById(R.id.et_rotobat)).setText(String.valueOf(currentWeather.getMain().getHumidity()));
                        }
                    }
                    catch (Exception ex)
                    {}
                }

                @Override
                public void onFailure(Throwable throwable) {

                }
            });
        }
        if( feeder!=null)
        {
            show_info(feeder,noe_sabt);
        }
        dialog_sabteIrad.setCancelable(false);

        dialog_sabteIrad.show();
    }
    private  void visible_amperazh(boolean visible )
    {
        //"tbaTextView13,tbaTextView14,tbaTextView15,sp_am_f_r,sp_am_f_s,tbaTextView16,tbaTextView17,sp_am_f_t"
        Group group_a_f_m=(Group) dialog_sabteIrad.findViewById(R.id.group_a_f_m);
        if(visible)
        {
            group_a_f_m.setVisibility(View.VISIBLE);

        }
        else
        {
            group_a_f_m.setVisibility(View.GONE);

        }

    }

    private void setSpineerSelection(Spinner spinner,String value)
    {
        for(int i=0;i<spinner.getCount();i++)
        {
            if(spinner.getItemAtPosition(i).toString().equals(value))
            {
                spinner.setSelection(i);
                return;
            }
        }

    }
    private  void show_info(Feeder feeder,Noe_Sabte_Bar noe_sabt)
    {
        try {
            EditText et_code_feeder2=(EditText)  dialog_sabteIrad.findViewById(R.id.et_code_feeder2);
            sp_noe_feeder.setEnabled(false);
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_code_feeder)).setEnabled(false);
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fr)).setText(feeder.getAm_f_r());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fs)).setText(feeder.getAm_f_s());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_ft)).setText(feeder.getAm_f_t());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_am_fn)).setText(feeder.getAm_f_n());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_r)).setText(feeder.getV_f_r());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_s)).setText(feeder.getV_f_s());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_t)).setText(feeder.getV_f_t());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lr)).setText(feeder.getV_l_r());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_ls)).setText(feeder.getV_l_s());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_v_lt)).setText(feeder.getV_l_t());
            if(feeder.getDama()>0) {
                ((EditText) dialog_sabteIrad.findViewById(R.id.et_ertefa)).setText(String.valueOf(feeder.getErtefa()));
                ((EditText) dialog_sabteIrad.findViewById(R.id.et_dama)).setText(String.valueOf(feeder.getDama()));
                ((EditText) dialog_sabteIrad.findViewById(R.id.et_damaehsasi)).setText(String.valueOf(feeder.getDama_ehsasi()));
                ((EditText) dialog_sabteIrad.findViewById(R.id.et_rotobat)).setText(String.valueOf(feeder.getRotobat()));
            }
            ((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_feeder)).setSelection(feeder.getNoe_fider() - 1);
            setSpineerSelection ((Spinner) dialog_sabteIrad.findViewById(R.id.sp_ghdrate_kelid),feeder.getGhodrate_kilid().toString());
            setSpineerSelection ((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_r),feeder.getAm_f_m_r().toString());
            setSpineerSelection ((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_s),feeder.getAm_f_m_s().toString());
            setSpineerSelection ((Spinner) dialog_sabteIrad.findViewById(R.id.sp_am_f_t),feeder.getAm_f_m_t().toString());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta),feeder.getSathe_maghta1());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta2),feeder.getSathe_maghta2());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta3),feeder.getSathe_maghta3());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_sathe_maghta4),feeder.getSathe_maghta4());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl),feeder.getNoe_kabl1());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl2),feeder.getNoe_kabl2());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl3),feeder.getNoe_kabl3());
            setSpineerSelection((Spinner) dialog_sabteIrad.findViewById(R.id.sp_noe_kabl4),feeder.getNoe_kabl4());
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_code_feeder)).setText(String.valueOf(feeder.getCode_feeder()));
            ((Spinner) dialog_sabteIrad.findViewById(R.id.et_tedade_madar)).setSelection(feeder.getTedade_madar()-1);
            int tedad = feeder.getTedade_madar();


            if (tedad >= 4)
                group_madar4.setVisibility(View.VISIBLE);
            if (tedad >= 3)
                group_madar3.setVisibility(View.VISIBLE);
            if (tedad >= 2)
                group_madar2.setVisibility(View.VISIBLE);
            if(feeder.getCode_feeder()==0)
                et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak());
            else
                et_code_feeder2.setText(((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).getPelak()+"-"+String.valueOf(feeder.get_Code_feeder()));
            ((EditText) dialog_sabteIrad.findViewById(R.id.et_name_feeder)).setText(feeder.getName_feeder());
            Group group_bar=dialog_sabteIrad.findViewById(R.id.group_bar);
            Group group_feeder=dialog_sabteIrad.findViewById(R.id.group_feeder);
            Group group_a_f_m=dialog_sabteIrad.findViewById(R.id.group_a_f_m);

            group_bar.setVisibility(View.VISIBLE);
            group_feeder.setVisibility(View.VISIBLE);
            if(noe_sabt==Noe_Sabte_Bar.edit_feeder)
            {
                group_bar.setVisibility(View.GONE);
                group_feeder.setVisibility(View.VISIBLE);
                if(feeder.getCode_feeder()==0)
                    group_a_f_m.setVisibility(View.GONE);
                else
                    group_a_f_m.setVisibility(View.VISIBLE);

            }
            else if(noe_sabt==Noe_Sabte_Bar.edit_bar)
            {
                group_bar.setVisibility(View.VISIBLE);
                group_feeder.setVisibility(View.GONE);
                group_a_f_m.setVisibility(View.GONE);
            }
        }
        catch (Exception ex)
        {}
    }*/
}
