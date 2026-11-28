package com.jewelry.shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class JewelryController {

    @Autowired
    private RestTemplate restTemplate;

    // --- НОВЫЙ МЕТОД ДЛЯ БРАУЗЕРА ---
     @GetMapping
    public String checkService() {
        return "User Service работает!";
    }

    // --- ВАШ СТАРЫЙ МЕТОД ДЛЯ РЕГИСТРАЦИИ ---
    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> user) {
        String name = user.get("name");
        try {
            restTemplate.postForObject("http://notification-service:8080/api/notify", 
                "Добро пожаловать, " + name + "!", String.class);
            return "Пользователь " + name + " зарегистрирован!";
        } catch (Exception e) {
            return "Пользователь " + name + " создан, но уведомление не ушло: " + e.getMessage();
        }
    }
}