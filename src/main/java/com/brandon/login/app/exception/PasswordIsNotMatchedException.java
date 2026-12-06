package com.brandon.login.app.exception;

public class PasswordIsNotMatchedException extends RuntimeException{
    public PasswordIsNotMatchedException(String message){
        super(message);
    }
}
