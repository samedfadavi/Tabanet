package com.tba.pmbargiri;

import androidx.fragment.app.Fragment;
import android.os.Bundle;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;

import java.util.List;

/**
 * Created by This on 12/23/2015.
 */
public class IradFragment extends Fragment {

    public   int code_tajhiz=542280;
    public IradeTajhiz iradeTajhiz=null;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_bazdid_bargiri,container,false);
        final GridView gv_iradetajhiz=(GridView)view.findViewById(R.id.gv_iradetajhiz);
        List<IradeTajhiz> list=new ViewData(this.getActivity().getApplicationContext()).List_IradeTajhiz(0,code_tajhiz);
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
        //gv_iradetajhiz.setAdapter(dataAdapter);
        gv_iradetajhiz.setAdapter( new IradatAdapter(this.getActivity(), list));

        gv_iradetajhiz.setSelection(0);
        try {
            gv_iradetajhiz.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    //String item=  gv_iradetajhiz.getItemAtPosition(position).getClass().toString();
                    iradeTajhiz = (IradeTajhiz) gv_iradetajhiz.getItemAtPosition(position);
                    ((BazdidActivity) getActivity()).iradeTajhiz = iradeTajhiz;
                    StaticUtilities.iradeTajhiz = iradeTajhiz;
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


        return view;
    }
}
