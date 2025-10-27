package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.Model.Cart;
import com.API_PROJ.EcommerceSpringAPI.Model.CartItem;

import java.util.List;

public interface CartService {


 public  Cart addtoCart(String username, Long productid, int quantity);
 public List<CartItem> viewCart(String username);


}
