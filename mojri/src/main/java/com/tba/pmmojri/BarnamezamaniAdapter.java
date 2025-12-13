package com.tba.pmmojri;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.NumberPicker;
import android.widget.TextView;

import java.util.List;

/**
 * Created by This on 12/28/2015.
 */
public class BarnamezamaniAdapter extends BaseAdapter {
    private Context context;
private NumberPicker nptedad=null;
    private List<Zamanbandi> list_kala;
    private TextView t;
    public BarnamezamaniAdapter(Context context, List<Zamanbandi> list) {
        this.context = context;
        this.list_kala = list;
    }

    public View getView(final int position, final View convertView, final ViewGroup parent)
    {

        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

       final View gridView;

        if (convertView == null)
        {
            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.barnamezamnai_item, parent,false);
            // set value into textview

        }
         else
                    {
            gridView = (View) convertView;

        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvonvan);
        textView.setText(list_kala.get(position).toString());

        final ImageButton im_sabteirad=(ImageButton) gridView.findViewById(R.id.im_canceltamir);
        im_sabteirad.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {

                //   int tedad = Integer.valueOf(ettedad.getText().toString());
                try {

                    im_sabteirad.setEnabled(false);
                    gridView.setVisibility(View.INVISIBLE);
                    Zamanbandi kala=(Zamanbandi) list_kala.get(position);

                    try {

                    }
                    catch (Exception ex)
                    {

                    }
                } catch (Exception ex) {

                }


            }


        });
        return gridView;
    }


    @Override
    public int getCount() {
        return list_kala.size();
    }

    @Override
    public Object getItem(int position) {
        return list_kala.get(position);
    }
    public Object getTedad(int position) {

        return nptedad.getValue();
    }
    @Override
    public long getItemId(int position) {
        return 1;
    }


}

