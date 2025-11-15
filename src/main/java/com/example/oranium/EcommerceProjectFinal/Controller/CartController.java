package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.Product;
import com.example.oranium.EcommerceProjectFinal.Service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService;

    public CartController(ProductService productService) {
        this.productService = productService;
    }

    // ✅ Add product to cart (increase quantity if already exists)
    @GetMapping("/add/{id}")
    public String addToCart(@PathVariable int id, HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }

        Product product = productService.getProductById(id);
        if (product != null) {
            boolean exists = false;
            for (Product p : cart) {
                if (p.getProductId() == id) {
                    p.setProductQuantity(p.getProductQuantity() + 1); // increase quantity
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                product.setProductQuantity(1); // set default qty = 1
                cart.add(product);
            }
        }

        session.setAttribute("cart", cart);
        return "redirect:/cart/view";
    }

    // ✅ View cart items
    @GetMapping("/view")
    public String viewCart(Model model, HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        model.addAttribute("cartItems", cart);
        return "cart"; // Thymeleaf template cart.html
    }

    // ✅ Remove product from cart (decrease qty or remove fully)
    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable int id, HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");

        if (cart != null) {
            Iterator<Product> iterator = cart.iterator();
            while (iterator.hasNext()) {
                Product p = iterator.next();
                if (p.getProductId() == id) {
                    if (p.getProductQuantity() > 1) {
                        p.setProductQuantity(p.getProductQuantity() - 1); // decrease qty
                    } else {
                        iterator.remove(); // remove if qty = 1
                    }
                    break;
                }
            }
        }

        session.setAttribute("cart", cart);
        return "redirect:/cart/view";
    }
}
