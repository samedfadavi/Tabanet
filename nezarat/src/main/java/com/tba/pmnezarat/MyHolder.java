package com.tba.pmnezarat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;

import com.unnamed.b.atv.model.TreeNode;

/**
 * Created by This on 02/15/2016.
 */
public class MyHolder extends TreeNode.BaseNodeViewHolder<MyHolder.IconTreeItem> {


    public MyHolder(Context context) {
        super(context);
    }

    @Override
    public View createNodeView(TreeNode node, IconTreeItem value) {
        final LayoutInflater inflater = LayoutInflater.from(context);
        final View view = inflater.inflate(R.layout.kalairad_item_nezarat, null, false);

        return  view;


    }

    public static class IconTreeItem {
        public int icon;
        public String text;
    }
}