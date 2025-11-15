package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.User;
import com.example.oranium.EcommerceProjectFinal.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/AddUser")
    public String adduser() {
        return "addUser"; // addUser.html
    }

    @PostMapping("/addUser")
    public String addUser(User user) {
        if (user.getRole() == null) {
            user.setRole("ROLE_USER"); // Default role for registration
        }
        userService.save(user);
        return "LoginPage"; // Login page after registration
    }

    @GetMapping("/updateUser/{id}")
    public String updateUser(@PathVariable int id, Model model) {
        model.addAttribute("user", userService.findById(id).orElse(null));
        return "updateUser"; // updateUser.html
    }

    @PostMapping("/updateUser")
    public String getUpdateUser(User user) {
        userService.save(user);
        return "redirect:/admin/home";
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteById(id);
        return "redirect:/admin/home";
    }

    @GetMapping("/user/home")
    public String userHome() {
        return "UserHomePage"; // Create UserHomePage.html
    }
}
