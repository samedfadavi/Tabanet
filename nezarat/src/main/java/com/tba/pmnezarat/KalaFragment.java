package com.tba.pmnezarat;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;


public class KalaFragment extends Fragment {
    public  IradeTajhiz iradeTajhiz=null;
    private static KalaPishnahadi kalaPishnahadi=null;
    private static   KalaIrad kalaIrad=null;
    private static View view;
    Dialog dialog_adameservice;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    public  void onHiddenChanged(Boolean hidden)
    {
        super.onHiddenChanged(hidden);
    }
    @Override
    public  void onStart()
    {
        super.onStart();
    }

    @Override
    public  void onResume() {
        super.onResume();
        int i = 0;
        //setdataItem(getView());
    }
    @Override
    public  void onViewStateRestored(Bundle bundle)
    {
        super.onViewStateRestored(bundle);
        view=getView();
    }
    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        view=this.getView();

    }
    static    float tedad=1;
    private  void DarjeKala()
    {
        try {
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            KalaIrad kalaIrad = new KalaIrad("", "", kalaPishnahadi.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), tedad);
            kalaIrad.Add(getContext());
            setdataItem(view);
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "ثبت کالا با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }
    private void show_Dialog_HazfeKala() {


        if(dialog_adameservice==null) {
            dialog_adameservice = new Dialog(this.getActivity());
            try {
                dialog_adameservice.setContentView(R.layout.fragment_ellate_adameservice_nezarat);
            }
            catch(Exception ex){
                int z=0;
            }
            if (Build.VERSION.SDK_INT >= 17)
                dialog_adameservice.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            Spinner sp_ellateadameservice=(Spinner)dialog_adameservice.findViewById(R.id.sp_ellateadameservice);
            List<EllateAdameService> list=new ViewData(getContext()).List_EllateAdameService();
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



                    int ellate_adame_service=((EllateAdameService) sp_ellateadameservice.getSelectedItem()).get_code_EllateAdmaeService();

                    int cnt_select=0;
                    int cnt_tamir=0;

                    HazfeKala(ellate_adame_service);
                    dialog_adameservice.dismiss();


                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
    private  void HazfeKalaiepishnahadi()
    {
        try {

            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            if (kalaPishnahadi.getFehrest_baha().equals("0")) {
                if (kalaPishnahadi.Delete(view.getContext())) {
                    Toast.makeText(view.getContext(), "کالای پیشنهادی حذف شد", Toast.LENGTH_LONG).show();
                    setdataItem(view);
                } else
                    Toast.makeText(view.getContext(), "این کالا قابل حذف نمی باشد", Toast.LENGTH_LONG).show();
            } else
                Toast.makeText(view.getContext(), "این کالا قابل حذف نمی باشد", Toast.LENGTH_LONG).show();
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }

    }
    private  void HazfeKala()
    {
        try {
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            KalaIrad kalaIrad = new KalaIrad("", "", this.kalaIrad.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), 1);
            kalaIrad.Delete(view.getContext());
            setdataItem(view);
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }
    private  void HazfeKala(int ellat)
    {
        if(this.view==null)
            this.view=getView();
        try {
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            KalaIrad kalaIrad = new KalaIrad("", "", this.kalaIrad.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), 1);
            kalaIrad.Delete(view.getContext(),ellat);
            setdataItem(view);
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }
    private  void EditKala(float tedad)
    {
        if(this.view==null)
            this.view=getView();
        try {
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            KalaIrad kalaIrad = new KalaIrad("", "", this.kalaIrad.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), this.kalaIrad.getTedad());
            if(tedad!=kalaIrad.getTedad()) {
                kalaIrad.Delete(view.getContext(), 1);
                kalaIrad.setTedad(tedad);
                kalaIrad.Add(view.getContext());
                setdataItem(view);
            }
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }
    public  void setdataItem(View view1)
    {
        if(this.view==null)
            this.view=getView();

        try {
            if (gv_kalapishnahadi == null)
                return;
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            if (this.iradeTajhiz != null) {

                try {
                    List<KalaPishnahadi> list = new ViewData(this.view.getContext()).List_Kalapishnahadi(iradeTajhiz.get_code_Irad(), iradeTajhiz.getCode_rizirad(), iradeTajhiz.get_code_Iradetajhiz());
                    gv_kalapishnahadi.setAdapter(new KalapishnahadiAdapter(this.view.getContext(), list));
                    gv_kalapishnahadi.setEmptyView(this.view.findViewById(R.id.emptyKalaPishnahadi));
                } catch (Exception ex) {
                    int i = 0;
                }
                gv_kalapishnahadi.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        kalaPishnahadi = (KalaPishnahadi) gv_kalapishnahadi.getItemAtPosition(position);

                        try {
                            final TextView tvtedad = (TextView) view.findViewById(R.id.tvtedad);
                            tedad = Float.valueOf(tvtedad.getText().toString());
                            tvtedad.setClickable(true);
                            tvtedad.setFocusable(true);
                            tvtedad.setFocusableInTouchMode(true);
                            tvtedad.setEditableFactory(Editable.Factory.getInstance());
                            tvtedad.forceLayout();
                            tvtedad.setSelected(true);

                            tvtedad.setSelectAllOnFocus(true);

                            tvtedad.setOnKeyListener(new View.OnKeyListener() {
                                @Override
                                public boolean onKey(View v, int keyCode, KeyEvent event) {
                                    try {
                                        if (tvtedad.getTextSize() > 0)
                                            tedad = Float.valueOf(tvtedad.getText().toString());
                                    } catch (Exception ex) {
                                    }
                                    return false;
                                }
                            });
                        } catch (Exception ex) {
                            // Toast.makeText(view.getContext(),ex.getMessage(),Toast.LENGTH_LONG).show();
                        }
                        StaticUtilities.change_rowstyle(parent, view);
                    }
                });
                gv_kalapishnahadi.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        //int code_rizirad= ((RizIrad)  spinner.getSelectedItem()).getOlaviat();


                    }

                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

                final GridView gv_kalairad = (GridView) view.findViewById(R.id.gv_kalaieirad);
                gv_kalairad.setEmptyView(this.view.findViewById(R.id.emptyKalaIrad));
                List<KalaIrad> list2 = new ViewData(view.getContext()).List_Kalairad(iradeTajhiz.get_code_Iradetajhiz());
                gv_kalairad.setAdapter(new KalairadAdapter(view.getContext(), list2));
                gv_kalairad.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        kalaIrad = (KalaIrad) gv_kalairad.getItemAtPosition(position);
                        StaticUtilities.change_rowstyle(parent, view);

                        final TextView tvtedad = (TextView) view.findViewById(R.id.tvtedadkala);
                        tedad = Float.valueOf(tvtedad.getText().toString());
                        tvtedad.setClickable(true);
                        tvtedad.setFocusable(true);
                        tvtedad.setFocusableInTouchMode(true);
                        tvtedad.setEditableFactory(Editable.Factory.getInstance());
                        tvtedad.forceLayout();
                        tvtedad.setSelected(true);

                        tvtedad.setSelectAllOnFocus(true);
                        tvtedad.setOnKeyListener(new View.OnKeyListener() {
                            @Override
                            public boolean onKey(View v, int keyCode, KeyEvent event) {
                                try {
                                    if (tvtedad.getTextSize() > 0)
                                        tedad = Float.valueOf(tvtedad.getText().toString());
                                } catch (Exception ex) {
                                }
                                return false;
                            }
                        });
                    }
                });

                gv_kalairad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        //int code_rizirad= ((RizIrad)  spinner.getSelectedItem()).getOlaviat();

                    }

                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });
            }
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageButton iv_darjekala=(ImageButton) view.findViewById(R.id.iv_darjekala);
        iv_darjekala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DarjeKala();
            }
        });

        ImageButton iv_hazfekalaiepishnahadi=(ImageButton) view.findViewById(R.id.iv_hazfekalaiepishnahadi);
        iv_hazfekalaiepishnahadi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HazfeKalaiepishnahadi();

            }
        });
        ImageButton iv_edit_kalairad=(ImageButton) view.findViewById(R.id.iv_edit_kalairad);
        iv_edit_kalairad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               EditKala(tedad);
            }
        });
        ImageButton iv_hazfekala=(ImageButton) view.findViewById(R.id.iv_hazfe_kala);
        iv_hazfekala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show_Dialog_HazfeKala();
                dialog_adameservice.show();
            }
        });

        ImageButton iv_pishnahadekala=(ImageButton) view.findViewById(R.id.iv_pishnahadekalaiejadid);
        iv_pishnahadekala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show_kalanadselect();
            }
        });


        setdataItem(view);
    }
    Dialog dialog_pishnahadekala;
    private  void show_kalanadselect()
    {
        if(dialog_pishnahadekala ==null) {
            dialog_pishnahadekala = new Dialog(this.getActivity());
            dialog_pishnahadekala.setTitle("پیشنهاد کالای جدید");
            dialog_pishnahadekala.setContentView(R.layout.fragment_pishnahade_kala_nezarat);
/*            WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
            lp.copyFrom(dialog_pishnahadekala.getWindow().getAttributes());
            lp.width = WindowManager.LayoutParams.MATCH_PARENT;
            lp.height = WindowManager.LayoutParams.MATCH_PARENT;
            dialog_pishnahadekala.getWindow().setAttributes(lp);*/
            if (Build.VERSION.SDK_INT >= 17)
                dialog_pishnahadekala.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        final GridView gv_kalapishnahadi=(GridView) dialog_pishnahadekala.findViewById(R.id.gv_kalapishnahadi);
        gv_kalapishnahadi.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {


                try {
                    final TextView tvtedad=(TextView) view.findViewById(R.id.tvtedad);
                    tvtedad.setClickable(true);
                    tvtedad.setFocusable(true);
                    tvtedad.setFocusableInTouchMode(true);
                    tvtedad.setEditableFactory(Editable.Factory.getInstance());
                    tvtedad.forceLayout();

                    tvtedad.setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public boolean onKey(View v, int keyCode, KeyEvent event) {
                            return false;
                        }
                    });
                }
                catch(Exception ex)
                {
                    // Toast.makeText(view.getContext(),ex.getMessage(),Toast.LENGTH_LONG).show();
                }
                StaticUtilities.change_rowstyle(parent,view);
            }
        });
        CheckBox cb_addkalairad=(CheckBox) dialog_pishnahadekala.findViewById(R.id.cb_addkalairad);
        cb_addkalairad.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                StaticUtilities.add_kalairad=isChecked;
            }
        });
        final android.widget.SearchView searchView=(android.widget.SearchView) dialog_pishnahadekala.findViewById(R.id.sv_searchkala);
        searchView.setOnSearchClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



            }
        });
        searchView.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {

                return false;
            }
        });
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {

                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                String kalaname= newText;
                kalaname= kalaname.replace("ی","ي");

                List<Kala> list=new ViewData(searchView.getContext()).List_Kala(StaticUtilities.iradeTajhiz.get_code_Irad(), StaticUtilities.iradeTajhiz.getCode_rizirad(), kalaname);
                gv_kalapishnahadi.setAdapter(new KalaAdapter(getContext(), list));
                return false;
            }
        });

        List<Kala> list=new ViewData(this.getActivity().getApplicationContext()).List_Kala(StaticUtilities.iradeTajhiz.get_code_Irad(), StaticUtilities.iradeTajhiz.getCode_rizirad(), "");
        gv_kalapishnahadi.setAdapter(new KalaAdapter(this.getActivity(), list));


        dialog_pishnahadekala.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
                setdataItem(view);
            }
        });
        dialog_pishnahadekala.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                setdataItem(view);
            }
        });
        dialog_pishnahadekala.show();

    }
    private static GridView gv_kalapishnahadi;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_kala_nezarat,container,false);
        this.view=view;
        gv_kalapishnahadi = (GridView) this.view.findViewById(R.id.gv_kalapishnahadi);
        final androidx.appcompat.widget.SearchView searchView;
        searchView = (androidx.appcompat.widget.SearchView) view.findViewById(R.id.sv_searchkala);
        searchView.setOnSearchClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



            }
        });
        searchView.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {

                return false;
            }
        });
        searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {

                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                try {
                    String kalaname = newText;
                    kalaname= kalaname.replace("ی","ي");

                    List<KalaPishnahadi> list = new ViewData(view.getContext()).List_Kalapishnahadi(iradeTajhiz.get_code_Irad(), iradeTajhiz.getCode_rizirad(), iradeTajhiz.get_code_Iradetajhiz(), kalaname);
                    gv_kalapishnahadi.setAdapter(new KalapishnahadiAdapter(view.getContext(), list));
                }
                catch(Exception ex)
                {}
                return false;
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
