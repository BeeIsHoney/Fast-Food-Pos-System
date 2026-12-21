package org.example.restaurantpossystem.dto;

import java.math.BigDecimal;

public record MenuItemResponse (Long id, String name, BigDecimal Price, Boolean isAvailable,String MenuCategory){
}
