package com.order.services.impl;

import com.order.entities.Orders;
import com.order.repositories.OrdersRepository;
import com.order.services.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrdersServiceImpl implements OrderService {

    private OrdersRepository ordersRepository;

    public OrdersServiceImpl(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }

    @Override
    public Orders create(Orders orders) {
        return ordersRepository.save(orders);
    }

    @Override
    public List<Orders> get() {
        return ordersRepository.findAll();
    }

    @Override
    public Orders getOne(Long id) {
        return ordersRepository.findById(id).orElseThrow(()->new RuntimeException("order not found !!"));
    }

    @Override
    public List<Orders> getOrderOfUser(Long userId) {
        return ordersRepository.findByUserId(userId);
    }
}
