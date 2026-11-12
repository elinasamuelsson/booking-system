package com.example.booking_system.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/instance")
public class InstanceController {

    @Value("${INSTANCE:unknown}")
    private String instance;

    @GetMapping
    public String getInstance() {
        return instance;
    }
}
