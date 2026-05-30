package com.example.cesizen_mobile.data.api;

import fr.cesizen.mobile.data.model.LoginRequest;
import fr.cesizen.mobile.data.model.RequestResetPasswordRequest;
import fr.cesizen.mobile.data.model.ConfirmResetPasswordRequest;
import fr.cesizen.mobile.data.model.ChangePasswordRequest;
import fr.cesizen.mobile.data.model.RegisterRequest;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {

    @POST("/auth/login")
    Call<ResponseBody> login(@Body LoginRequest request);

    @POST("/auth/refresh")
    Call<ResponseBody> refresh();

    @POST("/auth/logout")
    Call<ResponseBody> logout();

    @POST("/auth/reset-password/request")
    Call<ResponseBody> requestReset(@Body RequestResetPasswordRequest request);

    @POST("/auth/reset-password/confirm")
    Call<ResponseBody> confirmReset(@Body ConfirmResetPasswordRequest request);

    @POST("/api/users/register")
    Call<ResponseBody> register(@Body RegisterRequest request);
}
