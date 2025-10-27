package com.API_PROJ.EcommerceSpringAPI.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ProductDTO {

    private Long id;
    @NotBlank(message = "product name is required")
    private String name;
    private String description;
    @NotNull(message = "price is required")
    @Min(value=0,message = "price must be >= 0")
    private BigDecimal price;

    @NotNull(message = "stock required")
    @Min(value=0 ,message = "quantity must be >= 0")
    private int stock;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String description, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
