package com.demo.Thymeleaf_Project.service;

import com.demo.Thymeleaf_Project.entities.User;

public interface UserService {
    public boolean registerUser(User user);

    public User loginUser(String email, String password);

}
