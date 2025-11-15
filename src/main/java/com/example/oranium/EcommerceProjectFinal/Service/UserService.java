package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAll();
    Optional<User> findById(int id);
    User save(User user);
    void deleteById(int id);
    User findByUserName(String userName);
    List<User> getAllUsers();
    List<User> getAllAdmins();
}
