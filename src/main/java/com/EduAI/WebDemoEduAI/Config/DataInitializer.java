package com.EduAI.WebDemoEduAI.Config;

import com.EduAI.WebDemoEduAI.Entity.User;
import com.EduAI.WebDemoEduAI.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Luôn đảm bảo có tài khoản admin và user chuẩn để test
        createOrUpdateUser("admin", "admin123", "admin@eduai.com", "System Admin", "ROLE_ADMIN");
        createOrUpdateUser("user", "user123", "user@eduai.com", "Normal User", "ROLE_USER");
    }

    private void createOrUpdateUser(String username, String password, String email, String fullname, String role) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            user = new User();
            user.setUsername(username);
        }
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setFullname(fullname);
        user.setRole(role);
        user.setStatus("ACTIVE");
        userRepository.save(user);
    }
}
