package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.MenuCategoryDao;
import org.example.restaurantpossystem.dao.MenuItemsDao;
import org.example.restaurantpossystem.entity.MenuCategory;
import org.example.restaurantpossystem.entity.MenuItems;
import org.example.restaurantpossystem.exception.MenuCategoryAlreadyExists;
import org.example.restaurantpossystem.exception.MenuCategoryNotFoundException;
import org.example.restaurantpossystem.exception.MenuItemsAlreadyExistsException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuCategoryService {

    private final MenuCategoryDao menuCategoryDao;

    public MenuCategory createMenuCategory(MenuCategory category){

        boolean isExist = menuCategoryDao.existsByName(category.getName());

        if(isExist){
            throw new MenuCategoryAlreadyExists("Menu category already exists ");
        }

        MenuCategory create = new MenuCategory(category.getName());

        return menuCategoryDao.save(create);
    }

    public MenuCategory findByName(String name){
        return menuCategoryDao.findByName(name).orElseThrow( () ->new MenuCategoryNotFoundException("Can't find category"));
    }
}
