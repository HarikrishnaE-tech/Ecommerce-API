package com.API_PROJ.EcommerceSpringAPI.Repository;

import com.API_PROJ.EcommerceSpringAPI.Model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepo extends JpaRepository<Long , CartItem> {
}
