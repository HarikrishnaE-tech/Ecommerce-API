package com.API_PROJ.EcommerceSpringAPI.DTO;

import java.util.List;

public class CartDTO {

    private Long id;
    private Long userId;
    private List<ProductDTO> products;
    private double totalPrice;


    public CartDTO() {
    }

    public CartDTO(Long id, Long userId, List<ProductDTO> products, double totalPrice) {
        this.id = id;
        this.userId = userId;
        this.products = products;
        this.totalPrice = totalPrice;
    }


    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public List<ProductDTO> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
