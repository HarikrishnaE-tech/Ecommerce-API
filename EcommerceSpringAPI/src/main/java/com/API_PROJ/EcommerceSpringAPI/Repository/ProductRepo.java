package com.API_PROJ.EcommerceSpringAPI.Repository;

import com.API_PROJ.EcommerceSpringAPI.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {
    Optional< Product> findById(Long productid);


}
