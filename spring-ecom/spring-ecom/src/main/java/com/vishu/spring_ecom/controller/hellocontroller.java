package com.vishu.spring_ecom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hellocontroller {

    @GetMapping("hello")
    public String greet()
    {
        return "hello";
    }
}
