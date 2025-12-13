package com.tba.pm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by This on 03/03/2016.
 */
public class IradeTajhizAdapter extends BaseExpandableListAdapter {
    private  ArrayList<TajhizeBazdid> tajhizeBazdids;
    public  IradeTajhizAdapter(ArrayList<TajhizeBazdid> tajhizeBazdids)
    {
        this.tajhizeBazdids=tajhizeBazdids;


    }
    @Override
    public int getGroupCount() {
        return tajhizeBazdids.size();
    }

    @Override
    public int getChildrenCount(int groupPosition) {
        return tajhizeBazdids.get(groupPosition).getIradeTajhizs().size();
    }

    @Override
    public Object getGroup(int groupPosition) {
        return tajhizeBazdids.get(groupPosition);
    }

    @Override
    public Object getChild(int groupPosition, int childPosition) {
        return tajhizeBazdids.get(groupPosition).getIradeTajhizs().get(childPosition);
    }

    @Override
    public long getGroupId(int groupPosition) {
        return tajhizeBazdids.get(groupPosition).getCode_bazdid();
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return tajhizeBazdids.get(groupPosition).getIradeTajhizs().get(childPosition).get_code_Iradetajhiz();
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {

        LayoutInflater inflater = (LayoutInflater) parent.getContext()
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View gridView;

        if (convertView == null) {

            gridView = new View(parent.getContext());

            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.irad_item_bazdid_bazdid, parent,false);



        } else {
            gridView = (View) convertView;
        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvirad);

        textView.setText( tajhizeBazdids.get(groupPosition).toString().replace("/null/","/"));
        return gridView;
    }

    @Override
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {


        LayoutInflater inflater = (LayoutInflater) parent.getContext()
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View gridView;

        if (convertView == null) {

            gridView = new View(parent.getContext());

            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.irad_item_bazdid_bazdid, parent,false);




            // set value into textview
            TextView textView = (TextView) gridView
                    .findViewById(R.id.tvirad);
            textView.setText( tajhizeBazdids.get(groupPosition).getIradeTajhizs().get(childPosition).getName_irad());

        } else {
            gridView = (View) convertView;
        }

        return gridView;
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return false;
    }
}
