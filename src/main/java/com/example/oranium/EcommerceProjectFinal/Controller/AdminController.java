package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.Admin;
import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import com.example.oranium.EcommerceProjectFinal.Model.Product;
import com.example.oranium.EcommerceProjectFinal.Model.User;
import com.example.oranium.EcommerceProjectFinal.Service.AdminService;
import com.example.oranium.EcommerceProjectFinal.Service.OrdersService;
import com.example.oranium.EcommerceProjectFinal.Service.ProductService;
import com.example.oranium.EcommerceProjectFinal.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final ProductService productService;
    private final OrdersService ordersService;
    private final AdminService adminService;

    @Autowired
    public AdminController(UserService userService,
                           ProductService productService,
                           OrdersService ordersService,
                           AdminService adminService) {
        this.userService = userService;
        this.productService = productService;
        this.ordersService = ordersService;
        this.adminService = adminService;
    }

    @GetMapping("/home")
    public String adminDashboard(Model model) {
        List<User> users = userService.findAll();
        List<Product> products = productService.findAll();
//        List<Orders> orders = ordersService.getAllOrders();
//        List<Admin> admins = adminService.getAllAdmins();

        model.addAttribute("users", users);
        model.addAttribute("products", products);
//        model.addAttribute("orders", orders);
//        model.addAttribute("admins", admins);

        return "AdminHomePage";
    }

    @GetMapping("/product/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "AddProduct";
    }

    @PostMapping("/add-product")
    public String addProduct(@ModelAttribute("product") Product product) {
        productService.save(product);
        return "redirect:/admin/home";
    }

    @GetMapping("/product/edit/{id}")
    public String editProduct(@PathVariable int id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        model.addAttribute("product", product);
        return "AddProduct";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteById(id);
        return "redirect:/admin/home";
    }
}
