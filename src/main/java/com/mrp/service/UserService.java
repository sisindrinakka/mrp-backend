package com.mrp.service;

import com.mrp.dto.LoginRequest;
import com.mrp.entity.User;

public interface UserService {

    User registerUser(User user);

    String loginUser(LoginRequest loginRequest);

}