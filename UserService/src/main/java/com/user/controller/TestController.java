package com.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-test")
public class TestController {

    @GetMapping()
    public String userTest(){
      return "this is user test controller";

    }
}
