package com.API_PROJ.EcommerceSpringAPI.Controller;

import com.API_PROJ.EcommerceSpringAPI.DTO.AuthRequest;
import com.API_PROJ.EcommerceSpringAPI.DTO.AuthResponse;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Service.AuthenticationService;
import com.API_PROJ.EcommerceSpringAPI.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthenticationService authservice;
    @Autowired
    UserService userService;

    @PostMapping("/registeruser")
    public ResponseEntity <User> registerUser(@RequestBody User user){
        User user1= userService.registerUser(user);
        return new ResponseEntity<>(user1, HttpStatus.OK);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/createAdmin")
    public ResponseEntity<User> createAdmin(@RequestBody User admin) {
        User user= userService.createAdmin(admin);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }


    @RequestMapping("/login")
    public ResponseEntity<AuthResponse>  login(@RequestBody AuthRequest authreq){
      String token=  authservice.authenticateAndGetToken(authreq.getUsername(),authreq.getPassword());
      Long expiry=authservice.getTokenExpirySeconds();
        return ResponseEntity.ok(new AuthResponse(token, expiry));
    }











}
