package com.tba.pm;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.List;

public class SpinnerAdapter extends BaseAdapter{

    LayoutInflater inflter;
List<Zamanbandi> list_zamanbandi;
    public SpinnerAdapter(Context  context, List<Zamanbandi> list){


        inflter = (LayoutInflater.from(context));
        list_zamanbandi=list;
    }


    @Override
    public int getCount() {
        return list_zamanbandi.size();
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view = inflter.inflate(R.layout.spinner_item3, null);
        ImageView icon = (ImageView) view.findViewById(R.id.im_delete);
        TextView names = (TextView) view.findViewById(R.id.tv_zamanbandi);

        names.setText(list_zamanbandi.get(i).getName_zamanbandi());
        return view;
    }
}


