package org.example.restaurantpossystem.dao;

import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaffDao extends JpaRepository<Staff,Long> {

    Optional<Staff> findByUserName(String name);


    Boolean existsByRole(Role role);


}
