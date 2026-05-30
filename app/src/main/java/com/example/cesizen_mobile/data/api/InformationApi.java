package com.example.cesizen_mobile.data.api;

import fr.cesizen.mobile.data.model.InformationResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

public interface InformationApi {

    @GET("/api/information")
    Call<List<InformationResponse>> getAll();

    @GET("/api/information/search")
    Call<List<InformationResponse>> search(@Query("q") String query);

    @GET("/api/information/{id}")
    Call<InformationResponse> getById(@Path("id") String id);
}
