package com.campushire.dto;

public class LoginResponse {

    private final String token;
    private final String email;
    private final String username;
    private final String role;

    public LoginResponse(String token, String email, String username, String role) {
        this.token = token;
        this.email = email;
        this.username = username;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}