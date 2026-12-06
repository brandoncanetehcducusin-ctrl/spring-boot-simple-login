package com.brandon.login.app.security;


import java.util.Collections;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.brandon.login.app.model.User;
import com.brandon.login.app.repository.UserRepository;

@Service 
public class CustomUserDetailsService implements UserDetailsService{

    private UserRepository userRepo;

    public CustomUserDetailsService(UserRepository userRepo){
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email)throws UsernameNotFoundException {
        User user = userRepo.findByEmail(email).orElseThrow(() ->  new UsernameNotFoundException("User not found with email: "+email));

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            Collections.emptyList()
        );
    }
}

