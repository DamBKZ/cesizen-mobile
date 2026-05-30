package com.example.cesizen_mobile.data.model;

public class ConfirmResetPasswordRequest {
    private String token;
    private String newPassword;

    public ConfirmResetPasswordRequest(String token, String newPassword) {
        this.token = token;
        this.newPassword = newPassword;
    }
}
