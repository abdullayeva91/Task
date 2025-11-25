package com.task.task.exceptions.custom;

public class PetNotAvailableException extends RuntimeException {
    public PetNotAvailableException(String message) {
        super(message);
    }
}
