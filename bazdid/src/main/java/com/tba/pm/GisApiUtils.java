package com.tba.pm;


import com.tba.pm.GisRetrofitClient;

public class GisApiUtils {

    private GisApiUtils() {}

    public static final String BASE_URL2 = "http://10.150.145.35:8181/api/";

    public static GisAPIService getAPIService() {

        return GisRetrofitClient.getClient(BASE_URL2).create(GisAPIService.class);
    }
}
