package com.tba.pmbargiri;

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
public class KalaAdapter extends BaseAdapter {
    private Context context;
private NumberPicker nptedad=null;
    private List<Kala> list_kala;
    private TextView t;
    public KalaAdapter(Context context, List<Kala> list) {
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
            gridView = inflater.inflate(R.layout.pishnahadekala_item_bargiri, parent,false);
            // set value into textview

        }
         else
                    {
            gridView = (View) convertView;

        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvnamekala);
        textView.setText(list_kala.get(position).getName_kala());

        final ImageButton im_sabteirad=(ImageButton) gridView.findViewById(R.id.im_sabteirad);
        im_sabteirad.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {

                //   int tedad = Integer.valueOf(ettedad.getText().toString());
                try {

                    im_sabteirad.setEnabled(false);
                    gridView.setVisibility(View.INVISIBLE);
                    Kala kala=(Kala) list_kala.get(position);
                    KalaPishnahadi kalaPishnahadi=new KalaPishnahadi("","0",kala.getCode_kala(),String.valueOf( StaticUtilities.iradeTajhiz.get_code_Irad()),String.valueOf( StaticUtilities.iradeTajhiz.getCode_rizirad()));
                    try {
                        kalaPishnahadi.Add(context);
                        TextView textView = (TextView) gridView
                                .findViewById(R.id.tvtedad);
                        if (StaticUtilities.add_kalairad) {
                            int tedad = Integer.valueOf(textView.getText().toString());
                            KalaIrad kalaIrad = new KalaIrad("", "0", String.valueOf(kala.getCode_kala()), String.valueOf(StaticUtilities.iradeTajhiz.get_code_Iradetajhiz()), tedad,0,0);
                            kalaIrad.Add(context);
                        }
                        im_sabteirad.setEnabled(false);
                        gridView.setVisibility(View.INVISIBLE);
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

