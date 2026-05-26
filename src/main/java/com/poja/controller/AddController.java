package com.poja.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.poja.service.AddService;

@RestController
public class AddController {
    AddService addService;

    @GetMapping("/add")
    public int add (@RequestParam int a, @RequestParam int b ) {
        return addService.add(a, b);
    } 
}
