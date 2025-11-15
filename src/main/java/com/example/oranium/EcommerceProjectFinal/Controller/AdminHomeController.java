//package com.example.oranium.EcommerceProjectFinal.Controller;
//
//import com.example.oranium.EcommerceProjectFinal.Service.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//
//@Controller
//public class AdminHomeController {
//
//    @Autowired
//    private UserService userService;
//
//    @Autowired
//    private ProductService productService;
//
//    @Autowired
//    private OrdersService ordersService;
//
//    @Autowired
//    private AdminService adminService;
//
//    @GetMapping("/dashboard")
//    public String adminHome(Model model) {
//        model.addAttribute("users", userService.getAllUsers());
//        model.addAttribute("admins", adminService.getAllAdmins());
//        model.addAttribute("products", productService.findAll());
//        model.addAttribute("orders", ordersService.getAllOrders());
//        return "AdminHomePage";
//    }
//}
