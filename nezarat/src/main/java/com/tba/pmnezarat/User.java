package com.tba.pmnezarat;

import android.content.Context;

/**
 * Created by This on 04/14/2016.
 */
public class User {
    String username;
    private int code_zamanbandi;
    String password;
    String Table_Name="tbl_user";
int code_ekip;
    private  int projectid;
    String name_ekip;
    public  User(String username,String password)
    {
        this.password=password;
        this.username=username;
    }
    public  int getCode_ekip()
    {return  code_ekip;}
    public  User(String username,String password,int code_ekip,String name_ekip,int code_zamanbandi)
    {
        this.password=password;
        this.username=username;
        this.code_ekip=code_ekip;
        this.name_ekip=name_ekip;
        this.code_zamanbandi=code_zamanbandi;
    }
    public  User(String username,String password,int code_ekip,String name_ekip,int code_zamanbandi,int projectid)
    {
        this.password=password;
        this.username=username;
        this.code_ekip=code_ekip;
        this.name_ekip=name_ekip;
        this.code_zamanbandi=code_zamanbandi;
        this.projectid=projectid;
    }
    public  boolean Validation(Context context)
    {
        return new DatabaseHandler(context).Data_Exist("select username from "+ Table_Name+" where username='"+username+"' and password='"+password+"'");

    }

    public int getCode_zamanbandi() {
        return code_zamanbandi;
    }
    public int getProjectid() {
        return projectid;
    }

    public void setProjectid(int projectid) {
        this.projectid = projectid;
    }
    public void setCode_zamanbandi(int code_zamanbandi) {
        this.code_zamanbandi = code_zamanbandi;
    }
}
