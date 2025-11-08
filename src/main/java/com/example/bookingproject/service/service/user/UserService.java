package com.example.bookingproject.service.service.user;

import com.example.bookingproject.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();

    void deleteUser(Long id);

    User getUserById(Long id);

    User createUser(User user);

    User updateUser(Long id, User user);
}
