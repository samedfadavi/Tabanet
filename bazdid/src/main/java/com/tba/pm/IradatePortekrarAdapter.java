package com.tba.pm;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Date;
import java.util.List;

/**
 * Created by This on 12/28/2015.
 */
public class IradatePortekrarAdapter extends BaseAdapter {
    private Context context;

    private List<IradePortekrar> list_irad;
    List<Olaviat> list_olaviat;
    private TextView t;
    int pos=0;
    Dialog dialog;
    public IradatePortekrarAdapter(Context context, List<IradePortekrar> list,Dialog dialog) {
        this.context = context;
        this.list_irad = list;
        list_olaviat=new ViewData(context).List_Olaviat();
        this.dialog=dialog;

    }
    //9117438891
    public View getView(int position, View convertView, ViewGroup parent)
    {

        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        final View gridView;

        if (convertView == null) {

            // gridView = new View(context);

            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.iradeportekrar_item_bazdid, parent,false);







        } else {
            gridView = (View) convertView;
        }
        final IradePortekrar irad=list_irad.get(position);

        // set value into textview
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvirad);
        textView.setText(irad.toString().replace("/null/","/"));
        final Spinner spolaviat1 = (Spinner) gridView.findViewById(R.id.sp_olaviat1);
        final Spinner spolaviat2 = (Spinner) gridView.findViewById(R.id.sp_olaviat2);
        final Spinner spolaviat3 = (Spinner) gridView.findViewById(R.id.sp_olaviat3);
        final  int olaviat1,olaviat2,olaviat3;
        olaviat1=irad.getOlaviat1();
        olaviat2=irad.getOlaviat2();
        olaviat3=irad.getOlaviat3();

        ArrayAdapter<Olaviat> dataAdapter = new ArrayAdapter<Olaviat>(context,R.layout.spinner_item, list_olaviat);
        dataAdapter.setDropDownViewResource(R.layout.spinner_item);
        try {
            spolaviat1.setAdapter(dataAdapter);
            spolaviat2.setAdapter(dataAdapter);
            spolaviat3.setAdapter(dataAdapter);
            for(int i=0;i<list_olaviat.size();i++) {

                if(list_olaviat.get(i).get_code_Olaviat()==olaviat1)
                {
                    spolaviat1.setSelection(i);

                }
                if(list_olaviat.get(i).get_code_Olaviat()==olaviat2)
                {
                    spolaviat2.setSelection(i);

                }
                if(list_olaviat.get(i).get_code_Olaviat()==olaviat3)
                {
                    spolaviat3.setSelection(i);

                }
            }


        }
        catch(Exception ex)
        {
            int i=0;
        }

        final CheckBox cbkhamoshi = (CheckBox) gridView.findViewById(R.id.cbkhamoshi);
        final CheckBox cbtermo = (CheckBox) gridView.findViewById(R.id.cbtermo);
        final CheckBox cbkhategarm = (CheckBox) gridView.findViewById(R.id.cbkhategarm);
        final CheckBox cbkanonekhatar = (CheckBox) gridView.findViewById(R.id.cbkanonekhatar);
        final EditText ettedad= (EditText) gridView.findViewById(R.id.tvtedad_irad);
        if (irad.getTermo() == 1)
            cbtermo.setChecked(true);
        else
            cbtermo.setChecked(false);
        if (irad.getKhamoshi() == 1)
            cbkhamoshi.setChecked(true);
        else
            cbkhamoshi.setChecked(false);

        if (irad.getKhategarm() == 1)
            cbkhategarm.setChecked(true);
        else
            cbkhategarm.setChecked(false);
        if(irad.getKanonekhatar()==1)
            cbkanonekhatar.setChecked(true);
        else
            cbkanonekhatar.setChecked(false);
        ettedad.setText(String.valueOf(irad.getTedad()));
        final ImageButton im_sabteirad=(ImageButton) gridView.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int khamoshi = 0;
                if (cbkhamoshi.isChecked())
                    khamoshi = 1;

                int termo = 0;
                if (cbtermo.isChecked())
                    termo = 1;

                int khategarm = 0;
                if (cbkhategarm.isChecked())
                    khategarm = 1;

                int kanonekhatar = 0;
                if (cbkanonekhatar.isChecked())
                    kanonekhatar = 1;
                //    String address =etaddress.getText().toString();
                int tedad = Integer.valueOf(ettedad.getText().toString());
                int no=StaticUtilities.Tabdile_NoeTajhiz( StaticUtilities.tajhizeBazdidList.get(0).getNoe_tajhiz());
                int olaviat1=1,olaviat2=1,olaviat3=1;
                Olaviat Olaviat1,Olaviat2,Olaviat3;
                try {
                    Olaviat1 = ((Olaviat) spolaviat1.getSelectedItem());
                    if(Olaviat1!=null)
                    olaviat1=Olaviat1.get_code_Olaviat();

                    Olaviat2 = ((Olaviat) spolaviat2.getSelectedItem());
                    if(Olaviat2!=null)
                        olaviat2=Olaviat2.get_code_Olaviat();
                    Olaviat3 = ((Olaviat) spolaviat3.getSelectedItem());
                    if(Olaviat3!=null)
                        olaviat3=Olaviat3.get_code_Olaviat();
                }
                catch (Exception ex)
                {}
                Date date = new Date();
                String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
                IradeTajhiz iradeTajhiz = new IradeTajhiz(StaticUtilities.tajhizeBazdidList.get(0).getCode_bazdid(), irad.get_code_Irad(), irad.getCode_rizirad(), "", 0, irad.getCode_ellate_irad(), khamoshi, termo, new ShamsiCalender().getCurrentShamsidate(), time, no, tedad, "", "9525",StaticUtilities.location_x,StaticUtilities.location_y,"",StaticUtilities.tajhizeBazdidList.get(0).getCode_gis(),1,1,StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz(),0,0,irad.getOlaviat(),0,khategarm,kanonekhatar,0);
                if(iradeTajhiz.Check_Exists(v.getContext()))
                {
                    Toast.makeText(v.getContext(), "این ایراد قبلا   ثبت شد", Toast.LENGTH_LONG).show();
                }
                else {
                    if (iradeTajhiz.Add(v.getContext()) == true) {
                        OlaviateIrad o1 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat1, 1, "", iradeTajhiz.get_code_Iradetajhiz());
                        OlaviateIrad o2 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat2, 2, "", iradeTajhiz.get_code_Iradetajhiz());
                        OlaviateIrad o3 = new OlaviateIrad(iradeTajhiz.getCode_bazdid(), olaviat3, 3, "", iradeTajhiz.get_code_Iradetajhiz());
                        try {
                            o1.Add(v.getContext());
                            o2.Add(v.getContext());
                            o3.Add(v.getContext());
                            iradeTajhiz.Sabte_Amar(olaviat1, olaviat2, olaviat3, v.getContext());
                            StaticUtilities.tajhizeBazdidList.get(0).BazdidShode(v.getContext());
                            im_sabteirad.setEnabled(false);
                            gridView.setVisibility(View.INVISIBLE);


                        } catch (Exception ex) {
                            int z=0;
                            z=0;

                        }
                    }
                }
            }
        });
        final ImageButton im_sabteirad2=(ImageButton) gridView.findViewById(R.id.im_sabteirad2);
        im_sabteirad2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StaticUtilities.position=position;

                            dialog.dismiss();
            }
        });
        return gridView;
    }

    private void clickedButton(TextView tv){

        int num = Integer.parseInt(tv.getText().toString());
        ++num;
        tv.setText(Integer.toString(num));

    }
    private void clickedButtonm(TextView tv){

        int num = Integer.parseInt(tv.getText().toString());
        if(num>0){
            --num;
            tv.setText(Integer.toString(num));
        }
    }
    @Override
    public int getCount() {
        return list_irad.size();
    }

    @Override
    public Object getItem(int position) {
        return list_irad.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 1;
    }
    class MyOnClickListener implements View.OnClickListener {

        public final TextView tv;

        public MyOnClickListener(TextView tv){
            this.tv=tv;
        }
        @Override
        public void onClick(View v) {
            // TODO Auto-generated method stub
            clickedButton(tv);
        }

    }
    class MyOnClickListenerm implements View.OnClickListener {

        public final TextView tv;

        public MyOnClickListenerm(TextView tv){
            this.tv=tv;
        }
        @Override
        public void onClick(View v) {
            // TODO Auto-generated method stub
            clickedButtonm(tv);
        }

    }

}
