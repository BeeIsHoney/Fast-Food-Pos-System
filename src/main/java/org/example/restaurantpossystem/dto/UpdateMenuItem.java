package org.example.restaurantpossystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdateMenuItem(@NotBlank String name, @NotNull @Min(1) BigDecimal price,@NotNull Boolean isAvailable , @NotBlank String menuCategory) {
}
