package com.brandon.login.app.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/sign-up")
public class SIgnupController {
    @GetMapping("/Test")
    public String test() {
        return "Hello World";
    }
    
}
