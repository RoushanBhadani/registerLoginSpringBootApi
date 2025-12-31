package com.registerloginsystem.registerandlogin.exception;

public class InvalidCredential extends RuntimeException{
    public InvalidCredential(String message) {
        super(message);
    }
}
