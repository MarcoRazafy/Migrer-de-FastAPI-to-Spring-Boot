package com.example.hotelbooking.exception;

public class InvalidRoomNumberException extends RuntimeException {
    public InvalidRoomNumberException(String message) {
        super(message);
    }
}