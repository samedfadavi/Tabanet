package com.tba.pm;


import com.google.gson.JsonObject;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;


public interface GisAPIService {
    @POST("GenerateToken")
    Call<JsonObject> GenerateToken(@Body  RequestBody input);
    @POST("SetGeoData")
    Call<JsonObject> SetGeoData(@Body  JsonObject input);
}
