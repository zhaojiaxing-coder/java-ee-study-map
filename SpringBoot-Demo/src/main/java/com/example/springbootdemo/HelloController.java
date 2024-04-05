package com.example.springbootdemo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @RequestMapping("/sayHi")
    public String hello(){
        return "Hello, SpringBoot!111 ";
    }
}
