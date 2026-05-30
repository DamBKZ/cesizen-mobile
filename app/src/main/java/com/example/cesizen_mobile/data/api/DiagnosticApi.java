package com.example.cesizen_mobile.data.api;

import fr.cesizen.mobile.data.model.DiagnosticSubmitRequest;
import fr.cesizen.mobile.data.model.DiagnosticResponse;
import fr.cesizen.mobile.data.model.DiagnosticHistoryResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.util.List;

public interface DiagnosticApi {

    @POST("/api/diagnostic/submit")
    Call<DiagnosticResponse> submitDiagnostic(@Body DiagnosticSubmitRequest request);

    @GET("/api/diagnostic/history/{userId}")
    Call<List<DiagnosticHistoryResponse>> getHistory(@Path("userId") String userId);

    @GET("/api/diagnostic/events")
    Call<List<String>> getEvents();
}
