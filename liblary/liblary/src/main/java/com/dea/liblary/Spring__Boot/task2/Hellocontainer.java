package com.dea.liblary.Spring__Boot.task2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontainer {

    @GetMapping("/")
    public String sayHello() {
        return "Hello Spring Boot!";
    }

    @GetMapping("/student")
    public String sayStudent() {
        return "My name is Alex. I am learning Spring Boot!\n";
    }
}
