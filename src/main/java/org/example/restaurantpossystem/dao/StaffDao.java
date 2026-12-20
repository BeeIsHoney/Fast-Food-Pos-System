package org.example.restaurantpossystem.dao;

import org.example.restaurantpossystem.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffDao extends JpaRepository<Staff,Long> {

    Staff findByUserName(String name);
}
