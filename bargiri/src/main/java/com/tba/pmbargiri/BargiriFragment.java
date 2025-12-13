package com.tba.pmbargiri;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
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
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;


import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.unnamed.b.atv.model.TreeNode;
import com.unnamed.b.atv.view.AndroidTreeView;

import java.io.Closeable;
import java.io.IOException;
import java.util.Date;
import java.util.List;


/**
 * Created by This on 01/04/2016.
 */
public class BargiriFragment extends Fragment {

  static   View view;
 private Post_H_M tajhizeBazdid=null;
    private Toolbar toolbar;
    private FloatingActionButton save;
    private TextView currenttext=null;
    private Spinner noe_kabl_asli,noe_kabl_A,noe_kabl_B,noe_kabl_C,noe_kabl_D,noe_kabl_E,noe_bargiri;
    private EditText rang_kilid_asli,rang_fider_A,rang_fider_B,rang_fider_C,rang_fider_D,jarian_kilid_asli_Lr,jarian_kilid_asli_Ls,
            jarian_kilid_asli_Lt,jarian_kilid_asli_Ln,jarian_fider_A_Lr,jarian_fider_A_Ls,jarian_fider_A_Lt,jarian_fider_A_Ln,jarian_fider_B_Lr,
            jarian_fider_B_Ls,jarian_fider_B_Lt,jarian_fider_B_Ln,jarian_fider_C_Lr,jarian_fider_C_Ls,jarian_fider_C_Lt,jarian_fider_C_Ln,
            jarian_fider_D_Lr,jarian_fider_D_Ls,jarian_fider_D_Lt,jarian_fider_D_Ln,jarian_fider_E_Lr,jarian_fider_E_Ls,jarian_fider_E_Lt,jarian_fider_E_Ln,ebteda_ffz_Vt,ebteda_ffz_Vs,ebteda_ffz_Vr,
            enteha_feder_A_Vt,enteha_feder_A_Vs,enteha_feder_A_Vr,enteha_feder_C_Vt,enteha_feder_C_Vs,enteha_feder_C_Vr,enteha_feder_D_Vt,enteha_feder_D_Vs,enteha_feder_D_Vr,enteha_feder_B_Vt,enteha_feder_B_Vs,enteha_feder_B_Vr,enteha_feder_E_Vt,enteha_feder_E_Vs,enteha_feder_E_Vr,ebteda_ffz2_Vt,ebteda_ffz2_Vs,ebteda_ffz2_Vr,
            enteha_feder_A2_Vt,enteha_feder_A2_Vs,enteha_feder_A2_Vr,enteha_feder_C2_Vt,enteha_feder_C2_Vs,enteha_feder_C2_Vr,enteha_feder_D2_Vt,enteha_feder_D2_Vs,enteha_feder_D2_Vr,enteha_feder_B2_Vt,enteha_feder_B2_Vs,enteha_feder_B2_Vr,enteha_feder_E2_Vt,enteha_feder_E2_Vs,enteha_feder_E2_Vr,enteha_feder_asli_Vt,enteha_feder_asli_Vs,enteha_feder_asli_Vr,enteha_feder_asli2_Vt,enteha_feder_asli2_Vs,enteha_feder_asli2_Vr,maghta_kabl_asli,maghta_kabl_A,maghta_kabl_B,maghta_kabl_C,maghta_kabl_D,maghta_kabl_E;
    private void close(Closeable aConnectedObject) {
        if ( aConnectedObject == null ) return;
        try {
            aConnectedObject.close();
        } catch ( IOException e ) {
        }
        aConnectedObject = null;

    }
public  View findViewById(int id)
{
    return  getView().findViewById(id);
}
    private final BroadcastReceiver myReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if(intent.getAction().equalsIgnoreCase("android.bluetooth.BluetoothDevice.ACTION_ACL_CONNECTED")) {

            }
        }
    };






    public   void text_onclick(View view)
    {
currenttext=(TextView) view;

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }


    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.view = view;


        View.OnTouchListener handleTouch = new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                currenttext=(TextView) v;
                v.setBackgroundColor(Color.rgb(217,230,228));

                return false;
            }
        };
        View.OnFocusChangeListener handlefocus =new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if(hasFocus==false) {
                    v.setBackgroundColor(Color.WHITE);
                    v.setBackground(getResources().getDrawable(  R.drawable.back_white));
                }
            }
        };

        define();

        tajhizeBazdid=(Post_H_M)StaticUtilities.tajhizeBazdidList.get(0);
        ((TextView) findViewById(R.id.tv_address)).setText(tajhizeBazdid.getAddress());
        ((TextView) findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());

        //((TextView) findViewById(R.id.malekiat)).setText(tajhizeBazdid.getNoe_karbari());
        jarian_fider_A_Ln.setOnTouchListener(handleTouch );
        jarian_fider_A_Ln.setOnFocusChangeListener(handlefocus );

        jarian_fider_A_Lr.setOnTouchListener(handleTouch );
        jarian_fider_A_Lr.setOnFocusChangeListener(handlefocus );
        jarian_fider_A_Ls.setOnTouchListener(handleTouch );
        jarian_fider_A_Ls.setOnFocusChangeListener(handlefocus );
        jarian_fider_A_Lt.setOnTouchListener(handleTouch );
        jarian_fider_A_Lt.setOnFocusChangeListener(handlefocus );


        jarian_fider_B_Ln.setOnTouchListener(handleTouch );
        jarian_fider_B_Ln.setOnFocusChangeListener(handlefocus );

        jarian_fider_B_Lr.setOnTouchListener(handleTouch );
        jarian_fider_B_Lr.setOnFocusChangeListener(handlefocus );
        jarian_fider_B_Ls.setOnTouchListener(handleTouch );
        jarian_fider_B_Ls.setOnFocusChangeListener(handlefocus );
        jarian_fider_B_Lt.setOnFocusChangeListener(handlefocus );

        jarian_fider_B_Lt.setOnTouchListener(handleTouch );

//***************************

        jarian_fider_C_Ln.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Lr.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Ls.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Lt.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Ln.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Lr.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Ls.setOnFocusChangeListener(handlefocus );
        jarian_fider_C_Lt.setOnFocusChangeListener(handlefocus );




        jarian_fider_D_Ln.setOnFocusChangeListener(handlefocus );

        jarian_fider_D_Lr.setOnFocusChangeListener(handlefocus );

        jarian_fider_D_Ls.setOnFocusChangeListener(handlefocus );

        jarian_fider_D_Lt.setOnFocusChangeListener(handlefocus );


        jarian_fider_E_Ln.setOnFocusChangeListener(handlefocus );

        jarian_fider_E_Lr.setOnFocusChangeListener(handlefocus );

        jarian_fider_E_Ls.setOnFocusChangeListener(handlefocus );

        jarian_fider_E_Lt.setOnFocusChangeListener(handlefocus );




        jarian_kilid_asli_Ln.setOnFocusChangeListener(handlefocus );

        jarian_kilid_asli_Lr.setOnFocusChangeListener(handlefocus );

        jarian_kilid_asli_Ls.setOnFocusChangeListener(handlefocus );


        jarian_kilid_asli_Lt.setOnFocusChangeListener(handlefocus );


        enteha_feder_A_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_A_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_A_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_B_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_B_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_B_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_C_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_C_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_C_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_D_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_D_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_D_Vt.setOnFocusChangeListener(handlefocus );



        ebteda_ffz_Vr.setOnFocusChangeListener(handlefocus );

        ebteda_ffz_Vs.setOnFocusChangeListener(handlefocus );

        ebteda_ffz_Vt.setOnFocusChangeListener(handlefocus );

        enteha_feder_asli_Vr.setOnTouchListener(handleTouch);
        enteha_feder_asli_Vs.setOnTouchListener(handleTouch);
        enteha_feder_asli_Vt.setOnTouchListener(handleTouch);

        enteha_feder_asli_Vr.setOnFocusChangeListener(handlefocus );
        enteha_feder_asli_Vs.setOnFocusChangeListener(handlefocus );
        enteha_feder_asli_Vt.setOnFocusChangeListener(handlefocus );
        enteha_feder_asli2_Vr.setOnFocusChangeListener(handlefocus );
        enteha_feder_asli2_Vs.setOnFocusChangeListener(handlefocus );
        enteha_feder_asli2_Vt.setOnFocusChangeListener(handlefocus );
        enteha_feder_A2_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_A2_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_A2_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_B2_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_B2_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_B2_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_C2_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_C2_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_C2_Vt.setOnFocusChangeListener(handlefocus );


        enteha_feder_D2_Vr.setOnFocusChangeListener(handlefocus );

        enteha_feder_D2_Vs.setOnFocusChangeListener(handlefocus );

        enteha_feder_D2_Vt.setOnFocusChangeListener(handlefocus );



        ebteda_ffz2_Vr.setOnFocusChangeListener(handlefocus );

        ebteda_ffz2_Vs.setOnFocusChangeListener(handlefocus );

        ebteda_ffz2_Vt.setOnFocusChangeListener(handlefocus );

        enteha_feder_asli2_Vr.setOnTouchListener(handleTouch);
        enteha_feder_asli2_Vs.setOnTouchListener(handleTouch);
        enteha_feder_asli2_Vt.setOnTouchListener(handleTouch);

//***********************


        jarian_fider_C_Ln.setOnTouchListener(handleTouch );
        jarian_fider_C_Lr.setOnTouchListener(handleTouch );
        jarian_fider_C_Ls.setOnTouchListener(handleTouch );
        jarian_fider_C_Lt.setOnTouchListener(handleTouch );
        jarian_fider_C_Ln.setOnTouchListener(handleTouch );
        jarian_fider_C_Lr.setOnTouchListener(handleTouch );
        jarian_fider_C_Ls.setOnTouchListener(handleTouch );
        jarian_fider_C_Lt.setOnTouchListener(handleTouch );




        jarian_fider_D_Ln.setOnTouchListener(handleTouch );

        jarian_fider_D_Lr.setOnTouchListener(handleTouch );

        jarian_fider_D_Ls.setOnTouchListener(handleTouch );

        jarian_fider_D_Lt.setOnTouchListener(handleTouch );


        jarian_fider_E_Ln.setOnTouchListener(handleTouch );

        jarian_fider_E_Lr.setOnTouchListener(handleTouch );

        jarian_fider_E_Ls.setOnTouchListener(handleTouch );

        jarian_fider_E_Lt.setOnTouchListener(handleTouch );




        jarian_kilid_asli_Ln.setOnTouchListener(handleTouch );

        jarian_kilid_asli_Lr.setOnTouchListener(handleTouch );

        jarian_kilid_asli_Ls.setOnTouchListener(handleTouch );


        jarian_kilid_asli_Lt.setOnTouchListener(handleTouch );


        enteha_feder_A_Vr.setOnTouchListener(handleTouch );

        enteha_feder_A_Vs.setOnTouchListener(handleTouch );

        enteha_feder_A_Vt.setOnTouchListener(handleTouch );


        enteha_feder_B_Vr.setOnTouchListener(handleTouch );

        enteha_feder_B_Vs.setOnTouchListener(handleTouch );

        enteha_feder_B_Vt.setOnTouchListener(handleTouch );


        enteha_feder_C_Vr.setOnTouchListener(handleTouch );

        enteha_feder_C_Vs.setOnTouchListener(handleTouch );

        enteha_feder_C_Vt.setOnTouchListener(handleTouch );


        enteha_feder_D_Vr.setOnTouchListener(handleTouch );

        enteha_feder_D_Vs.setOnTouchListener(handleTouch );

        enteha_feder_D_Vt.setOnTouchListener(handleTouch );



        ebteda_ffz_Vr.setOnTouchListener(handleTouch );

        ebteda_ffz_Vs.setOnTouchListener(handleTouch );

        ebteda_ffz_Vt.setOnTouchListener(handleTouch );

        enteha_feder_asli_Vr.setOnTouchListener(handleTouch);
        enteha_feder_asli_Vs.setOnTouchListener(handleTouch);
        enteha_feder_asli_Vt.setOnTouchListener(handleTouch);

        enteha_feder_A2_Vr.setOnTouchListener(handleTouch );

        enteha_feder_A2_Vs.setOnTouchListener(handleTouch );

        enteha_feder_A2_Vt.setOnTouchListener(handleTouch );


        enteha_feder_B2_Vr.setOnTouchListener(handleTouch );

        enteha_feder_B2_Vs.setOnTouchListener(handleTouch );

        enteha_feder_B2_Vt.setOnTouchListener(handleTouch );


        enteha_feder_C2_Vr.setOnTouchListener(handleTouch );

        enteha_feder_C2_Vs.setOnTouchListener(handleTouch );

        enteha_feder_C2_Vt.setOnTouchListener(handleTouch );


        enteha_feder_D2_Vr.setOnTouchListener(handleTouch );

        enteha_feder_D2_Vs.setOnTouchListener(handleTouch );

        enteha_feder_D2_Vt.setOnTouchListener(handleTouch );



        ebteda_ffz2_Vr.setOnTouchListener(handleTouch );

        ebteda_ffz2_Vs.setOnTouchListener(handleTouch );

        ebteda_ffz2_Vt.setOnTouchListener(handleTouch );

        enteha_feder_asli2_Vr.setOnTouchListener(handleTouch);
        enteha_feder_asli2_Vs.setOnTouchListener(handleTouch);
        enteha_feder_asli2_Vt.setOnTouchListener(handleTouch);
        save= (FloatingActionButton) findViewById(R.id.bargiri_save);
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                boolean check=new ViewData(getActivity().getApplicationContext()).Check_exist_bargiri(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid(),"TBL_Bargiri",noe_bargiri.getSelectedItemPosition() + 1);
                try {
                    tajhizeBazdid=     ((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0));

                    ((Post_H_M) StaticUtilities.tajhizeBazdidList.get(0)).Edit2(getActivity().getApplicationContext());
                }
                catch(Exception ex)
                {}
                if (check){
                    //edite
                    Bargiri bargiri=new Bargiri(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid(),rang_kilid_asli.getText().toString(),rang_fider_A.getText().toString(),
                            rang_fider_B.getText().toString(),rang_fider_C.getText().toString(),rang_fider_D.getText().toString(),jarian_kilid_asli_Lr.getText().toString(),
                            jarian_kilid_asli_Ls.getText().toString(),jarian_kilid_asli_Lt.getText().toString(),jarian_kilid_asli_Ln.getText().toString(),jarian_fider_A_Lr.getText().toString(),
                            jarian_fider_A_Ls.getText().toString(),jarian_fider_A_Lt.getText().toString(),jarian_fider_A_Ln.getText().toString(),jarian_fider_B_Lr.getText().toString(),
                            jarian_fider_B_Ls.getText().toString(),jarian_fider_B_Lt.getText().toString(),jarian_fider_B_Ln.getText().toString(),jarian_fider_C_Lr.getText().toString(),
                            jarian_fider_C_Ls.getText().toString(),jarian_fider_C_Lt.getText().toString(),jarian_fider_C_Ln.getText().toString()
                            ,jarian_fider_D_Lr.getText().toString(),jarian_fider_D_Ls.getText().toString(),jarian_fider_D_Lt.getText().toString(),jarian_fider_D_Ln.getText().toString()
                            ,jarian_fider_E_Lr.getText().toString(),jarian_fider_E_Ls.getText().toString(),jarian_fider_E_Lt.getText().toString(),jarian_fider_E_Ln.getText().toString()
                            ,ebteda_ffz_Vt.getText().toString(),
                            ebteda_ffz_Vs.getText().toString(),ebteda_ffz_Vr.getText().toString(), enteha_feder_A_Vt.getText().toString(),enteha_feder_A_Vs.getText().toString(),
                            enteha_feder_A_Vr.getText().toString()
                            ,enteha_feder_B_Vt.getText().toString(),enteha_feder_B_Vs.getText().toString(),enteha_feder_B_Vr.getText().toString()
                            ,enteha_feder_C_Vt.getText().toString(),enteha_feder_C_Vs.getText().toString(),enteha_feder_C_Vr.getText().toString()
                            ,enteha_feder_D_Vt.getText().toString(),enteha_feder_D_Vs.getText().toString(),enteha_feder_D_Vr.getText().toString()
                            ,enteha_feder_asli_Vt.getText().toString(),enteha_feder_asli_Vs.getText().toString(),enteha_feder_asli_Vr.getText().toString()
                            ,ebteda_ffz2_Vt.getText().toString(),
                            ebteda_ffz2_Vs.getText().toString(),ebteda_ffz2_Vr.getText().toString(), enteha_feder_A2_Vt.getText().toString(),enteha_feder_A2_Vs.getText().toString(),
                            enteha_feder_A2_Vr.getText().toString()
                            ,enteha_feder_B2_Vt.getText().toString(),enteha_feder_B2_Vs.getText().toString(),enteha_feder_B2_Vr.getText().toString()
                            ,enteha_feder_C2_Vt.getText().toString(),enteha_feder_C2_Vs.getText().toString(),enteha_feder_C2_Vr.getText().toString()
                            ,enteha_feder_D2_Vt.getText().toString(),enteha_feder_D2_Vs.getText().toString(),enteha_feder_D2_Vr.getText().toString()
                            ,enteha_feder_asli2_Vt.getText().toString(),enteha_feder_asli2_Vs.getText().toString(),enteha_feder_asli2_Vr.getText().toString()
                            ,String.valueOf( noe_kabl_asli.getSelectedItemPosition()),maghta_kabl_asli.getText().toString(),String.valueOf( noe_kabl_A.getSelectedItemPosition()),maghta_kabl_A.getText().toString(),String.valueOf( noe_kabl_B.getSelectedItemPosition()),maghta_kabl_B.getText().toString(),String.valueOf( noe_kabl_C.getSelectedItemPosition()),maghta_kabl_C.getText().toString(),String.valueOf( noe_kabl_D.getSelectedItemPosition()),maghta_kabl_D.getText().toString(),String.valueOf( noe_kabl_E.getSelectedItemPosition()),maghta_kabl_E.getText().toString()
                    );

                    if (bargiri.Edit(getActivity().getApplicationContext(),noe_bargiri.getSelectedItemPosition() + 1)==1){
                        Snackbar snackbar= Snackbar.make(v, "ویرایش اطلاعات با موفقیت انجام شد.", Snackbar.LENGTH_LONG);
                        View view1=snackbar.getView();
                        view1.setBackgroundColor(getResources().getColor(R.color.common_google_signin_btn_text_light_pressed));
                        snackbar.show();

                    }else {
                        Snackbar snackbar= Snackbar.make(v, "خطا در ثبت اطلاعات", Snackbar.LENGTH_LONG);
                        View view1=snackbar.getView();

                        snackbar.show();
                    }



                }else {
                    //add
                    Bargiri bargiri=new Bargiri(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid(),rang_kilid_asli.getText().toString(),rang_fider_A.getText().toString(),
                            rang_fider_B.getText().toString(),rang_fider_C.getText().toString(),rang_fider_D.getText().toString(),jarian_kilid_asli_Lr.getText().toString(),
                            jarian_kilid_asli_Ls.getText().toString(),jarian_kilid_asli_Lt.getText().toString(),jarian_kilid_asli_Ln.getText().toString(),jarian_fider_A_Lr.getText().toString(),
                            jarian_fider_A_Ls.getText().toString(),jarian_fider_A_Lt.getText().toString(),jarian_fider_A_Ln.getText().toString(),jarian_fider_B_Lr.getText().toString(),
                            jarian_fider_B_Ls.getText().toString(),jarian_fider_B_Lt.getText().toString(),jarian_fider_B_Ln.getText().toString(),jarian_fider_C_Lr.getText().toString(),
                            jarian_fider_C_Ls.getText().toString(),jarian_fider_C_Lt.getText().toString(),jarian_fider_C_Ln.getText().toString()
                            ,jarian_fider_D_Lr.getText().toString(),jarian_fider_D_Ls.getText().toString(),jarian_fider_D_Lt.getText().toString(),jarian_fider_D_Ln.getText().toString()
                            ,jarian_fider_E_Lr.getText().toString(),jarian_fider_E_Ls.getText().toString(),jarian_fider_E_Lt.getText().toString(),jarian_fider_E_Ln.getText().toString()
                            ,ebteda_ffz_Vt.getText().toString(),
                            ebteda_ffz_Vs.getText().toString(),ebteda_ffz_Vr.getText().toString(), enteha_feder_A_Vt.getText().toString(),enteha_feder_A_Vs.getText().toString(),
                            enteha_feder_A_Vr.getText().toString()
                            ,enteha_feder_B_Vt.getText().toString(),enteha_feder_B_Vs.getText().toString(),enteha_feder_B_Vr.getText().toString()
                            ,enteha_feder_C_Vt.getText().toString(),enteha_feder_C_Vs.getText().toString(),enteha_feder_C_Vr.getText().toString()
                            ,enteha_feder_D_Vt.getText().toString(),enteha_feder_D_Vs.getText().toString(),enteha_feder_D_Vr.getText().toString()
                            ,enteha_feder_asli_Vt.getText().toString(),enteha_feder_asli_Vs.getText().toString(),enteha_feder_asli_Vr.getText().toString()
                            ,ebteda_ffz2_Vt.getText().toString(),
                            ebteda_ffz2_Vs.getText().toString(),ebteda_ffz2_Vr.getText().toString(), enteha_feder_A2_Vt.getText().toString(),enteha_feder_A2_Vs.getText().toString(),
                            enteha_feder_A2_Vr.getText().toString()
                            ,enteha_feder_B2_Vt.getText().toString(),enteha_feder_B2_Vs.getText().toString(),enteha_feder_B2_Vr.getText().toString()
                            ,enteha_feder_C2_Vt.getText().toString(),enteha_feder_C2_Vs.getText().toString(),enteha_feder_C2_Vr.getText().toString()
                            ,enteha_feder_D2_Vt.getText().toString(),enteha_feder_D2_Vs.getText().toString(),enteha_feder_D2_Vr.getText().toString()
                            ,enteha_feder_asli2_Vt.getText().toString(),enteha_feder_asli2_Vs.getText().toString(),enteha_feder_asli2_Vr.getText().toString()
                            ,String.valueOf( noe_kabl_asli.getSelectedItemPosition()),maghta_kabl_asli.getText().toString(),String.valueOf( noe_kabl_A.getSelectedItemPosition()),maghta_kabl_A.getText().toString(),String.valueOf( noe_kabl_B.getSelectedItemPosition()),maghta_kabl_B.getText().toString(),String.valueOf( noe_kabl_C.getSelectedItemPosition()),maghta_kabl_C.getText().toString(),String.valueOf( noe_kabl_D.getSelectedItemPosition()),maghta_kabl_D.getText().toString(),String.valueOf( noe_kabl_E.getSelectedItemPosition()),maghta_kabl_E.getText().toString()
                    );

                    bargiri.setCode_tajhiz(tajhizeBazdid.getCode_post_tozi());
                    bargiri.setCode_ekip(StaticUtilities.user.getCode_ekip());
                    bargiri.setNoe_bargiri(noe_bargiri.getSelectedItemPosition() + 1);
                    if (bargiri.add(getActivity().getApplicationContext())){

                        Snackbar snackbar= Snackbar.make(v, " اطلاعات با موفقیت ثبت شد.", Snackbar.LENGTH_LONG);
                        View view1=snackbar.getView();




                        snackbar.show();
                    }else {
                        Snackbar snackbar= Snackbar.make(v, "خطا در ثبت اطلاعات", Snackbar.LENGTH_LONG);
                        View view1=snackbar.getView();




                        snackbar.show();
                    }

                }


            }
        });
        show_bargiri(1);
        //show_bargiri


    }
    private void show_bargiri(int noe_bargiri)
    {
        Bargiri bargiri=null;
        try {
            bargiri= new ViewData(getActivity().getApplicationContext()).bargiri_display(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid(),noe_bargiri);
        }
        catch (Exception ex)
        {
            int z=0;

        }

        if (bargiri!=null){
            rang_kilid_asli.setText(bargiri.getRang_kilid_asli());
            rang_fider_A.setText(bargiri.getRang_fider_A());
            rang_fider_B.setText(bargiri.getRang_fider_B());
            rang_fider_C.setText(bargiri.getRang_fider_C());
            rang_fider_D.setText(bargiri.getRang_fider_D());
            //table2
            jarian_kilid_asli_Lr.setText(bargiri.getJarian_kilid_asli_Lr());
            jarian_kilid_asli_Ls.setText(bargiri.getJarian_kilid_asli_Ls());
            jarian_kilid_asli_Lt.setText(bargiri.getJarian_kilid_asli_Lt());
            jarian_kilid_asli_Ln.setText(bargiri.getJarian_kilid_asli_Ln());

            jarian_fider_A_Lr.setText(bargiri.getJarian_fider_A_Lr());
            jarian_fider_A_Ls.setText(bargiri.getJarian_fider_A_Ls());
            jarian_fider_A_Lt.setText(bargiri.getJarian_fider_A_Lt());
            jarian_fider_A_Ln.setText(bargiri.getJarian_fider_A_Ln());

            jarian_fider_B_Lr.setText(bargiri.getJarian_fider_B_Lr());
            jarian_fider_B_Ls.setText(bargiri.getJarian_fider_B_Ls());
            jarian_fider_B_Lt.setText(bargiri.getJarian_fider_B_Lt());
            jarian_fider_B_Ln.setText(bargiri.getJarian_fider_B_Ln());

            jarian_fider_C_Lr.setText(bargiri.getJarian_fider_C_Lr());
            jarian_fider_C_Ls.setText(bargiri.getJarian_fider_C_Ls());
            jarian_fider_C_Lt.setText(bargiri.getJarian_fider_C_Lt());
            jarian_fider_C_Ln.setText(bargiri.getJarian_fider_C_Ln());

            jarian_fider_D_Lr.setText(bargiri.getJarian_fider_D_Lr());
            jarian_fider_D_Ls.setText(bargiri.getJarian_fider_D_Ls());
            jarian_fider_D_Lt.setText(bargiri.getJarian_fider_D_Lt());
            jarian_fider_D_Ln.setText(bargiri.getJarian_fider_D_Ln());

            jarian_fider_E_Lr.setText(bargiri.getJarian_fider_E_Lr());
            jarian_fider_E_Ls.setText(bargiri.getJarian_fider_E_Ls());
            jarian_fider_E_Lt.setText(bargiri.getJarian_fider_E_Lt());
            jarian_fider_E_Ln.setText(bargiri.getJarian_fider_E_Ln());

            //table3
            ebteda_ffz_Vt.setText(bargiri.getEbteda_ffz_Vt());
            ebteda_ffz_Vs.setText(bargiri.getEbteda_ffz_Vs());
            ebteda_ffz_Vr.setText(bargiri.getEbteda_ffz_Vr());
            enteha_feder_asli_Vt.setText(bargiri.getEnteha_feder_asli_Vt());
            enteha_feder_asli_Vs.setText(bargiri.getEnteha_feder_asli_Vs());
            enteha_feder_asli_Vr.setText(bargiri.getEnteha_feder_asli_Vr());
            enteha_feder_A_Vt.setText(bargiri.getEnteha_feder_A_Vt());
            enteha_feder_A_Vs.setText(bargiri.getEnteha_feder_A_Vs());
            enteha_feder_A_Vr.setText(bargiri.getEnteha_feder_A_Vr());

            enteha_feder_B_Vt.setText(bargiri.getEnteha_feder_B_Vt());
            enteha_feder_B_Vs.setText(bargiri.getEnteha_feder_B_Vs());
            enteha_feder_B_Vr.setText(bargiri.getEnteha_feder_B_Vr());

            enteha_feder_C_Vt.setText(bargiri.getEnteha_feder_C_Vt());
            enteha_feder_C_Vs.setText(bargiri.getEnteha_feder_C_Vs());
            enteha_feder_C_Vr.setText(bargiri.getEnteha_feder_C_Vr());

            enteha_feder_D_Vt.setText(bargiri.getEnteha_feder_D_Vt());
            enteha_feder_D_Vs.setText(bargiri.getEnteha_feder_D_Vs());
            enteha_feder_D_Vr.setText(bargiri.getEnteha_feder_D_Vr());

            ebteda_ffz2_Vt.setText(bargiri.getEbteda_ffz2_Vt());
            ebteda_ffz2_Vs.setText(bargiri.getEbteda_ffz2_Vs());
            ebteda_ffz2_Vr.setText(bargiri.getEbteda_ffz2_Vr());

            enteha_feder_asli2_Vt.setText(bargiri.getEnteha_feder_asli2_Vt());
            enteha_feder_asli2_Vs.setText(bargiri.getEnteha_feder_asli2_Vs());
            enteha_feder_asli2_Vr.setText(bargiri.getEnteha_feder_asli2_Vr());
            enteha_feder_A2_Vt.setText(bargiri.getEnteha_feder_A2_Vt());
            enteha_feder_A2_Vs.setText(bargiri.getEnteha_feder_A2_Vs());
            enteha_feder_A2_Vr.setText(bargiri.getEnteha_feder_A2_Vr());

            enteha_feder_B2_Vt.setText(bargiri.getEnteha_feder_B2_Vt());
            enteha_feder_B2_Vs.setText(bargiri.getEnteha_feder_B2_Vs());
            enteha_feder_B2_Vr.setText(bargiri.getEnteha_feder_B2_Vr());

            enteha_feder_C2_Vt.setText(bargiri.getEnteha_feder_C2_Vt());
            enteha_feder_C2_Vs.setText(bargiri.getEnteha_feder_C2_Vs());
            enteha_feder_C2_Vr.setText(bargiri.getEnteha_feder_C2_Vr());

            enteha_feder_D2_Vt.setText(bargiri.getEnteha_feder_D2_Vt());
            enteha_feder_D2_Vs.setText(bargiri.getEnteha_feder_D2_Vs());
            enteha_feder_D2_Vr.setText(bargiri.getEnteha_feder_D2_Vr());

            maghta_kabl_asli.setText(bargiri.getMaghta_kabl_asli());
            maghta_kabl_A.setText(bargiri.getMaghta_kabl_A());
            maghta_kabl_B.setText(bargiri.getMaghta_kabl_B());
            maghta_kabl_C.setText(bargiri.getMaghta_kabl_C());
            maghta_kabl_D.setText(bargiri.getMaghta_kabl_D());
            maghta_kabl_E.setText(bargiri.getMaghta_kabl_E());
            try {
                noe_kabl_asli.setSelection(Integer.valueOf(bargiri.getNoe_kabl_asli()));
                noe_kabl_A.setSelection(Integer.valueOf(bargiri.getNoe_kabl_A()));
                noe_kabl_B.setSelection(Integer.valueOf(bargiri.getNoe_kabl_B()));
                noe_kabl_C.setSelection(Integer.valueOf(bargiri.getNoe_kabl_C()));
                noe_kabl_D.setSelection(Integer.valueOf(bargiri.getNoe_kabl_D()));
                noe_kabl_E.setSelection(Integer.valueOf(bargiri.getNoe_kabl_E()));
            }
            catch (Exception ex)
            {}


        }
        else
        {
            rang_kilid_asli.setText("");
            rang_fider_A.setText("");
            rang_fider_B.setText("");
            rang_fider_C.setText("");
            rang_fider_D.setText("");
            //table2
            jarian_kilid_asli_Lr.setText("");
            jarian_kilid_asli_Ls.setText("");
            jarian_kilid_asli_Lt.setText("");
            jarian_kilid_asli_Ln.setText("");

            jarian_fider_A_Lr.setText("");
            jarian_fider_A_Ls.setText("");
            jarian_fider_A_Lt.setText("");
            jarian_fider_A_Ln.setText("");

            jarian_fider_B_Lr.setText("");
            jarian_fider_B_Ls.setText("");
            jarian_fider_B_Lt.setText("");
            jarian_fider_B_Ln.setText("");

            jarian_fider_C_Lr.setText("");
            jarian_fider_C_Ls.setText("");
            jarian_fider_C_Lt.setText("");
            jarian_fider_C_Ln.setText("");

            jarian_fider_D_Lr.setText("");
            jarian_fider_D_Ls.setText("");
            jarian_fider_D_Lt.setText("");
            jarian_fider_D_Ln.setText("");

            jarian_fider_E_Lr.setText("");
            jarian_fider_E_Ls.setText("");
            jarian_fider_E_Lt.setText("");
            jarian_fider_E_Ln.setText("");

            //table3
            ebteda_ffz_Vt.setText("");
            ebteda_ffz_Vs.setText("");
            ebteda_ffz_Vr.setText("");
            enteha_feder_asli_Vt.setText("");
            enteha_feder_asli_Vs.setText("");
            enteha_feder_asli_Vr.setText("");
            enteha_feder_asli2_Vt.setText("");
            enteha_feder_asli2_Vs.setText("");
            enteha_feder_asli2_Vr.setText("");
            enteha_feder_A_Vt.setText("");
            enteha_feder_A_Vs.setText("");
            enteha_feder_A_Vr.setText("");

            enteha_feder_B_Vt.setText("");
            enteha_feder_B_Vs.setText("");
            enteha_feder_B_Vr.setText("");

            enteha_feder_C_Vt.setText("");
            enteha_feder_C_Vs.setText("");
            enteha_feder_C_Vr.setText("");

            enteha_feder_D_Vt.setText("");
            enteha_feder_D_Vs.setText("");
            enteha_feder_D_Vr.setText("");

            ebteda_ffz2_Vt.setText("");
            ebteda_ffz2_Vs.setText("");
            ebteda_ffz2_Vr.setText("");

            enteha_feder_A2_Vt.setText("");
            enteha_feder_A2_Vs.setText("");
            enteha_feder_A2_Vr.setText("");

            enteha_feder_B2_Vt.setText("");
            enteha_feder_B2_Vs.setText("");
            enteha_feder_B2_Vr.setText("");

            enteha_feder_C2_Vt.setText("");
            enteha_feder_C2_Vs.setText("");
            enteha_feder_C2_Vr.setText("");

            enteha_feder_D2_Vt.setText("");
            enteha_feder_D2_Vs.setText("");
            enteha_feder_D2_Vr.setText("");

            maghta_kabl_asli.setText("");
            maghta_kabl_A.setText("");
            maghta_kabl_B.setText("");
            maghta_kabl_C.setText("");
            maghta_kabl_D.setText("");
            maghta_kabl_E.setText("");
            try {
                noe_kabl_asli.setSelection(0);
                noe_kabl_A.setSelection(0);
                noe_kabl_B.setSelection(0);
                noe_kabl_C.setSelection(0);
                noe_kabl_D.setSelection(0);
                noe_kabl_E.setSelection(0);
            }
            catch (Exception ex)
            {}
        }
    }


    private void define(){

        rang_kilid_asli= (EditText) findViewById(R.id.rang_kilid_asli);
        rang_fider_A= (EditText) findViewById(R.id.rang_fider_A);
        rang_fider_B= (EditText) findViewById(R.id.rang_fider_B);
        rang_fider_C= (EditText) findViewById(R.id.rang_fider_C);
        rang_fider_D= (EditText) findViewById(R.id.rang_fider_D);

        jarian_kilid_asli_Lr= (EditText) findViewById(R.id.jarian_kilid_asli_Lr);
        jarian_kilid_asli_Ls= (EditText) findViewById(R.id.jarian_kilid_asli_Ls);
        jarian_kilid_asli_Lt= (EditText) findViewById(R.id.jarian_kilid_asli_Lt);
        jarian_kilid_asli_Ln= (EditText) findViewById(R.id.jarian_kilid_asli_Ln);

        jarian_fider_A_Lr= (EditText) findViewById(R.id.jarian_fider_A_Lr);
        jarian_fider_A_Ls= (EditText) findViewById(R.id.jarian_fider_A_Ls);
        jarian_fider_A_Lt= (EditText) findViewById(R.id.jarian_fider_A_Lt);
        jarian_fider_A_Ln= (EditText) findViewById(R.id.jarian_fider_A_Ln);

        jarian_fider_B_Lr= (EditText) findViewById(R.id.jarian_fider_B_Lr);
        jarian_fider_B_Ls= (EditText) findViewById(R.id.jarian_fider_B_Ls);
        jarian_fider_B_Lt= (EditText) findViewById(R.id.jarian_fider_B_Lt);
        jarian_fider_B_Ln= (EditText) findViewById(R.id.jarian_fider_B_Ln);

        jarian_fider_C_Lr= (EditText) findViewById(R.id.jarian_fider_C_Lr);
        jarian_fider_C_Ls= (EditText) findViewById(R.id.jarian_fider_C_Ls);
        jarian_fider_C_Lt= (EditText) findViewById(R.id.jarian_fider_C_Lt);
        jarian_fider_C_Ln= (EditText) findViewById(R.id.jarian_fider_C_Ln);

        jarian_fider_D_Lr= (EditText) findViewById(R.id.jarian_fider_D_Lr);
        jarian_fider_D_Ls= (EditText) findViewById(R.id.jarian_fider_D_Ls);
        jarian_fider_D_Lt= (EditText) findViewById(R.id.jarian_fider_D_Lt);
        jarian_fider_D_Ln= (EditText) findViewById(R.id.jarian_fider_D_Ln);

        jarian_fider_E_Lr= (EditText) findViewById(R.id.jarian_fider_E_Lr);
        jarian_fider_E_Ls= (EditText) findViewById(R.id.jarian_fider_E_Ls);
        jarian_fider_E_Lt= (EditText) findViewById(R.id.jarian_fider_E_Lt);
        jarian_fider_E_Ln= (EditText) findViewById(R.id.jarian_fider_E_Ln);

        ebteda_ffz_Vt= (EditText) findViewById(R.id.ebteda_ffz_Vt);
        ebteda_ffz_Vs= (EditText) findViewById(R.id.ebteda_ffz_Vs);
        ebteda_ffz_Vr= (EditText) findViewById(R.id.ebteda_ffz_Vr);

        enteha_feder_A_Vt= (EditText) findViewById(R.id.enteha_feder_A_Vt);
        enteha_feder_A_Vs= (EditText) findViewById(R.id.enteha_feder_A_Vs);
        enteha_feder_A_Vr= (EditText) findViewById(R.id.enteha_feder_A_Vr);

        enteha_feder_B_Vt= (EditText) findViewById(R.id.enteha_feder_B_Vt);
        enteha_feder_B_Vs= (EditText) findViewById(R.id.enteha_feder_B_Vs);
        enteha_feder_B_Vr= (EditText) findViewById(R.id.enteha_feder_B_Vr);
        enteha_feder_C_Vt= (EditText) findViewById(R.id.enteha_feder_C_Vt);
        enteha_feder_C_Vs= (EditText) findViewById(R.id.enteha_feder_C_Vs);
        enteha_feder_C_Vr= (EditText) findViewById(R.id.enteha_feder_C_Vr);

        enteha_feder_D_Vt= (EditText) findViewById(R.id.enteha_feder_D_Vt);
        enteha_feder_D_Vs= (EditText) findViewById(R.id.enteha_feder_D_Vs);
        enteha_feder_D_Vr= (EditText) findViewById(R.id.enteha_feder_D_Vr);


        ebteda_ffz2_Vt= (EditText) findViewById(R.id.ebteda_ffz2_Vt);
        ebteda_ffz2_Vs= (EditText) findViewById(R.id.ebteda_ffz2_Vs);
        ebteda_ffz2_Vr= (EditText) findViewById(R.id.ebteda_ffz2_Vr);

        enteha_feder_A2_Vt= (EditText) findViewById(R.id.enteha_feder_A2_Vt);
        enteha_feder_A2_Vs= (EditText) findViewById(R.id.enteha_feder_A2_Vs);
        enteha_feder_A2_Vr= (EditText) findViewById(R.id.enteha_feder_A2_Vr);

        enteha_feder_B2_Vt= (EditText) findViewById(R.id.enteha_feder_B2_Vt);
        enteha_feder_B2_Vs= (EditText) findViewById(R.id.enteha_feder_B2_Vs);
        enteha_feder_B2_Vr= (EditText) findViewById(R.id.enteha_feder_B2_Vr);
        enteha_feder_C2_Vt= (EditText) findViewById(R.id.enteha_feder_C2_Vt);
        enteha_feder_C2_Vs= (EditText) findViewById(R.id.enteha_feder_C2_Vs);
        enteha_feder_C2_Vr= (EditText) findViewById(R.id.enteha_feder_C2_Vr);

        enteha_feder_D2_Vt= (EditText) findViewById(R.id.enteha_feder_D2_Vt);
        enteha_feder_D2_Vs= (EditText) findViewById(R.id.enteha_feder_D2_Vs);
        enteha_feder_D2_Vr= (EditText) findViewById(R.id.enteha_feder_D2_Vr);

        enteha_feder_asli_Vt= (EditText) findViewById(R.id.enteha_feder_asli_Vt);
        enteha_feder_asli_Vs= (EditText) findViewById(R.id.enteha_feder_asli_Vs);
        enteha_feder_asli_Vr= (EditText) findViewById(R.id.enteha_feder_asli_Vr);

        enteha_feder_asli2_Vt= (EditText) findViewById(R.id.enteha_feder_asli2_Vt);
        enteha_feder_asli2_Vs= (EditText) findViewById(R.id.enteha_feder_asli2_Vs);
        enteha_feder_asli2_Vr= (EditText) findViewById(R.id.enteha_feder_asli2_Vr);

        maghta_kabl_asli= (EditText) findViewById(R.id.maghta_kabl_asli);
        maghta_kabl_A= (EditText) findViewById(R.id.maghta_kabl_A);
        maghta_kabl_B= (EditText) findViewById(R.id.maghta_kabl_B);
        maghta_kabl_C= (EditText) findViewById(R.id.maghta_kabl_C);
        maghta_kabl_D= (EditText) findViewById(R.id.maghta_kabl_D);
        maghta_kabl_E= (EditText) findViewById(R.id.maghta_kabl_E);
        noe_kabl_asli= (Spinner) findViewById(R.id.noe_kabl_asli);

        noe_kabl_A= (Spinner) findViewById(R.id.noe_kabl_A);
        noe_kabl_B= (Spinner) findViewById(R.id.noe_kabl_B);
        noe_kabl_C= (Spinner) findViewById(R.id.noe_kabl_C);
        noe_kabl_D= (Spinner) findViewById(R.id.noe_kabl_D);
        noe_kabl_E= (Spinner) findViewById(R.id.noe_kabl_E);



        Date date = new Date();
        String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());

    }


    private void Edit_Post()
    {

    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_bargiri, container, false);
        this.view=view;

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
