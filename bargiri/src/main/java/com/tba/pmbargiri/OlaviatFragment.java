package com.tba.pmbargiri;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;

import java.util.List;


public class OlaviatFragment extends Fragment {
    public  IradeTajhiz iradeTajhiz=null;
    private KalaPishnahadi kalaPishnahadi=null;
    private  KalaIrad kalaIrad=null;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
    private  boolean SabteOlaviat() {
        if (StaticUtilities.iradeTajhiz != null) {
            OlaviateIrad o1 = new OlaviateIrad(StaticUtilities.iradeTajhiz.getCode_bazdid(), olaviat1, 1, "", StaticUtilities.iradeTajhiz.get_code_Iradetajhiz());
            OlaviateIrad o2 = new OlaviateIrad(StaticUtilities.iradeTajhiz.getCode_bazdid(), olaviat1, 2, "", StaticUtilities.iradeTajhiz.get_code_Iradetajhiz());
            OlaviateIrad o3 = new OlaviateIrad(StaticUtilities.iradeTajhiz.getCode_bazdid(), olaviat1, 3, "", StaticUtilities.iradeTajhiz.get_code_Iradetajhiz());
            try {
                o1.Add(this.getActivity().getApplicationContext());
                o2.Add(this.getActivity().getApplicationContext());
                o3.Add(this.getActivity().getApplicationContext());
                return true;
            } catch (Exception ex) {
                return false;
            }
        } else

            return false;


    }
    @Override
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        try {
            Set_Ellateirad();
            ImageButton im_sabteirad = (ImageButton) getView().findViewById(R.id.im_sabteolaviat);
            im_sabteirad.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SabteOlaviat();
                }
            });
        }
        catch(Exception ex)
        {}
    }

    int olaviat1=-1,olaviat2=-1,olaviat3=-1;
    private void Set_Ellateirad()
    {

        final Spinner spinner1=(Spinner) this.getView(). findViewById(R.id.sp_olaviat1);
        final Spinner spinner2=(Spinner) this.getView(). findViewById(R.id.sp_olaviat2);
        final Spinner spinner3=(Spinner) this.getView(). findViewById(R.id.sp_olaviat3);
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
            spinner2.setAdapter(dataAdapter);
            spinner3.setAdapter(dataAdapter);
        }
        catch (RuntimeException ex)
        {

        }

    }
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_olaviat,container,false);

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
