package com.tba.pmbargiri;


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


public interface APIService {
    @GET("Ekip/GetAppVersionBargiri")
    Call<String> GetAppVersionBargiri(
    );
    @GET("Ekip/GetEkipBargiriInfo/{userName}/{Password}")
    Call<String> GetEkipBargiriInfo(@Path(value="userName") String userName,
                    @Path(value="Password",encoded = true) String Password
                       );
    @POST("Bazdid/SabteIradeTajhiz")
    Call<String> SabteIradeTajhiz(@Body  String query );
    @POST("Bazdid/HazfeIradat")
    Call<String> HazfeIradat(@Body  String query );
    @POST("Bazdid/SabteTajhizejadid")
    Call<String> SabteTajhizejadid(@Body String data);
    @Multipart
    @POST("Bazdid/SabteTasvireIrad")
    Call<String> SabteTasavireIrad(@Part List<MultipartBody.Part> files,
                                            @Part("pk_id") RequestBody pk_id, @Part("local_query") String local_query);
}