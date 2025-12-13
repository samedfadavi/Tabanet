package com.tba.pm;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.Toast;

import com.unnamed.b.atv.model.TreeNode;
import com.unnamed.b.atv.view.AndroidTreeView;

import java.util.Date;
import java.util.List;


/**
 * Created by This on 01/04/2016.
 */
public class CheckListFragment extends Fragment {
    public IradeTajhiz iradeTajhiz=null;
    static   View view;
    int code_bazdid =-1;
    int code_list=-1;
    int code_zirgoroh=-1;
    int code_irad=-1;
    int code_rizirad=-1;
    int code_ellateirad=-1;
    boolean bazdide_sakhteman=false;
    private static final int CAMERA_REQUEST = 0;
    public   List<TajhizeBazdid> tajhizeBazdidList;
    int olaviat1=-1,olaviat2=-1,olaviat3=-1;
    Dialog dialog_sabteIrad;
    Dialog dialog_adameservice;
    Dialog dialog_iradateportekrar;
    private  void show_iradateportekrar(String order)
    {
        if(dialog_iradateportekrar==null) {
            dialog_iradateportekrar = new Dialog(this.getActivity());
            dialog_iradateportekrar.setTitle("ثبت ایراد بر اساس ایرادهای از پیش ثبت شده");
            dialog_iradateportekrar.setContentView(R.layout.fragment_iradeporttekrar_bazdid);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
            lp.copyFrom(dialog_iradateportekrar.getWindow().getAttributes());
            lp.width = WindowManager.LayoutParams.FILL_PARENT;
            lp.height = WindowManager.LayoutParams.MATCH_PARENT;

            dialog_iradateportekrar.getWindow().setAttributes(lp);
            if (Build.VERSION.SDK_INT >= 17)
                dialog_iradateportekrar.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        final GridView gv_iradateportekrar=(GridView)dialog_iradateportekrar.findViewById(R.id.gv_iradeportekrar);
        //gv_iradateportekrar.setEmptyView(view.findViewById(R.id.emptyIradeTajhiz));
        List<IradePortekrar> list=new ViewData(this.getActivity().getApplicationContext()).List_Iradateportekrar(order,StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
        //gv_iradetajhiz.setAdapter(dataAdapter);
        StaticUtilities.position=-1;
        gv_iradateportekrar.setAdapter(new IradatePortekrarAdapter(this.getActivity(), list,dialog_iradateportekrar));


        dialog_iradateportekrar.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
                if(StaticUtilities.position!=-1) {
                    prepare_Dialog(list.get(StaticUtilities.position));
                    dialog_sabteIrad.show();
                }
                else
                bind_iradate_sabtshode();
            }
        });
        dialog_iradateportekrar.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                bind_iradate_sabtshode();
            }
        });
        dialog_iradateportekrar.show();

    }

    private void prepare_Dialog(final Boolean Add) {


        if(dialog_sabteIrad==null) {
            dialog_sabteIrad = new Dialog(this.getActivity());
            dialog_sabteIrad.setContentView(R.layout.fragment_sabteirad_bazdid);
            if (Build.VERSION.SDK_INT >= 17)
                dialog_sabteIrad.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            Set_Ellateirad(dialog_sabteIrad);


            final Spinner sp_zirgoroh=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            List<ZirGoroh> list_zirgoroh=null;
            if(bazdide_sakhteman)
                list_zirgoroh=new ViewData(this.getActivity().getApplicationContext()).List_ZirGoroh(8);
            else
                list_zirgoroh=new ViewData(this.getActivity().getApplicationContext()).List_ZirGoroh(StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());
            ArrayAdapter<ZirGoroh> zirgorohdataAdapter = new ArrayAdapter<ZirGoroh>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list_zirgoroh);
            zirgorohdataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_zirgoroh.setAdapter(zirgorohdataAdapter);
            //sp_zirgoroh.setId(code_zirgoroh);
            sp_zirgoroh.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    code_zirgoroh= ((ZirGoroh)  sp_zirgoroh.getSelectedItem()).get_code_Zirgoroh();
                    final Spinner sp_irad=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_irad);
                    List<Irad> list_irad=new ViewData(view.getContext()).List_Irad(code_zirgoroh);
                    ArrayAdapter<Irad> iraddataAdapter = new ArrayAdapter<Irad>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list_irad);
                    iraddataAdapter.setDropDownViewResource(R.layout.spinner_item);
                    sp_irad.setAdapter(iraddataAdapter);
                    sp_irad.setSelection(0);
                    for (int i = 0; i < sp_irad.getCount(); i++) {
                        Irad irad = (Irad) sp_irad.getItemAtPosition(i);
                        if (irad.get_code_Irad() == code_irad) {
                            sp_irad.setSelection(i);
                        }

                    }
                    sp_irad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
                        {

                            code_irad = ((Irad) sp_irad.getSelectedItem()).get_code_Irad();
                            final Spinner sp_rizirad=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_rizirad);
                            List<RizIrad> list_rizirad=new ViewData(view.getContext()).List_RizIrad(code_irad);
                            if(list_rizirad.size()>0) {
                                ArrayAdapter<RizIrad> rizIradArrayAdapter = new ArrayAdapter<RizIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_rizirad);
                                rizIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                sp_rizirad.setAdapter(rizIradArrayAdapter);
                                sp_rizirad.setSelection(0);

                                for (int i = 0; i < sp_rizirad.getCount(); i++) {
                                    RizIrad irad = (RizIrad) sp_rizirad.getItemAtPosition(i);
                                    if (irad.getCode_rizirad() == code_rizirad) {
                                        sp_rizirad.setSelection(i);
                                    }

                                }
                                sp_rizirad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                        code_rizirad = ((RizIrad) sp_rizirad.getSelectedItem()).getCode_rizirad();
                                        final Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
                                        List<EllateIrad> list_ellateirad=new ViewData(view.getContext()).List_EllateIrad(code_rizirad,0);

                                        ArrayAdapter<EllateIrad>  ellateIradArrayAdapter = new ArrayAdapter<EllateIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_ellateirad);
                                        ellateIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                        sp_ellat.setAdapter(ellateIradArrayAdapter);
                                        sp_ellat.setSelection(0);
                                        for (int i = 0; i < sp_ellat.getCount(); i++) {
                                            EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                                            if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                                                sp_ellat.setSelection(i);
                                            }

                                        }
                                        sp_ellat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                            @Override
                                            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                                code_ellateirad = ((EllateIrad) sp_ellat.getSelectedItem()).get_code_ellateirad();


                                            }

                                            @Override
                                            public void onNothingSelected(AdapterView<?> parent) {

                                            }
                                        });

                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> parent) {

                                    }
                                });
                            }
                            else
                            {
                                final TableRow tr_rizirad = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_rizirad);
                                tr_rizirad.setVisibility(View.GONE);
                                final Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
                                List<EllateIrad> list_ellateirad=new ViewData(view.getContext()).List_EllateIrad(code_irad,1);

                                ArrayAdapter<EllateIrad>  ellateIradArrayAdapter = new ArrayAdapter<EllateIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_ellateirad);
                                ellateIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                sp_ellat.setAdapter(ellateIradArrayAdapter);
                                sp_ellat.setSelection(0);
                                for (int i = 0; i < sp_ellat.getCount(); i++) {
                                    EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                                    if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                                        sp_ellat.setSelection(i);
                                    }

                                }
                                sp_ellat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                        code_ellateirad = ((EllateIrad) sp_ellat.getSelectedItem()).get_code_ellateirad();


                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> parent) {

                                    }
                                });
                            }

                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            Spinner sp_nahvetashkhis=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_nahvetashkhis);
           /* List<NahveTashkhis> list=new ViewData(this.getActivity().getApplicationContext()).List_NahveTashkhis();
            ArrayAdapter<NahveTashkhis> dataAdapter = new ArrayAdapter<NahveTashkhis>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list);
            dataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_nahvetashkhis.setAdapter(dataAdapter);*/
        }

        try {
            Spinner sp_zirgoroh = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            for (int i = 0; i < sp_zirgoroh.getCount(); i++) {
                ZirGoroh zg = (ZirGoroh) sp_zirgoroh.getItemAtPosition(i);
                if (zg.get_code_Zirgoroh() == code_zirgoroh) {
                    sp_zirgoroh.setSelection(i);
                }

            }
            Spinner sp_irad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_irad);
            for (int i = 0; i < sp_irad.getCount(); i++) {
                Irad irad = (Irad) sp_irad.getItemAtPosition(i);
                if (irad.get_code_Irad() == code_irad) {
                    sp_irad.setSelection(i);
                }

            }
            Spinner sp_rizirad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_rizirad);
            for (int i = 0; i < sp_rizirad.getCount(); i++) {
                RizIrad irad = (RizIrad) sp_rizirad.getItemAtPosition(i);
                if (irad.getCode_rizirad() == code_rizirad) {
                    sp_rizirad.setSelection(i);
                }

            }
            Spinner sp_ellat = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_ellat);
            for (int i = 0; i < sp_ellat.getCount(); i++) {
                EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                    sp_ellat.setSelection(i);
                }

            }
        }
        catch (Exception ex)
        {

        }
        ImageButton im_sabteirad = (ImageButton) dialog_sabteIrad.findViewById(R.id.im_sabteirad);
        final Spinner spinner1 = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_olaviat1);
        final Spinner sp_olaviat = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_olaviat);
        final TableRow tr_olaviat1 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat1);
        final TableRow tr_olaviat2 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat2);
        final TableRow tr_olaviat3 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat3);
        final CheckBox cbkhamoshi = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkhamoshi);
        final CheckBox cbtermo = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbtermo);
        final CheckBox cbkanonekhatar = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkanonekhatar);
        final CheckBox cbkhategarm = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkhategarm);
        //final EditText etaddress=  (EditText) dialog_sabteIrad.findViewById(R.id.tvadress_payeh);
        final EditText ettedad= (EditText) dialog_sabteIrad.findViewById(R.id.tvtedad_irad);
        final EditText ettozihat= (EditText) dialog_sabteIrad.findViewById(R.id.tvtozihat);
        if(Add) {

            dialog_sabteIrad.setTitle("ثبت ایراد مشاهده شده");
            Spinner sp_zirgoroh=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            sp_zirgoroh.setEnabled(true);
            Spinner sp_irad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_irad);
            sp_irad.setEnabled(true);

            Spinner sp_rizirad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_rizirad);
            sp_rizirad.setEnabled(true);
            Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
            sp_ellat.setEnabled(true);
        }
        else {
            code_irad=StaticUtilities.iradeTajhiz.get_code_Irad();
            Irad irad=new Irad(code_irad,"",0);
            irad.setCode_zirgoroh(getContext());
            code_zirgoroh= irad.get_code_Zirgoroh(getContext());
            code_rizirad = StaticUtilities.iradeTajhiz.getCode_rizirad();
            code_ellateirad = StaticUtilities.iradeTajhiz.getCode_ellate_irad();

            final Spinner sp_zirgoroh=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            sp_zirgoroh.setSelection(0);
            for (int i = 0; i < sp_zirgoroh.getCount(); i++) {
                ZirGoroh zirGoroh = (ZirGoroh) sp_zirgoroh.getItemAtPosition(i);
                if (zirGoroh.get_code_Zirgoroh() == code_zirgoroh) {
                    sp_zirgoroh.setSelection(i);
                }

            }
            sp_zirgoroh.setEnabled(false);
            Spinner sp_irad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_irad);

            sp_irad.setEnabled(false);

            Spinner sp_rizirad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_rizirad);
            sp_rizirad.setEnabled(false);
            Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
            sp_ellat.setEnabled(false);
            dialog_sabteIrad.setTitle("ویرایش");
            tr_olaviat1.setVisibility(View.GONE);
            tr_olaviat2.setVisibility(View.GONE);
            tr_olaviat3.setVisibility(View.GONE);
            if (StaticUtilities.iradeTajhiz.getTermo() == 1)
                cbtermo.setChecked(true);
            else
                cbtermo.setChecked(false);
            if (StaticUtilities.iradeTajhiz.getKhamoshi() == 1)
                cbkhamoshi.setChecked(true);
            else
                cbkhamoshi.setChecked(false);

            if (StaticUtilities.iradeTajhiz.getKhategarm() == 1)
                cbkhategarm.setChecked(true);
            else
                cbkhategarm.setChecked(false);
            if (StaticUtilities.iradeTajhiz.getKanonekhatar() == 1)
                cbkanonekhatar.setChecked(true);
            else
                cbkanonekhatar.setChecked(false);
            ettedad.setText(String.valueOf(StaticUtilities.iradeTajhiz.getTedad()));
            ettozihat.setText(StaticUtilities.iradeTajhiz.getTozihat());
            sp_olaviat.setSelection((iradeTajhiz.getOlaviat()-1));
            //  etaddress.setText(StaticUtilities.iradeTajhiz.getName_payeh());

        }


        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid()==0)
                    {
                        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                        builder.setTitle(R.string.app_name);
                        builder.setIcon(R.mipmap.ic_launcher);
                        builder.setMessage("برای ثبت ایراد ابتدا تجهیز را به برنامه بازدید اضافه کنید.")
                                .setCancelable(false)
                                .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                })
                        ;
                        AlertDialog alert = builder.create();
                        alert.show();

                    }
else {

                        int khamoshi = 0;
                        if (cbkhamoshi.isChecked())
                            khamoshi = 1;

                        int termo = 0;
                        if (cbtermo.isChecked())
                            termo = 1;
                        int kanonekhatar = 0;
                        if (cbkanonekhatar.isChecked())
                            kanonekhatar = 1;
                        int khategarm = 0;
                        if (cbkhategarm.isChecked())
                            khategarm = 1;
                        //    String address =etaddress.getText().toString();
                        int tedad = Integer.valueOf(ettedad.getText().toString());
                        String tozihat = ettozihat.getText().toString();
                        if (Add) {

                            if (spinner1.getSelectedItemPosition() == 0) {
                                Toast.makeText(dialog_sabteIrad.getContext(), "علت اول نمی نواند نامشخص باشد.", Toast.LENGTH_LONG).show();
                                return;
                            }
                            int no = StaticUtilities.Tabdile_NoeTajhiz(StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());


                            Date date = new Date();
                            String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
                            int nahve_tashkhis=0;
                            try {
                                Spinner sp_nahvetashkhis = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_nahvetashkhis);
                                 nahve_tashkhis = sp_nahvetashkhis.getSelectedItemPosition();
                            }
                            catch (Exception ex)
                            {}
                            if(code_bazdid==0)
                                code_bazdid= StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid();
                            IradeTajhiz iradeTajhiz = new IradeTajhiz(code_bazdid, code_irad, code_rizirad, "", 0, code_ellateirad, khamoshi, termo, new ShamsiCalender().getCurrentShamsidate(), time, no, tedad, "", "9525", StaticUtilities.location_x, StaticUtilities.location_y, tozihat, StaticUtilities.tajhizeBazdidList.get(0).getCode_gis(), 1, nahve_tashkhis, StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(), 0, 0, Integer.parseInt(sp_olaviat.getSelectedItem().toString()), 0,khategarm,kanonekhatar,0);
                            // insert_all_payeh(iradeTajhiz);
                            // for (int ii = 0; ii < 1000; ii++)
                            {
                                //new ViewData(v.getContext()).copyFile();
                                if(iradeTajhiz.Check_Exists(v.getContext()))
                                {
                                    Toast.makeText(v.getContext(), "این ایراد قبلا   ثبت شد", Toast.LENGTH_LONG).show();
                                }
                                else {
                                    if (iradeTajhiz.Add(v.getContext()) == true) {
                                        getActivity().setResult(2);
                                        //if (StaticUtilities.tajhizeBazdidList.get(0).getVaziat() != "بازدید شده")
                                        StaticUtilities.tajhizeBazdidList.get(0).BazdidShode(v.getContext());
                                        OlaviateIrad o1 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat1, 1, "", iradeTajhiz.get_code_Iradetajhiz());
                                        OlaviateIrad o2 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat2, 2, "", iradeTajhiz.get_code_Iradetajhiz());
                                        OlaviateIrad o3 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat3, 3, "", iradeTajhiz.get_code_Iradetajhiz());
                                        try {
                                            o1.Add(v.getContext());
                                            o2.Add(v.getContext());
                                            o3.Add(v.getContext());
                                            iradeTajhiz.Sabte_Amar(olaviat1, olaviat2, olaviat3, v.getContext());


                                        } catch (Exception ex) {
                                            Toast.makeText(v.getContext(), "ثبت با خطا مواجه شد", Toast.LENGTH_LONG).show();

                                        }

                                        //Toast.makeText(v.getContext(), "اطلاعات با موفقیت ثبت شد", Toast.LENGTH_LONG).show();

                                        //dialog_sabteIrad.cancel();


                                        try {
                                            //BazdidActivity bazdidActivity = ((BazdidActivity) ((ContextThemeWrapper) dialog_sabteIrad.getContext()).getBaseContext());
                                            //bazdidActivity.mViewPager.setCurrentItem(1);

                                        } catch (Exception ex) {
                                            int i = 0;
                                        }
                                    }
                                }

                            }
                            bind_iradate_sabtshode();
                            StaticUtilities.iradeTajhiz = iradeTajhiz;
                            Toast.makeText(v.getContext(), "اطلاعات با موفقیت ثبت شد", Toast.LENGTH_LONG).show();
                        } else//edit
                        {
                            StaticUtilities.iradeTajhiz.setKhamoshi(khamoshi);
                            StaticUtilities.iradeTajhiz.setTermo(termo);
                            StaticUtilities.iradeTajhiz.setKanonekhatar(kanonekhatar);
                            StaticUtilities.iradeTajhiz.setKhategarm(khategarm);
                            StaticUtilities.iradeTajhiz.setTedad(tedad);
                            StaticUtilities.iradeTajhiz.setOlaviat(sp_olaviat.getSelectedItemPosition()+1);
                            StaticUtilities.iradeTajhiz.setTozihat(ettozihat.getText().toString());
                            //StaticUtilities.iradeTajhiz.setName_payeh(address);
                            if (StaticUtilities.iradeTajhiz.Edit(v.getContext()) < 0)
                                Toast.makeText(dialog_sabteIrad.getContext(), "ویرایش اطلاعات با خطا مواجه شد.", Toast.LENGTH_LONG).show();
                            //dialog_sabteIrad.cancel();
                            Toast.makeText(v.getContext(), "اطلاعات با موفقیت ثبت شد", Toast.LENGTH_LONG).show();

                        }
                    }
                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });

        ImageButton im_cancel = (ImageButton) dialog_sabteIrad.findViewById(R.id.im_cancel);
        im_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog_sabteIrad.cancel();
            }
        });

    }
    private void prepare_Dialog(IradePortekrar iradeTajhiz) {


        if(dialog_sabteIrad==null) {
            dialog_sabteIrad = new Dialog(this.getActivity());
            dialog_sabteIrad.setContentView(R.layout.fragment_sabteirad_bazdid);
            if (Build.VERSION.SDK_INT >= 17)
                dialog_sabteIrad.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            Set_Ellateirad(dialog_sabteIrad);


            final Spinner sp_zirgoroh=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            List<ZirGoroh> list_zirgoroh=null;
            if(bazdide_sakhteman)
                list_zirgoroh=new ViewData(this.getActivity().getApplicationContext()).List_ZirGoroh(8);
            else
                list_zirgoroh=new ViewData(this.getActivity().getApplicationContext()).List_ZirGoroh(StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());
            ArrayAdapter<ZirGoroh> zirgorohdataAdapter = new ArrayAdapter<ZirGoroh>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list_zirgoroh);
            zirgorohdataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_zirgoroh.setAdapter(zirgorohdataAdapter);
            //sp_zirgoroh.setId(code_zirgoroh);
            sp_zirgoroh.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    code_zirgoroh= ((ZirGoroh)  sp_zirgoroh.getSelectedItem()).get_code_Zirgoroh();
                    final Spinner sp_irad=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_irad);
                    List<Irad> list_irad=new ViewData(view.getContext()).List_Irad(code_zirgoroh);
                    ArrayAdapter<Irad> iraddataAdapter = new ArrayAdapter<Irad>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list_irad);
                    iraddataAdapter.setDropDownViewResource(R.layout.spinner_item);
                    sp_irad.setAdapter(iraddataAdapter);
                    sp_irad.setSelection(0);
                    for (int i = 0; i < sp_irad.getCount(); i++) {
                        Irad irad = (Irad) sp_irad.getItemAtPosition(i);
                        if (irad.get_code_Irad() == code_irad) {
                            sp_irad.setSelection(i);
                        }

                    }
                    sp_irad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
                        {

                            code_irad = ((Irad) sp_irad.getSelectedItem()).get_code_Irad();
                            final Spinner sp_rizirad=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_rizirad);
                            List<RizIrad> list_rizirad=new ViewData(view.getContext()).List_RizIrad(code_irad);
                            if(list_rizirad.size()>0) {
                                ArrayAdapter<RizIrad> rizIradArrayAdapter = new ArrayAdapter<RizIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_rizirad);
                                rizIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                sp_rizirad.setAdapter(rizIradArrayAdapter);
                                sp_rizirad.setSelection(0);

                                for (int i = 0; i < sp_rizirad.getCount(); i++) {
                                    RizIrad irad = (RizIrad) sp_rizirad.getItemAtPosition(i);
                                    if (irad.getCode_rizirad() == code_rizirad) {
                                        sp_rizirad.setSelection(i);
                                    }

                                }
                                sp_rizirad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                        code_rizirad = ((RizIrad) sp_rizirad.getSelectedItem()).getCode_rizirad();
                                        final Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
                                        List<EllateIrad> list_ellateirad=new ViewData(view.getContext()).List_EllateIrad(code_rizirad,0);

                                        ArrayAdapter<EllateIrad>  ellateIradArrayAdapter = new ArrayAdapter<EllateIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_ellateirad);
                                        ellateIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                        sp_ellat.setAdapter(ellateIradArrayAdapter);
                                        sp_ellat.setSelection(0);
                                        for (int i = 0; i < sp_ellat.getCount(); i++) {
                                            EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                                            if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                                                sp_ellat.setSelection(i);
                                            }

                                        }
                                        sp_ellat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                            @Override
                                            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                                code_ellateirad = ((EllateIrad) sp_ellat.getSelectedItem()).get_code_ellateirad();


                                            }

                                            @Override
                                            public void onNothingSelected(AdapterView<?> parent) {

                                            }
                                        });

                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> parent) {

                                    }
                                });
                            }
                            else
                            {
                                final TableRow tr_rizirad = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_rizirad);
                                tr_rizirad.setVisibility(View.GONE);
                                final Spinner sp_ellat=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_ellat);
                                List<EllateIrad> list_ellateirad=new ViewData(view.getContext()).List_EllateIrad(code_irad,1);

                                ArrayAdapter<EllateIrad>  ellateIradArrayAdapter = new ArrayAdapter<EllateIrad>(dialog_sabteIrad.getContext(), R.layout.spinner_item, list_ellateirad);
                                ellateIradArrayAdapter.setDropDownViewResource(R.layout.spinner_item);
                                sp_ellat.setAdapter(ellateIradArrayAdapter);
                                sp_ellat.setSelection(0);
                                for (int i = 0; i < sp_ellat.getCount(); i++) {
                                    EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                                    if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                                        sp_ellat.setSelection(i);
                                    }

                                }
                                sp_ellat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                        code_ellateirad = ((EllateIrad) sp_ellat.getSelectedItem()).get_code_ellateirad();


                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> parent) {

                                    }
                                });
                            }

                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            Spinner sp_nahvetashkhis=(Spinner)dialog_sabteIrad.findViewById(R.id.sp_nahvetashkhis);
           /* List<NahveTashkhis> list=new ViewData(this.getActivity().getApplicationContext()).List_NahveTashkhis();
            ArrayAdapter<NahveTashkhis> dataAdapter = new ArrayAdapter<NahveTashkhis>(dialog_sabteIrad.getContext(),R.layout.spinner_item, list);
            dataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_nahvetashkhis.setAdapter(dataAdapter);*/
        }
 Irad irad1=new Irad(iradeTajhiz.get_code_Irad(),"",0);
       code_zirgoroh= irad1.get_code_Zirgoroh(getContext());
       code_irad=iradeTajhiz.get_code_Irad();
       code_rizirad=iradeTajhiz.getCode_rizirad();
        try {
            Spinner sp_zirgoroh = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_zirgoroh);
            for (int i = 0; i < sp_zirgoroh.getCount(); i++) {
                ZirGoroh zg = (ZirGoroh) sp_zirgoroh.getItemAtPosition(i);
                if (zg.get_code_Zirgoroh() == code_zirgoroh) {
                    sp_zirgoroh.setSelection(i);
                }

            }
            Spinner sp_irad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_irad);
            for (int i = 0; i < sp_irad.getCount(); i++) {
                Irad irad = (Irad) sp_irad.getItemAtPosition(i);
                if (irad.get_code_Irad() == code_irad) {
                    sp_irad.setSelection(i);
                }

            }
            Spinner sp_rizirad = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_rizirad);
            for (int i = 0; i < sp_rizirad.getCount(); i++) {
                RizIrad irad = (RizIrad) sp_rizirad.getItemAtPosition(i);
                if (irad.getCode_rizirad() == code_rizirad) {
                    sp_rizirad.setSelection(i);
                }

            }
            Spinner sp_ellat = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_ellat);
            for (int i = 0; i < sp_ellat.getCount(); i++) {
                EllateIrad ellateIrad = (EllateIrad) sp_ellat.getItemAtPosition(i);
                if (ellateIrad.get_code_ellateirad() == code_ellateirad) {
                    sp_ellat.setSelection(i);
                }

            }
            Spinner sp_olaviat1 = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_olaviat1);
            for (int i = 0; i < sp_olaviat1.getCount(); i++) {
                Olaviat olaviat = (Olaviat) sp_olaviat1.getItemAtPosition(i);
                if (iradeTajhiz.getOlaviat1() == olaviat.get_code_Olaviat()) {
                    sp_olaviat1.setSelection(i);
                }

            }
        }
        catch (Exception ex)
        {

        }
        ImageButton im_sabteirad = (ImageButton) dialog_sabteIrad.findViewById(R.id.im_sabteirad);
        final Spinner spinner1 = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_olaviat1);
        final Spinner sp_olaviat = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_olaviat);
        final TableRow tr_olaviat1 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat1);
        final TableRow tr_olaviat2 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat2);
        final TableRow tr_olaviat3 = (TableRow) dialog_sabteIrad.findViewById(R.id.tr_olaviat3);
        final CheckBox cbkhamoshi = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkhamoshi);
        final CheckBox cbtermo = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbtermo);
        final CheckBox cbkhategarm = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkhategarm);
        final CheckBox cbkanonekhatar = (CheckBox) dialog_sabteIrad.findViewById(R.id.cbkanonekhatar);
        //final EditText etaddress=  (EditText) dialog_sabteIrad.findViewById(R.id.tvadress_payeh);
        final EditText ettedad= (EditText) dialog_sabteIrad.findViewById(R.id.tvtedad_irad);
        final EditText ettozihat= (EditText) dialog_sabteIrad.findViewById(R.id.tvtozihat);

            dialog_sabteIrad.setTitle("ثبت ایراد مشاهده شده");



            if (iradeTajhiz.getTermo() == 1)
                cbtermo.setChecked(true);
            else
                cbtermo.setChecked(false);
            if (iradeTajhiz.getKhamoshi() == 1)
                cbkhamoshi.setChecked(true);
            else
                cbkhamoshi.setChecked(false);
            ettedad.setText(String.valueOf(iradeTajhiz.getTedad()));

            sp_olaviat.setSelection((iradeTajhiz.getOlaviat()-1));
            //  etaddress.setText(StaticUtilities.iradeTajhiz.getName_payeh());




        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid()==0)
                    {
                        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                        builder.setTitle(R.string.app_name);
                        builder.setIcon(R.mipmap.ic_launcher);
                        builder.setMessage("برای ثبت ایراد ابتدا تجهیز را به برنامه بازدید اضافه کنید.")
                                .setCancelable(false)
                                .setPositiveButton("متوجه شدم", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                })
                        ;
                        AlertDialog alert = builder.create();
                        alert.show();

                    }
                    else {

                        int khamoshi = 0;
                        if (cbkhamoshi.isChecked())
                            khamoshi = 1;

                        int termo = 0;
                        if (cbtermo.isChecked())
                            termo = 1;
                        int kanonekhatar = 0;
                        if (cbkanonekhatar.isChecked())
                            kanonekhatar = 1;
                        int khategarm = 0;
                        if (cbkhategarm.isChecked())
                            khategarm = 1;
                        //    String address =etaddress.getText().toString();
                        int tedad = Integer.valueOf(ettedad.getText().toString());
                        String tozihat = ettozihat.getText().toString();
                        {

                            if (spinner1.getSelectedItemPosition() == 0) {
                                Toast.makeText(dialog_sabteIrad.getContext(), "علت اول نمی نواند نامشخص باشد.", Toast.LENGTH_LONG).show();
                                return;
                            }
                            int no = StaticUtilities.Tabdile_NoeTajhiz(StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());


                            Date date = new Date();
                            String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
                            int nahve_tashkhis=0;
                            try {
                                Spinner sp_nahvetashkhis = (Spinner) dialog_sabteIrad.findViewById(R.id.sp_nahvetashkhis);
                                nahve_tashkhis = sp_nahvetashkhis.getSelectedItemPosition();
                            }
                            catch (Exception ex)
                            {}
                            if(code_bazdid==0)
                                code_bazdid= StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid();
                            IradeTajhiz iradeTajhiz = new IradeTajhiz(code_bazdid, code_irad, code_rizirad, "", 0, code_ellateirad, khamoshi, termo, new ShamsiCalender().getCurrentShamsidate(), time, no, tedad, "", "9525", StaticUtilities.location_x, StaticUtilities.location_y, tozihat, StaticUtilities.tajhizeBazdidList.get(0).getCode_gis(), 1, nahve_tashkhis, StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(), 0, 0, Integer.parseInt(sp_olaviat.getSelectedItem().toString()), 0,khategarm,kanonekhatar,0);
                            // insert_all_payeh(iradeTajhiz);
                            // for (int ii = 0; ii < 1000; ii++)
                            {
                                //new ViewData(v.getContext()).copyFile();
                                if(iradeTajhiz.Check_Exists(v.getContext()))
                                {
                                    Toast.makeText(v.getContext(), "این ایراد قبلا   ثبت شد", Toast.LENGTH_LONG).show();
                                }
                                else {
                                    if (iradeTajhiz.Add(v.getContext()) == true) {
                                        getActivity().setResult(2);
                                        //if (StaticUtilities.tajhizeBazdidList.get(0).getVaziat() != "بازدید شده")
                                        StaticUtilities.tajhizeBazdidList.get(0).BazdidShode(v.getContext());
                                        OlaviateIrad o1 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat1, 1, "", iradeTajhiz.get_code_Iradetajhiz());
                                        OlaviateIrad o2 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat2, 2, "", iradeTajhiz.get_code_Iradetajhiz());
                                        OlaviateIrad o3 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat3, 3, "", iradeTajhiz.get_code_Iradetajhiz());
                                        try {
                                            o1.Add(v.getContext());
                                            o2.Add(v.getContext());
                                            o3.Add(v.getContext());
                                            iradeTajhiz.Sabte_Amar(olaviat1, olaviat2, olaviat3, v.getContext());


                                        } catch (Exception ex) {
                                            Toast.makeText(v.getContext(), "ثبت با خطا مواجه شد", Toast.LENGTH_LONG).show();

                                        }

                                        //Toast.makeText(v.getContext(), "اطلاعات با موفقیت ثبت شد", Toast.LENGTH_LONG).show();

                                        //dialog_sabteIrad.cancel();


                                        try {
                                            //BazdidActivity bazdidActivity = ((BazdidActivity) ((ContextThemeWrapper) dialog_sabteIrad.getContext()).getBaseContext());
                                            //bazdidActivity.mViewPager.setCurrentItem(1);

                                        } catch (Exception ex) {
                                            int i = 0;
                                        }
                                    }
                                }

                            }
                            bind_iradate_sabtshode();
                            StaticUtilities.iradeTajhiz = iradeTajhiz;
                            Toast.makeText(v.getContext(), "اطلاعات با موفقیت ثبت شد", Toast.LENGTH_LONG).show();
                        }


                            //StaticUtilities.iradeTajhiz.setName_payeh(address);



                    }
                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });

        ImageButton im_cancel = (ImageButton) dialog_sabteIrad.findViewById(R.id.im_cancel);
        im_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog_sabteIrad.cancel();
            }
        });

    }

    private void show_Dialog_Adame_AnjameService() {


        if(dialog_adameservice==null) {
            dialog_adameservice = new Dialog(this.getActivity());
            try {
                dialog_adameservice.setContentView(R.layout.fragment_ellate_adameservice_bazdid);
            }
            catch(Exception ex){
                int z=0;
            }
            if (Build.VERSION.SDK_INT >= 17)
                dialog_adameservice.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            Spinner sp_ellateadameservice=(Spinner)dialog_adameservice.findViewById(R.id.sp_ellateadameservice);
            List<EllateAdameService> list=new ViewData(this.getActivity().getApplicationContext()).List_EllateAdameService();
            ArrayAdapter<EllateAdameService> dataAdapter = new ArrayAdapter<EllateAdameService>(dialog_adameservice.getContext(),R.layout.spinner_item, list);
            dataAdapter.setDropDownViewResource(R.layout.spinner_item);
            sp_ellateadameservice.setAdapter(dataAdapter);
        }


        ImageButton im_sabteirad = (ImageButton) dialog_adameservice.findViewById(R.id.im_sabteirad);
        final Spinner sp_ellateadameservice = (Spinner) dialog_adameservice.findViewById(R.id.sp_ellateadameservice);



        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    {


                        int ellate_adame_service=((EllateAdameService) sp_ellateadameservice.getSelectedItem()).get_code_EllateAdmaeService();

                        int cnt_select=0;
                        int cnt_tamir=0;
                        GridView gv_iradetajhiz=(GridView) view.findViewById(R.id.gv_iradetajhiz);
                        for(int i=0;i<gv_iradetajhiz.getCount();i++) {
                            IradeTajhiz iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(i);
                            CheckBox checkBox = (CheckBox) gv_iradetajhiz.getChildAt(i).findViewById(R.id.cb_select);

                            if (checkBox.isChecked()) {
                                cnt_select++;
                                if (iradeTajhiz.Adame_Anjame_Tamir(getActivity().getApplicationContext(),ellate_adame_service)) {
                                    cnt_tamir++;
                                }
                            }
                        }
                        if(cnt_select==0)
                            Toast.makeText(getActivity().getApplicationContext(),"ایرادی را انتحاب نکردید",Toast.LENGTH_LONG).show();

                        else if(cnt_tamir!=0) {
                            Toast.makeText(getActivity().getApplicationContext(), "تعداد " + String.valueOf(cnt_tamir) + " آیتم اصلاح شد. ", Toast.LENGTH_LONG).show();
                            bind_iradate_sabtshode();
                        }
                        else
                            Toast.makeText(getActivity().getApplicationContext(),"هیچ تغییری انجام نشد",Toast.LENGTH_LONG).show();
                    } //edit

                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void Set_Ellateirad(Dialog dialog)
    {

        final Spinner spinner1=(Spinner) dialog. findViewById(R.id.sp_olaviat1);
        final Spinner spinner2=(Spinner) dialog. findViewById(R.id.sp_olaviat2);
        final Spinner spinner3=(Spinner) dialog. findViewById(R.id.sp_olaviat3);
        List<Olaviat> list=new ViewData(this.getActivity().getApplicationContext()).List_Olaviat();
        ArrayAdapter<Olaviat> dataAdapter = new ArrayAdapter<Olaviat>(this.getActivity(),R.layout.spinner_item, list);
        dataAdapter.setDropDownViewResource(R.layout.spinner_item);

        spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id){
                olaviat1= ((Olaviat)  spinner1.getSelectedItem()).get_code_Olaviat();


            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id){
                olaviat2= ((Olaviat)  spinner1.getSelectedItem()).get_code_Olaviat();


            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id){
                olaviat3= ((Olaviat)  spinner1.getSelectedItem()).get_code_Olaviat();


            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        try {
            spinner1.setAdapter(dataAdapter);
            spinner1.setSelection(0);
            spinner2.setAdapter(dataAdapter);
            spinner2.setSelection(0);
            spinner3.setAdapter(dataAdapter);
            spinner3.setSelection(0);

        }
        catch (RuntimeException ex)
        {

        }

    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
    private void bind_treeviewchekclist()
    {
        final ViewData viewData=new ViewData(getActivity().getApplicationContext());

        final Dialog dialog=new Dialog(getActivity());

        TreeNode root=TreeNode.root();
        for (int i = 0; i < StaticUtilities.tajhizeBazdidList.size(); i++)
        {
//01134623002-5
            TreeNode noe_tajhiz_node=null;
            TreeNode sakhteman_node=null;
            Goroh noe_tajhiz=null;
            Goroh sakhteman=null;

            code_bazdid= StaticUtilities.tajhizeBazdidList.get(i).getCode_bazdid();
            //TreeNode computerRoot = new TreeNode(new IconTreeItemHolder.IconTreeItem(R.string.ic_laptop, "My Computer"));
            TreeNode  noe_tajhiz_node1=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel1, "اخیرا استفاده شده"));
            TreeNode  noe_tajhiz_node2=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel1, "زیاد استفاده شده"));
            noe_tajhiz_node=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel1, StaticUtilities.tajhizeBazdidList.get(i)));

            List<ZirGoroh> zirgorohs= viewData.List_ZirGoroh( StaticUtilities.tajhizeBazdidList.get(i).getNoe_tajhiz());
            for(int j=0;j<zirgorohs.size();j++)
            {
                TreeNode zirgorh=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ictreel2,zirgorohs.get(j)));
                noe_tajhiz_node.addChild(zirgorh);
            }
            root.addChild(noe_tajhiz_node1);
            root.addChild(noe_tajhiz_node2);
            root.addChild(noe_tajhiz_node);
            if(StaticUtilities.tajhizeBazdidList.get(i).getNoe_tajhiz()==2)
                sakhteman=new Goroh(8,"ساختمان پست");
            if(sakhteman!=null) {
                sakhteman_node=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel1, sakhteman));

                List<ZirGoroh> zirgorohsakhteman= viewData.List_ZirGoroh(sakhteman.get_Code_goroh());
                for(int j=0;j<zirgorohsakhteman.size();j++)
                {
                    TreeNode zirgorh=new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ictreel2,zirgorohsakhteman.get(j)));
                    sakhteman_node.addChild(zirgorh);
                }
                root.addChild(sakhteman_node);
            }


        }

        AndroidTreeView treeView=new AndroidTreeView(this.getActivity(),root);
        treeView.setDefaultAnimation(false);
        treeView.setDefaultContainerStyle(R.style.TreeNodeStyleCustom);
        treeView.setDefaultViewHolder(IconTreeItemHolder.class);

        //treeView.setDefaultViewHolder(new SimpleViewHolder(this.getActivity().getApplicationContext()));
        treeView.setDefaultNodeClickListener(new TreeNode.TreeNodeClickListener() {
            @Override
            public void onClick(TreeNode node, Object value) {
                try {

                    switch (node.getLevel()) {



                        case 1:
                            if(node.getChildren().size()==0) {
                                int id = node.getId();
                                if(id==1) {
                                    getActivity().setResult(2);
                                    show_iradateportekrar("Dates");
                                }
                                else if(id==2) {
                                    getActivity().setResult(2);
                                    show_iradateportekrar("cntr");
                                }
                            }
                            else
                                code_bazdid = ((TajhizeBazdid) ((IconTreeItemHolder.IconTreeItem) value).object).getCode_bazdid();
                            break;
                        case 2://zir goroh
                            if (node.getChildren().size() == 0) {
                                ZirGoroh zirGoroh = (ZirGoroh) ((IconTreeItemHolder.IconTreeItem) value).object;
                                if(zirGoroh.get_code_goroh()==8)//sakhtemane_post
                                {
                                    if(bazdide_sakhteman==false) {
                                        dialog_sabteIrad = null;
                                        bazdide_sakhteman = true;
                                    }

                                }
                                else {
                                    if(bazdide_sakhteman==true) {
                                        bazdide_sakhteman = false;
                                        dialog_sabteIrad=null;
                                    }
                                }

                                code_zirgoroh=zirGoroh.get_code_Zirgoroh();
                                List<Irad> irads = viewData.List_Irad(zirGoroh.get_code_Zirgoroh());

                                for (int j = 0; j < irads.size(); j++) {
                                    TreeNode irad = new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ictreel3, irads.get(j)));
                                    node.addChild(irad);
                                }
                            }
                            break;
                        case 3://irad
                            if (node.getChildren().size() == 0) {
                                Irad irad = (Irad) ((IconTreeItemHolder.IconTreeItem) value).object;
                                code_irad = irad.get_code_Irad();
                                List<RizIrad> rizirads = viewData.List_RizIrad(code_irad);

                                if (rizirads.size() == 0) {
                                    List<EllateIrad> ellateIrads = viewData.List_EllateIrad(irad.get_code_Irad(), 1);
                                    for (int j = 0; j < ellateIrads.size(); j++) {
                                        TreeNode ellateirad = new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel5, ellateIrads.get(j)));
                                        node.addChild(ellateirad);
                                    }

                                } else {
                                    for (int j = 0; j < rizirads.size(); j++) {
                                        TreeNode rizirad = new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel4, rizirads.get(j)));
                                        node.addChild(rizirad);
                                    }
                                }
                            }
                            break;
                        case 4://riz irad or ellate irad
                            if (((IconTreeItemHolder.IconTreeItem) value).object.getClass().getName().contains("RizIrad") ) {
                                RizIrad rizIrad = (RizIrad) ((IconTreeItemHolder.IconTreeItem) value).object;
                                code_rizirad = rizIrad.getCode_rizirad();
                                if( node.getChildren().size() == 0)
                                {
                                    List<EllateIrad> ellateIrads = viewData.List_EllateIrad(code_rizirad, 0);
                                    for (int j = 0; j < ellateIrads.size(); j++) {
                                        TreeNode ellateirad = new TreeNode(new IconTreeItemHolder.IconTreeItem(R.mipmap.ic_treel5, ellateIrads.get(j)));
                                        node.addChild(ellateirad);
                                    }
                                }
                            } else {
                                EllateIrad ellateIrad = (EllateIrad) ((IconTreeItemHolder.IconTreeItem) value).object;
                                code_ellateirad = ellateIrad.get_code_ellateirad();
                                try {
                                    prepare_Dialog(true);
                                    dialog_sabteIrad.show();
                                } catch (Exception ex) {
                                    String exx = ex.getMessage();
                                }
                            }
                            break;
                        case 5://ellate irad
                            EllateIrad ellateIrad = (EllateIrad) ((IconTreeItemHolder.IconTreeItem) value).object;
                            code_ellateirad = ellateIrad.get_code_ellateirad();
                            prepare_Dialog(true);
                            dialog_sabteIrad.show();
                            break;
                        default:
                            break;

                    }
                }
                catch (Exception ex)
                {
                    int i=0;
                }
            }
        });
        TableRow relativeLayout=(TableRow) view.findViewById(R.id.addtree);
        relativeLayout.addView(treeView.getView());
        try {
            treeView.expandLevel(1);
        }
        catch(Exception ex)
        {}
    }
    private void bind_iradate_sabtshode()
    {

        final GridView gv_iradetajhiz=(GridView)view.findViewById(R.id.gv_iradetajhiz);
        gv_iradetajhiz.setEmptyView(view.findViewById(R.id.emptyIradeTajhiz));
        List<IradeTajhiz> list=new ViewData(this.getActivity().getApplicationContext()).List_IradeTajhiz(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(), StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid());
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
        //gv_iradetajhiz.setAdapter(dataAdapter);
        gv_iradetajhiz.setAdapter(new IradatAdapter(this.getActivity(), list));
        if(list!=null && list.size()>0) {
            StaticUtilities.iradeTajhiz = list.get(0);
        }
        else
            StaticUtilities.iradeTajhiz=null;

        try {
            gv_iradetajhiz.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    //String item=  gv_iradetajhiz.getItemAtPosition(position).getClass().toString();
                    iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(position);
                    ((BazdidActivity) getActivity()).iradeTajhiz = iradeTajhiz;
                    StaticUtilities.iradeTajhiz = iradeTajhiz;
                    CheckBox checkBox=(CheckBox) view.findViewById(R.id.cb_select);
                    checkBox.setChecked(!checkBox.isChecked());
                    StaticUtilities.change_rowstyle(parent, view);
                }
            });
            gv_iradetajhiz.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                                         @Override
                                                         public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                                         }

                                                         @Override
                                                         public void onNothingSelected(AdapterView<?> parent) {

                                                         }
                                                     }
            );
        }
        catch (Exception ex)
        {
            int i=0;
        }
    }
    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.view = view;
        bind_treeviewchekclist();

        bind_iradate_sabtshode();


    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_checklist_bazdid, container, false);
        this.view=view;
        ImageButton im_tamirshode=(ImageButton) view.findViewById(R.id.im_tamirshode);
        im_tamirshode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int cnt_select=0;
                int cnt_tamir=0;
                GridView gv_iradetajhiz=(GridView) view.findViewById(R.id.gv_iradetajhiz);
                for(int i=0;i<gv_iradetajhiz.getCount();i++) {
                    IradeTajhiz iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(i);
                    CheckBox checkBox = (CheckBox) gv_iradetajhiz.getChildAt(i).findViewById(R.id.cb_select);

                    if (checkBox.isChecked()) {
                        cnt_select++;
                        if (iradeTajhiz.Anjame_Tamir(getActivity().getApplicationContext())) {
                            cnt_tamir++;
                        }
                    }
                }
                if(cnt_select==0)
                    Toast.makeText(getActivity().getApplicationContext(),"ایرادی را انتحاب نکردید",Toast.LENGTH_LONG).show();

                else if(cnt_tamir!=0) {
                    Toast.makeText(getActivity().getApplicationContext(), "تعداد " + String.valueOf(cnt_tamir) + " آیتم اصلاح شد. ", Toast.LENGTH_LONG).show();
                    bind_iradate_sabtshode();
                }
                else
                    Toast.makeText(getActivity().getApplicationContext(),"هیچ تغییری انجام نشد",Toast.LENGTH_LONG).show();
            }
        });

        ImageButton im_tamirnashode=(ImageButton) view.findViewById(R.id.im_tamirnashode);
        im_tamirnashode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show_Dialog_Adame_AnjameService();
                dialog_adameservice.show();
            }
        });

        ImageButton im_edit=(ImageButton) view.findViewById(R.id.im_edit);
        im_edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prepare_Dialog(false);
                dialog_sabteIrad.show();
            }
        });
        ImageButton im_delete=(ImageButton) view.findViewById(R.id.im_delete);
        im_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    show_DeleteDialog();
                } catch (Exception e) {
                    e.printStackTrace();
                }


            }
        });
        ImageButton im_edittamirshode=(ImageButton) view.findViewById(R.id.im_edittamir);
        im_edittamirshode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int cnt_select=0;
                int cnt_tamir=0;
                GridView gv_iradetajhiz=(GridView) view.findViewById(R.id.gv_iradetajhiz);
                for(int i=0;i<gv_iradetajhiz.getCount();i++) {
                    IradeTajhiz iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(i);
                    CheckBox checkBox = (CheckBox) gv_iradetajhiz.getChildAt(i).findViewById(R.id.cb_select);

                    if (checkBox.isChecked()) {
                        cnt_select++;
                        if (iradeTajhiz.Edit_Tamirshode(getActivity().getApplicationContext())) {
                            cnt_tamir++;
                        }
                    }
                }
                if(cnt_select==0)
                    Toast.makeText(getActivity().getApplicationContext(),"ایرادی را انتحاب نکردید",Toast.LENGTH_LONG).show();

                else if(cnt_tamir!=0) {
                    Toast.makeText(getActivity().getApplicationContext(), "تعداد " + String.valueOf(cnt_tamir) + " آیتم اصلاح شد. ", Toast.LENGTH_LONG).show();
                    bind_iradate_sabtshode();
                }
                else
                    Toast.makeText(getActivity().getApplicationContext(),"هیچ تغییری انجام نشد",Toast.LENGTH_LONG).show();
            }
        });

        Button btn_sabte_bedone_irad=(Button) view.findViewById(R.id.btn_sabte_bedone_irad);
        btn_sabte_bedone_irad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StaticUtilities.tajhizeBazdidList.get(0).BazdidShode(v.getContext());
                getActivity().setResult(2);
                getActivity().finish();

            }
        });
        Button btn_sabte_irad=(Button) view .findViewById(R.id.btn_sabte__irad);
        btn_sabte_irad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prepare_Dialog(true);
                dialog_sabteIrad.show();
            }
        });
        Button btn_taeede_iradate_ghabli=(Button) view.findViewById(R.id.btn_taeede_iradate_ghabli);
        btn_taeede_iradate_ghabli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StaticUtilities.tajhizeBazdidList.get(0).Taeede_Iradate_Ghabli(v.getContext());
                //getActivity().setResult(2);
                //getActivity().finish();
                Toast.makeText(getContext(),"ایرادات قبلی تایید شد.",Toast.LENGTH_LONG).show();


            }
        });
        return view;
    }

    public void show_DeleteDialog_pre() throws Exception
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());

        builder.setMessage("ایراد مشاهده شده را حذف می کنید؟");

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                StaticUtilities.iradeTajhiz.Delete(view.getContext());
                StaticUtilities.iradeTajhiz=null;
                bind_iradate_sabtshode();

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
    public void show_DeleteDialog() throws Exception
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());

        builder.setMessage("ایراد مشاهده شده را حذف می کنید؟");

        builder.setPositiveButton("بله", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                try{
                    {


                        int cnt_select = 0;
                        int cnt_tamir = 0;
                        GridView gv_iradetajhiz = (GridView) view.findViewById(R.id.gv_iradetajhiz);
                        for (int i = 0; i < gv_iradetajhiz.getCount(); i++) {
                            IradeTajhiz iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(i);


                            CheckBox checkBox = (CheckBox) gv_iradetajhiz.getChildAt(i).findViewById(R.id.cb_select);

                            if (checkBox.isChecked()) {
                                if (iradeTajhiz.getFlag() == 0) {
                                    cnt_select++;
                                }
                                iradeTajhiz.Delete(getContext());

                            }
                        }
                        if (cnt_select == 0)
                            Toast.makeText(getActivity().getApplicationContext(), "ایرادی را انتحاب نکردید", Toast.LENGTH_LONG).show();

                        else {
                            Toast.makeText(getActivity().getApplicationContext(), "تعداد " + String.valueOf(cnt_select) + " آیتم حذف شد. ", Toast.LENGTH_LONG).show();
                            StaticUtilities.iradeTajhiz=null;
                            bind_iradate_sabtshode();
                        }
                    }


                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }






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
