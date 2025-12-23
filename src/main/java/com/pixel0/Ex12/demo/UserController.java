package com.pixel0.Ex12.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @GetMapping("/api/user/hello")
    public String helloUser() {
        return "Hello from USER endpoint (ROLE_USER or ROLE_ADMIN)";
    }

}
