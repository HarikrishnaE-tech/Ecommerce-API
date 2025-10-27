package com.API_PROJ.EcommerceSpringAPI.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

@NotBlank(message = "username is required")
    private String username;
@Email(message = "valid email is required")
@NotBlank(message = "email is required")
    private String email;
@NotBlank(message = "valid password is required")
@Size(min = 6,message = "password must be atleat 6 character")
    private String password;
    private String role;


    public RegisterRequest() {
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
