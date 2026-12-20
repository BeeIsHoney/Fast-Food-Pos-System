package org.example.restaurantpossystem.dao;

import org.example.restaurantpossystem.entity.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MenuItemsDao extends JpaRepository<MenuItems, Long> {

    Optional<MenuItems> findByName (String name);

    boolean existsByName(String name);
}
