package org.example.restaurantpossystem.exception;

public class MenuItemsAlreadyExistsException extends RuntimeException {
    public MenuItemsAlreadyExistsException(String message) {
        super(message);
    }
}
