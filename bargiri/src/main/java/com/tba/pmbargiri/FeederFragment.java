package com.tba.pmbargiri;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.Date;
import java.util.List;


public class FeederFragment extends Fragment {

    private static View view;

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);

        if (isVisibleToUser)
          setdataitem();
    }
    public void onHiddenChanged(Boolean hidden) {
        super.onHiddenChanged(hidden);
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public void onResume() {
        super.onResume();
        int i = 0;

    }

    @Override
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (getView() != null)
            view = this.getView();

    }

public  void setdataitem()
{
    final GridView gv_iradetajhiz=(GridView)view.findViewById(R.id.gv_feeders);
    gv_iradetajhiz.setEmptyView(view.findViewById(R.id.emptyKalaPishnahadi));
    List<Feeder> list=new ViewData(this.getActivity().getApplicationContext()).Get_Feeder_Post(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz());
//        ArrayAdapter<IradeTajhiz> dataAdapter = new ArrayAdapter<IradeTajhiz>(this.getActivity(),android.R.layout.simple_list_item_1, list);
    //gv_iradetajhiz.setAdapter(dataAdapter);
    gv_iradetajhiz.setAdapter(new BarAdapter(this.getActivity(), list));
}
    @Override
    public void onViewCreated(final View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


    }

    int no_amaliat;
    Dialog dialog_pishnahadekala;

    private static GridView gv_feeders;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feeders, container, false);
        if (view != null)
            this.view = view;
        FloatingActionButton bargiri_save = (FloatingActionButton) this.view.findViewById(R.id.bargiri_save);
        bargiri_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//if(StaticUtilities.is_valid_pt)
{
    List<Feeder> feeders = new ViewData(getContext()).Get_Feeder_Post(StaticUtilities.tajhizeBazdidList.get(0).getCode_tajhiz());
  int code=0;
  for(int i=0;i<feeders.size();i++)
  {
      if(feeders.get(i).getCode_feeder()>code)
          code=feeders.get(i).get_Code_feeder();
  }
   try {
       gv_feeders=(GridView) view.findViewById(R.id.gv_feeders);
   }

   catch (Exception ex)
   {
   }
    new Sabte_bar().prepare_Dialog(Noe_Sabte_Bar.add_feeder, code+1, null, getActivity(),gv_feeders);
}
/*else
{
    AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
    builder.setTitle(R.string.app_name);
    builder.setIcon(R.mipmap.ic_launcher);
    builder.setMessage(" ابتدااطلاعات پست را وارد کنید.")
            .setCancelable(false)
            .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {
                    dialog.cancel();
                    return;
                }
            })
    ;
    AlertDialog alert = builder.create();
    alert.show();
}*/

            }
        });
        setdataitem();
        return view;
    }


        @Override
        public boolean onOptionsItemSelected (MenuItem item){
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
