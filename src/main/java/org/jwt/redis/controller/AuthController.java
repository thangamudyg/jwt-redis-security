package org.jwt.redis.controller;

import org.jwt.redis.service.TokenStoreService;
import org.jwt.redis.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private TokenStoreService tokenStore;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password) {

        if ("admin".equals(username) && "password".equals(password)) {
            String token = jwtUtil.generateToken(username);

            long ttl = jwtUtil.extractExpiry(token).getTime()
                    - System.currentTimeMillis();

            tokenStore.storeToken(token, ttl);

            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String header) {
        String token = header.substring(7);
        tokenStore.revokeToken(token);
        return ResponseEntity.ok("Logged out");
    }
}
