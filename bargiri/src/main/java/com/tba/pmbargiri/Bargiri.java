package com.tba.pmbargiri;

import android.content.Context;

/**
 * Created by dorsa on 24/04/2017.
 */

public class Bargiri {

    private String tbl_name="TBL_Bargiri";
    private int code_bazdid;

    private int code_tajhiz;
    private int code_ekip;
    private int noe_bargiri;
    private String tarikh;
    private String saat;

    //table1
    private String rang_kilid_asli;
    private String rang_fider_A;
    private String rang_fider_B;
    private String rang_fider_C;
    private String rang_fider_D;
    //table2


    private String noe_kabl_asli;
    private String maghta_kabl_asli;



    private String noe_kabl_A;
    private String maghta_kabl_A;

    private String noe_kabl_B;
    private String maghta_kabl_B;

    private String noe_kabl_C;
    private String maghta_kabl_C;

    private String noe_kabl_D;
    private String maghta_kabl_D;

    private String noe_kabl_E;
    private String maghta_kabl_E;



    private String jarian_kilid_asli_Lr;
    private String jarian_kilid_asli_Ls;
    private String jarian_kilid_asli_Lt;
    private String jarian_kilid_asli_Ln;

    private String jarian_fider_A_Lr;
    private String jarian_fider_A_Ls;
    private String jarian_fider_A_Lt;
    private String jarian_fider_A_Ln;

    private String jarian_fider_B_Lr;
    private String jarian_fider_B_Ls;
    private String jarian_fider_B_Lt;
    private String jarian_fider_B_Ln;

    private String jarian_fider_C_Lr;
    private String jarian_fider_C_Ls;
    private String jarian_fider_C_Lt;
    private String jarian_fider_C_Ln;

    private String jarian_fider_D_Lr;
    private String jarian_fider_D_Ls;
    private String jarian_fider_D_Lt;
    private String jarian_fider_D_Ln;

    private String jarian_fider_E_Lr;
    private String jarian_fider_E_Ls;
    private String jarian_fider_E_Lt;
    private String jarian_fider_E_Ln;
    //table3
    private String ebteda_ffz_Vt;
    private String ebteda_ffz_Vs;
    private String ebteda_ffz_Vr;

    private String enteha_feder_A_Vt;
    private String enteha_feder_A_Vs;
    private String enteha_feder_A_Vr;

    private String enteha_feder_B_Vt;
    private String enteha_feder_B_Vs;
    private String enteha_feder_B_Vr;

    private String enteha_feder_C_Vt;
    private String enteha_feder_C_Vs;
    private String enteha_feder_C_Vr;

    private String enteha_feder_D_Vt;
    private String enteha_feder_D_Vs;
    private String enteha_feder_D_Vr;

    private String enteha_feder_asli_Vt;
    private String enteha_feder_asli_Vs;
    private String enteha_feder_asli_Vr;


    private String ebteda_ffz2_Vt;
    private String ebteda_ffz2_Vs;
    private String ebteda_ffz2_Vr;

    private String enteha_feder_A2_Vt;
    private String enteha_feder_A2_Vs;
    private String enteha_feder_A2_Vr;

    private String enteha_feder_B2_Vt;
    private String enteha_feder_B2_Vs;
    private String enteha_feder_B2_Vr;

    private String enteha_feder_C2_Vt;
    private String enteha_feder_C2_Vs;
    private String enteha_feder_C2_Vr;

    private String enteha_feder_D2_Vt;
    private String enteha_feder_D2_Vs;
    private String enteha_feder_D2_Vr;

    private String enteha_feder_asli2_Vt;
    private String enteha_feder_asli2_Vs;
    private String enteha_feder_asli2_Vr;
    public Bargiri(int code_bazdid, String rang_kilid_asli, String rang_fider_A, String rang_fider_B, String rang_fider_C, String rang_fider_D, String jarian_kilid_asli_Lr, String jarian_kilid_asli_Ls, String jarian_kilid_asli_Lt, String jarian_kilid_asli_Ln, String jarian_fider_A_Lr, String jarian_fider_A_Ls, String jarian_fider_A_Lt, String jarian_fider_A_Ln, String jarian_fider_B_Lr, String jarian_fider_B_Ls, String jarian_fider_B_Lt, String jarian_fider_B_Ln, String jarian_fider_C_Lr, String jarian_fider_C_Ls, String jarian_fider_C_Lt, String jarian_fider_C_Ln, String jarian_fider_D_Lr, String jarian_fider_D_Ls, String jarian_fider_D_Lt, String jarian_fider_D_Ln, String jarian_fider_E_Lr, String jarian_fider_E_Ls, String jarian_fider_E_Lt, String jarian_fider_E_Ln  , String ebteda_ffz_Vt, String ebteda_ffz_Vs, String ebteda_ffz_Vr, String enteha_feder_A_Vt, String enteha_feder_A_Vs, String enteha_feder_A_Vr, String enteha_feder_B_Vt, String enteha_feder_B_Vs, String enteha_feder_B_Vr, String enteha_feder_C_Vt, String enteha_feder_C_Vs, String enteha_feder_C_Vr, String enteha_feder_D_Vt, String enteha_feder_D_Vs, String enteha_feder_D_Vr, String enteha_feder_asli_Vt, String enteha_feder_asli_Vs, String enteha_feder_asli_Vr, String ebteda_ffz2_Vt, String ebteda_ffz2_Vs, String ebteda_ffz2_Vr, String enteha_feder_A2_Vt, String enteha_feder_A2_Vs, String enteha_feder_A2_Vr, String enteha_feder_B2_Vt, String enteha_feder_B2_Vs, String enteha_feder_B2_Vr, String enteha_feder_C2_Vt, String enteha_feder_C2_Vs, String enteha_feder_C2_Vr, String enteha_feder_D2_Vt, String enteha_feder_D2_Vs, String enteha_feder_D2_Vr, String enteha_feder_asli2_Vt, String enteha_feder_asli2_Vs, String enteha_feder_asli2_Vr, String noe_kabl_asli, String maghta_kabl_asli, String noe_kabl_A, String maghta_kabl_A, String noe_kabl_B, String maghta_kabl_B, String noe_kabl_C, String maghta_kabl_C, String noe_kabl_D, String maghta_kabl_D, String noe_kabl_E, String maghta_kabl_E) {
        this.code_bazdid = code_bazdid;
        this.rang_kilid_asli = rang_kilid_asli;
        this.rang_fider_A = rang_fider_A;
        this.rang_fider_B = rang_fider_B;
        this.rang_fider_C = rang_fider_C;
        this.rang_fider_D = rang_fider_D;
        this.jarian_kilid_asli_Lr = jarian_kilid_asli_Lr;
        this.jarian_kilid_asli_Ls = jarian_kilid_asli_Ls;
        this.jarian_kilid_asli_Lt = jarian_kilid_asli_Lt;
        this.jarian_kilid_asli_Ln = jarian_kilid_asli_Ln;
        this.jarian_fider_A_Lr = jarian_fider_A_Lr;
        this.jarian_fider_A_Ls = jarian_fider_A_Ls;
        this.jarian_fider_A_Lt = jarian_fider_A_Lt;
        this.jarian_fider_A_Ln = jarian_fider_A_Ln;
        this.jarian_fider_B_Lr = jarian_fider_B_Lr;
        this.jarian_fider_B_Ls = jarian_fider_B_Ls;
        this.jarian_fider_B_Lt = jarian_fider_B_Lt;
        this.jarian_fider_B_Ln = jarian_fider_B_Ln;
        this.jarian_fider_C_Lr = jarian_fider_C_Lr;
        this.jarian_fider_C_Ls = jarian_fider_C_Ls;
        this.jarian_fider_C_Lt = jarian_fider_C_Lt;
        this.jarian_fider_C_Ln = jarian_fider_C_Ln;
        this.jarian_fider_D_Lr = jarian_fider_D_Lr;
        this.jarian_fider_D_Ls = jarian_fider_D_Ls;
        this.jarian_fider_D_Lt = jarian_fider_D_Lt;
        this.jarian_fider_D_Ln = jarian_fider_D_Ln;
        this.jarian_fider_E_Lr = jarian_fider_E_Lr;
        this.jarian_fider_E_Ls = jarian_fider_E_Ls;
        this.jarian_fider_E_Lt = jarian_fider_E_Lt;
        this.jarian_fider_E_Ln = jarian_fider_E_Ln;
        this.ebteda_ffz_Vt = ebteda_ffz_Vt;
        this.ebteda_ffz_Vs = ebteda_ffz_Vs;
        this.ebteda_ffz_Vr = ebteda_ffz_Vr;
        this.enteha_feder_A_Vt = enteha_feder_A_Vt;
        this.enteha_feder_A_Vs = enteha_feder_A_Vs;
        this.enteha_feder_A_Vr = enteha_feder_A_Vr;
        this.enteha_feder_B_Vt = enteha_feder_B_Vt;
        this.enteha_feder_B_Vs = enteha_feder_B_Vs;
        this.enteha_feder_B_Vr = enteha_feder_B_Vr;
        this.enteha_feder_C_Vt = enteha_feder_C_Vt;
        this.enteha_feder_C_Vs = enteha_feder_C_Vs;
        this.enteha_feder_C_Vr = enteha_feder_C_Vr;

        this.enteha_feder_D_Vt = enteha_feder_D_Vt;
        this.enteha_feder_D_Vs = enteha_feder_D_Vs;
        this.enteha_feder_D_Vr = enteha_feder_D_Vr;
        this.enteha_feder_asli_Vt = enteha_feder_asli_Vt;
        this.enteha_feder_asli_Vs = enteha_feder_asli_Vs;
        this.enteha_feder_asli_Vr = enteha_feder_asli_Vr;

        this.ebteda_ffz2_Vt = ebteda_ffz2_Vt;
        this.ebteda_ffz2_Vs = ebteda_ffz2_Vs;
        this.ebteda_ffz2_Vr = ebteda_ffz2_Vr;
        this.enteha_feder_A2_Vt = enteha_feder_A2_Vt;
        this.enteha_feder_A2_Vs = enteha_feder_A2_Vs;
        this.enteha_feder_A2_Vr = enteha_feder_A2_Vr;
        this.enteha_feder_B2_Vt = enteha_feder_B2_Vt;
        this.enteha_feder_B2_Vs = enteha_feder_B2_Vs;
        this.enteha_feder_B2_Vr = enteha_feder_B2_Vr;
        this.enteha_feder_C2_Vt = enteha_feder_C2_Vt;
        this.enteha_feder_C2_Vs = enteha_feder_C2_Vs;
        this.enteha_feder_C2_Vr = enteha_feder_C2_Vr;

        this.enteha_feder_D2_Vt = enteha_feder_D2_Vt;
        this.enteha_feder_D2_Vs = enteha_feder_D2_Vs;
        this.enteha_feder_D2_Vr = enteha_feder_D2_Vr;
        this.enteha_feder_asli2_Vt = enteha_feder_asli2_Vt;
        this.enteha_feder_asli2_Vs = enteha_feder_asli2_Vs;
        this.enteha_feder_asli2_Vr = enteha_feder_asli2_Vr;


        this.setNoe_kabl_asli(noe_kabl_asli);
        this.setMaghta_kabl_asli(maghta_kabl_asli);
        this.noe_kabl_A=noe_kabl_A;
        this.maghta_kabl_A=maghta_kabl_A;
        this.noe_kabl_B=noe_kabl_B;
        this.maghta_kabl_B=maghta_kabl_B;
        this.noe_kabl_C=noe_kabl_C;
        this.maghta_kabl_C=maghta_kabl_C;
        this.noe_kabl_D=noe_kabl_D;
        this.maghta_kabl_D=maghta_kabl_D;
        this.noe_kabl_E=noe_kabl_E;
        this.maghta_kabl_E=maghta_kabl_E;

    }



    public boolean add(Context context) {


        Object data[] = {code_bazdid, rang_kilid_asli, rang_fider_A, rang_fider_B, rang_fider_C, rang_fider_D, jarian_kilid_asli_Lr, jarian_kilid_asli_Ls,
                jarian_kilid_asli_Lt, jarian_kilid_asli_Ln, jarian_fider_A_Lr, jarian_fider_A_Ls, jarian_fider_A_Lt, jarian_fider_A_Ln, jarian_fider_B_Lr, jarian_fider_B_Ls, jarian_fider_B_Lt
                , jarian_fider_B_Ln, jarian_fider_C_Lr, jarian_fider_C_Ls, jarian_fider_C_Lt, jarian_fider_C_Ln, jarian_fider_D_Lr, jarian_fider_D_Ls, jarian_fider_D_Lt, jarian_fider_D_Ln, jarian_fider_E_Lr, jarian_fider_E_Ls, jarian_fider_E_Lt, jarian_fider_E_Ln,
                ebteda_ffz_Vt, ebteda_ffz_Vs, ebteda_ffz_Vr, enteha_feder_A_Vt, enteha_feder_A_Vs, enteha_feder_A_Vr, enteha_feder_B_Vt, enteha_feder_B_Vs, enteha_feder_B_Vr, enteha_feder_C_Vt, enteha_feder_C_Vs, enteha_feder_C_Vr, enteha_feder_D_Vt, enteha_feder_D_Vs, enteha_feder_D_Vr,enteha_feder_asli_Vt,enteha_feder_asli_Vs,enteha_feder_asli_Vr,
                ebteda_ffz2_Vt, ebteda_ffz2_Vs, ebteda_ffz2_Vr, enteha_feder_A2_Vt, enteha_feder_A2_Vs, enteha_feder_A2_Vr, enteha_feder_B2_Vt, enteha_feder_B2_Vs, enteha_feder_B2_Vr, enteha_feder_C2_Vt, enteha_feder_C2_Vs, enteha_feder_C2_Vr, enteha_feder_D2_Vt, enteha_feder_D2_Vs, enteha_feder_D2_Vr,enteha_feder_asli2_Vt,enteha_feder_asli2_Vs,enteha_feder_asli2_Vr, getNoe_kabl_asli(), getMaghta_kabl_asli(),noe_kabl_A,maghta_kabl_A,noe_kabl_B,maghta_kabl_B,noe_kabl_C,maghta_kabl_C,noe_kabl_D,maghta_kabl_D,noe_kabl_E,maghta_kabl_E,noe_bargiri,code_tajhiz,code_ekip,tarikh,saat};
        String field[] = {"code_bazdid", "rang_kilid_asli", "rang_fider_A", "rang_fider_B", "rang_fider_C", "rang_fider_D", "jarian_kilid_asli_Lr", "jarian_kilid_asli_Ls",
                "jarian_kilid_asli_Lt", "jarian_kilid_asli_Ln", "jarian_fider_A_Lr", "jarian_fider_A_Ls", "jarian_fider_A_Lt", "jarian_fider_A_Ln", "jarian_fider_B_Lr", "jarian_fider_B_Ls", "jarian_fider_B_Lt"
                , "jarian_fider_B_Ln", "jarian_fider_C_Lr", "jarian_fider_C_Ls", "jarian_fider_C_Lt", "jarian_fider_C_Ln", "jarian_fider_D_Lr", "jarian_fider_D_Ls", "jarian_fider_D_Lt", "jarian_fider_D_Ln", "jarian_fider_E_Lr", "jarian_fider_E_Ls", "jarian_fider_E_Lt", "jarian_fider_E_Ln",
                "ebteda_ffz_Vt", "ebteda_ffz_Vs", "ebteda_ffz_Vr", "enteha_feder_A_Vt", "enteha_feder_A_Vs", "enteha_feder_A_Vr", "enteha_feder_B_Vt", "enteha_feder_B_Vs", "enteha_feder_B_Vr", "enteha_feder_C_Vt", "enteha_feder_C_Vs", "enteha_feder_C_Vr", "enteha_feder_D_Vt", "enteha_feder_D_Vs", "enteha_feder_D_Vr","enteha_feder_asli_Vt","enteha_feder_asli_Vs","enteha_feder_asli_Vr",
                "ebteda_ffz2_Vt", "ebteda_ffz2_Vs", "ebteda_ffz2_Vr", "enteha_feder_A2_Vt", "enteha_feder_A2_Vs", "enteha_feder_A2_Vr", "enteha_feder_B2_Vt", "enteha_feder_B2_Vs", "enteha_feder_B2_Vr", "enteha_feder_C2_Vt", "enteha_feder_C2_Vs", "enteha_feder_C2_Vr", "enteha_feder_D2_Vt", "enteha_feder_D2_Vs", "enteha_feder_D2_Vr","enteha_feder_asli2_Vt","enteha_feder_asli2_Vs","enteha_feder_asli2_Vr","noe_kabl_asli","maghta_kabl_asli","noe_kabl_A","maghta_kabl_A","noe_kabl_B","maghta_kabl_B","noe_kabl_C","maghta_kabl_C","noe_kabl_D","maghta_kabl_D","noe_kabl_E","maghta_kabl_E","noe_bargiri","code_tajhiz","code_ekip","tarikh_bargiri","zaman_bargiri"};


        try {
            new DatabaseHandler(context).insert(tbl_name, field, data);
            return true;
        } catch (Exception e) {
            return false;
        }

    }


    public  int Edit(Context context,int noe_bargiri){
        try {

            Object data[] = { rang_kilid_asli, rang_fider_A, rang_fider_B, rang_fider_C, rang_fider_D, jarian_kilid_asli_Lr, jarian_kilid_asli_Ls,
                    jarian_kilid_asli_Lt, jarian_kilid_asli_Ln, jarian_fider_A_Lr, jarian_fider_A_Ls, jarian_fider_A_Lt, jarian_fider_A_Ln, jarian_fider_B_Lr, jarian_fider_B_Ls, jarian_fider_B_Lt
                    , jarian_fider_B_Ln, jarian_fider_C_Lr, jarian_fider_C_Ls, jarian_fider_C_Lt, jarian_fider_C_Ln, jarian_fider_D_Lr, jarian_fider_D_Ls, jarian_fider_D_Lt, jarian_fider_D_Ln, jarian_fider_E_Lr, jarian_fider_E_Ls, jarian_fider_E_Lt, jarian_fider_E_Ln,
                    ebteda_ffz_Vt, ebteda_ffz_Vs, ebteda_ffz_Vr, enteha_feder_A_Vt, enteha_feder_A_Vs, enteha_feder_A_Vr, enteha_feder_B_Vt, enteha_feder_B_Vs, enteha_feder_B_Vr, enteha_feder_C_Vt, enteha_feder_C_Vs, enteha_feder_C_Vr, enteha_feder_D_Vt, enteha_feder_D_Vs, enteha_feder_D_Vr,enteha_feder_asli_Vt,enteha_feder_asli_Vs,enteha_feder_asli_Vr,
                    ebteda_ffz2_Vt, ebteda_ffz2_Vs, ebteda_ffz2_Vr, enteha_feder_A2_Vt, enteha_feder_A2_Vs, enteha_feder_A2_Vr, enteha_feder_B2_Vt, enteha_feder_B2_Vs, enteha_feder_B2_Vr, enteha_feder_C2_Vt, enteha_feder_C2_Vs, enteha_feder_C2_Vr, enteha_feder_D2_Vt, enteha_feder_D2_Vs, enteha_feder_D2_Vr,enteha_feder_asli2_Vt,enteha_feder_asli2_Vs,enteha_feder_asli2_Vr, getNoe_kabl_asli(), getMaghta_kabl_asli(),noe_kabl_A,maghta_kabl_A,noe_kabl_B,maghta_kabl_B,noe_kabl_C,maghta_kabl_C,noe_kabl_D,maghta_kabl_D,noe_kabl_E,maghta_kabl_E};
            String field[] = { "rang_kilid_asli", "rang_fider_A", "rang_fider_B", "rang_fider_C", "rang_fider_D", "jarian_kilid_asli_Lr", "jarian_kilid_asli_Ls",
                    "jarian_kilid_asli_Lt", "jarian_kilid_asli_Ln", "jarian_fider_A_Lr", "jarian_fider_A_Ls", "jarian_fider_A_Lt", "jarian_fider_A_Ln", "jarian_fider_B_Lr", "jarian_fider_B_Ls", "jarian_fider_B_Lt"
                    , "jarian_fider_B_Ln", "jarian_fider_C_Lr", "jarian_fider_C_Ls", "jarian_fider_C_Lt", "jarian_fider_C_Ln", "jarian_fider_D_Lr", "jarian_fider_D_Ls", "jarian_fider_D_Lt", "jarian_fider_D_Ln", "jarian_fider_E_Lr", "jarian_fider_E_Ls", "jarian_fider_E_Lt", "jarian_fider_E_Ln",
                    "ebteda_ffz_Vt", "ebteda_ffz_Vs", "ebteda_ffz_Vr", "enteha_feder_A_Vt", "enteha_feder_A_Vs", "enteha_feder_A_Vr", "enteha_feder_B_Vt", "enteha_feder_B_Vs", "enteha_feder_B_Vr", "enteha_feder_C_Vt", "enteha_feder_C_Vs", "enteha_feder_C_Vr", "enteha_feder_D_Vt", "enteha_feder_D_Vs", "enteha_feder_D_Vr","enteha_feder_asli_Vt","enteha_feder_asli_Vs","enteha_feder_asli_Vr",
                    "ebteda_ffz2_Vt", "ebteda_ffz2_Vs", "ebteda_ffz2_Vr", "enteha_feder_A2_Vt", "enteha_feder_A2_Vs", "enteha_feder_A2_Vr", "enteha_feder_B2_Vt", "enteha_feder_B2_Vs", "enteha_feder_B2_Vr", "enteha_feder_C2_Vt", "enteha_feder_C2_Vs", "enteha_feder_C2_Vr", "enteha_feder_D2_Vt", "enteha_feder_D2_Vs", "enteha_feder_D2_Vr","enteha_feder_asli2_Vt","enteha_feder_asli2_Vs","enteha_feder_asli2_Vr","noe_kabl_asli","maghta_kabl_asli","noe_kabl_A","maghta_kabl_A","noe_kabl_B","maghta_kabl_B","noe_kabl_C","maghta_kabl_C","noe_kabl_D","maghta_kabl_D","noe_kabl_E","maghta_kabl_E"};
              return new DatabaseHandler(context).update(tbl_name, field, data,"code_bazdid=? and noe_bargiri=?",new String[]{String.valueOf( code_bazdid),String.valueOf(noe_bargiri)});
        } catch (Exception ex)

        {
             return 0;
        }
    }









    public String getTbl_name() {
        return tbl_name;
    }

    public void setTbl_name(String tbl_name) {
        this.tbl_name = tbl_name;
    }

    public int getCode_bazdid() {
        return code_bazdid;
    }

    public void setCode_bazdid(int code_bazdid) {
        this.code_bazdid = code_bazdid;
    }

    public String getRang_kilid_asli() {
        return rang_kilid_asli;
    }

    public void setRang_kilid_asli(String rang_kilid_asli) {
        this.rang_kilid_asli = rang_kilid_asli;
    }

    public String getRang_fider_A() {
        return rang_fider_A;
    }

    public void setRang_fider_A(String rang_fider_A) {
        this.rang_fider_A = rang_fider_A;
    }

    public String getRang_fider_B() {
        return rang_fider_B;
    }

    public void setRang_fider_B(String rang_fider_B) {
        this.rang_fider_B = rang_fider_B;
    }

    public String getRang_fider_C() {
        return rang_fider_C;
    }

    public void setRang_fider_C(String rang_fider_C) {
        this.rang_fider_C = rang_fider_C;
    }

    public String getRang_fider_D() {
        return rang_fider_D;
    }

    public void setRang_fider_D(String rang_fider_D) {
        this.rang_fider_D = rang_fider_D;
    }

    public String getJarian_kilid_asli_Lr() {
        return jarian_kilid_asli_Lr;
    }

    public void setJarian_kilid_asli_Lr(String jarian_kilid_asli_Lr) {
        this.jarian_kilid_asli_Lr = jarian_kilid_asli_Lr;
    }

    public String getJarian_kilid_asli_Ls() {
        return jarian_kilid_asli_Ls;
    }

    public void setJarian_kilid_asli_Ls(String jarian_kilid_asli_Ls) {
        this.jarian_kilid_asli_Ls = jarian_kilid_asli_Ls;
    }

    public String getJarian_kilid_asli_Lt() {
        return jarian_kilid_asli_Lt;
    }

    public void setJarian_kilid_asli_Lt(String jarian_kilid_asli_Lt) {
        this.jarian_kilid_asli_Lt = jarian_kilid_asli_Lt;
    }

    public String getJarian_kilid_asli_Ln() {
        return jarian_kilid_asli_Ln;
    }

    public void setJarian_kilid_asli_Ln(String jarian_kilid_asli_Ln) {
        this.jarian_kilid_asli_Ln = jarian_kilid_asli_Ln;
    }

    public String getJarian_fider_A_Lr() {
        return jarian_fider_A_Lr;
    }

    public void setJarian_fider_A_Lr(String jarian_fider_A_Lr) {
        this.jarian_fider_A_Lr = jarian_fider_A_Lr;
    }

    public String getJarian_fider_A_Ls() {
        return jarian_fider_A_Ls;
    }

    public void setJarian_fider_A_Ls(String jarian_fider_A_Ls) {
        this.jarian_fider_A_Ls = jarian_fider_A_Ls;
    }

    public String getJarian_fider_A_Lt() {
        return jarian_fider_A_Lt;
    }

    public void setJarian_fider_A_Lt(String jarian_fider_A_Lt) {
        this.jarian_fider_A_Lt = jarian_fider_A_Lt;
    }

    public String getJarian_fider_A_Ln() {
        return jarian_fider_A_Ln;
    }

    public void setJarian_fider_A_Ln(String jarian_fider_A_Ln) {
        this.jarian_fider_A_Ln = jarian_fider_A_Ln;
    }

    public String getJarian_fider_B_Lr() {
        return jarian_fider_B_Lr;
    }

    public void setJarian_fider_B_Lr(String jarian_fider_B_Lr) {
        this.jarian_fider_B_Lr = jarian_fider_B_Lr;
    }

    public String getJarian_fider_B_Ls() {
        return jarian_fider_B_Ls;
    }

    public void setJarian_fider_B_Ls(String jarian_fider_B_Ls) {
        this.jarian_fider_B_Ls = jarian_fider_B_Ls;
    }

    public String getJarian_fider_B_Lt() {
        return jarian_fider_B_Lt;
    }

    public void setJarian_fider_B_Lt(String jarian_fider_B_Lt) {
        this.jarian_fider_B_Lt = jarian_fider_B_Lt;
    }

    public String getJarian_fider_B_Ln() {
        return jarian_fider_B_Ln;
    }

    public void setJarian_fider_B_Ln(String jarian_fider_B_Ln) {
        this.jarian_fider_B_Ln = jarian_fider_B_Ln;
    }

    public String getJarian_fider_C_Lr() {
        return jarian_fider_C_Lr;
    }

    public void setJarian_fider_C_Lr(String jarian_fider_C_Lr) {
        this.jarian_fider_C_Lr = jarian_fider_C_Lr;
    }

    public String getJarian_fider_C_Ls() {
        return jarian_fider_C_Ls;
    }

    public void setJarian_fider_C_Ls(String jarian_fider_C_Ls) {
        this.jarian_fider_C_Ls = jarian_fider_C_Ls;
    }

    public String getJarian_fider_C_Lt() {
        return jarian_fider_C_Lt;
    }

    public void setJarian_fider_C_Lt(String jarian_fider_C_Lt) {
        this.jarian_fider_C_Lt = jarian_fider_C_Lt;
    }

    public String getJarian_fider_C_Ln() {
        return jarian_fider_C_Ln;
    }

    public void setJarian_fider_C_Ln(String jarian_fider_C_Ln) {
        this.jarian_fider_C_Ln = jarian_fider_C_Ln;
    }

    public String getJarian_fider_D_Lr() {
        return jarian_fider_D_Lr;
    }

    public void setJarian_fider_D_Lr(String jarian_fider_D_Lr) {
        this.jarian_fider_D_Lr = jarian_fider_D_Lr;
    }

    public String getJarian_fider_D_Ls() {
        return jarian_fider_D_Ls;
    }

    public void setJarian_fider_D_Ls(String jarian_fider_D_Ls) {
        this.jarian_fider_D_Ls = jarian_fider_D_Ls;
    }

    public String getJarian_fider_D_Lt() {
        return jarian_fider_D_Lt;
    }

    public void setJarian_fider_D_Lt(String jarian_fider_D_Lt) {
        this.jarian_fider_D_Lt = jarian_fider_D_Lt;
    }

    public String getJarian_fider_D_Ln() {
        return jarian_fider_D_Ln;
    }

    public void setJarian_fider_D_Ln(String jarian_fider_D_Ln) {
        this.jarian_fider_D_Ln = jarian_fider_D_Ln;
    }




    public String getJarian_fider_E_Lr() {
        return jarian_fider_E_Lr;
    }

    public void setJarian_fider_E_Lr(String jarian_fider_E_Lr) {
        this.jarian_fider_E_Lr = jarian_fider_E_Lr;
    }

    public String getJarian_fider_E_Ls() {
        return jarian_fider_E_Ls;
    }

    public void setJarian_fider_E_Ls(String jarian_fider_E_Ls) {
        this.jarian_fider_E_Ls = jarian_fider_E_Ls;
    }

    public String getJarian_fider_E_Lt() {
        return jarian_fider_E_Lt;
    }

    public void setJarian_fider_E_Lt(String jarian_fider_E_Lt) {
        this.jarian_fider_E_Lt = jarian_fider_E_Lt;
    }

    public String getJarian_fider_E_Ln() {
        return jarian_fider_E_Ln;
    }

    public void setJarian_fider_E_Ln(String jarian_fider_E_Ln) {
        this.jarian_fider_E_Ln = jarian_fider_E_Ln;
    }



    public String getEbteda_ffz_Vt() {
        return ebteda_ffz_Vt;
    }

    public void setEbteda_ffz_Vt(String ebteda_ffz_Vt) {
        this.ebteda_ffz_Vt = ebteda_ffz_Vt;
    }

    public String getEbteda_ffz_Vs() {
        return ebteda_ffz_Vs;
    }

    public void setEbteda_ffz_Vs(String ebteda_ffz_Vs) {
        this.ebteda_ffz_Vs = ebteda_ffz_Vs;
    }

    public String getEbteda_ffz_Vr() {
        return ebteda_ffz_Vr;
    }

    public void setEbteda_ffz_Vr(String ebteda_ffz_Vr) {
        this.ebteda_ffz_Vr = ebteda_ffz_Vr;
    }

    public String getEnteha_feder_A_Vt() {
        return enteha_feder_A_Vt;
    }

    public void setEnteha_feder_A_Vt(String enteha_feder_A_Vt) {
        this.enteha_feder_A_Vt = enteha_feder_A_Vt;
    }

    public String getEnteha_feder_A_Vs() {
        return enteha_feder_A_Vs;
    }

    public void setEnteha_feder_A_Vs(String enteha_feder_A_Vs) {
        this.enteha_feder_A_Vs = enteha_feder_A_Vs;
    }

    public String getEnteha_feder_A_Vr() {
        return enteha_feder_A_Vr;
    }

    public void setEnteha_feder_A_Vr(String enteha_feder_A_Vr) {
        this.enteha_feder_A_Vr = enteha_feder_A_Vr;
    }

    public String getEnteha_feder_B_Vt() {
        return enteha_feder_B_Vt;
    }

    public void setEnteha_feder_B_Vt(String enteha_feder_B_Vt) {
        this.enteha_feder_B_Vt = enteha_feder_B_Vt;
    }

    public String getEnteha_feder_B_Vs() {
        return enteha_feder_B_Vs;
    }

    public void setEnteha_feder_B_Vs(String enteha_feder_B_Vs) {
        this.enteha_feder_B_Vs = enteha_feder_B_Vs;
    }

    public String getEnteha_feder_B_Vr() {
        return enteha_feder_B_Vr;
    }

    public void setEnteha_feder_B_Vr(String enteha_feder_B_Vr) {
        this.enteha_feder_B_Vr = enteha_feder_B_Vr;
    }

    public String getEnteha_feder_C_Vt() {
        return enteha_feder_C_Vt;
    }

    public void setEnteha_feder_C_Vt(String enteha_feder_C_Vt) {
        this.enteha_feder_C_Vt = enteha_feder_C_Vt;
    }

    public String getEnteha_feder_C_Vs() {
        return enteha_feder_C_Vs;
    }

    public void setEnteha_feder_C_Vs(String enteha_feder_C_Vs) {
        this.enteha_feder_C_Vs = enteha_feder_C_Vs;
    }

    public String getEnteha_feder_C_Vr() {
        return enteha_feder_C_Vr;
    }

    public void setEnteha_feder_C_Vr(String enteha_feder_C_Vr) {
        this.enteha_feder_C_Vr = enteha_feder_C_Vr;
    }


    public String getEnteha_feder_D_Vt() {
        return enteha_feder_D_Vt;
    }

    public void setEnteha_feder_D_Vt(String enteha_feder_D_Vt) {
        this.enteha_feder_D_Vt = enteha_feder_D_Vt;
    }

    public String getEnteha_feder_D_Vs() {
        return enteha_feder_D_Vs;
    }

    public void setEnteha_feder_D_Vs(String enteha_feder_D_Vs) {
        this.enteha_feder_D_Vs = enteha_feder_D_Vs;
    }

    public String getEnteha_feder_D_Vr() {
        return enteha_feder_D_Vr;
    }

    public void setEnteha_feder_D_Vr(String enteha_feder_D_Vr) {
        this.enteha_feder_D_Vr = enteha_feder_D_Vr;
    }


    public String getEnteha_feder_asli_Vt() {
        return enteha_feder_asli_Vt;
    }

    public void setEnteha_feder_asli_Vt(String enteha_feder_D_Vt) {
        this.enteha_feder_asli_Vt = enteha_feder_D_Vt;
    }

    public String getEnteha_feder_asli_Vs() {
        return enteha_feder_asli_Vs;
    }

    public void setEnteha_feder_asli_Vs(String enteha_feder_D_Vs) {
        this.enteha_feder_asli_Vs = enteha_feder_D_Vs;
    }

    public String getEnteha_feder_asli_Vr() {
        return enteha_feder_asli_Vr;
    }

    public void setEnteha_feder_asli_Vr(String enteha_feder_D_Vr) {
        this.enteha_feder_asli_Vr = enteha_feder_D_Vr;
    }


    public String getEbteda_ffz2_Vt() {
        return ebteda_ffz2_Vt;
    }

    public void setEbteda_ffz2_Vt(String ebteda_ffz_Vt) {
        this.ebteda_ffz2_Vt = ebteda_ffz_Vt;
    }

    public String getEbteda_ffz2_Vs() {
        return ebteda_ffz2_Vs;
    }

    public void setEbteda_ffz2_Vs(String ebteda_ffz_Vs) {
        this.ebteda_ffz2_Vs = ebteda_ffz_Vs;
    }

    public String getEbteda_ffz2_Vr() {
        return ebteda_ffz2_Vr;
    }

    public void setEbteda_ffz2_Vr(String ebteda_ffz_Vr) {
        this.ebteda_ffz2_Vr = ebteda_ffz_Vr;
    }

    public String getEnteha_feder_A2_Vt() {
        return enteha_feder_A2_Vt;
    }

    public void setEnteha_feder_A2_Vt(String enteha_feder_A_Vt) {
        this.enteha_feder_A2_Vt = enteha_feder_A_Vt;
    }

    public String getEnteha_feder_A2_Vs() {
        return enteha_feder_A2_Vs;
    }

    public void setEnteha_feder_A2_Vs(String enteha_feder_A_Vs) {
        this.enteha_feder_A2_Vs = enteha_feder_A_Vs;
    }

    public String getEnteha_feder_A2_Vr() {
        return enteha_feder_A2_Vr;
    }

    public void setEnteha_feder_A2_Vr(String enteha_feder_A_Vr) {
        this.enteha_feder_A2_Vr = enteha_feder_A_Vr;
    }

    public String getEnteha_feder_B2_Vt() {
        return enteha_feder_B2_Vt;
    }

    public void setEnteha_feder_B2_Vt(String enteha_feder_B_Vt) {
        this.enteha_feder_B2_Vt = enteha_feder_B_Vt;
    }

    public String getEnteha_feder_B2_Vs() {
        return enteha_feder_B2_Vs;
    }

    public void setEnteha_feder_B2_Vs(String enteha_feder_B_Vs) {
        this.enteha_feder_B2_Vs = enteha_feder_B_Vs;
    }

    public String getEnteha_feder_B2_Vr() {
        return enteha_feder_B2_Vr;
    }

    public void setEnteha_feder_B2_Vr(String enteha_feder_B_Vr) {
        this.enteha_feder_B2_Vr = enteha_feder_B_Vr;
    }

    public String getEnteha_feder_C2_Vt() {
        return enteha_feder_C2_Vt;
    }

    public void setEnteha_feder_C2_Vt(String enteha_feder_C_Vt) {
        this.enteha_feder_C2_Vt = enteha_feder_C_Vt;
    }

    public String getEnteha_feder_C2_Vs() {
        return enteha_feder_C2_Vs;
    }

    public void setEnteha_feder_C2_Vs(String enteha_feder_C_Vs) {
        this.enteha_feder_C2_Vs = enteha_feder_C_Vs;
    }

    public String getEnteha_feder_C2_Vr() {
        return enteha_feder_C2_Vr;
    }

    public void setEnteha_feder_C2_Vr(String enteha_feder_C_Vr) {
        this.enteha_feder_C2_Vr = enteha_feder_C_Vr;
    }


    public String getEnteha_feder_D2_Vt() {
        return enteha_feder_D2_Vt;
    }

    public void setEnteha_feder_D2_Vt(String enteha_feder_D_Vt) {
        this.enteha_feder_D2_Vt = enteha_feder_D_Vt;
    }

    public String getEnteha_feder_D2_Vs() {
        return enteha_feder_D_Vs;
    }

    public void setEnteha_feder_D2_Vs(String enteha_feder_D_Vs) {
        this.enteha_feder_D2_Vs = enteha_feder_D_Vs;
    }

    public String getEnteha_feder_D2_Vr() {
        return enteha_feder_D2_Vr;
    }

    public void setEnteha_feder_D2_Vr(String enteha_feder_D_Vr) {
        this.enteha_feder_D2_Vr = enteha_feder_D_Vr;
    }

    public String getEnteha_feder_asli2_Vt() {
        return enteha_feder_asli2_Vt;
    }

    public void setEnteha_feder_asli2_Vt(String enteha_feder_D_Vt) {
        this.enteha_feder_asli2_Vt = enteha_feder_D_Vt;
    }

    public String getEnteha_feder_asli2_Vs() {
        return enteha_feder_asli2_Vs;
    }

    public void setEnteha_feder_asli2_Vs(String enteha_feder_D_Vs) {
        this.enteha_feder_asli2_Vs = enteha_feder_D_Vs;
    }

    public String getEnteha_feder_asli2_Vr() {
        return enteha_feder_asli2_Vr;
    }

    public void setEnteha_feder_asli2_Vr(String enteha_feder_D_Vr) {
        this.enteha_feder_asli2_Vr = enteha_feder_D_Vr;
    }

    public String getNoe_kabl_asli() {
        return noe_kabl_asli;
    }

    public void setNoe_kabl_asli(String noe_kabl_asli) {
        this.noe_kabl_asli = noe_kabl_asli;
    }

    public String getMaghta_kabl_asli() {
        return maghta_kabl_asli;
    }

    public void setMaghta_kabl_asli(String maghta_kabl_asli) {
        this.maghta_kabl_asli = maghta_kabl_asli;
    }



    public String getNoe_kabl_A() {
        return noe_kabl_A;
    }

    public void setNoe_kabl_A(String noe_kabl_asli) {
        this.noe_kabl_A = noe_kabl_asli;
    }

    public String getMaghta_kabl_A() {
        return maghta_kabl_A;
    }

    public void setMaghta_kabl_A(String maghta_kabl_asli) {
        this.maghta_kabl_A = maghta_kabl_asli;
    }
    public String getNoe_kabl_B() {
        return noe_kabl_B;
    }

    public void setNoe_kabl_B(String noe_kabl_asli) {
        this.noe_kabl_B = noe_kabl_asli;
    }

    public String getMaghta_kabl_B() {
        return maghta_kabl_B;
    }

    public void setMaghta_kabl_B(String maghta_kabl_asli) {
        this.maghta_kabl_B = maghta_kabl_asli;
    }
    public String getNoe_kabl_C() {
        return noe_kabl_C;
    }

    public void setNoe_kabl_C(String noe_kabl_asli) {
        this.noe_kabl_C = noe_kabl_asli;
    }

    public String getMaghta_kabl_C() {
        return maghta_kabl_C;
    }

    public void setMaghta_kabl_C(String maghta_kabl_asli) {
        this.maghta_kabl_C = maghta_kabl_asli;
    }
    public String getNoe_kabl_D() {
        return noe_kabl_D;
    }

    public void setNoe_kabl_D(String noe_kabl_asli) {
        this.noe_kabl_A = noe_kabl_asli;
    }

    public String getMaghta_kabl_D() {
        return maghta_kabl_D;
    }

    public void setMaghta_kabl_D(String maghta_kabl_asli) {
        this.maghta_kabl_D = maghta_kabl_asli;
    }
    public String getNoe_kabl_E() {
        return noe_kabl_E;
    }

    public void setNoe_kabl_E(String noe_kabl_asli) {
        this.noe_kabl_E = noe_kabl_asli;
    }

    public String getMaghta_kabl_E() {
        return maghta_kabl_E;
    }

    public void setMaghta_kabl_E(String maghta_kabl_asli) {
        this.maghta_kabl_E = maghta_kabl_asli;
    }


    public int getCode_tajhiz() {
        return code_tajhiz;
    }

    public void setCode_tajhiz(int code_tajhiz) {
        this.code_tajhiz = code_tajhiz;
    }

    public int getCode_ekip() {
        return code_ekip;
    }

    public void setCode_ekip(int code_ekip) {
        this.code_ekip = code_ekip;
    }

    public int getNoe_bargiri() {
        return noe_bargiri;
    }

    public void setNoe_bargiri(int noe_bargiri) {
        this.noe_bargiri = noe_bargiri;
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
}
