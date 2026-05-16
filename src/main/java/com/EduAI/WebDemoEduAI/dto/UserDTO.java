package com.EduAI.WebDemoEduAI.dto;

public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String fullname;
    private String role;
    private String status;
    private String password; // Dùng khi tạo hoặc sửa, không trả về khi lấy danh sách

    public UserDTO() {}

    public UserDTO(Long id, String username, String email, String fullname, String role, String status) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullname = fullname;
        this.role = role;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
