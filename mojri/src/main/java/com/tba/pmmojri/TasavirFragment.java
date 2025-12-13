package com.tba.pmmojri;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.Toast;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;


/**
 * Created by This on 01/04/2016.
 */
public class TasavirFragment extends Fragment {
    View view;
    TasvireIrad tasvireIrad=null;
    private static final int CAMERA_REQUEST = 0;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
    public static byte[] convertBitmapToByteArray(Bitmap bitmap){
        int size = bitmap.getRowBytes() * bitmap.getHeight();
        ByteBuffer byteBuffer = ByteBuffer.allocate(size);
        bitmap.copyPixelsToBuffer(byteBuffer);
      byteBuffer.rewind();
        return byteBuffer.array();
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        try {
            DatabaseHandler help = new DatabaseHandler(this.getActivity());
            if (requestCode == CAMERA_REQUEST) {
                Bitmap photo = (Bitmap) data.getExtras().get("data");

/*            ImageView iv_irad=(ImageView)this.getView(). findViewById(R.id.iv_irad);
            iv_irad.setImageBitmap(photo);*/
               ByteArrayOutputStream out = new ByteArrayOutputStream();

                photo.compress(Bitmap.CompressFormat.JPEG, 100, out);
               int w= photo.getWidth();
               int h=photo.getHeight();
//                String inputPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/test.jpg";
//                FileOutputStream stream = new FileOutputStream(inputPath);


                byte photodata[] = out.toByteArray();
                Bitmap decoded = BitmapFactory.decodeStream(new ByteArrayInputStream(out.toByteArray()));
                w=decoded.getWidth();
                h=decoded.getHeight();

//                int ocnt=out.size();
//                stream.write(photodata);
//                stream.close();
                //byte photodata[] =convertBitmapToByteArray(photo);
                 //photodata = (byte[]) data.getExtras().get("data");
                TasvireIrad tasvireIrad = new TasvireIrad(0, StaticUtilities.iradeTajhiz.get_code_Iradetajhiz(), photodata,0);
                tasvireIrad.Add(this.getActivity().getApplicationContext());
                set_dataitem();
                //help.insert(ByteArr);
            }
        }
        catch(Exception ex)
        {
            Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.", Toast.LENGTH_SHORT).show();
        }
    }
    public void set_dataitem()
    {
try {
    tasvireIrad = null;
    if (StaticUtilities.iradeTajhiz != null) {
        final GridView gv_tasvireirad = (GridView) this.getView().findViewById(R.id.gv_tasvireirad);
        gv_tasvireirad.setEmptyView(this.getView().findViewById(R.id.emptyTasvireIrad));
        List<TasvireIrad> list = null;
        try {
            list = new ViewData(this.getActivity().getApplicationContext()).List_Tasvireirad(StaticUtilities.iradeTajhiz.get_code_Iradetajhiz());


/*            byte[] data=list.get(0).get_tasvireirad();
            Bitmap photo= BitmapFactory.decodeByteArray(data, 0, data.length);
            ImageView iv=(ImageView)this.getView().findViewById(R.id.iv_tasvir1);
            iv.setImageBitmap(photo);*/

            gv_tasvireirad.setAdapter(new TasvireIradAdapter(this.getActivity(), list));
            gv_tasvireirad.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    tasvireIrad = (TasvireIrad) gv_tasvireirad.getItemAtPosition(position);
                    StaticUtilities.change_rowstyle(parent, view);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
catch(Exception ex)
{
    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
}
    }
    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.view = view;

        set_dataitem();
        ImageButton imadd_tasvir = (ImageButton) getView().findViewById(R.id.imadd_tasvir);
        imadd_tasvir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    File photo;

                    Intent startcam = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    startActivityForResult(startcam, CAMERA_REQUEST);
                }
                catch(Exception ex)
                {
                    Toast.makeText(getActivity().getApplicationContext(), "انجام عملیات با خطا مواجه شد.",Toast.LENGTH_SHORT).show();
                }
            }
        });
        ImageButton imdelete_tasvir = (ImageButton) getView().findViewById(R.id.imdelete_tasvir);
        imdelete_tasvir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(tasvireIrad!=null) {
                    tasvireIrad.Delete(v.getContext());
                    set_dataitem();
                }

            }
        });



/*        TajhizeBazdid tajhizeBazdid=StaticUtilities.tajhizeBazdidList.get(0);
        ((TextView) view.findViewById(R.id.tv_pft)).setText(tajhizeBazdid.getPft());
        ((TextView) view.findViewById(R.id.tv_ffm)).setText(tajhizeBazdid.getFfm());
        ((TextView) view.findViewById(R.id.tv_adressetajhiz)).setText(tajhizeBazdid.getAddress());
        ((TextView) view.findViewById(R.id.tv_nametajhiz)).setText(tajhizeBazdid.getName_tajhiz());*/
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tasvir_mojri, container, false);

        return view;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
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
