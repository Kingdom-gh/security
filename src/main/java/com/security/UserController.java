package com.security;

import com.security.dto.LoginRequest;
import com.security.dto.RegisterRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest dto) {
        return userService.register(dto.username(), dto.password(), dto.role());
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest dto) {
        return userService.login(dto.username(), dto.password());
    }


}
