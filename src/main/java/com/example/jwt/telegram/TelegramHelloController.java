package com.example.jwt.telegram;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TelegramHelloController {

    @GetMapping("/api/telegram-hello")
    public Map<String, String> telegramHello() {
        return Map.of("message", "hello-telegram");
    }
}
