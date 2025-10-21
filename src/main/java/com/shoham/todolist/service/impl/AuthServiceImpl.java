package com.shoham.todolist.service.impl;

import com.shoham.todolist.dto.LoginRequestDto;
import com.shoham.todolist.dto.LoginResponseDto;
import com.shoham.todolist.model.User;
import com.shoham.todolist.repository.UserRepository;
import com.shoham.todolist.service.AuthService;
import com.shoham.todolist.service.MyUserDetailsService;
import com.shoham.todolist.utils.AuthUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AuthServiceImpl
        implements AuthService
{
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private MyUserDetailsService myUserDetailsService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthUtils authUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto)
    {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        if (Objects.isNull(authentication)) {
            throw new RuntimeException("Invalid Credentials");
        }

        User user = (User) authentication.getPrincipal();
        String jwt = authUtils.getJwt(authentication.getName());
        return LoginResponseDto.builder()
                .userId(user.getId().toString())
                .jwt(jwt)
                .build();
    }

    @Override
    public LoginResponseDto signup(LoginRequestDto loginRequestDto)
    {
        User user = (User) myUserDetailsService.loadUserByUsername(loginRequestDto.getUsername());
        if (Objects.nonNull(user)) {
            throw new RuntimeException("User is already created");
        }

        user = userRepository.save(User.builder()
                .username(loginRequestDto.getUsername())
                .password(passwordEncoder.encode(loginRequestDto.getPassword()))
                .build()
        );

        String jwt = authUtils.getJwt(user.getUsername());
        return LoginResponseDto.builder()
                .userId(user.getId().toString())
                .jwt(jwt)
                .build();
    }
}
