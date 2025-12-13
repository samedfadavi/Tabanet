package com.tba.pmbargiri;

public class ApiUtils {

    private ApiUtils() {}

    public static final String BASE_URL = StaticUtilities.base_url+"/api/";

    public static APIService getAPIService() {

        return RetrofitClient.getClient(StaticUtilities.base_url+"/api/").create(APIService.class);
    }
}
