package com.tba.pmbargiri;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.SearchView;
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
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;


public class KalaFragment extends Fragment {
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
        if(getView()!=null)
            view=this.getView();

    }
    static    float tedad=1;
    private  void DarjeKala()
    {
        try {
            if(getView()!=null)
                view=this.getView();
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            for(int i=0;i<gv_kalapishnahadi.getCount();i++) {
                try {
                    KalaPishnahadi kalaPishnahadi = (KalaPishnahadi) gv_kalapishnahadi.getItemAtPosition(i);

                    if (Float.valueOf(kalaPishnahadi.getTedad()) != 0) {
                        try {
                            KalaIrad kalaIrad = new KalaIrad("", "", kalaPishnahadi.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), Float.valueOf(kalaPishnahadi.getTedad()), no_amaliat, 0);
                            kalaIrad.Add(view.getContext());
                        } catch (Exception ex) {
                            int ii = 0;
                        }
                    }
                }
                catch (Exception exception)
                {
                    int err=0;
                }
            }

            setdataItem(view);
        }

        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "ثبت کالا با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }

    private  void EditKala()
    {
        try {
            this.iradeTajhiz = StaticUtilities.iradeTajhiz;
            KalaIrad kalaIrad = new KalaIrad("", "", kalaPishnahadi.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), tedad,no_amaliat,0);
            kalaIrad.Edit(view.getContext());
            setdataItem(view);
        }

        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "ثبت کالا با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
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
            KalaIrad kalaIrad = new KalaIrad("", "", this.kalaIrad.getCode_kala().toString(), String.valueOf(iradeTajhiz.get_code_Iradetajhiz()), 1,no_amaliat,this.kalaIrad.getFlag_enteghal());
            kalaIrad.Delete(view.getContext());
            setdataItem(view);
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
        }
    }

    public  void setdataItem(View view1)
    {
        if(getView()!=null && view==null)
            view=getView();

        if(view1!=null && view==null)
            view=view1;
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
                            if(Float.valueOf( tvtedad.getText().toString())==0) {
                                tvtedad.setText("1");
                                ((KalaPishnahadi) gv_kalapishnahadi.getItemAtPosition(position)).setTedad("1");
                            }
                            tvtedad.setSelectAllOnFocus(true);

                            tvtedad.setOnKeyListener(new View.OnKeyListener() {
                                @Override
                                public boolean onKey(View v, int keyCode, KeyEvent event) {
                                    try {
                                        if (tvtedad.getTextSize() > 0) {
                                            tedad = Float.valueOf(tvtedad.getText().toString());
                                            ((KalaPishnahadi) gv_kalapishnahadi.getItemAtPosition(position)).setTedad(String.valueOf(tedad));
                                        }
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

                final GridView gv_kalairad = (GridView) view.findViewById(R.id.gv_feeders);
                final Spinner sp_no_amaliat = (Spinner) view.findViewById(R.id.sp_no_amaliat);
                gv_kalairad.setEmptyView(this.view.findViewById(R.id.emptyKalaIrad));
                List<KalaIrad> list2 = new ViewData(view.getContext()).List_Kalairad(iradeTajhiz.get_code_Iradetajhiz());
                gv_kalairad.setAdapter(new KalairadAdapter(view.getContext(), list2));
                gv_kalairad.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        kalaIrad = (KalaIrad) gv_kalairad.getItemAtPosition(position);

                        try {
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
                                        if (tvtedad.getTextSize() > 0 && keyCode==66) {
                                            if(  tedad != Float.valueOf(tvtedad.getText().toString())) {
                                                tedad = Float.valueOf(tvtedad.getText().toString());
                                                kalaIrad.setTedad(tedad);
                                                kalaIrad.Edit(getContext());
                                            }
                                        }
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
    public void onViewCreated(final View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        final SearchView searchView;
        searchView = (SearchView) view.findViewById(R.id.sv_searchkala);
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
                try {
                    String kalaname = newText;
                    //kalaname = kalaname.replace("ی", "ي");

                    List<KalaPishnahadi> list = new ViewData(view.getContext()).List_Kalapishnahadi(iradeTajhiz.get_code_Irad(), iradeTajhiz.getCode_rizirad(), iradeTajhiz.get_code_Iradetajhiz(), kalaname);
                    gv_kalapishnahadi.setAdapter(new KalapishnahadiAdapter(view.getContext(), list));
                }
                catch(Exception ex)
                {}
                return false;
            }
        });
        ImageButton iv_darjekala=(ImageButton) view.findViewById(R.id.iv_darjekala);
        iv_darjekala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DarjeKala();
            }
        });


        ImageButton iv_edit_kalairad=(ImageButton) view.findViewById(R.id.iv_edit_kalairad);
        iv_edit_kalairad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditKala();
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

        List<NoAmaliat> list_noAmaliat= new ViewData(this.view.getContext()).List_NoAmaliat();
        ArrayAdapter<NoAmaliat> noamaliatdataAdapter = new ArrayAdapter<NoAmaliat>(view.getContext(),R.layout.spinner_item, list_noAmaliat);
        noamaliatdataAdapter.setDropDownViewResource(R.layout.spinner_item);
        final Spinner sp_noamaliat=(Spinner) view.findViewById(R.id.sp_no_amaliat);
        sp_noamaliat.setAdapter(noamaliatdataAdapter);

        sp_noamaliat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                no_amaliat= ((NoAmaliat)  sp_noamaliat.getSelectedItem()).getCode_amaliat();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        setdataItem(view);
    }
    int no_amaliat;
    Dialog dialog_pishnahadekala;
    private  void show_kalanadselect()
    {
        if(dialog_pishnahadekala ==null) {
            dialog_pishnahadekala = new Dialog(this.getActivity());
            dialog_pishnahadekala.setTitle("پیشنهاد کالای جدید");
            dialog_pishnahadekala.setContentView(R.layout.fragment_pishnahade_kala_bargiri);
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
        final SearchView searchView=(SearchView) dialog_pishnahadekala.findViewById(R.id.sv_searchkala);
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
                // kalaname= kalaname.replace("ی","ي");
                //kalaname= kalaname.replace("ک","ك");


                List<Kala> list=new ViewData(searchView.getContext()).List_Kala(StaticUtilities.iradeTajhiz.get_code_Irad(), StaticUtilities.iradeTajhiz.getCode_rizirad(), kalaname);
                gv_kalapishnahadi.setAdapter(new KalaAdapter(getContext(), list));
                return false;
            }
        });
        try {
            List<Kala> list = new ViewData(this.getActivity().getApplicationContext()).List_Kala(StaticUtilities.iradeTajhiz.get_code_Irad(), StaticUtilities.iradeTajhiz.getCode_rizirad(), "");
            gv_kalapishnahadi.setAdapter(new KalaAdapter(this.getActivity(), list));
        }
        catch(Exception ex)
        {

        }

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
        View view= inflater.inflate(R.layout.fragment_kala_bargiri,container,false);
        if(view!=null)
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
