package com.tba.pmbargiri;

import android.content.Context;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Created by This on 12/08/2015.
 */
public class IradeTajhiz {
    private int code_tajhiz;
    private int code_irad;
    private int code_bazdid;
    private String name_irad;
    private int code_rizirad;
    private int code_iradetajhiz;
    private int code_ellate_irad;
    private  int khamoshi;
    private int termo;
    private int noe_tajhiz;
    private String tarikh;
    private String saat;
    private String Table_Name="tbl_bazdid_shode";
    private int tedad;
    private String tozihat;
    private String name_payeh;
    private String fehrest_baha;
    private String x;
    private String y;
    private int jadid;
    private int nahve_tashkhis;
    private int tamirshode;
    private int tamirnashode;
    private int olaviat;
    private String  code_gis;
    private  int flag_enteghal=0;
    private  int flag=0;
    private int projectid;
    public boolean Check_Exists(Context context)
    {
        return new DatabaseHandler(context).Data_Exist("select pk_id from tbl_bazdid_shode where code_bazdid="+String.valueOf( getCode_bazdid())+" and kharabi="+ String.valueOf(getCode_irad())+ " and code_rizirad="+ String.valueOf(code_rizirad)+" and  olaviat="+String.valueOf( getCode_ellate_irad())+"");
    }
    public  boolean Enteghal_be_project(Context context) {
        try {


            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set flag=1 where flag=0 and pk_id="+String.valueOf( code_iradetajhiz));
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Taeede_Nazer(Context context) {
        try {


            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tarikh_taeed='"+new ShamsiCalender().getCurrentShamsidate()+"', gps_x="+StaticUtilities.location_x+",gps_y="+StaticUtilities.location_y+", tamirshode=2 where (tamirshode=0 or tamirshode is null) and pk_id="+String.valueOf( code_iradetajhiz));
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tarikh_taeed='"+new ShamsiCalender().getCurrentShamsidate()+"', gps_x="+StaticUtilities.location_x+",gps_y="+StaticUtilities.location_y+", tamirshode=4 where tamirshode=3 and pk_id="+String.valueOf( code_iradetajhiz));
            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Taeede_Nazer_Bazdid(Context context) {
        try {


            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tarikh_taeed='"+new ShamsiCalender().getCurrentShamsidate()+"', gps_x="+StaticUtilities.location_x+",gps_y="+StaticUtilities.location_y+", taeedshode_bazdid=1 where pk_id="+String.valueOf( code_iradetajhiz));

            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Taeede_Nazer_Tamir(Context context) {
        try {


            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tarikh_taeed='"+new ShamsiCalender().getCurrentShamsidate()+"', gps_x="+StaticUtilities.location_x+",gps_y="+StaticUtilities.location_y+", taeedshode_tamir=1 where  pk_id="+String.valueOf( code_iradetajhiz));

            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Adame_Taeede_Nazer_Bazdid(Context context,int Code) {
        try {
            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set taeednashode_bazdid="+String.valueOf(Code)+",flag=7 where pk_id="+String.valueOf(getCode_iradetajhiz()));

        } catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Adame_Taeede_Nazer_Tamir(Context context,int Code) {
        try {
            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set taeednashode_tamir="+String.valueOf(Code)+",flag=7 where pk_id="+String.valueOf(getCode_iradetajhiz()));

        } catch (Exception ex)

        {
            return false;
        }
    }
    public  boolean Khoroj_az_project(Context context) {
        try {
            DatabaseHandler databaseHandler=new DatabaseHandler(context);
            databaseHandler.ExecuteSql("delete from  "+ Table_Name+" where flag=6 and pk_id="+String.valueOf( code_iradetajhiz));

            databaseHandler.ExecuteSql("update "+ Table_Name+" set flag=5 where flag<>0 and flag<>6 and pk_id="+String.valueOf( code_iradetajhiz));
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tamirshode=2 where (tamirshode=0 or tamirshode is null) and pk_id="+String.valueOf( code_iradetajhiz));
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tamirshode=4 where tamirshode=3 and pk_id="+String.valueOf( code_iradetajhiz));
            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Add(Context context) {
        try {
            Calendar calendar=Calendar.getInstance();


            Object Data[] = {getCode_bazdid(), getCode_ellate_irad(), khamoshi, termo, getCode_irad(), getNoe_tajhiz(), getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, getFehrest_baha(),0, getFlag_enteghal(), getX(), getY(),tozihat,1,nahve_tashkhis,code_tajhiz,olaviat};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha","flag","flag_enteghal","Gps_X","Gps_Y","tozihat","jadid","Nahve_Tashkhis","code_tajhiz","adad_olaviat"};
            //DatabaseHandler databaseHandler= new DatabaseHandler(context);

            setCode_iradetajhiz(Integer.valueOf(String.valueOf( new ViewData(context).insert(Table_Name, Fields, Data))));
            //databaseHandler.close();
            /*databaseHandler.ExecuteSql("INSERT INTO tbl_tajhizate_bazdidshode(code_gis,tarikh) \n" +
                    "SELECT '"+code_gis+"', '"+ getTarikh() +"' " +
                    "WHERE NOT EXISTS(SELECT 1 FROM tbl_tajhizate_bazdidshode WHERE code_gis ="+code_gis+");");// "tbl_tajhizate_bazdidshode", new String[]{"code_gis,tarikh"}, new String[]{code_gis,tarikh});
*/
            return true;
        } catch (Exception ex)

        {
            DatabaseHandler databaseHandler= new DatabaseHandler(context);
            if (!databaseHandler.isTableExist("tbl_user")) {


                    //fileorg.delete();
                    new ViewData(context).renameFile();
                    new ViewData(context).copyFile();
                    return Add(context);

            }
databaseHandler.close();
            return true;
        }
    }
    public  boolean Sabte_Amar(int olaviat1,int olaviat2,int olaviat3,Context context)
    {
        DatabaseHandler db=new DatabaseHandler(context);
        db.ExecuteSql("CREATE TABLE IF NOT EXISTS  [Tbl_Tekrarr] (\n" +
                "[Irad] integer  NULL,\n" +
                "[RizIrad] INTEGER  NULL,\n" +
                "[Ellat] INTEGER  NULL,\n" +
                "[Olaviat1] INTEGER  NULL,\n" +
                "[Olaviat2] INTEGER  NULL,\n" +
                "[Olaviat3] INTEGER  NULL,\n" +
                "[noe_tajhiz] INTEGER  NULL,\n" +
                "[Tedad] NUMERIC  NULL,\n" +
                "[Dorbin] BOOLEAN  NULL,\n" +
                "[Khamoshi] BOOLEAN  NULL,\n" +
                "[cntr] NUMERIC  NULL,\n" +
                "[Dates] VARCHAR(20)  NULL," +
                "PRIMARY KEY ([Irad],[RizIrad],[Ellat],[noe_tajhiz],[Olaviat1],[Olaviat2],[Olaviat3])\n" +
                ")");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String tarikh=dateFormat.format(date).toString();


/*        return db.ExecuteSql("INSERT OR REPLACE INTO tbl_tekrar (Irad, RizIrad,Ellat, Olaviat1,Olaviat2,Olaviat3,noe_tajhiz,Tedad,Dorbin,Khamoshi,Counter,Dates)    \n" +
                "VALUES (  "+code_irad+", "+code_rizirad+","+code_ellate_irad+","+olaviat1+","+olaviat2+","+olaviat3+","+noe_tajhiz+","+tedad+","+termo+","+khamoshi+",\n" +
                "          coalesce((select Counter + 1 from tbl_tekrar \n" +
                "                   where irad="+code_irad+" and rizirad="+ code_rizirad+" and ellat="+code_ellate_irad+" and noe_tajhiz="+noe_tajhiz+"  and olaviat1="+olaviat1+" and olaviat2="+olaviat2+" and  olaviat3="+olaviat3+")\n" +
                "                   ,1)\n" +
                ",'"+ tarikh+"')");

*/

        if(db.Data_Exist("select irad  from tbl_tekrarr where irad="+ getCode_irad() +" and rizirad="+ code_rizirad+" and ellat="+ getCode_ellate_irad() +" and noe_tajhiz="+ getNoe_tajhiz() +"  and olaviat1="+olaviat1+" and olaviat2="+olaviat2+" and  olaviat3="+olaviat3))
        {
            return db.ExecuteSql("update tbl_tekrarr set cnt=cnt+1   where irad="+ getCode_irad() +" and rizirad="+ code_rizirad+" and ellat="+ getCode_ellate_irad() +" and noe_tajhiz="+ getNoe_tajhiz() +"  and olaviat1="+olaviat1+" and olaviat2="+olaviat2+" and  olaviat3="+olaviat3);
        }
        else {

            return db.ExecuteSql("INSERT  INTO tbl_tekrarr (Irad, RizIrad,Ellat, Olaviat1,Olaviat2,Olaviat3,noe_tajhiz,Tedad,Dorbin,Khamoshi,cnt,Dates,adad_olaviat)    \n" +
                    "VALUES (  " + getCode_irad() + ", " + code_rizirad + "," + getCode_ellate_irad() + "," + olaviat1 + "," + olaviat2 + "," + olaviat3 + "," + getNoe_tajhiz() + "," + tedad + "," + termo + "," + khamoshi + ",1\n" +
                    ",'" + tarikh + "',"+olaviat+")");
        }
    }

    public  int Edit(Context context) {
        try {
            Object Data[] = {getCode_bazdid(), getCode_ellate_irad(), khamoshi, termo, getCode_irad(), getNoe_tajhiz(), getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, getFehrest_baha(),tozihat,olaviat};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha","tozihat","adad_olaviat"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"pk_id",String.valueOf(getCode_iradetajhiz()));
        } catch (Exception ex)

        {
            return 0;
        }
    }
    public  int Edit_Tarikh_Saat(Context context) {
        try {
            Object Data[] = {getCode_bazdid(), getTarikh(), getSaat(), jadid,};
            String Fields[] = {"code_bazdid","tarikh", "zaman", "jadid"};
            return 1;// new DatabaseHandler(context).update(Table_Name, Fields, Data,"pk_id",String.valueOf( code_iradetajhiz));
        } catch (Exception ex)

        {
            return 0;
        }
    }

    public  boolean Edit_Tamirshode(Context context) {
        try {


            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=0,tamirnashode=0,flag=1 where pk_id="+String.valueOf(getCode_iradetajhiz()));
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Adame_Anjame_Tamir(Context context,int Code) {
        try {


            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirnashode="+String.valueOf(Code)+",flag=7 where pk_id="+String.valueOf(getCode_iradetajhiz()));

        } catch (Exception ex)

        {
            return false;
        }
    }
    public  boolean Tamir_Shode(Context context,int Code) {
        try {


            return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=1,flag=7 where pk_id="+String.valueOf(getCode_iradetajhiz()));

        } catch (Exception ex)

        {
            return false;
        }
    }
    public  boolean Delete(Context context) {
        try {
            DatabaseHandler handler=  new DatabaseHandler(context);
            Object Data[] = {getCode_bazdid(), getCode_ellate_irad(), khamoshi, termo, getCode_irad(), getNoe_tajhiz(), getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, getFehrest_baha()};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha"};

            if(handler.delete(Table_Name,new String[]{"pk_id"},new String[]{ String.valueOf(getCode_iradetajhiz())}))
            {
                handler.delete(new OlaviateIrad().getTable_Name(),new String[]{"pk_id","code_bazdid"},new String[]{ String.valueOf(getCode_iradetajhiz()),String.valueOf(getCode_bazdid())});
                handler.delete(new KalaIrad().getTable_Name(),new String[]{"kharabiid"},new String[]{ String.valueOf(getCode_iradetajhiz())});
                handler.delete(new TasvireIrad().getTable_Name(),new String[]{"code_iradetajhiz"},new String[]{ String.valueOf(getCode_iradetajhiz())});
                if(flag_enteghal!=0 && jadid==1) {

                    handler.ExecuteSql("insert into tbl_deleted values('delete from tbl_bazdid_shode where pk_id="+flag_enteghal+"')");
                    handler.ExecuteSql("insert into tbl_deleted values('delete from tbl_Olaviat_ElaatKharabi where pk_id="+flag_enteghal+"')");
                    handler.ExecuteSql("insert into tbl_deleted values('delete from Tbl_Tasvireirad where code_iradetajhiz="+flag_enteghal+"')");
                    handler.ExecuteSql("insert into tbl_deleted values('delete from DS_KharabiKala where KharabiID="+flag_enteghal+"')");
                }
            }
            return  true;

        } catch (Exception ex)

        {
            return false;
        }
    }
    public IradeTajhiz()
    {}


    public IradeTajhiz(int code_bazdid,int code_irad,int code_rizirad,String name_Irad,int code_iradetajhiz,int code_ellate_irad,int khamoshi,int termo,String tarikh,String saat,int noe_tajhiz,int tedad,String name_payeh,String fehrest_baha,String x,String y,String tozihat,String code_gis,int jadid,int nahve_tashkhis,int code_tajhiz,int tamirshode,int tamirnashode,int olaviat,int flag_enteghal,int flag)
    {
        this.setFehrest_baha(fehrest_baha);
        this.name_payeh=name_payeh;
        this.tedad=tedad;
        this.code_tajhiz=code_tajhiz;
        this.setCode_irad(code_irad);
        this.name_irad=name_Irad;
        this.code_rizirad = code_rizirad;
        this.setCode_bazdid(code_bazdid);
        this.setCode_iradetajhiz(code_iradetajhiz);
        this.setCode_ellate_irad(code_ellate_irad);
        this.termo=termo;
        this.khamoshi=khamoshi;
        this.setTarikh(tarikh);
        this.setSaat(saat);
        this.setNoe_tajhiz(noe_tajhiz);
        this.setX(x);
        this.setY(y);
        this.tozihat=tozihat;
        this.code_gis=code_gis;
        this.jadid=jadid;
        this.nahve_tashkhis=nahve_tashkhis;
        this.tamirshode=tamirshode;
        this.tamirnashode=tamirnashode;
        this.olaviat=olaviat;
        this.flag_enteghal=flag_enteghal;
        setFlag(flag);
    }
    @Override
    public String toString()
    {
        return  name_irad;
    }
    public int getCode_bazdid()
    {
        return code_bazdid;
    }
    public  int get_code_Irad()
    {
        return getCode_irad();
    }
    public  String getName_irad()
    {
        return  name_irad;
    }
    public  int get_code_Iradetajhiz()
    {
        return getCode_iradetajhiz();
    }
    public  int getCode_rizirad(){return  code_rizirad;}
    public  void setTedad(int value)
    {
        tedad = value;

    }
    public  void setTermo(int value)
    {
        termo=value;
    }
    public  void setKhamoshi(int value)
    {
        khamoshi=value;

    }
    public  void setName_payeh(String value)
    {
        this.name_payeh=value;
    }
    public  int getTermo()
    {return  termo;}
    public  int getKhamoshi()
    {return  khamoshi;}
    public String getName_payeh()
    {return  name_payeh;}
    public  int getTedad()
    {
        return  tedad;
    }


    public String getTozihat() {
        return tozihat;
    }

    public void setTozihat(String tozihat) {
        this.tozihat = tozihat;
    }

    public String getCode_gis() {
        return code_gis;
    }

    public void setCode_gis(String code_gis) {
        this.code_gis = code_gis;
    }

    public int getJadid() {
        return jadid;
    }

    public void setJadid(int jadid) {
        this.jadid = jadid;
    }

    public String getTarikh() {
        return tarikh;
    }

    public void setTarikh(String tarikh) {
        this.tarikh = tarikh;
    }

    public String getSaat() {
        return saat;
    }

    public void setSaat(String saat) {
        this.saat = saat;
    }

    public int getNahve_tashkhis() {
        return nahve_tashkhis;
    }

    public void setNahve_tashkhis(int nahve_tashkhis) {
        this.nahve_tashkhis = nahve_tashkhis;
    }

    public void setCode_bazdid(int code_bazdid) {
        this.code_bazdid = code_bazdid;
    }

    public int getCode_tajhiz() {
        return code_tajhiz;
    }

    public void setCode_tajhiz(int code_tajhiz) {
        this.code_tajhiz = code_tajhiz;
    }

    public int getTamirshode() {
        return tamirshode;
    }

    public void setTamirshode(int tamirshode) {
        this.tamirshode = tamirshode;
    }

    public int getTamirnashode() {
        return tamirnashode;
    }

    public void setTamirnashode(int tamirnashode) {
        this.tamirnashode = tamirnashode;
    }

    public int getOlaviat() {
        return olaviat;
    }

    public void setOlaviat(int olaviat) {
        this.olaviat = olaviat;
    }

    public int getCode_irad() {
        return code_irad;
    }

    public void setCode_irad(int code_irad) {
        this.code_irad = code_irad;
    }

    public int getCode_iradetajhiz() {
        return code_iradetajhiz;
    }

    public void setCode_iradetajhiz(int code_iradetajhiz) {
        this.code_iradetajhiz = code_iradetajhiz;
    }

    public int getCode_ellate_irad() {
        return code_ellate_irad;
    }

    public void setCode_ellate_irad(int code_ellate_irad) {
        this.code_ellate_irad = code_ellate_irad;
    }

    public int getNoe_tajhiz() {
        return noe_tajhiz;
    }

    public void setNoe_tajhiz(int noe_tajhiz) {
        this.noe_tajhiz = noe_tajhiz;
    }

    public String getFehrest_baha() {
        return fehrest_baha;
    }

    public void setFehrest_baha(String fehrest_baha) {
        this.fehrest_baha = fehrest_baha;
    }

    public String getX() {
        return x;
    }

    public void setX(String x) {
        this.x = x;
    }

    public String getY() {
        return y;
    }

    public void setY(String y) {
        this.y = y;
    }
public List<OlaviateIrad> List_Olaviat_NotSend()
{
    return  new ViewData(StaticUtilities.appcontext).List_OlaviateIrad(code_iradetajhiz,true);
}
    public List<KalaIrad> List_Kala_NotSend()
    {
        return  new ViewData(StaticUtilities.appcontext).List_KalaIrad(code_iradetajhiz,true);
    }
    public int getFlag_enteghal() {
        return flag_enteghal;
    }

    public void setFlag_enteghal(int flag_enteghal) {
        this.flag_enteghal = flag_enteghal;
    }

    public int getProjectid() {
        return projectid;
    }

    public void setProjectid(int projectid) {
        this.projectid = projectid;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }
}


