package com.tba.pmnezarat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.NumberPicker;
import android.widget.TextView;

import java.util.List;

/**
 * Created by This on 12/28/2015.
 */
public class KalapishnahadiAdapter extends BaseAdapter {
    private Context context;
    private NumberPicker nptedad=null;
    private List<KalaPishnahadi> list_kalapishnahadi;
    private TextView t;
    private int pos=0;
    public KalapishnahadiAdapter(Context context, List<KalaPishnahadi> list) {
        this.context = context;
        this.list_kalapishnahadi = list;
    }

    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View gridView;

        if (convertView == null) {

            gridView = new View(context);


            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.kalapishnahadi_item_nezarat, parent,false);




            // set value into textview



        } else {
            gridView = (View) convertView;

        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvnamekala);
        textView.setText(list_kalapishnahadi.get(position).getName_kala());
        return gridView;
    }


    @Override
    public int getCount() {
        return list_kalapishnahadi.size();
    }

    @Override
    public Object getItem(int position) {
        return list_kalapishnahadi.get(position);
    }
    public Object getTedad(int position) {

        return nptedad.getValue();
    }
    @Override
    public long getItemId(int position) {
        return 1;
    }


}

