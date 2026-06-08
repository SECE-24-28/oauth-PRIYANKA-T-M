package com.example.oAuth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class OAuthController {
    @GetMapping("login")
    public String login(){
        return "Authenticated";
    }
    @GetMapping("private")
    public String log(){
        return "Autorization";
    }
}
