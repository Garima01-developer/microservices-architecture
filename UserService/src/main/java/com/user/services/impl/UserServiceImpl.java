package com.user.services.impl;

import com.user.entities.User;
import com.user.repositories.UserRepository;
import com.user.services.OrderClient;
import com.user.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    private OrderClient orderClient;

    public UserServiceImpl(UserRepository userRepository, OrderClient orderClient) {
        this.userRepository = userRepository;
        this.orderClient = orderClient;
    }

    @Override
    public User add(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> get() {
       // return userRepository.findAll();
        List<User> users = userRepository.findAll();
        List<User> newUserList=users.stream().map(user->{
            user.setOrders(orderClient.getOrdersOfUser(user.getId()));
            return user;
        }).collect(Collectors.toList());
        return newUserList;
    }

    @Override
    public User get(Long id) {
       // return userRepository.findById(id).orElseThrow(()->new RuntimeException("user not found"));
        User user= userRepository.findById(id).orElseThrow(()->new RuntimeException("user not found"));
        user.setOrders(orderClient.getOrdersOfUser(user.getId()));
        return user;
    }
}
