package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.DTO.UserDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.Role;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Repository.RoleRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.Optional;

@Service
public class UserServiceIMPl implements UserService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    RoleRepo roleRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;



    @Override
    public User registerUser(User user) {
        if(userRepo.existByEmail(user.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"email exist");
        }

    user.setPassword(passwordEncoder.encode(user.getPassword()));
        //rolerepo is searching whether 'role-customer' a rolename is available or not in the is available is send  to role variable
    Role role=roleRepo.findByName("ROLE_CUSTOMER").orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"username not found"));
    user.setRoles(Collections.singleton(role));
     return userRepo.save(user);


    }

    @Override
    public UserDTO getUserDetail(String Username) {
        User user = userRepo.findByUserName(Username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        String roleName=user.getRoles().iterator().next().getName();

        return new UserDTO(user.getUserid(),user.getUsername(),user.getEmail(),roleName);
    }

    @Override
    public User createAdmin(User admin) {
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Role not found"));
        admin.getRoles().add(adminRole);
       return userRepo.save(admin);

    }


}
