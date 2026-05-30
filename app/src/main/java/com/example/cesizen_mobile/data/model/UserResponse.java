package com.example.cesizen_mobile.data.model;

public class UserResponse {
    private String userId;
    private String email;
    private String pseudo;
    private RoleResponse role;
    private String userCreatedAt;

    public String getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getPseudo() { return pseudo; }
    public RoleResponse getRole() { return role; }
    public String getUserCreatedAt() { return userCreatedAt; }
}
