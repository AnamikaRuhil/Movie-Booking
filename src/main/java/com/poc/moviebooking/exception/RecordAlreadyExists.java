package com.poc.moviebooking.exception;

public class RecordAlreadyExists extends RuntimeException {
    public RecordAlreadyExists(String message) {
        super(message);
    }
}