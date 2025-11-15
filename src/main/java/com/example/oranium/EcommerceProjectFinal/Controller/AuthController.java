package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.User;
import com.example.oranium.EcommerceProjectFinal.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // Show login page
    @GetMapping("/userLogin")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "LoginPage"; // Thymeleaf template: LoginPage.html
    }

    // Handle login submission
    @PostMapping("/userLogin")
    public String loginUser(@ModelAttribute User user, Model model) {
        User existingUser = userService.findByUserName(user.getUserName());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            // Redirect based on role
            if ("ROLE_ADMIN".equalsIgnoreCase(existingUser.getRole())) {
                return "redirect:/admin/home"; // Admin page
            } else {
                return "redirect:/home"; // Normal user page
            }
        } else {
            // Invalid login
            model.addAttribute("error", "Invalid username or password");
            return "LoginPage";
        }
    }

    // Show registration page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "RegisterPage"; // Thymeleaf template: RegisterPage.html
    }

    // Handle registration submission
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        // Set default role if not provided
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER"); // default user
        }
        userService.save(user);
        return "redirect:/userLogin";
    }
}
