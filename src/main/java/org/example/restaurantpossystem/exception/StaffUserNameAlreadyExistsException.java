package org.example.restaurantpossystem.exception;

public class StaffUserNameAlreadyExistsException extends RuntimeException {
    public StaffUserNameAlreadyExistsException(String message) {
        super(message);
    }
}
