package com.example.cesizen_mobile.data.network;

import androidx.annotation.NonNull;

import java.io.IOException;

import fr.cesizen.mobile.data.storage.SessionManager;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    private final SessionManager sessionManager;
    private final CookieStore cookieStore;
    private final String apiHost;

    public AuthInterceptor(SessionManager sessionManager, CookieStore cookieStore, String apiHost) {
        this.sessionManager = sessionManager;
        this.cookieStore = cookieStore;
        this.apiHost = apiHost;
    }

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        Request.Builder builder = original.newBuilder();

        String accessToken = sessionManager.getAccessToken();
        if (accessToken != null) {
            builder.header("Authorization", "Bearer " + accessToken);
        }

        String xsrf = cookieStore.getXsrfToken(apiHost);
        if (xsrf != null) {
            builder.header("X-XSRF-TOKEN", xsrf);
        }

        return chain.proceed(builder.build());
    }
}
