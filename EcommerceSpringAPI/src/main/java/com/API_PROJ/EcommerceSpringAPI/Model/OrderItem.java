package com.API_PROJ.EcommerceSpringAPI.Model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class OrderItem {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long orderItemid;

private BigDecimal price;

@ManyToOne
private Product product;

@ManyToOne
private Order order;

    public OrderItem() {
    }

    public Long getOrderItemid() {
        return orderItemid;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Product getProduct() {
        return product;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrderItemid(Long orderItemid) {
        this.orderItemid = orderItemid;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
