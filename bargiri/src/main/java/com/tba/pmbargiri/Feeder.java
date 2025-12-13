package com.tba.pmbargiri;

import android.content.Context;
import android.util.Log;

/*import com.kwabenaberko.openweathermaplib.constant.Units;
import com.kwabenaberko.openweathermaplib.implementation.OpenWeatherMapHelper;
import com.kwabenaberko.openweathermaplib.implementation.callback.CurrentWeatherCallback;
import com.kwabenaberko.openweathermaplib.model.currentweather.CurrentWeather;*/

import java.util.Date;

/**
 * Created by This on 12/06/2015.
 */
public class Feeder {
    private  int id_feeder;
    private int code_pt;
    private int code_feeder;
    private String name_feeder;
    private int code_list;
    private int noe_fider;
private int flag_enteghal;
    private  int tedade_madar;
    private String sathe_maghta1;
    private  String noe_kabl1;
    private String sathe_maghta2;
    private  String noe_kabl2;
    private String sathe_maghta3;
    private  String noe_kabl3;
    private String sathe_maghta4;
    private  String noe_kabl4;
    private String ghodrate_kilid;
    private String am_f_m_r;
    private String am_f_m_s;
    private String am_f_m_t;
    private String am_f_r;
    private String am_f_s;
    private String am_f_t;
    private String am_f_n;
    private String v_f_r;
    private String v_f_s;
    private String v_f_t;
    private String v_l_r;
    private String v_l_s;
    private String v_l_t;
    private String tarikh;
    private String saat;
    private  String x;
    private  String y;
    private  float ertefa;
    private  float dama;
    private  float dama_ehsasi;
    private  float rotobat;
    private  boolean roz;
    private String tarikhsaat;
    public Feeder(int code_feeder, String name_feeder)
    {

        this.setCode_feeder(code_feeder);
        this.setName_feeder(name_feeder);

    }
    public Feeder(int code_pt, int code_feeder, String name_feeder, int noe_fider, int tedade_madar, String sathe_maghta1, String ghodrate_kilid, String am_f_m_r, String am_f_m_s, String am_f_m_t)
    {
        this.code_pt=code_pt;
        this.setCode_feeder(code_feeder);
        this.setName_feeder(name_feeder);
        this.setNoe_fider(noe_fider);
        this.tedade_madar = tedade_madar;
        this.sathe_maghta1 = sathe_maghta1;
        this.ghodrate_kilid=ghodrate_kilid;
        this.am_f_m_r=am_f_m_r;
        this.am_f_m_s=am_f_m_s;
        this.am_f_m_t=am_f_m_t;
    }
    public  Feeder()
    {}
    public Feeder(int code_pt, int code_feeder, String name_feeder, int noe_fider, int tedade_madar, String ghodrate_kilid, String am_f_m_r, String am_f_m_s, String am_f_m_t, String am_f_r, String am_f_s, String am_f_t, String am_f_n, String v_f_r, String v_f_s, String v_f_t, String v_l_r, String v_l_s, String v_l_t, String tarikh, String saat)
    {
        this.code_pt=code_pt;
        this.setCode_feeder(code_feeder);
        this.setName_feeder(name_feeder);
        this.setNoe_fider(noe_fider);
        this.tedade_madar = tedade_madar;
        this.sathe_maghta1 = sathe_maghta1;
        this.ghodrate_kilid=ghodrate_kilid;
        this.am_f_m_r=am_f_m_r;
        this.am_f_m_s=am_f_m_s;
        this.am_f_m_t=am_f_m_t;
        this.setAm_f_r(am_f_r);
        this.am_f_s=am_f_s;
        this.am_f_t=am_f_t;
        this.am_f_n=am_f_n;
        this.v_f_r=v_f_r;
        this.v_f_s=v_f_s;
        this.v_f_t=v_f_t;
        this.v_l_r=v_l_r;
        this.v_l_s=v_l_s;
        this.v_l_t=v_l_t;
        this.setTarikh(tarikh);
        this.setSaat(saat);
    }
    public  int Add(Context context)
    {
        Object Data[] = {code_pt, getCode_feeder(), getName_feeder(), getNoe_fider(), tedade_madar,noe_kabl1 ,sathe_maghta1,noe_kabl2 ,sathe_maghta2,noe_kabl3 ,sathe_maghta3,noe_kabl4 ,sathe_maghta4,ghodrate_kilid,am_f_m_r,am_f_m_s,am_f_m_t};
        String Fields[] = {"Code_Post", "Code_Fider", "Name_fider","No","Tedad_Madar","Noe_Kabl1","SathMaghta1","Noe_Kabl2","SathMaghta2","Noe_Kabl3","SathMaghta3","Noe_Kabl4","SathMaghta4","Ghodrat_Kilid","Amparj_Fiuz_Mansobe_R","Amparj_Fiuz_Mansobe_S","Amparj_Fiuz_Mansobe_T"};
        this.id_feeder= Integer.valueOf(String.valueOf(new  ViewData(context).insert("TBL_Bargiri_Fider_Post", Fields, Data)));


        return id_feeder;

    }
    public  int Edit(Context context)
    {
        try {
            ViewData viewData = new ViewData(context);
            id_feeder = viewData.Get_ID_Feeder(code_pt, getCode_feeder());
            x = StaticUtilities.location_x;
            y = StaticUtilities.location_y;
            ertefa = Float.parseFloat(StaticUtilities.location_h);
            Object Data[] = {code_pt, getCode_feeder(), getName_feeder(), getNoe_fider(), tedade_madar, ghodrate_kilid, noe_kabl1, sathe_maghta1, noe_kabl2, sathe_maghta2, noe_kabl3, sathe_maghta3, noe_kabl4, sathe_maghta4, am_f_m_r, am_f_m_s, am_f_m_t, am_f_r, am_f_s, am_f_t, am_f_n, v_f_r, v_f_s, v_f_t, v_l_r, v_l_s, v_l_t, getTarikh(), getSaat(), 1, x, y, ertefa,tarikhsaat};
            String Fields[] = {"Code_Post", "Code_Fider", "Name_fider", "No", "Tedad_Madar","Ghodrat_Kilid", "Noe_Kabl1", "SathMaghta1", "Noe_Kabl2", "SathMaghta2", "Noe_Kabl3", "SathMaghta3", "Noe_Kabl4", "SathMaghta4", "Amparj_Fiuz_Mansobe_R", "Amparj_Fiuz_Mansobe_S", "Amparj_Fiuz_Mansobe_T", "Amparj_FazNol_R", "Amparj_FazNol_S", "Amparj_FazNol_T", "Amparj_FazNol_N", "Voltaj_Faz_R", "Voltaj_Faz_S", "Voltaj_Faz_T", "Voltaj_Khat_RS", "Voltaj_Khat_ST", "Voltaj_Khat_TR", "Tarikh_Bargiri", "Saat_Bargiri", "edited", "x", "y", "ertefa","tarikhsaat"};

            viewData.update("TBL_Bargiri_Fider_Post", Fields, Data, "id", String.valueOf(id_feeder));
  /*          if (StaticUtilities.isConnectingToInternet(context)) {
                OpenWeatherMapHelper helper = new OpenWeatherMapHelper("13c646ec785442961dbd0952f23cc4e8");
                helper.setUnits(Units.METRIC);

                helper.getCurrentWeatherByGeoCoordinates(Double.parseDouble(x), Double.parseDouble(y), new CurrentWeatherCallback() {
                    @Override
                    public void onSuccess(CurrentWeather currentWeather) {

                        String Fields[] = {"dama", "dama_ehsasi", "rotobat", "roz"};

                       Object  Data[] = {String.valueOf(currentWeather.getMain().getTemp()), String.valueOf(currentWeather.getMain().getFeelsLike()), String.valueOf(currentWeather.getMain().getHumidity()), "1"};
                        viewData.update("TBL_Bargiri_Fider_Post", Fields, Data, "id", String.valueOf(id_feeder));
                    }

                    @Override
                    public void onFailure(Throwable throwable) {

                    }
                });
            }*/
            return 1;
        }
        catch (Exception ex)
        {
            return  0;
        }

    }
    public  int Edit_WeatherInfo(Context context)
    {
        try {
            ViewData viewData = new ViewData(context);
            id_feeder = viewData.Get_ID_Feeder(code_pt, getCode_feeder());




                        String Fields[] = {"dama", "dama_ehsasi", "rotobat", "roz"};

                        Object  Data[] = {dama, dama_ehsasi,rotobat, "1"};
                        viewData.update("TBL_Bargiri_Fider_Post", Fields, Data, "id", String.valueOf(id_feeder));

            return 1;
        }
        catch (Exception ex)
        {
            return  0;
        }

    }
    public  boolean Delete(Context context)
    {
        ViewData viewData=new ViewData(context);
        id_feeder=viewData.Get_ID_Feeder(code_pt, getCode_feeder());
        String Data[] = {String.valueOf(id_feeder)};
        String Fields[] = {"id"};
        return new DatabaseHandler(context).delete ("TBL_Bargiri_Fider_Post", Fields, Data);
    }
    public Feeder(int code_feeder)
    {
        this.setCode_feeder(code_feeder);

        try {
            this.setName_feeder(new ViewData(null).Title_By_Code("tbl_feeder", "code_feeder", "name_feeder", code_feeder));
        }
        catch(Exception ex)
        {
            this.setName_feeder("");
        }

    }

    @Override
    public String toString()
    {
        return getName_feeder();
    }
    public  int get_Code_feeder()
    {
        return getCode_feeder();
    }
    public  String get_Name_feeder()
    {
        return getName_feeder();
    }

    public int getTedade_madar() {
        return tedade_madar;
    }

    public void setTedade_madar(int tedade_madar1) {
        this.tedade_madar = tedade_madar1;
    }

    public String getSathe_maghta1() {
        return sathe_maghta1;
    }

    public void setSathe_maghta1(String sathe_maghta1) {
        this.sathe_maghta1 = sathe_maghta1;
    }

    public String getGhodrate_kilid() {
        return ghodrate_kilid;
    }

    public void setGhodrate_kilid(String ghodrate_kilid) {
        this.ghodrate_kilid = ghodrate_kilid;
    }

    public String getAm_f_m_r() {
        return am_f_m_r;
    }

    public void setAm_f_m_r(String am_f_m_r) {
        this.am_f_m_r = am_f_m_r;
    }

    public String getAm_f_m_s() {
        return am_f_m_s;
    }

    public void setAm_f_m_s(String am_f_m_s) {
        this.am_f_m_s = am_f_m_s;
    }

    public String getAm_f_m_t() {
        return am_f_m_t;
    }

    public void setAm_f_m_t(String am_f_m_t) {
        this.am_f_m_t = am_f_m_t;
    }

    public int getCode_pt() {
        return code_pt;
    }

    public void setCode_pt(int code_pt) {
        this.code_pt = code_pt;
    }

    public int getId_feeder() {
        return id_feeder;
    }

    public void setId_feeder(int id_feeder) {
        this.id_feeder = id_feeder;
    }

    public String getAm_f_s() {
        return am_f_s;
    }

    public void setAm_f_s(String am_f_s) {
        this.am_f_s = am_f_s;
    }

    public String getAm_f_t() {
        return am_f_t;
    }

    public void setAm_f_t(String am_f_t) {
        this.am_f_t = am_f_t;
    }

    public String getAm_f_n() {
        return am_f_n;
    }

    public void setAm_f_n(String am_f_n) {
        this.am_f_n = am_f_n;
    }

    public String getV_f_r() {
        return v_f_r;
    }

    public void setV_f_r(String v_f_r) {
        this.v_f_r = v_f_r;
    }

    public String getV_f_s() {
        return v_f_s;
    }

    public void setV_f_s(String v_f_s) {
        this.v_f_s = v_f_s;
    }

    public String getV_f_t() {
        return v_f_t;
    }

    public void setV_f_t(String v_f_t) {
        this.v_f_t = v_f_t;
    }

    public String getV_l_r() {
        return v_l_r;
    }

    public void setV_l_r(String v_l_r) {
        this.v_l_r = v_l_r;
    }

    public String getV_l_s() {
        return v_l_s;
    }

    public void setV_l_s(String v_l_s) {
        this.v_l_s = v_l_s;
    }

    public String getV_l_t() {
        return v_l_t;
    }

    public void setV_l_t(String v_l_t) {
        this.v_l_t = v_l_t;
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

    public int getCode_feeder() {
        return code_feeder;
    }

    public void setCode_feeder(int code_feeder) {
        this.code_feeder = code_feeder;
    }

    public String getName_feeder() {
        return name_feeder;
    }

    public void setName_feeder(String name_feeder) {
        this.name_feeder = name_feeder;
    }

    public int getNoe_fider() {
        return noe_fider;
    }

    public void setNoe_fider(int noe_fider) {
        this.noe_fider = noe_fider;
    }

    public String getAm_f_r() {
        return am_f_r;
    }

    public void setAm_f_r(String am_f_r) {
        this.am_f_r = am_f_r;
    }

    public int getFlag_enteghal() {
        return flag_enteghal;
    }

    public void setFlag_enteghal(int flag_enteghal) {
        this.flag_enteghal = flag_enteghal;
    }

    public String getNoe_kabl1() {
        return noe_kabl1;
    }

    public void setNoe_kabl1(String noe_kabl1) {
        this.noe_kabl1 = noe_kabl1;
    }

    public String getSathe_maghta2() {
        return sathe_maghta2;
    }

    public void setSathe_maghta2(String sathe_maghta2) {
        this.sathe_maghta2 = sathe_maghta2;
    }

    public String getNoe_kabl2() {
        return noe_kabl2;
    }

    public void setNoe_kabl2(String noe_kabl2) {
        this.noe_kabl2 = noe_kabl2;
    }

    public String getSathe_maghta3() {
        return sathe_maghta3;
    }

    public void setSathe_maghta3(String sathe_maghta3) {
        this.sathe_maghta3 = sathe_maghta3;
    }

    public String getNoe_kabl3() {
        return noe_kabl3;
    }

    public void setNoe_kabl3(String noe_kabl3) {
        this.noe_kabl3 = noe_kabl3;
    }

    public String getSathe_maghta4() {
        return sathe_maghta4;
    }

    public void setSathe_maghta4(String sathe_maghta4) {
        this.sathe_maghta4 = sathe_maghta4;
    }

    public String getNoe_kabl4() {
        return noe_kabl4;
    }

    public void setNoe_kabl4(String noe_kabl4) {
        this.noe_kabl4 = noe_kabl4;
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

    public float getErtefa() {
        return ertefa;
    }

    public void setErtefa(float ertefa) {
        this.ertefa = ertefa;
    }

    public float getDama() {
        return dama;
    }

    public void setDama(float dama) {
        this.dama = dama;
    }

    public float getDama_ehsasi() {
        return dama_ehsasi;
    }

    public void setDama_ehsasi(float dama_ehsasi) {
        this.dama_ehsasi = dama_ehsasi;
    }

    public float getRotobat() {
        return rotobat;
    }

    public void setRotobat(float rotobat) {
        this.rotobat = rotobat;
    }

    public boolean isRoz() {
        return roz;
    }

    public void setRoz(boolean roz) {
        this.roz = roz;
    }

    public String getTarikhsaat() {
        return tarikhsaat;
    }

    public void setTarikhsaat(String tarikhsaat) {
        this.tarikhsaat = tarikhsaat;
    }
}
