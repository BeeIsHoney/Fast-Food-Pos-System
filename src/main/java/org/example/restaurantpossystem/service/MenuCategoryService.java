package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.MenuCategoryDao;
import org.example.restaurantpossystem.dao.MenuItemsDao;
import org.example.restaurantpossystem.entity.MenuCategory;
import org.example.restaurantpossystem.entity.MenuItems;
import org.example.restaurantpossystem.exception.MenuCategoryNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuCategoryService {

    private final MenuCategoryDao menuCategoryDao;

    public MenuCategory findByName(String name){
        return menuCategoryDao.findByName(name).orElseThrow( () ->new MenuCategoryNotFoundException("Can't find category"));
    }
}
