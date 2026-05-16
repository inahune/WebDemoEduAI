package com.EduAI.WebDemoEduAI.Controller;

import com.EduAI.WebDemoEduAI.Entity.User;
import com.EduAI.WebDemoEduAI.Service.Impl.AuthServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthServiceImpl authServiceImpl;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private SecurityContextRepository securityContextRepository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> req){
        try {
            String username = req.get("username");
            String password = req.get("password");
            String email = req.get("email");

            if (username == null || password == null || password.isEmpty()) {
                return ResponseEntity.badRequest().body("Thiếu username hoặc password");
            }

            authServiceImpl.register(username, password, email);
            return ResponseEntity.ok("Đăng kí thành công");
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req, HttpServletRequest request, HttpServletResponse response){
        try {
            String username = req.get("username");
            String password = req.get("password");

            if (username == null || password == null) {
                return ResponseEntity.badRequest().body("Thiếu thông tin");
            }

            // 1. Thực hiện xác thực chuẩn Spring Security
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);
            Authentication authentication = authenticationManager.authenticate(token);
            
            // 2. Thiết lập SecurityContext
            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);
            
            // 3. Lưu SecurityContext vào Repository để duy trì Session (quan trọng cho Spring Security 6+)
            securityContextRepository.saveContext(context, request, response);

            User user = authServiceImpl.login(username, password);
            
            // Trả về một Map chứa thông tin thay vì object Entity để tránh lỗi Json và bảo mật hơn
            Map<String, Object> authResponse = new HashMap<>();
            authResponse.put("id", user.getId());
            authResponse.put("username", user.getUsername());
            authResponse.put("email", user.getEmail());
            authResponse.put("fullname", user.getFullname());
            authResponse.put("role", user.getRole());
            authResponse.put("status", user.getStatus());
            
            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}

