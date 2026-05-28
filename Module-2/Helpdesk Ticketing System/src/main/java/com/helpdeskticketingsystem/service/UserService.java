package com.helpdeskticketingsystem.service;

import com.helpdeskticketingsystem.model.User;

import java.util.List;

public interface UserService {

    List<User> findAllUsers();

    User findById(Long userId);

    User findByEmail(String email);
}
