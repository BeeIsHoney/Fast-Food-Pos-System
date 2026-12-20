package org.example.restaurantpossystem.exception;

public class MenuItemsNotFoundException extends RuntimeException {
    public MenuItemsNotFoundException(String message) {
        super(message);
    }
}
