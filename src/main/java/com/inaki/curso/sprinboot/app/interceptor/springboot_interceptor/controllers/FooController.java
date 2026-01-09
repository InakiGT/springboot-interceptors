package com.inaki.curso.sprinboot.app.interceptor.springboot_interceptor.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/app")
public class FooController {
    @GetMapping("/foo")
    public Map<String, String> foo() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "handler foo de controlador");

        return response;
    }

    @GetMapping("/bar")
    public Map<String, String> bar() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "handler bar de controlador");

        return response;
    }
    
    @GetMapping("/baz")
    public Map<String, String> baz() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "handler baz de controlador");

        return response;
    }
}
