package com.pixel0.Ex12.demo;

import com.pixel0.Ex12.user.User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class MeController {
    @GetMapping("/me")
    public Object me(@AuthenticationPrincipal User user) {
        return new Object() {
            public final Long id = user.getId();
            public final String username = user.getUsername();
            public final String role = user.getRole().name();
        };
    }
}
