package com.tba.pmnezarat;

import android.app.Dialog;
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
public class ProjectAdapter extends BaseAdapter {
    private Context context;
private NumberPicker nptedad=null;
    private List<Project> list_project;
    private TextView t;
    public ProjectAdapter(Context context, List<Project> list) {
        this.context = context;
        this.list_project = list;
    }
    Dialog dialog_selecttajhiz=null;
    Dialog dialog_kalaproject;

   /* private  void show_kalaproject(Context context,Project project)
    {

        if(dialog_kalaproject ==null) {
            dialog_kalaproject = new Dialog(context);
            dialog_kalaproject.setTitle("کالاهای پروژه"+" "+ project.get_Onvan());
            dialog_kalaproject.setContentView(R.layout.fragment_kala_project);
*//*            WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
            lp.copyFrom(dialog_kalaproject.getWindow().getAttributes());
            lp.width = WindowManager.LayoutParams.MATCH_PARENT;
            lp.height = WindowManager.LayoutParams.MATCH_PARENT;
            dialog_kalaproject.getWindow().setAttributes(lp);*//*
            if (Build.VERSION.SDK_INT >= 17)
                dialog_kalaproject.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        final GridView gv_kalapishnahadi=(GridView) dialog_kalaproject.findViewById(R.id.gv_kalapishnahadi);
        List<KalaIrad> list=new ViewData(context).List_Kala_Project(project.get_projectid());
        gv_kalapishnahadi.setAdapter(new KalaprojectAdapter(context, list));

        dialog_kalaproject.show();

    }*/
    public View getView(final int position, final View convertView, final ViewGroup parent)
    {

        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

       final View gridView;

        if (convertView == null)
        {
            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.project_item, parent,false);
            // set value into textview

        }
         else
                    {
            gridView = (View) convertView;

        }
        TextView textView = (TextView) gridView
                .findViewById(R.id.tvonvan);
        //if(position==0)
        //textView.setText("عنوان پروژه"   +"\n"+ list_project.get(position).toString());
        //else
            textView.setText(list_project.get(position).toString());
        TextView tvdasrsadenezaratshode = (TextView) gridView
                .findViewById(R.id.tvdasrsadenezaratshode);
        //if(position==0)
        //textView.setText("عنوان پروژه"   +"\n"+ list_project.get(position).toString());
        //else
        tvdasrsadenezaratshode.setText(String.valueOf( list_project.get(position).getNezarat_shode()));
        ImageButton im_sabteirad=(ImageButton) gridView.findViewById(R.id.im_sabteirad);;
        im_sabteirad.setBackgroundColor(list_project.get(position).getColor());
textView.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Project project=(Project) list_project.get(position);

    }
});
        TextView textView2 = (TextView) gridView
                .findViewById(R.id.tvdarsade_nezarat);
      //  if(position==0)
        //    textView2.setText( "درصد برنامه ریزی شده"   +"\n"+list_project.get(position).toString());
         //else
            textView2.setText(String.valueOf( list_project.get(position).getDarsade_nezarat()));
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Project project=(Project) list_project.get(position);

            }
        });


        return gridView;
    }


    @Override
    public int getCount() {
        return list_project.size();
    }

    @Override
    public Object getItem(int position) {
        return list_project.get(position);
    }
    public Object getTedad(int position) {

        return nptedad.getValue();
    }
    @Override
    public long getItemId(int position) {
        return 1;
    }


}

