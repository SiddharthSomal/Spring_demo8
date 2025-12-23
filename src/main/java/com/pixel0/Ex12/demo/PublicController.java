package com.pixel0.Ex12.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {
    @GetMapping("/api/public/hello")
    public String publicHello() {
        return "Hello from PUBLIC endpoint (no auth needed)";
    }
}
