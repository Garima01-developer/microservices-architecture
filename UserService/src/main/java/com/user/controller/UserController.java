package com.user.controller;

import com.user.entities.User;
import com.user.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //create
    @PostMapping
    public User create(@RequestBody User user){
        return userService.add(user);
    }

    //getAll
    @GetMapping
    public List<User> get(){
        return userService.get();
    }
    //get single user
    @GetMapping("/{id}")
    public User getOne(@PathVariable Long id){
        return userService.get(id);
    }

}
