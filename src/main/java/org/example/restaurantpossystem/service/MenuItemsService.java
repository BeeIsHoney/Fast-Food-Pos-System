package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.MenuItemsDao;
import org.example.restaurantpossystem.dto.CreateMenuItemRequest;
import org.example.restaurantpossystem.dto.MenuItemResponse;
import org.example.restaurantpossystem.entity.MenuCategory;
import org.example.restaurantpossystem.entity.MenuItems;
import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.entity.Staff;
import org.example.restaurantpossystem.exception.MenuItemsAlreadyExistsException;
import org.example.restaurantpossystem.exception.MenuItemsNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.awt.*;

@Service
@RequiredArgsConstructor
public class MenuItemsService {

    private final MenuItemsDao menuItemsDao;
    private final StaffService staffService;
    private final MenuCategoryService menuCategoryService;
    public MenuItemResponse createMenuItems(CreateMenuItemRequest request, Authentication authentication){

        Staff creator = staffService.findByUserName(authentication.getName());
        Role role = creator.getRole();

        if (role != Role.OWNER && role != Role.MANAGER) {
            throw new AccessDeniedException("Your role cannot create menu items");
        }

        if (menuItemsDao.existsByName(request.name())) {
            throw new MenuItemsAlreadyExistsException("Menu item already exists");
        }

        MenuCategory category = menuCategoryService.findByName(request.menuCategory());

        MenuItems menuItems = new MenuItems(
                request.name(),
                request.price(),
                category
                );

        MenuItems save = menuItemsDao.save(menuItems);
        return new MenuItemResponse(
                save.getId(),
                save.getName(),
                save.getPrice(),
                save.getIsAvailable()
        );
    }

    public MenuItems findByName(String name){
        return menuItemsDao.findByName(name).orElseThrow(() -> new MenuItemsNotFoundException("Can't find items"));
    }
}
