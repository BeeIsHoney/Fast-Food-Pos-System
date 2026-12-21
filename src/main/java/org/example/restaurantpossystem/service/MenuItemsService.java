package org.example.restaurantpossystem.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.MenuItemsDao;
import org.example.restaurantpossystem.dto.CreateMenuItemRequest;
import org.example.restaurantpossystem.dto.MenuItemResponse;
import org.example.restaurantpossystem.dto.UpdateMenuItem;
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
import java.util.ArrayList;
import java.util.List;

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
                save.getIsAvailable(),
                save.getCategory().getName()
        );
    }


    public List<MenuItemResponse> findAll(){
        List<MenuItems> menuItems = menuItemsDao.findAll();
        List<MenuItemResponse> menuItemResponses = new ArrayList<>();

        for(MenuItems m : menuItems){
            MenuItemResponse response = new MenuItemResponse(
                    m.getId(),
                    m.getName(),
                    m.getPrice(),
                    m.getIsAvailable(),
                    m.getCategory().getName()
            );
            menuItemResponses.add(response);
        }

        return menuItemResponses;
    }

    @Transactional
    public MenuItemResponse editMenuItem(Long id, UpdateMenuItem request){

        MenuItems menuItems = findById(id);

        if(request.name() != null){
            menuItems.setName(request.name());
        }
        if(request.price() != null){
            menuItems.setPrice(request.price());
        }
        if(request.isAvailable() != null){
            menuItems.setIsAvailable(request.isAvailable());
        }
        if(request.menuCategory() != null){
            MenuCategory category = menuCategoryService.findByName(request.menuCategory());
            menuItems.setCategory(category);
        }
          return  new MenuItemResponse(
                  menuItems.getId(),
                  menuItems.getName(),
                  menuItems.getPrice(),
                  menuItems.getIsAvailable(),
                  menuItems.getCategory().getName()
          );
    }

    public MenuItems findById(Long id){
        return menuItemsDao.findById(id).orElseThrow(() -> new MenuItemsNotFoundException("MenuItem Not found"));
    }

    public MenuItems findByName(String name){
        return menuItemsDao.findByName(name).orElseThrow(() -> new MenuItemsNotFoundException("Can't find items"));
    }
}
