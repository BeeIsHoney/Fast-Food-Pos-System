package org.example.restaurantpossystem.dto;

import org.example.restaurantpossystem.entity.Role;

public record StaffResponse (Long id,String name, Role role) {
}
