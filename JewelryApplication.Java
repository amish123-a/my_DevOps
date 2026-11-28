package com.jewelry.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class JewelryApplication {
    public static void main(String[] args) {
        SpringApplication.run(JewelryApplication.class, args);
        System.out.println("User Service запущен на порту 8080 (внутри Docker)");
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}