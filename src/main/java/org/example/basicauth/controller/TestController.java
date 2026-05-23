package org.example.basicauth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class TestController {


    @GetMapping("/user")
    public ResponseEntity<?> user() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("USER AN ADMIN ACCESS");
    }

    @GetMapping("/admin")
    public ResponseEntity<?> admin() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("ONLY ADMIN ACCESS");
    }

    @GetMapping("/auth")
    public ResponseEntity<?> auth() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("EVERY ONE ACCESS");
    }
}
