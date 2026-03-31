package com.webproject.web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @RequestMapping("/")
    public String greet(){
        return "hello! there ";
    }
    @RequestMapping("/about")
    public String hello(){
        return "hello! java ";
    }
}
