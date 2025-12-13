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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class Kala_serviceFragment extends Fragment {
    public  IradeTajhiz iradeTajhiz=null;
    private static KalaPishnahadi kalaPishnahadi=null;
    private static   KalaIrad kalaIrad=null;
    private static View view;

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
    }
    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        view=this.getView();

    }
    static    int tedad=1;
    private  void DarjeKala()
    {

        this.iradeTajhiz=StaticUtilities.iradeTajhiz;
        KalaIrad kalaIrad = new KalaIrad("", "", kalaPishnahadi.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), tedad);
        kalaIrad.Add(view.getContext());
        setdataItem(view);
    }
    private  void HazfeKalaiepishnahadi()
    {

        this.iradeTajhiz=StaticUtilities.iradeTajhiz;
        if(kalaPishnahadi.getFehrest_baha().equals("0")) {
            if (kalaPishnahadi.Delete(view.getContext())) {
                Toast.makeText(view.getContext(), "کالای پیشنهادی حذف شد", Toast.LENGTH_LONG).show();
                setdataItem(view);
            } else
                Toast.makeText(view.getContext(), "این کالا قابل حذف نمی باشد", Toast.LENGTH_LONG).show();
        }
        else
            Toast.makeText(view.getContext(),"این کالا قابل حذف نمی باشد", Toast.LENGTH_LONG).show();

    }
    private  void HazfeKala()
    {
        this.iradeTajhiz=StaticUtilities.iradeTajhiz;
        KalaIrad kalaIrad = new KalaIrad("", "", this.kalaIrad.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), 1);
        kalaIrad.Delete(view.getContext());
        setdataItem(view);
    }

    public  void setdataItem(View view1)
    {


        if(gv_kalapishnahadi==null )
            return;
        this.iradeTajhiz=StaticUtilities.iradeTajhiz;
        if(this.iradeTajhiz!=null) {

            try {
                List<KalaPishnahadi> list = new ViewData(this.view.getContext()).List_Kalapishnahadi(iradeTajhiz.get_code_Irad(), iradeTajhiz.getCode_rizirad(), iradeTajhiz.get_code_Iradetajhiz());
                gv_kalapishnahadi.setAdapter(new KalapishnahadiAdapter(this.view.getContext(), list));
                gv_kalapishnahadi.setEmptyView(this.view.findViewById(R.id.emptyKalaPishnahadi));
            }
            catch(Exception ex)
            {
                int i=0;
            }
            gv_kalapishnahadi.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    kalaPishnahadi=(KalaPishnahadi) gv_kalapishnahadi.getItemAtPosition(position);

                    try {
                        final TextView tvtedad=(TextView) view.findViewById(R.id.tvtedad);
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
                                    if(tvtedad.getTextSize()>0)
                                        tedad=Integer.valueOf(tvtedad.getText().toString());
                                }
                                catch(Exception ex){
                                }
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
            gv_kalairad.setAdapter(new KalairadAdapter(view.getContext(),list2));
            gv_kalairad.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    kalaIrad=(KalaIrad) gv_kalairad.getItemAtPosition(position);
                    StaticUtilities.change_rowstyle(parent,view);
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
        ImageButton iv_hazfekala=(ImageButton) view.findViewById(R.id.iv_hazfe_kala);
        iv_hazfekala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HazfeKala();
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
                gv_kalapishnahadi.setAdapter(new KalaAdapter(view.getContext(), list));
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
        View view= inflater.inflate(R.layout.fragment_kala_service_nezarat,container,false);
        this.view=view;
        gv_kalapishnahadi = (GridView) this.view.findViewById(R.id.gv_kalapishnahadi);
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
