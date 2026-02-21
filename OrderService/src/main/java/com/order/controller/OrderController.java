package com.order.controller;

import com.order.entities.Orders;
import com.order.services.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    //create
    @PostMapping
    public Orders create(@RequestBody Orders order){
        return orderService.create(order);
    }

    //getAll
    @GetMapping
    public List<Orders> getAll(){
        return orderService.get();
    }

    //get by id
    @GetMapping("/{orderId}")
    public Orders getOne(@PathVariable Long orderId){
        return orderService.getOne(orderId);
    }


    //get all orders of specific quiz
    @GetMapping("/user/{userId}")
    public List<Orders> getOrderOfUser(@PathVariable Long userId){
        return orderService.getOrderOfUser(userId);
    }

}
