package org.example.restaurantpossystem.exception;

public class MenuCategoryAlreadyExists extends RuntimeException {
    public MenuCategoryAlreadyExists(String message) {
        super(message);
    }
}
