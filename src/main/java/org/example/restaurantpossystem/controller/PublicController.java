package org.example.restaurantpossystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dto.MenuItemResponse;
import org.example.restaurantpossystem.service.MenuItemsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/public")
public class PublicController {

    private final MenuItemsService menuItemsService;

    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> showAllMenuItems(){
        return ResponseEntity.status(HttpStatus.OK).body(menuItemsService.findAll());
    }



}
