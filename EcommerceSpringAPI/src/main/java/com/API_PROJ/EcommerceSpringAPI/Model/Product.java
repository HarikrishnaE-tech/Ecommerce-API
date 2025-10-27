package com.API_PROJ.EcommerceSpringAPI.Model;

import jakarta.persistence.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Product {

    private Long prodid;

    private String productname;

    private String prod_description;

    private BigDecimal price;

    private int stock;

    private LocalDateTime createdAt;


    public Product() {
    }

    public Long getProdid() {
        return prodid;
    }

    public String getProductname() {
        return productname;
    }

    public String getProd_description() {
        return prod_description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setProdid(Long prodid) {
        this.prodid = prodid;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public void setProd_description(String prod_description) {
        this.prod_description = prod_description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
