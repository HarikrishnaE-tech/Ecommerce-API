package com.API_PROJ.EcommerceSpringAPI.Model;

import jakarta.persistence.*;

@Entity
public class CartItem {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    private int quantity;
@ManyToOne
    private Product product;
@ManyToOne
private Cart cart;


    public CartItem() {
    }

    public CartItem(Long cartId, int quantity, Product product, Cart cart) {
        this.cartId = cartId;
        this.quantity = quantity;
        this.product = product;
        this.cart = cart;
    }

    public Long getCartId() {
        return cartId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
