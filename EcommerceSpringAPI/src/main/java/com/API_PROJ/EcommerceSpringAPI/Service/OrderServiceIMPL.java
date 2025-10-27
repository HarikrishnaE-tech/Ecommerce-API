package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.Model.Cart;
import com.API_PROJ.EcommerceSpringAPI.Model.Order;
import com.API_PROJ.EcommerceSpringAPI.Model.User;
import com.API_PROJ.EcommerceSpringAPI.Repository.CartRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.OrderRepo;
import com.API_PROJ.EcommerceSpringAPI.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderServiceIMPL implements  OderService{
    @Autowired
    CartRepo cartrepo;
    @Autowired
    UserRepo userepo;
    @Autowired
    OrderRepo orderrepo;


    @Override //here we first get the userdetail and then we get the cart details of that user and then we add the details to the order
    public Order placeOrder(String userName) {
    User user=userepo.findByUserName(userName).orElseThrow(()-> new RuntimeException("username not found"));

   Cart cart= cartrepo.findByUser(user).orElseThrow(()->new RuntimeException("no cart for the user"));

   Order order=new Order();
   order.setUser(user);
   order.setOrderDate(LocalDateTime.now());
   order.setCartItem(new ArrayList<>(cart.getItems()));
   order.setStatus("PlACED");
        BigDecimal total = cart.getItems().stream()
                .map(item -> item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    order.setTotalPrice(total);
    orderrepo.save(order);

    cart.getItems().clear();
    cartrepo.save(cart);

        return orderrepo.save(order);
    }

    @Override
    public List<Order> getUserOrder(String username) {
        User user= userepo.findByUserName(username).orElseThrow(()-> new RuntimeException("no user found"));
        return orderrepo.findByUser(user);
    }


}
