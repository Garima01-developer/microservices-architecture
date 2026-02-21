package com.user.services;

import com.user.entities.Orders;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//@FeignClient(url="http://localhost:8082", value="Order-Client")
@FeignClient(name="ORDER-SERVICE")
public interface OrderClient {

    @GetMapping("/order/user/{userId}")
    List<Orders> getOrdersOfUser(@PathVariable long userId);
}
