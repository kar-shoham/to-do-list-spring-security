package com.shoham.todolist.controller;

import com.shoham.todolist.dto.LoginRequestDto;
import com.shoham.todolist.dto.LoginResponseDto;
import com.shoham.todolist.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController
{
    @Autowired
    AuthService authService;

    @PostMapping("/login")
    ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto)
    {
        LoginResponseDto response = authService.login(loginRequestDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    ResponseEntity<LoginResponseDto> signup(@RequestBody LoginRequestDto loginRequestDto)
    {
        LoginResponseDto response = authService.signup(loginRequestDto);
        return ResponseEntity.ok(response);
    }
}
