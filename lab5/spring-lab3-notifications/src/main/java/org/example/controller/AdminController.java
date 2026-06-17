package org.example.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/ping")
    public String ping() {
        return "Только для администратора!";
    }

    @GetMapping("/info")
    public Map<String, String> adminInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("message", "Это админская панель");
        info.put("access", "Только ROLE_ADMIN");
        return info;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public String getAllUsers() {
        return "Список всех пользователей (только для админа)";
    }
}