package com.tba.pmmojri;

import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import java.util.Locale;


public class BazdidActivity extends AppCompatActivity implements ActionBar.TabListener {

    public IradeTajhiz iradeTajhiz=null;
    /**
     * The {@link PagerAdapter} that will provide
     * fragments for each of the sections. We use a
     * {@link FragmentPagerAdapter} derivative, which will keep every
     * loaded fragment in memory. If this becomes too memory intensive, it
     * may be best to switch to a
     * {@link FragmentStatePagerAdapter}.
     */
    SectionsPagerAdapter mSectionsPagerAdapter;

    /**
     * The {@link ViewPager} that will host the section contents.
     */
    ViewPager mViewPager;
    IradFragment iradFragment=new IradFragment();
    IradeTajhizFragment iradeTajhizFragment=new IradeTajhizFragment();
    KalaFragment kalaFragment=new KalaFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setResult(-1);
      if(Build.VERSION.SDK_INT>=17)
          getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
      try {
          setContentView(R.layout.activity_bazdid_mojri);
      }
      catch(Exception ex)
      {
          int z=0;
      }

/*        DataWrapper dw = (DataWrapper) getIntent().getSerializableExtra("tajhizeBazdids");
       StaticUtilities.tajhizeBazdidList = dw.tajhizeBazdidList();*/

/*        TajhizeBazdid tajhizeBazdid1=new TajhizeBazdid("",1,3);
        TajhizeBazdid tajhizeBazdid2=new TajhizeBazdid("",2,1);
        StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid1);
        StaticUtilities.tajhizeBazdidList.add(tajhizeBazdid2);*/



        // Set up the action bar.
        final ActionBar actionBar = getSupportActionBar();
        actionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_TABS);

        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        // Set up the ViewPager with the sections adapter.
        mViewPager = (ViewPager) findViewById(R.id.pager);
        mViewPager.setAdapter(mSectionsPagerAdapter);

        // When swiping between different sections, select the corresponding
        // tab. We can also use ActionBar.Tab#select() to do this if we have
        // a reference to the Tab.
        mViewPager.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                try {
                    actionBar.setSelectedNavigationItem(position);
                }
                catch (Exception ex)
                {
                    int z=0;
                }
            }
        });

        // For each of the sections in the app, add a tab to the action bar.
       // for (int i = 0; i < mSectionsPagerAdapter.getCount(); i++) {
            // Create a tab with text corresponding to the page title defined by
            // the adapter. Also specify this Activity object, which implements
            // the TabListener interface, as the callback (listener) for when
            // this tab is selected.

/*            actionBar.addTab(
                    actionBar.newTab()

                            .setIcon(R.mipmap.ic_iradtab)
                            .setText("ایرادات")

                            .setTabListener(this)
            );*/
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_tajhiztab)
                        .setText("اطلاعات تجهیز")
                        .setTabListener(this)
        );
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_sabteirad)
                        .setText("ثبت ایراد")
                        .setTabListener(this)
        );
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_kalatab)
                        .setText("کالاها")
                        .setTabListener(this)
        );
/*        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_olaviattab)
                        .setText("اولویت")
                        .setTabListener(this)
        );*/
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_phototab)
                        .setText("تصاویر")
                        .setTabListener(this)
        );
        //5047061026424297
/*        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_calculator)
                        .setText("بارگیری")
                        .setTabListener(this)
        );
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_servicedorehee)
                        .setText("سرویس دوره ای")
                        .setTabListener(this)
        );
        actionBar.addTab(
                actionBar.newTab()
                        .setIcon(R.mipmap.ic_termovision)
                        .setText("گرمانگاری")
                        .setTabListener(this)
        );*/
       // }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_bazdid, menu);
        return true;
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

    @Override
    public void onTabSelected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
        // When the given tab is selected, switch to the corresponding page in
        // the ViewPager.
        mViewPager.setCurrentItem(tab.getPosition());
        switch (tab.getPosition()) {
            case 2:
                fragmentTransaction.show(kalaFragment);
                kalaFragment.setdataItem(kalaFragment.getView());
                break;
            default:
                break;
        }
    }

    @Override
    public void onTabUnselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
    }

    @Override
    public void onTabReselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
    }

    /**
     * A {@link FragmentPagerAdapter} that returns a fragment corresponding to
     * one of the sections/tabs/pages.
     */
    TajhizeBazdid tajhizeBazdid=null;
    public class SectionsPagerAdapter extends FragmentPagerAdapter {

        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm);
        }
        IradFragment iradFragment=new IradFragment();
        KalaFragment kalaFragment=new KalaFragment();
        OlaviatFragment olaviatFragment=new OlaviatFragment();
        CheckListFragment checkListFragment =new CheckListFragment();
        TasavirFragment tasvirFragment=new TasavirFragment();
        TajhizFragment tajhizFragment=new TajhizFragment();
        Paieh_H_MFragment paieh_h_mFragment=new Paieh_H_MFragment();
        Paieh_H_ZFragment paieh_h_zFragment=new Paieh_H_ZFragment();
        Post_H_MFragment post_h_mFragment=new Post_H_MFragment();
        BargiriFragment bargiriFragment=new BargiriFragment();
        Kala_serviceFragment kala_serviceFragment=new Kala_serviceFragment();
        @Override
        public Fragment getItem(int position)
        {
            // getItem is called to instantiate the fragment for the given page.
            // Return a PlaceholderFragment (defined as a static inner class below).

            switch (position) {
                case 0:
tajhizeBazdid=StaticUtilities.tajhizeBazdidList.get(0);
                    switch (tajhizeBazdid.getNoe_tajhiz())
                    {
                        case 1:
                            return  post_h_mFragment;
                        case 2:
                            return  post_h_mFragment;
                        case 3:
                            return  paieh_h_mFragment;
                        case 4:
                            return  paieh_h_mFragment;
                        case 5:
                            return  paieh_h_zFragment;
                        default:
                            return  tajhizFragment;



                    }

               case 1:
                    return checkListFragment;
                case 2:
                    kalaFragment.iradeTajhiz = iradFragment.iradeTajhiz;

                    return kalaFragment;
//                case 2:
//                    return olaviatFragment;
//                case 3:
//                    //return  TasvirFragment.newInstance("","");
//                    return tasvirFragment;
                case 3:
                    return tasvirFragment;
/*                case 4:
                    return  bargiriFragment;
                case  5:
                    return kala_serviceFragment;*/
                default:
                    return new TasavirFragment();
                //return PlaceholderFragment.newInstance(position + 1);
            }


                  //  return PlaceholderFragment.newInstance(position + 1);

        }

        @Override
        public int getCount() {
            // Show 3 total pages.
            return 8;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            Locale l = Locale.getDefault();
            switch (position) {
                case 0:
                    return getString(R.string.title_section1).toUpperCase(l);
                case 1:
                    return getString(R.string.title_section2).toUpperCase(l);
                case 2:
                    return getString(R.string.title_section3).toUpperCase(l);
            }
            return null;
        }
    }


    public  class BazdidTabListener <T extends Fragment>  implements  ActionBar.TabListener
    {
        private Fragment fragment;
       public BazdidTabListener(Fragment fragment)
       {
        this.fragment=fragment;
       }


        @Override
        public void onTabSelected(ActionBar.Tab tab, FragmentTransaction ft) {

        }

        @Override
        public void onTabUnselected(ActionBar.Tab tab, FragmentTransaction ft) {

        }

        @Override
        public void onTabReselected(ActionBar.Tab tab, FragmentTransaction ft) {

        }
    }
    /**
     * A placeholder fragment containing a simple view.
     */
    public static class PlaceholderFragment extends Fragment {
        /**
         * The fragment argument representing the section number for this
         * fragment.
         */
        private static final String ARG_SECTION_NUMBER = "section_number";

        /**
         * Returns a new instance of this fragment for the given section
         * number.
         */
        public static PlaceholderFragment newInstance(int sectionNumber)
        {
            PlaceholderFragment fragment = new PlaceholderFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_SECTION_NUMBER, sectionNumber);
            fragment.setArguments(args);
            return fragment;
        }

        public PlaceholderFragment() {
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            View rootView = inflater.inflate(R.layout.fragment_kala_mojri, container, false);
            return rootView;
        }
    }

}
