package com.tba.pmmojri;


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
    @GET("Ekip/GetAppVersionMojri")
    Call<String> GetAppVersionMojri(
    );
    @GET("Ekip/GetChecklistVersion")
    Call<String> GetChecklistVersion(
    );
    @GET("Ekip/GetEkipMojriInfo/{userName}/{Password}")
    Call<String> GetEkipMojriInfo(@Path(value="userName") String userName,
                    @Path(value="Password",encoded = true) String Password
                       );
    @GET("Ekip/GetChecklistFile")
    Call<String> GetChecklistFile();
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