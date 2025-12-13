package com.tba.pmmojri;


import com.google.gson.JsonObject;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;


public interface GisAPIService {
    @POST("GenerateToken")
    Call<JsonObject> GenerateToken(@Body  RequestBody input);
    @POST("SetGeoData")
    Call<JsonObject> SetGeoData(@Body  JsonObject input);
}
