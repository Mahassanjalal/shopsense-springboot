package com.shopsense.config;

import com.shopsense.entity.Admin;
import com.shopsense.entity.Seller;
import com.shopsense.model.Role;
import com.shopsense.repository.AdminRepository;
import com.shopsense.repository.SellerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initAdminData(AdminRepository adminRepository) {
        return args -> {
            if(adminRepository.count() > 0) return;
            adminRepository.save(new Admin(
                     0,
                    "admin",
                    "admin@gmail.com",
                    "admin@121",
                    Role.ADMIN
            ));
        };
    }

}
