package com.API_PROJ.EcommerceSpringAPI.Repository;

import com.API_PROJ.EcommerceSpringAPI.Model.Cart;
import com.API_PROJ.EcommerceSpringAPI.Model.CartItem;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CartRepo extends JpaRepository<Cart,Long> {

    Optional<Cart> findByUser(User user);

    Optional<Cart>findByUserName(String Username);


}
