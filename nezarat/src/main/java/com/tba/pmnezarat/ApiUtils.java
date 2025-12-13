package com.tba.pmnezarat;

public class ApiUtils {

    private ApiUtils() {}

    public   String BASE_URL = StaticUtilities.base_url+"/api/";

    public static APIService getAPIService() {

        return RetrofitClient.getClient(StaticUtilities.base_url+"/api/").create(APIService.class);
    }
}
