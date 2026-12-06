package com.brandon.login.app.controller;

import org.springframework.stereotype.Controller;

import com.brandon.login.app.dto.SignupRequest;
import com.brandon.login.app.exception.EmailAlredyExistException;
import com.brandon.login.app.model.User;
import com.brandon.login.app.service.UserService;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller 
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/sign-up")
    public String showSignUpForm(Model user) {
        user.addAttribute("signupRequest", new SignupRequest());
        return "signup";
    }

    @PostMapping("/sign-up")
    public String signupProcess(@Valid @ModelAttribute("signupRequest") SignupRequest request,BindingResult result) {
        if (request.getPassword() != null && !request.getPassword().equals(request.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "error.signupRequest", "Passwords do not match");
        }
        
        if(result.hasErrors()){
            return "signup";
        }
        
        try{
            userService.registerUser(request);
        }catch(EmailAlredyExistException e){
            result.rejectValue("email", "error.signupRequest",e.getMessage());
            return "signup";
        }

        return "redirect:/login?registered";
    }
    
    @GetMapping("/dashboard")
    public String showDashboard() {
        return "home";
    }
}
