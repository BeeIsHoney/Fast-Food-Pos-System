package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dao.StaffDao;
import org.example.restaurantpossystem.entity.Staff;
import org.example.restaurantpossystem.exception.StaffNotFoundException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StaffUserDetailsService implements UserDetailsService {

    private final StaffDao staffDao;;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Staff staff = staffDao.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException("Can't find staff"));
        return User.withUsername(staff.getUserName())
                .password(staff.getPasswordHash())
                .roles(staff.getRole().name())
                .build();

    }
}
