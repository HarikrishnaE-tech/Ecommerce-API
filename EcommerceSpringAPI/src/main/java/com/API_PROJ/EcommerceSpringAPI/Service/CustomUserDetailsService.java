package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepo.findByUserName(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + username));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                (Collection<? extends GrantedAuthority>) user.getRoles() // should return a collection of GrantedAuthority
        );
    }
}
