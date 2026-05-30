package com.example.cesizen_mobile.data.network;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import fr.cesizen.mobile.data.api.AuthApi;
import fr.cesizen.mobile.data.api.UserApi;
import fr.cesizen.mobile.data.api.DiagnosticApi;
import fr.cesizen.mobile.data.api.InformationApi;
import fr.cesizen.mobile.data.api.AdviceApi;
import fr.cesizen.mobile.data.storage.SessionManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String BASE_URL = "https://ton-backend-cesizen/api/"; // à adapter
    private static ApiClient instance;

    private final AuthApi authApi;
    private final UserApi userApi;
    private final DiagnosticApi diagnosticApi;
    private final InformationApi informationApi;
    private final AdviceApi adviceApi;

    private ApiClient(Context context) {
        SessionManager sessionManager = new SessionManager(context);
        CookieStore cookieStore = new CookieStore();

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        String host = "ton-backend-cesizen"; // à adapter (host réel)

        OkHttpClient client = new OkHttpClient.Builder()
                .cookieJar(cookieStore)
                .addInterceptor(new AuthInterceptor(sessionManager, cookieStore, host))
                .addInterceptor(logging)
                .build();

        Gson gson = new GsonBuilder().create();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();

        authApi = retrofit.create(AuthApi.class);
        userApi = retrofit.create(UserApi.class);
        diagnosticApi = retrofit.create(DiagnosticApi.class);
        informationApi = retrofit.create(InformationApi.class);
        adviceApi = retrofit.create(AdviceApi.class);
    }

    public static synchronized ApiClient getInstance(Context context) {
        if (instance == null) {
            instance = new ApiClient(context.getApplicationContext());
        }
        return instance;
    }

    public AuthApi getAuthApi() { return authApi; }
    public UserApi getUserApi() { return userApi; }
    public DiagnosticApi getDiagnosticApi() { return diagnosticApi; }
    public InformationApi getInformationApi() { return informationApi; }
    public AdviceApi getAdviceApi() { return adviceApi; }
}
