package com.tba.pmbargiri;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

/**
 * Created by This on 12/28/2015.
 */
public class KalairadAdapter extends BaseAdapter {
    private Context context;

    private List<KalaIrad> list_kalairad;
    private TextView t;
    public KalairadAdapter(Context context, List<KalaIrad> list) {
        this.context = context;
        this.list_kalairad = list;
    }

    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View gridView;

        if (convertView == null) {

            gridView = new View(context);

            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.kalairad_item_bargiri, parent,false);

        } else {
            gridView = (View) convertView;
        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvnamekala);
        textView.setText(list_kalairad.get(position).getName_kala());
        TextView tvtedad = (TextView) gridView
                .findViewById(R.id.tvtedadkala);
        try {
            tvtedad.setText(String.valueOf( list_kalairad.get(position).getTedad()));
        }
        catch(Exception ex)
        {
            int i=0;
        }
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
        return list_kalairad.size();
    }

    @Override
    public Object getItem(int position) {
        return list_kalairad.get(position);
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

