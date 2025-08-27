package com.spark.oauth2_web_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/")
    public String home(){
        return "Hello Spring <h1>OAuth 2.0</h1>";
    }
}
