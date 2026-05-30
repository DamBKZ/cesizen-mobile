package com.example.cesizen_mobile.data.api;

import fr.cesizen.mobile.data.model.AdviceResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

import java.util.List;

public interface AdviceApi {

    @GET("/api/advice/{level}")
    Call<List<AdviceResponse>> getAdviceByLevel(@Path("level") String level);
}
