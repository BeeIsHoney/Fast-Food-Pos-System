package org.example.restaurantpossystem.dao;

import org.example.restaurantpossystem.entity.MenuCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;
import java.util.List;
import java.util.Optional;

public interface MenuCategoryDao extends JpaRepository<MenuCategory,Long> {

    Optional<MenuCategory> findByName(String name);

    boolean existsByName(String name);

}
