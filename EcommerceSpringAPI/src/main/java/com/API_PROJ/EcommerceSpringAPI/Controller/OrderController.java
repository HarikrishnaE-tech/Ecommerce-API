package com.API_PROJ.EcommerceSpringAPI.Controller;

import com.API_PROJ.EcommerceSpringAPI.Model.Order;
import com.API_PROJ.EcommerceSpringAPI.Repository.OrderRepo;
import com.API_PROJ.EcommerceSpringAPI.Service.OderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OderService orderService;
    @PostMapping("/paceorder")
    public ResponseEntity<Order> placeOrder(String userName){
      Order order=  orderService.placeOrder(userName);
      return new ResponseEntity<>(order, HttpStatus.OK);
    }

    public ResponseEntity<List<Order>> getUserOrder(String username){
      List<Order>lorder=  orderService.getUserOrder(username);
      return new ResponseEntity<>(lorder,HttpStatus.OK);
    }


}
