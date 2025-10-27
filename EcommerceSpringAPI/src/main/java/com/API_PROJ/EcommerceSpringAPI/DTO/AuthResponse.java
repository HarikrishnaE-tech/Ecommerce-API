package com.API_PROJ.EcommerceSpringAPI.DTO;

public class AuthResponse {


    private String token;

    private String tokentype = "Bearer";

    private Long expiresIn;


    public AuthResponse() {
    }

    public AuthResponse(String token, Long expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }

    public String getToken() {
        return token;
    }

    public String getTokentype() {
        return tokentype;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setTokentype(String tokentype) {
        this.tokentype = tokentype;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }
}
