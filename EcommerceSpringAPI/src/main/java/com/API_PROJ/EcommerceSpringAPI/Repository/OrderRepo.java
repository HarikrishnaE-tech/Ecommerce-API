package com.API_PROJ.EcommerceSpringAPI.Repository;

import com.API_PROJ.EcommerceSpringAPI.Model.Order;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
    Optional<Order> findByUsername(String Username);

    List<Order> findByUser(User user);
}
