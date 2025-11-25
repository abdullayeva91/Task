package com.task.task.exceptions.custom;

public class AdopterNotFoundException extends RuntimeException {
    public AdopterNotFoundException(String message) {
        super(message);
    }
}
