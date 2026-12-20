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

        Optional<Staff> existStaff = staffDao.findByUserName(authentication.getName());

        String userName = staffRequest.userName();

        if(staffDao.findByUserName(userName).isPresent()){
            throw new StaffUserNameAlreadyExistsException("Staff username was already exists.");
        }

        String passwordHash = passwordEncoder.encode(staffRequest.password());

        Staff staff = new Staff(userName,staffRequest.role(),passwordHash);

        Staff save = staffDao.save(staff);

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
