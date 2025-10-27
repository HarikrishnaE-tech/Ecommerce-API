package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.Model.Order;
import com.API_PROJ.EcommerceSpringAPI.Model.User;

import java.util.List;

public interface OderService {

    public Order placeOrder(String userName);

    public List<Order> getUserOrder(String username);



}
