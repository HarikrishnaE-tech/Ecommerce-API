package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.DTO.UserDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.User;

public interface UserService {

    public User registerUser(User user);

    public UserDTO getUserDetail(String Username);

    public User createAdmin(User admin);

}
