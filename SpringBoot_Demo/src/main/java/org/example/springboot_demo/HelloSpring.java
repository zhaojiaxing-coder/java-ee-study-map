package org.example.springboot_demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloSpring {
    @RequestMapping("/hello")
    public String hello(){
        System.out.println(111);
        return "Hello SpringBoot";
    }
}
