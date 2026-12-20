package org.example.restaurantpossystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.restaurantpossystem.entity.Role;

public record CreateStaffRequest (@NotBlank String userName, @NotBlank String password, @NotNull Role role){
}
