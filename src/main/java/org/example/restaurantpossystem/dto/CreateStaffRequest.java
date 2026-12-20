package org.example.restaurantpossystem.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateStaffRequest (@NotBlank String userName,@NotBlank String password){
}
