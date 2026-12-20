package org.example.restaurantpossystem.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.StaffDao;
import org.example.restaurantpossystem.dto.CreateStaffRequest;
import org.example.restaurantpossystem.dto.StaffResponse;
import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.entity.Staff;
import org.example.restaurantpossystem.exception.StaffUserNameAlreadyExistsException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffDao staffDao;
    private final PasswordEncoder passwordEncoder;
    @Transactional
    public StaffResponse createManager(CreateStaffRequest staffRequest){

        String userName = staffRequest.userName();

        if(staffDao.findByUserName(userName).isPresent()){
            throw new StaffUserNameAlreadyExistsException("Staff username was already exists.");
        }

        String passwordHash = passwordEncoder.encode(staffRequest.password());

        Staff staff = new Staff(userName,Role.MANAGER,passwordHash);

        return new StaffResponse(
                staff.getId(),
                staff.getUserName(),
                staff.getRole()
        );
    }

}
