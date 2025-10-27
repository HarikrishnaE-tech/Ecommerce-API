package com.API_PROJ.EcommerceSpringAPI.DTO;

import jakarta.validation.constraints.NotBlank;

public class AuthRequest {
    @NotBlank(message = "user name is required")
    private String username;
    @NotBlank( message = "password  is required")
    private String password;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
