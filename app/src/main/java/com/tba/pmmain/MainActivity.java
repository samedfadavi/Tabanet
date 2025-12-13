package com.tba.pmmain;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;



public class MainActivity extends AppCompatActivity {

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tv_version=findViewById(R.id.tv_version);
        try {
            tv_version.setText("نسخه:"+ getApplicationContext().getPackageManager()
                    .getPackageInfo(getApplicationContext().getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        SharedPreferences prefs = this.getSharedPreferences(
                "com.tba.pmmain", getApplicationContext().MODE_PRIVATE);
        int app_type= prefs.getInt("com.tba.pmmain.app_type",0);
        Intent intent;
switch (app_type)
{
    case 1:
        intent = new Intent(MainActivity.this , com.tba.pm.ShowNote.class);
        // finish();
        startActivity(intent);

        break;
    case 2:
        intent = new Intent(MainActivity.this , com.tba.pmmojri.ShowNote.class);
        // finish();
       startActivity(intent);

        break;
    case 3:
        intent = new Intent(MainActivity.this , com.tba.pmnezarat.ShowNote.class);
        // finish();
        startActivity(intent);
        break;
    case 4:
        intent = new Intent(MainActivity.this , com.tba.pmbargiri.ShowNote.class);
        // finish();
        startActivity(intent);
        break;
    default:
        break;
}


        ImageView button_bazdid=findViewById(R.id.iv_bazdid);
        button_bazdid.setOnClickListener(new onclick());
        ImageView button_mojri=findViewById(R.id.iv_mojri);
        button_mojri.setOnClickListener(new onclick());
        ImageView button_nezarat=findViewById(R.id.iv_nezarat);
        button_nezarat.setOnClickListener(new onclick());
        ImageView button_bargiri=findViewById(R.id.iv_bargiri);
        button_bargiri.setOnClickListener(new onclick());

    }
}
class onclick implements  View.OnClickListener
{

    @Override
    public void onClick(View v) {
        //MainActivity.this.finish();
        Intent intent;
        int app_type= 0;
        switch (v.getId())
        {
            case R.id.iv_bazdid:
                 intent = new Intent(v.getContext() , com.tba.pm.ShowNote.class);

                // finish();
                v.getContext().startActivity(intent);
                app_type=1;
                break;
            case R.id.iv_mojri:
                 intent = new Intent(v.getContext() , com.tba.pmmojri.ShowNote.class);
                // finish();
                v.getContext().startActivity(intent);
                app_type=2;
                break;
            case R.id.iv_nezarat:
                intent = new Intent(v.getContext() , com.tba.pmnezarat.ShowNote.class);
                // finish();
                v.getContext().startActivity(intent);
                app_type=3;
                break;
            case R.id.iv_bargiri:
                intent = new Intent(v.getContext() , com.tba.pmbargiri.ShowNote.class);
                // finish();
                v.getContext().startActivity(intent);
                app_type=4;
                break;
            default:
                break;
        }
        SharedPreferences prefs = v.getContext().getSharedPreferences(
                "com.tba.pmmain", v.getContext().MODE_PRIVATE);
        if(app_type!=0)
          prefs.edit().putInt("com.tba.pmmain.app_type",app_type).apply();

        //animatedStartActivity();

    }
}