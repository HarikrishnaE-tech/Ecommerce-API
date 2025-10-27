package com.API_PROJ.EcommerceSpringAPI.Model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Order {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderid;

    private BigDecimal totalPrice;

    private String Status;  //PENDING, PLACED, DELIVERED

    private LocalDateTime orderDate;
@ManyToOne
    private User user;
@OneToMany
    private List<CartItem > cartItem=new ArrayList<>();


    public Order() {
    }

    public Order(Long orderid, BigDecimal totalPrice, String status, LocalDateTime orderDate, User user, List<CartItem> cartItem) {
        this.orderid = orderid;
        this.totalPrice = totalPrice;
        Status = status;
        this.orderDate = orderDate;
        this.user = user;
        this.cartItem = cartItem;
    }

    public Long getOrderid() {
        return orderid;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return Status;
    }

    public User getUser() {
        return user;
    }

    public List<CartItem> getCartItem() {
        return cartItem;
    }

    public void setOrderid(Long orderid) {
        this.orderid = orderid;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setCartItem(List<CartItem> cartItem) {
        this.cartItem = cartItem;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
}
