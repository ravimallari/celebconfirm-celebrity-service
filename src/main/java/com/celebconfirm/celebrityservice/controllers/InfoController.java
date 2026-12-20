package com.celebconfirm.celebrityservice.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @Value("${spring.application.name}")
    private String appName;

    @GetMapping("/info")
    public String info() {
        return appName;
    }
}
