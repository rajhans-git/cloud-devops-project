package com.example.employee_management_platform;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Employee Management Platform is Running Successfully!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Raj! Spring Boot + Docker is Working.";
    }
}
