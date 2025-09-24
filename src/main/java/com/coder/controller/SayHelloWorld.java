package com.coder.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("gzx")
public class SayHelloWorld {
    @GetMapping("say")
    public String HelloWorld() {
        return "Hello World";
    }
}
