package com.API_PROJ.EcommerceSpringAPI.Repository;

import com.API_PROJ.EcommerceSpringAPI.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

    Optional<User> findByUserName(String username);

    Boolean existByUsername(String username);

    Boolean existByEmail(String email);



}
