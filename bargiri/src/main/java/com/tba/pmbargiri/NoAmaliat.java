package com.tba.pmbargiri;

/**
 * Created by This on 12/06/2015.
 */
public class NoAmaliat {
    private int code_amaliat;
    private String onvan;
    private float zarib;
    public NoAmaliat(int code_Amaliat, String Onvan,float Zarib)
    {
        this.setCode_amaliat(code_Amaliat);
        this.setOnvan(Onvan);
        this.setZarib(Zarib);

    }
    @Override
    public String toString()
    {
        return getOnvan();
    }

    public int getCode_amaliat() {
        return code_amaliat;
    }

    public void setCode_amaliat(int code_amaliat) {
        this.code_amaliat = code_amaliat;
    }

    public String getOnvan() {
        return onvan;
    }

    public void setOnvan(String onvan) {
        this.onvan = onvan;
    }

    public float getZarib() {
        return zarib;
    }

    public void setZarib(float zarib) {
        this.zarib = zarib;
    }
}
