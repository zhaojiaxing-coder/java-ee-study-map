package com.example.springmvc_demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/request")
@RestController
public class RequestController {
    @RequestMapping("/hello")
//    @RequestMapping  客户端与服务器之间建立连接
//    既可以修饰 类 又可以修饰 方法
//    当其修饰类时,访问方法为:类路径 + 方法路径   例: /request/hello
    public String say(){
        return "hello Spring MVC";
    }
}
