package com.brandon.login.app.exception;

public class EmailAlredyExistException extends RuntimeException{
    public EmailAlredyExistException(String message){
        super(message);
    }
}
