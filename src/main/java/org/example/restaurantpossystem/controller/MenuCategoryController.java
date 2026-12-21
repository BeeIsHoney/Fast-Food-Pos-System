package org.example.restaurantpossystem.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.entity.MenuCategory;
import org.example.restaurantpossystem.service.MenuCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/menu-category")
public class MenuCategoryController {

    private final MenuCategoryService menuCategoryService;

    @PostMapping
    public ResponseEntity<MenuCategory> createMenuCategory(@Valid @RequestBody MenuCategory menuCategory){
        return ResponseEntity.status(HttpStatus.CREATED).body(menuCategoryService.createMenuCategory(menuCategory));
    }
}
