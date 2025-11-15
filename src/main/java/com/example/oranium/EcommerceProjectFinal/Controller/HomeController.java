package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductService productService;

    @Autowired
    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    // Home page → loads products
    @GetMapping({"/","/home"})
    public String homePage(Model model) {
        model.addAttribute("products", productService.findAll());
        return "HomePage";  // HomePage.html
    }

    // About Us page
    @GetMapping("/about")
    public String aboutPage() {
        return "AboutUs";  // AboutUs.html
    }

    // Remove /contact from here to avoid conflict
    // @GetMapping("/contact")
    // public String contactPage() {
    //     return "ContactUs";
    // }

//    // Login page
//    @GetMapping("/login")
//    public String loginPage() {
//        return "LoginPage";  // Login.html
//    }
}
