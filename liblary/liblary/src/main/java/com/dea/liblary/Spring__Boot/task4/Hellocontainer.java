package com.dea.liblary.Spring__Boot.task4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontainer {

    @GetMapping("/")
    public String sayHello() {
        return "Hello Spring Boot!";
    }

    @GetMapping("/favorite-game")
    public String sayStudent() {
        return "My name is Rafik. and my favorite game \n Minecraft,Roblox,Call of duty ";
    }
}
