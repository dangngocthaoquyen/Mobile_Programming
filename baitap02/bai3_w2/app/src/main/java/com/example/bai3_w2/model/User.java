package com.example.bai3_w2.model;

public class User {

    private String id;
    private String name;
    private String username;
    private String password;
    private String email;
    private String avatar;

    // ⭐ BẮT BUỘC: Constructor rỗng để Retrofit/Gson parse JSON
    public User() {
    }

    // Constructor khi tạo user mới (đăng ký)
    public User(String name, String username, String password, String email, String avatar) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.email = email;
        this.avatar = avatar;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getAvatar() { return avatar; }
}
