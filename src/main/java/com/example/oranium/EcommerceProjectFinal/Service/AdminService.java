package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Admin;
import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import com.example.oranium.EcommerceProjectFinal.Model.Product;
import com.example.oranium.EcommerceProjectFinal.Model.User;
import jakarta.persistence.criteria.Order;

import java.util.List;
import java.util.Optional;

public interface AdminService {

    List<User> getAllUsers();
    User getUserById(int id);
    User createUser(User user);
    User updateUser(int id, User user);
    void deleteUser(int id);


    List<Product> getAllProducts();
    Product getProductById(int id);
    Product createProduct(Product product);
    Product updateProduct(int id, Product product);
    void deleteProduct(int id);



    Object getAllOrders();
    Optional<Orders> getOrderById(int id);
    Order createOrder(Order order);
    Order updateOrder(int id, Order order);
    void deleteOrder(int id);


    List<Admin> getAllAdmins();
    Admin getAdminById(int id);
    Admin createAdmin(Admin admin);
    Admin updateAdmin(int id, Admin admin);
    void deleteAdmin(int id);

}
