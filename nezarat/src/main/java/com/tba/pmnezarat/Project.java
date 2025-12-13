package com.tba.pmnezarat;

public class Project {
    private int projectid;
    private String onvan;
    private int code_list;
    private  float nezarat_shode;
    private  float darsade_nezarat;
    private String tarikh;
    private String mojri;
    private String address;
    private  String mozo;
    private int color;
    private String filepath;
    public Project(int projectId, String Onvan,float darsade_nezarat,float nezarat_shode,String tarikh,String mojri,String address,String mozo) {
        this.projectid = projectId;
        this.onvan = Onvan;
        this.darsade_nezarat = darsade_nezarat;
        this.nezarat_shode = nezarat_shode;
        this.tarikh = tarikh;
        this.mojri = mojri;
        this.address = address;
        this.setMozo(mozo);
    }
    public Project(int code_goroh)
    {
        this.projectid = code_goroh;

        try {

        }
        catch(Exception ex)
        {
            this.onvan ="";
        }

    }

    @Override
    public String toString()
    {
        return  onvan;// + " - " + String.valueOf(getNezarat_shode()) + " در صد از " + String.valueOf(getDarsade_nezarat()) + " نظارت شده است ";
    }
    public  int get_projectid()
    {
        return projectid;
    }
    public  String get_Onvan()
    {
        return onvan;
    }

    public float getNezarat_shode() {
        return nezarat_shode;
    }

    public void setNezarat_shode(float nezarat_shode) {
        this.nezarat_shode = nezarat_shode;
    }

    public float getDarsade_nezarat() {
        return darsade_nezarat;
    }

    public void setDarsade_nezarat(float darsade_nezarat) {
        this.darsade_nezarat = darsade_nezarat;
    }

    public String getTarikh() {
        return tarikh;
    }

    public void setTarikh(String tarikh) {
        this.tarikh = tarikh;
    }

    public String getMojri() {
        return mojri;
    }

    public void setMojri(String mojri) {
        this.mojri = mojri;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMozo() {
        return mozo;
    }

    public void setMozo(String mozo) {
        this.mozo = mozo;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public String getFilepath() {
        return filepath;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }
}

