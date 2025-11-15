package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Admin;
import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import com.example.oranium.EcommerceProjectFinal.Model.Product;
import com.example.oranium.EcommerceProjectFinal.Model.User;
import com.example.oranium.EcommerceProjectFinal.Repository.AdminRepository;
import com.example.oranium.EcommerceProjectFinal.Repository.ProductRepository;
import com.example.oranium.EcommerceProjectFinal.Repository.UserRepository;
import com.example.oranium.EcommerceProjectFinal.Repository.OrderRepository;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    // 🔹 User Methods
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User updateUser(int id, User user) {
        if (userRepository.existsById(id)) {
            user.setUserId(id);
            return userRepository.save(user);
        }
        return null;
    }

    @Override
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    // 🔹 Product Methods
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(int id, Product product) {
        if (productRepository.existsById(id)) {
            product.setProductId(id);
            return productRepository.save(product);
        }
        return null;
    }

    @Override
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // 🔹 Order Methods
    @Override
    public Object getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Orders> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order createOrder(Order order) {
        return null;
    }

    @Override
    public Order updateOrder(int id, Order order) {
        return null;
    }

    public Orders createOrder(Orders orders) {
        return orderRepository.save(orders);
    }

    public Object updateOrder(int id, Orders orders) {
        if (orderRepository.existsById(id)) {
            // You might need to set order ID depending on your entity design
            return orderRepository.save(orders);
        }
        return null;
    }

    @Override
    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    // 🔹 Admin Methods
    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin getAdminById(int id) {
        return adminRepository.findById(id).orElse(null);
    }

    @Override
    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public Admin updateAdmin(int id, Admin admin) {
        if (adminRepository.existsById(id)) {
            admin.setAdminId(id);
            return adminRepository.save(admin);
        }
        return null;
    }

    @Override
    public void deleteAdmin(int id) {
        adminRepository.deleteById(id);
    }
}
