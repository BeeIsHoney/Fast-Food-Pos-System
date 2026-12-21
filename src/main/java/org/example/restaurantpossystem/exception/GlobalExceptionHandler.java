package org.example.restaurantpossystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StaffNotFoundException.class)
    public ResponseEntity<String> handleStaffNotFound(StaffNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(StaffUserNameAlreadyExistsException.class)
    public ResponseEntity<String> handleStaffUserNameAlreadyExists(StaffUserNameAlreadyExistsException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException .class)
    public ResponseEntity<String> handleAccessDenied (AccessDeniedException e){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
    }

    @ExceptionHandler(MenuItemsNotFoundException.class )
    public ResponseEntity<String> handleMenuItemsNotFound (MenuItemsNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(MenuItemsAlreadyExistsException.class )
    public ResponseEntity<String> handleMenuItemsAlreadyExists (MenuItemsAlreadyExistsException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }

    @ExceptionHandler(MenuCategoryAlreadyExists.class )
    public ResponseEntity<String> handleMenuCategoryAlreadyExists (MenuCategoryAlreadyExists e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
    @ExceptionHandler(MenuCategoryNotFoundException.class )
    public ResponseEntity<String> handleMenuCategoryNotFound (MenuCategoryNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }






}
