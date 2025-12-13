package com.tba.pm;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiUtils {

    private ApiUtils() {}

    public static final String BASE_URL = StaticUtilities.base_url+"/api/";

    public static APIService getAPIService() {



        OkHttpClient.Builder httpClient = new OkHttpClient.Builder()
                .callTimeout(2, TimeUnit.MINUTES)
                .connectTimeout(120, TimeUnit.SECONDS)
                .readTimeout(120, TimeUnit.SECONDS)
                .writeTimeout(120, TimeUnit.SECONDS);

        Retrofit.Builder builder = new Retrofit.Builder()
                .baseUrl(BASE_URL);


        builder.client(httpClient.build());

        Retrofit retrofit = builder.build();

//Create service
       // RssService rssService = retrofit.create(RssService.class);
        return RetrofitClient.getClient(StaticUtilities.base_url+"/api/").create(APIService.class);
    }

}
