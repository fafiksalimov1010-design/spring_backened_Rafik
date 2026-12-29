package com.dea.liblary.Spring__Boot.task1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontainer {

    @GetMapping("/")
    public String sayHello() {
        return "Hello Spring Boot!";
    }
}
