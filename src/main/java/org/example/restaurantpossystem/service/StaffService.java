package org.example.restaurantpossystem.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.StaffDao;
import org.example.restaurantpossystem.dto.CreateStaffRequest;
import org.example.restaurantpossystem.dto.StaffResponse;
import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.entity.Staff;
import org.example.restaurantpossystem.exception.StaffNotFoundException;
import org.example.restaurantpossystem.exception.StaffUserNameAlreadyExistsException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffDao staffDao;
    private final PasswordEncoder passwordEncoder;
    @Transactional
    public StaffResponse createManager(CreateStaffRequest staffRequest, Authentication authentication){

        Staff creator = findByUserName(authentication.getName());

        Role requestRole = staffRequest.role();

        boolean allowed = switch (requestRole){
            case CASHIER,KITCHEN -> creator.getRole() == Role.OWNER || creator.getRole() == Role.MANAGER;
            case MANAGER -> creator.getRole() == Role.OWNER;
            case OWNER -> false;
        };

        if(!allowed){
            throw new AccessDeniedException("You cannot create staff with this role");
        }
        if (staffDao.findByUserName(staffRequest.userName()).isPresent()) {
            throw new StaffUserNameAlreadyExistsException("Staff username already exists");
        }

        String passwordHash = passwordEncoder.encode(staffRequest.password());


        Staff save = staffDao.save(new Staff(
                staffRequest.userName(),
                requestRole,
                passwordHash

        ));
        return new StaffResponse(
                save.getId(),
                save.getUserName(),
                save.getRole()
        );
    }

    public Staff findByUserName(String name){
        return  staffDao.findByUserName(name).orElseThrow( () -> new StaffNotFoundException("Staff not found"));
    }

}
