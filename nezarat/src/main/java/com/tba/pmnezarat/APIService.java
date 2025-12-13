package com.tba.pmnezarat;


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
    @GET("Ekip/GetNezaratAppVersion")
    Call<String> GetNezaratAppVersion(
    );
    @GET("Ekip/GetChecklistVersion")
    Call<String> GetChecklistVersion(
    );
    @GET("Ekip/GetChecklistFile")
    Call<String> GetChecklistFile();
    @GET("Ekip/GetEkipInfo/{userName}/{Password}")
    Call<String> GetEkipInfo(@Path(value="userName") String userName,
                                    @Path(value="Password",encoded = true) String Password
    );
    @GET("Ekip/GetEkipNazerInfo/{userName}/{Password}")
    Call<List<ProjectFile>> GetEkipNazerInfo(@Path(value="userName") String userName,
                    @Path(value="Password",encoded = true) String Password
                       );
    @POST("Bazdid/SabteIradeTajhiz")
    Call<String> SabteIradeTajhiz(@Body  String query );
    @POST("Bazdid/HazfeIradat2")
    Call<String> HazfeIradat2(@Body  String query );
    @POST("Bazdid/SabteTajhizejadid")
    Call<String> SabteTajhizejadid(@Body String data);
    @Multipart
    @POST("Bazdid/SabteTasvireIrad")
    Call<String> SabteTasavireIrad(@Part List<MultipartBody.Part> files,
                                            @Part("pk_id") RequestBody pk_id, @Part("local_query") String local_query);
}