package com.example.cesizen_mobile.data.storage;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "cesizen_prefs";
    private static final String KEY_ACCESS_TOKEN = "access_token";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PSEUDO = "pseudo";
    private static final String KEY_ROLE = "role";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        this.prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveAccessToken(String token) {
        prefs.edit().putString(KEY_ACCESS_TOKEN, token).apply();
    }

    public String getAccessToken() {
        return prefs.getString(KEY_ACCESS_TOKEN, null);
    }

    public void saveUser(String userId, String email, String pseudo, String role) {
        prefs.edit()
                .putString(KEY_USER_ID, userId)
                .putString(KEY_EMAIL, email)
                .putString(KEY_PSEUDO, pseudo)
                .putString(KEY_ROLE, role)
                .apply();
    }

    public String getUserId() { return prefs.getString(KEY_USER_ID, null); }
    public String getEmail() { return prefs.getString(KEY_EMAIL, null); }
    public String getPseudo() { return prefs.getString(KEY_PSEUDO, null); }
    public String getRole() { return prefs.getString(KEY_ROLE, null); }

    public void clear() {
        prefs.edit().clear().apply();
    }
}
