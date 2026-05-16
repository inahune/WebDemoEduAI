package com.EduAI.WebDemoEduAI.Service.Impl;

import com.EduAI.WebDemoEduAI.Entity.User;
import com.EduAI.WebDemoEduAI.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void register(String username, String password, String email){
        if(userRepository.existsByUsername(username)){
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setRole("ROLE_USER");
        userRepository.save(user);
    }

    public User login(String username, String password){
        User user= userRepository.findByUsername(username);
        if (user == null){
            throw new RuntimeException("Không có tên tài khoản");
        }
        
        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Mật khẩu không đúng");
        }
        
        return user;
    }

}
