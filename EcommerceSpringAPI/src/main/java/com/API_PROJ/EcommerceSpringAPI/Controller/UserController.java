package com.API_PROJ.EcommerceSpringAPI.Controller;

import com.API_PROJ.EcommerceSpringAPI.DTO.UserDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.Role;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Repository.RoleRepo;
import com.API_PROJ.EcommerceSpringAPI.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Ecom/api/user")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    RoleRepo roleRepo;


    @GetMapping("/getuserdetail")
    public ResponseEntity<UserDTO> getUserdetail(@RequestBody String Username){
        UserDTO user=userService.getUserDetail(Username);
        return new ResponseEntity<>(user,HttpStatus.OK);

    }












}
