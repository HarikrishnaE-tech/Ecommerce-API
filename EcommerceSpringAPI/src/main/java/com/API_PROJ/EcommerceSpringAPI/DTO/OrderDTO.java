package com.API_PROJ.EcommerceSpringAPI.DTO;

import java.util.Date;
import java.util.List;

public class OrderDTO {


    private Long id;
    private Long userId;
    private List<ProductDTO> products;
    private double totalAmount;
    private Date orderDate;

    public OrderDTO() {
    }

    public OrderDTO(Long id, Long userId, List<ProductDTO> products, double totalAmount, Date orderDate) {
        this.id = id;
        this.userId = userId;
        this.products = products;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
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

    public double getTotalAmount() {
        return totalAmount;
    }

    public Date getOrderDate() {
        return orderDate;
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

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }
}
