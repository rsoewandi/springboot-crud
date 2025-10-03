package com.example.po.service;

import com.example.po.entity.Item;
import com.example.po.entity.User;
import com.example.po.request.RequestUser;

import java.util.List;

public interface UserService {
    User createUser(RequestUser req);
    List<User> getAllUsers();
    User getUserById(Integer id);
    User updateUser(Integer id, RequestUser req);
    void deleteUser(Integer id);
}
