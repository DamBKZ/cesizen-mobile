package com.example.cesizen_mobile.data.model;

public class UpdateUserRequest {
    private String email;
    private String pseudo;

    public UpdateUserRequest(String email, String pseudo) {
        this.email = email;
        this.pseudo = pseudo;
    }
}
