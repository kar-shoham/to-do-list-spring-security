package com.shoham.todolist.service.impl;

import com.shoham.todolist.repository.UserRepository;
import com.shoham.todolist.service.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsServiceImpl
        implements MyUserDetailsService
{
    @Autowired
    UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException
    {
        return repository.findByUsername(username).orElse(null);
    }
}
