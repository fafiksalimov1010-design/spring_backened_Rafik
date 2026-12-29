package com.dea.liblary.Spring__Boot.task5;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontainer {

    @GetMapping("/")
    public String sayHello() {
        return "Hello Spring Boot!";
    }

    @GetMapping("/about")
    public String sayabout() {
        return "My name is Rafik. My age 13. I love playing games and write program";
    }
}
