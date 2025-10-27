package com.API_PROJ.EcommerceSpringAPI.Controller;

import com.API_PROJ.EcommerceSpringAPI.Model.Cart;
import com.API_PROJ.EcommerceSpringAPI.Model.CartItem;
import com.API_PROJ.EcommerceSpringAPI.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {


    @Autowired
    CartService cartservice;
    @PostMapping ("/addcart")
    public ResponseEntity<Cart> addtoCart(String username, Long productid, int quantity) {
      Cart cart=  cartservice.addtoCart(username,productid,quantity);
        return new ResponseEntity<>(cart, HttpStatus.OK);
    }
    @GetMapping("/cartview")
    public ResponseEntity<List<CartItem>> viewCart(String username){
        List<CartItem> lcart=cartservice.viewCart(username);
        return new ResponseEntity<>(lcart,HttpStatus.OK);
    }

}
