package com.whale.auth.controller;

import com.whale.common.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody Map<String, String> loginRequest) {
        // TODO: implement JWT login
        return Result.success(Map.of("token", "placeholder-jwt-token"));
    }

    @GetMapping("/info")
    public Result<Map<String, Object>> getUserInfo() {
        // TODO: extract user from JWT and return info
        return Result.success(Map.of(
                "username", "admin",
                "role", "COORDINATOR"
        ));
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        // TODO: invalidate token in Redis
        return Result.success();
    }
}
