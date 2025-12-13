package com.tba.pm;

import android.content.Context;

/**
 * Created by This on 12/08/2015.
 */
public class Irad {
    private int code_irad;
    private String name_irad;
    private int shomare_irad;
    private int code_zirgoroh;
    public Irad(int code_Irad,String name_Irad,int shomare_Irad)
    {
        this.code_irad = code_Irad;
        this.name_irad=name_Irad;
        this.shomare_irad = shomare_Irad;
    }
    @Override
    public String toString()
    {
        return  name_irad;
    }
    public int get_shomare_irad()
    {
        return  shomare_irad;
    }
    public  int get_code_Irad()
    {
        return  code_irad;
    }
    public  String getName_irad()
    {
        return  name_irad;
    }
    public  int get_code_Zirgoroh(Context context)
    {
        code_zirgoroh=   new ViewData(context).get_irad_zirgoroh(get_code_Irad());
        return code_zirgoroh;
    }
    public  void setCode_zirgoroh(Context context)
    {
        code_zirgoroh=   new ViewData(context).get_irad_zirgoroh(get_code_Irad());
    }
}
