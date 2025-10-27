package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.Model.Cart;
import com.API_PROJ.EcommerceSpringAPI.Model.CartItem;
import com.API_PROJ.EcommerceSpringAPI.Model.Product;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Repository.CartItemRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.CartRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.ProductRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


public class CartServiceIMPL implements CartService{

    @Autowired
    UserRepo userRepo;
    @Autowired
    CartRepo cartRepo;
    @Autowired
    ProductRepo productRepo;
    @Autowired
    CartItemRepo cartItemRepo;


    @Override
    public Cart addtoCart(String username, Long productid, int quantity) {
      User user=  userRepo.findByUserName(username).orElseThrow(()-> new RuntimeException("username dont Exist"));//geting the user details
        Cart cart =  cartRepo.findByUser(user).orElseGet(Cart::new);// checking cart exist or else creating a new cart
        cart.setUser(user);
        Product product=productRepo.findById(productid).orElseThrow(()-> new RuntimeException());// getting the product details
        CartItem cartitem =new CartItem();
        cartitem.setCart(cart);
        cartitem.setProduct(product);
        cartitem.setQuantity(quantity);

        cart.getItems().add(cartitem);
        return cartRepo.save(cart);


    }

    @Override
    public List<CartItem> viewCart(String username) {
      Cart cart=  cartRepo.findByUserName(username).orElseThrow(()->new RuntimeException("no user exist"));
      return cart.getItems();



    }
}
