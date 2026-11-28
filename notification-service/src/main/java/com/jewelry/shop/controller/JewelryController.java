package com.jewelry.shop.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notify")
public class JewelryController {
    @PostMapping
    public String sendNotify(@RequestBody String message) {
        System.out.println("=== УВЕДОМЛЕНИЕ: " + message + " ===");
        return "Уведомление отправлено!";
    }
}