package org.example.restaurantpossystem.dto;

import org.example.restaurantpossystem.entity.Role;

public record LoginResponse (String UserName, Role role,String accessToken){
}
