package org.example.restaurantpossystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dto.CreateStaffRequest;
import org.example.restaurantpossystem.dto.StaffResponse;
import org.example.restaurantpossystem.service.StaffService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    public ResponseEntity<StaffResponse> createManager(CreateStaffRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(staffService.createManager(request));
    }


}
