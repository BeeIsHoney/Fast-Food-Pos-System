package org.example.restaurantpossystem.config;


import org.example.restaurantpossystem.dao.StaffDao;
import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.entity.Staff;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class OwnerInitializer  {

    @Bean
    public CommandLineRunner commandLineRunner(
            StaffDao staffDao,
            PasswordEncoder passwordEncoder,
            @Value("${POS_OWNER_USERNAME}") String userName,
            @Value(("${POS_OWNER_PASSWORD}")) String password){
        return arg ->{
            if(staffDao.existsByRole(Role.OWNER)){
                return;
            }
            if(userName.isBlank() || password.isBlank()){
                throw new IllegalStateException("Owner username and password are required");
            }
            if (staffDao.findByUserName(userName).isPresent()) {
                throw new IllegalStateException("Owner username is already used by another staff account");
            }

            String passwordHash = passwordEncoder.encode(password);
            Staff owner = new Staff(userName,Role.OWNER,passwordHash);
            staffDao.save(owner);

        };
    }
}


