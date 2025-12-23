package com.example.learningplatform;

import com.example.learningplatform.model.User;
import com.example.learningplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private UserService userService;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public DataLoader(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        if(userService.count()==0)
        {
            User admin=new User();
            admin.setName("admin");
            admin.setPassword(passwordEncoder.encode("abc"));
            admin.setEmail("admin@gmail.com");
            admin.setRole("ADMIN");

            userService.save(admin);
        }

    }
}
