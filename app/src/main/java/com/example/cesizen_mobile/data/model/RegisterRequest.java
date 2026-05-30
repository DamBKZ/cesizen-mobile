package com.example.cesizen_mobile.data.model;

public class RegisterRequest {
    private String email;
    private String password;
    private String pseudo;

    public RegisterRequest(String email, String password, String pseudo) {
        this.email = email;
        this.password = password;
        this.pseudo = pseudo;
    }
}
