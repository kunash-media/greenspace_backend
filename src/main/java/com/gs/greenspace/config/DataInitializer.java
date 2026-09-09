package com.gs.greenspace.config;

import com.gs.greenspace.entity.LoginEntity;
import com.gs.greenspace.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private LoginRepository loginRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Sirf tabhi create karo jab user exist na kare
        if (loginRepository.findByUsername("admin") == null) {
            LoginEntity admin = new LoginEntity(
                    "admin",
                    passwordEncoder.encode("greenspace@2026")
            );
            loginRepository.save(admin);
            System.out.println("✅ Admin user created successfully");
        }
    }
}
