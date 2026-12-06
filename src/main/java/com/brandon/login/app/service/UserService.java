package com.brandon.login.app.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.brandon.login.app.dto.SignupRequest;
import com.brandon.login.app.exception.EmailAlredyExistException;
import com.brandon.login.app.exception.PasswordIsNotMatchedException;
import com.brandon.login.app.model.User;
import com.brandon.login.app.repository.UserRepository;

@Service
public class UserService {

    private UserRepository userRepo;
    private PasswordEncoder passwordEncryption;

    
    public UserService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncryption = passwordEncoder;
    }

    public void registerUser(SignupRequest request){
        if(userRepo.existsByEmail(request.getEmail())){
            throw new EmailAlredyExistException("Email Already Exist!");
        }

        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new PasswordIsNotMatchedException("Password is not Matched!");
        }


        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncryption.encode(request.getPassword()));
        userRepo.save(user);
        
    }
}
