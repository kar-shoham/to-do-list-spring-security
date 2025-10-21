package com.shoham.todolist.service;

import com.shoham.todolist.dto.LoginRequestDto;
import com.shoham.todolist.dto.LoginResponseDto;

public interface AuthService
{
    LoginResponseDto login(LoginRequestDto loginRequestDto);

    LoginResponseDto signup(LoginRequestDto loginRequestDto);
}
