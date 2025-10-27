package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.DTO.UserDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import com.API_PROJ.EcommerceSpringAPI.Security.JwtUtil;
@Service
public class AuthenticationService {

@Autowired
    AuthenticationManager authenticationManager;
@Autowired
UserService userService;

@Autowired
JwtUtil jwtutil;



public String authenticateAndGetToken(String username, String password) {

authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

UserDTO user=userService.getUserDetail(username);
 return jwtutil.generateToken(user.getUsername());

}

    public long getTokenExpirySeconds() {

    return 3600; // since you defined expiration as 1 hour in JwtUtil
    }





}
