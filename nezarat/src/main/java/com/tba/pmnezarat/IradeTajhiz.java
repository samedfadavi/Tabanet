package com.tba.pmnezarat;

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
    private String  code_gis;
    private int flag;
    private  int flag_enteghal=0;
    private int projectid;
    private int olaviat;
    public  boolean Add(Context context) {
        try{
            Calendar calendar=Calendar.getInstance();

            int flag_nazer_b=0;
            int flag_nazer_t=0;

            DatabaseHandler databaseHandler= new DatabaseHandler(context);
            String flag_tamirat=   databaseHandler.Get_Scalervalue("select tbl_bazdid_shode.Flag_NezareatBarBazdid from tbl_bazdid_shode where tbl_bazdid_shode.code_tajhiz="+getCode_tajhiz());
            if(flag_tamirat.equals("1"))
            {
                flag_nazer_b=1;
            }
            else
            {
                flag_nazer_t=1;
            }
            Object Data[] = {getCode_bazdid(), code_ellate_irad, khamoshi, termo, code_irad, noe_tajhiz, getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, fehrest_baha,6,0,x,y,tozihat,1,nahve_tashkhis,code_tajhiz,getProjectid(),flag_nazer_b,flag_nazer_t};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha","flag","flag_enteghal","Gps_X","Gps_Y","tozihat","jadid","Nahve_Tashkhis","code_tajhiz","projectid","Flag_NezareatBarBazdid","Flag_NezareatBarTamir"};


            code_iradetajhiz=Integer.valueOf(String.valueOf( databaseHandler.insert(Table_Name, Fields, Data)));
            /*databaseHandler.ExecuteSql("INSERT INTO tbl_tajhizate_bazdidshode(code_gis,tarikh) \n" +
                    "SELECT '"+code_gis+"', '"+ getTarikh() +"' " +
                    "WHERE NOT EXISTS(SELECT 1 FROM tbl_tajhizate_bazdidshode WHERE code_gis ="+code_gis+");");// "tbl_tajhizate_bazdidshode", new String[]{"code_gis,tarikh"}, new String[]{code_gis,tarikh});
*/
            return true;
        } catch (Exception ex)
        {


            return false;
        }
    }
    public  boolean Sabte_Amar(int olaviat1,int olaviat2,int olaviat3,Context context)
    {
        DatabaseHandler db=new DatabaseHandler(context);
        db.ExecuteSql("CREATE TABLE IF NOT EXISTS  [Tbl_Tekrar] (\n" +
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
                "[Counter] NUMERIC  NULL,\n" +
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

        if(db.Data_Exist("select irad  from tbl_tekrar where irad="+code_irad+" and rizirad="+ code_rizirad+" and ellat="+code_ellate_irad+" and noe_tajhiz="+noe_tajhiz+"  and olaviat1="+olaviat1+" and olaviat2="+olaviat2+" and  olaviat3="+olaviat3))
        {
            return db.ExecuteSql("update tbl_tekrar set Counter=Counter+1   where irad="+code_irad+" and rizirad="+ code_rizirad+" and ellat="+code_ellate_irad+" and noe_tajhiz="+noe_tajhiz+"  and olaviat1="+olaviat1+" and olaviat2="+olaviat2+" and  olaviat3="+olaviat3);
        }
        else {

            return db.ExecuteSql("INSERT  INTO tbl_tekrar (Irad, RizIrad,Ellat, Olaviat1,Olaviat2,Olaviat3,noe_tajhiz,Tedad,Dorbin,Khamoshi,Counter,Dates)    \n" +
                    "VALUES (  " + code_irad + ", " + code_rizirad + "," + code_ellate_irad + "," + olaviat1 + "," + olaviat2 + "," + olaviat3 + "," + noe_tajhiz + "," + tedad + "," + termo + "," + khamoshi + ",1\n" +
                    ",'" + tarikh + "')");
        }
    }

    public  int Edit(Context context) {
        try {
            Object Data[] = {getCode_bazdid(), code_ellate_irad, khamoshi, termo, code_irad, noe_tajhiz, getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, fehrest_baha,tozihat};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha","tozihat"};

            return new DatabaseHandler(context).update(Table_Name, Fields, Data,"pk_id",String.valueOf( code_iradetajhiz));
        } catch (Exception ex)

        {
            return 0;
        }
    }
    public  int Edit_Tarikh_Saat(Context context) {
        try {
            Object Data[] = { getTarikh(), getSaat()};
            String Fields[] = {"tarikh", "zaman"};
            //Object Data[] = {getCode_bazdid(), getTarikh(), getSaat(), jadid,};
            //String Fields[] = {"code_bazdid","tarikh", "zaman", "jadid"};

            return  new DatabaseHandler(context).update(Table_Name, Fields, Data,"pk_id",String.valueOf( code_iradetajhiz));
        } catch (Exception ex)

        {
            return 0;
        }
    }

    public  boolean Taeede_Nazer(Context context) {
        try {

            Date date = new Date();
            String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
            DatabaseHandler databaseHandler = new DatabaseHandler(context);
            int tamir_shode=1;


            setTamirshode(tamir_shode);
            int id = databaseHandler.getMaxValue("tbl_deleted", "id");
            String flag_enteghal=   databaseHandler.Get_Scalervalue("select tbl_bazdid_shode.flag_enteghal from tbl_bazdid_shode where tbl_bazdid_shode.pk_id="+code_iradetajhiz);
            if(!flag_enteghal.equals("0"))
                databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION   UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Bazdid =" + String.valueOf(tamir_shode)+ ",Tarikh_Taeede_Nazer_Bazdid=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Bazdid=''"+time+"''  WHERE pk_id = " + flag_enteghal + " and (Flag_NezareatBarTamir is null or Flag_NezareatBarTamir=0) UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Tamir=" + String.valueOf(tamir_shode)+ ",Tarikh_Taeede_Nazer_Tamir=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Tamir=''"+time+"''  WHERE pk_id = " +flag_enteghal + " and Flag_NezareatBarTamir=1 COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            //databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION   UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Bazdid =" + String.valueOf(tamir_shode)+ ",Tarikh_Taeede_Nazer_Bazdid=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Bazdid=''"+time+"''  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) + " and (Flag_NezareatBarTamir is null or Flag_NezareatBarTamir=0) UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Tamir=" + String.valueOf(tamir_shode)+ ",Tarikh_Taeede_Nazer_Tamir=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Tamir=''"+time+"''  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) + " and Flag_NezareatBarTamir=1 COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            databaseHandler.ExecuteSql("update " + Table_Name + " set tarikh_taeed='" + new ShamsiCalender().getCurrentShamsidate() + "', gps_x=" + StaticUtilities.location_x + ",gps_y=" + StaticUtilities.location_y + ", tamirshode=2 where (tamirshode=0 or tamirshode is null) and pk_id=" + String.valueOf(code_iradetajhiz));
            databaseHandler.ExecuteSql("update " + Table_Name + " set tarikh_taeed='" + new ShamsiCalender().getCurrentShamsidate() + "', gps_x=" + StaticUtilities.location_x + ",gps_y=" + StaticUtilities.location_y + ", tamirshode=4 where tamirshode=3 and pk_id=" + String.valueOf(code_iradetajhiz));

            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Adame_Anjame_Tamir(Context context,int Code) {
        try {
            Date date = new Date();
            DatabaseHandler databaseHandler=new DatabaseHandler(context);
            String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
            int id = databaseHandler.getMaxValue("tbl_deleted", "id");
            databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION   UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Bazdid =0,Tarikh_Taeede_Nazer_Bazdid=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Bazdid=''"+time+"'',Elate_Adame_Taeede_Nazer_Bazdid="+ String.valueOf(Code) +"  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) + " and (Flag_NezareatBarTamir is null or Flag_NezareatBarTamir=0) UPDATE TBL_Bazdid_Shode  SET  Taeede_Nazer_Tamir=0,Tarikh_Taeede_Nazer_Tamir=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Tamir=''"+time+"'',Elate_Adame_Taeede_Nazer_Tamir="+ String.valueOf(Code) +"  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) + " and Flag_NezareatBarTamir=1 COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            return  databaseHandler.ExecuteSql("update "+ Table_Name+" set tamirnashode="+String.valueOf(Code)+",flag=7 where pk_id="+String.valueOf( code_iradetajhiz));

        } catch (Exception ex)

        {
            return false;
        }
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
    public  boolean Khoroj_az_project(Context context) {
        try {
            Date date = new Date();
            String time = String.format("%1$02d:%2$02d", date.getHours(), date.getMinutes());
            DatabaseHandler databaseHandler=new DatabaseHandler(context);
            databaseHandler.ExecuteSql("delete from  "+ Table_Name+" where flag=6 and pk_id="+String.valueOf( code_iradetajhiz));

            databaseHandler.ExecuteSql("update "+ Table_Name+" set flag=5 where flag<>0 and flag<>6 and pk_id="+String.valueOf( code_iradetajhiz));
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tamirshode=2 where (tamirshode=0 or tamirshode is null) and pk_id="+String.valueOf( code_iradetajhiz));
            databaseHandler.ExecuteSql("update "+ Table_Name+" set tamirshode=4 where tamirshode=3 and pk_id="+String.valueOf( code_iradetajhiz));
            int id = databaseHandler.getMaxValue("tbl_deleted", "id");
            //databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION delete from DS_ProjectKharabi where kharabiid="+String.valueOf(getCode_iradetajhiz())+"   UPDATE TBL_Bazdid_Shode  SET  Flag=0  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) +" COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            databaseHandler.ExecuteSql("insert into tbl_deleted(id,sended,qry) values(" + String.valueOf(id) + ",0,'DECLARE @id int set @id=" + String.valueOf(id) + " BEGIN TRY BEGIN TRANSACTION   UPDATE Ds_Projectkharabi  SET  Taeede_Nazer_Bazdid =" + String.valueOf(0)+ ",Tarikh_Taeede_Nazer_Bazdid=''"+new ShamsiCalender().getCurrentShamsidate()+"'',Saat_Taeede_Nazer_Bazdid=''"+time+"''  WHERE projectid="+String.valueOf( getProjectid())+" and  kharabiid = " + String.valueOf(getCode_iradetajhiz()) + " and (Flag_NezareatBarTamir is null or Flag_NezareatBarTamir=0) UPDATE TBL_Bazdid_Shode  SET  Flag=0  WHERE pk_id = " + String.valueOf(getCode_iradetajhiz()) +" COMMIT   END TRY BEGIN CATCH SET @id = 0 IF(@@TRANCOUNT > 0) ROLLBACK END CATCH SELECT @id')");
            return true;
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }
    public  boolean Edit_Tamirshode(Context context) {
        try {
            DatabaseHandler databaseHandler=new DatabaseHandler(context);
            databaseHandler.ExecuteSql("update " + Table_Name + " set tamirshode=0,tamirnashode=0 where flag=6 and pk_id=" + String.valueOf(code_iradetajhiz));
            return databaseHandler.ExecuteSql("update " + Table_Name + " set tamirshode=0,tamirnashode=0,flag=1 where flag>0 and flag<>6 and pk_id=" + String.valueOf(code_iradetajhiz));
            //return new DatabaseHandler(context).ExecuteSql("update "+ Table_Name+" set tamirshode=not tamirshode where pk_id="+String.valueOf( code_iradetajhiz));

        }
        catch (Exception ex)
        {
            return false;
        }
    }

    public  boolean Delete(Context context) {
        try {
            DatabaseHandler handler=  new DatabaseHandler(context);
            Object Data[] = {getCode_bazdid(), code_ellate_irad, khamoshi, termo, code_irad, noe_tajhiz, getTarikh(), getSaat(), tedad, name_payeh, code_rizirad, fehrest_baha};
            String Fields[] = {"code_bazdid", "olaviat", "khamoshi", "dorbin", "kharabi", "no", "tarikh", "zaman", "tedad", "name_payeh", "code_rizirad", "codefehrestbaha"};

            if(handler.delete(Table_Name,new String[]{"pk_id"},new String[]{ String.valueOf( code_iradetajhiz)}))
            {
                handler.delete(new OlaviateIrad().getTable_Name(),new String[]{"pk_id","code_bazdid"},new String[]{ String.valueOf( code_iradetajhiz),String.valueOf(getCode_bazdid())});
                handler.delete(new KalaIrad().getTable_Name(),new String[]{"kharabiid"},new String[]{ String.valueOf( code_iradetajhiz)});
                handler.delete(new TasvireIrad().getTable_Name(),new String[]{"code_iradetajhiz"},new String[]{ String.valueOf( code_iradetajhiz)});

            }
            return  true;

        } catch (Exception ex)

        {
            return false;
        }
    }
    public IradeTajhiz()
    {}


    public IradeTajhiz(int code_bazdid,int code_irad,int code_rizirad,String name_Irad,int code_iradetajhiz,int code_ellate_irad,int khamoshi,int termo,String tarikh,String saat,int noe_tajhiz,int tedad,String name_payeh,String fehrest_baha,String x,String y,String tozihat,String code_gis,int jadid,int nahve_tashkhis,int code_tajhiz,int tamirshode,int tamirnashode,int flag,int projectid)
    {
        this.fehrest_baha=fehrest_baha;
        this.name_payeh=name_payeh;
        this.tedad=tedad;
        this.code_tajhiz=code_tajhiz;
        this.code_irad = code_irad;
        this.name_irad=name_Irad;
        this.code_rizirad = code_rizirad;
        this.setCode_bazdid(code_bazdid);
        this.code_iradetajhiz=code_iradetajhiz;
        this.code_ellate_irad=code_ellate_irad;
        this.termo=termo;
        this.khamoshi=khamoshi;
        this.setTarikh(tarikh);
        this.setSaat(saat);
        this.noe_tajhiz=noe_tajhiz;
        this.x=x;
        this.y=y;
        this.tozihat=tozihat;
        this.code_gis=code_gis;
        this.jadid=jadid;
        this.nahve_tashkhis=nahve_tashkhis;
        this.tamirshode=tamirshode;
        this.tamirnashode=tamirnashode;
        setFlag(flag);
        setProjectid(projectid);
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
        return  code_irad;
    }
    public  String getName_irad()
    {
        return  name_irad;
    }
    public  int get_code_Iradetajhiz()
    {
        return code_iradetajhiz;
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

    public int getFlag() {
        return flag;
    }
    public List<OlaviateIrad> List_Olaviat_NotSend()
    {
        return  new ViewData(StaticUtilities.appcontext).List_OlaviateIrad(code_iradetajhiz,true);
    }
    public List<KalaIrad> List_Kala_NotSend()
    {
        return  new ViewData(StaticUtilities.appcontext).List_KalaIrad(code_iradetajhiz,true);
    }
    public void setFlag(int flag) {
        this.flag = flag;
    }
    public int getFlag_enteghal() {
        return flag_enteghal;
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
    public void setFlag_enteghal(int flag_enteghal) {
        this.flag_enteghal = flag_enteghal;
    }

    public int getProjectid() {
        return projectid;
    }

    public void setProjectid(int projectid) {
        this.projectid = projectid;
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
}


