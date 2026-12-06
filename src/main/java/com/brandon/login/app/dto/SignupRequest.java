package com.brandon.login.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class SignupRequest {
    @NotBlank(message = "Name is required!")
    private String name;

    @NotBlank(message = "Email is required!")
    @Email(message = "Please provide an valid Email Address!")
    private String email;

    @NotBlank(message = "Password is required!")
    @Size(min=8, max = 50, message = "Password is minimum of 8 and maximum of 50 characters!")
    @Pattern(regexp = ".*[A-Z].*",message = "Must include atleast one uppercase letter!")
    @Pattern(regexp = ".*[a-z].*",message = "Must include atleast one lowercase letter!")
    @Pattern(regexp = ".*\\d.*",message = "Must include atleast one number!")
    @Pattern(regexp = ".*[@$!%*?&#_+=].*",message = "Must include atleast one special character (@$!%*?&#_+=)!")
    private String password;

    @NotBlank(message = "Confirm password is required!")
    private String confirmPassword;


    public SignupRequest(){}

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return email;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getPassword(){
        return password;
    }

    public void setConfirmPassword(String confirmPassword){
        this.confirmPassword = confirmPassword;
    }

    public String getConfirmPassword(){
        return confirmPassword;
    }
}
