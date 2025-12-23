package com.pixel0.Ex12.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
    @GetMapping("/api/admin/hello")
    public String helloAdmin() {
        return "Hello from ADMIN endpoint (ROLE_ADMIN only)";
    }
}
