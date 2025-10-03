package com.example.po.controller;

import com.example.po.request.RequestUser;
import com.example.po.service.UserService;
import com.example.po.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RegisterController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RequestUser request) {
        return ResponseEntity.ok(ResponseUtil.success("User registered successfully",userService.createUser(request)));
    }
}
