package com.registerloginsystem.registerandlogin.exception;

public class DeactiveByAdmin extends RuntimeException {
    public DeactiveByAdmin(String message) {
        super(message);
    }
}
