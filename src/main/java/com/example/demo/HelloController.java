package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello, World";
    }

    @GetMapping("/broken")
    public String broken() {
        int x = 1 / 0; // intentional divide-by-zero error
        return "Will not reach: " + x;
    }
}
