package com.order.services;

import com.order.entities.Orders;

import java.util.List;

public interface OrderService {

    Orders create(Orders orders);
    List<Orders> get();
    Orders getOne(Long id);

    List<Orders> getOrderOfUser(Long userId);

}
