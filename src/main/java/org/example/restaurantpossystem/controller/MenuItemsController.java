package org.example.restaurantpossystem.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.MenuItemsDao;
import org.example.restaurantpossystem.dto.CreateMenuItemRequest;
import org.example.restaurantpossystem.dto.MenuItemResponse;
import org.example.restaurantpossystem.dto.UpdateMenuItem;
import org.example.restaurantpossystem.service.MenuItemsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
@RequiredArgsConstructor
public class MenuItemsController {

    private  final MenuItemsService menuItemsService;

    @PostMapping
    public ResponseEntity<MenuItemResponse> createMenuItems(@Valid @RequestBody CreateMenuItemRequest request, Authentication authentication){
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItemsService.createMenuItems(request,authentication));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updateMenuItems(@PathVariable Long id, @RequestBody UpdateMenuItem request){
        return ResponseEntity.status(HttpStatus.OK).body(menuItemsService.editMenuItem(id,request));
    }



}
