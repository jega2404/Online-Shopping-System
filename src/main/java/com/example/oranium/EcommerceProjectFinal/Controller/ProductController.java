package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.Product;
import com.example.oranium.EcommerceProjectFinal.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ✅ Products page
    @GetMapping("/products")
    public String productsPage(Model model) {
        model.addAttribute("products", productService.findAll());
        return "products"; // products.html
    }

    // ✅ Search products
    @GetMapping("/search")
    public String searchProducts(@RequestParam("query") String query, Model model) {
        List<Product> products = productService.searchProducts(query);
        if (products.isEmpty()) {
            model.addAttribute("errorMessage", "Oops! No products found for: " + query);
            return "error";
        }
        model.addAttribute("products", products);
        return "products"; // reuse products.html
    }

    // ✅ Product details page
    @GetMapping("/products/{id}")
    public String productDetails(@PathVariable int id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        model.addAttribute("product", product);
        return "productDetails"; // productDetails.html
    }

    // ✅ Redirect after submitting product form → order summary
    @PostMapping("/order/summary")
    public String orderSummaryRedirect(@RequestParam("productId") int productId,
                                       @RequestParam(value = "quantity", defaultValue = "1") int quantity) {
        // redirect with query params
        return "redirect:/order/summary?productId=" + productId + "&quantity=" + quantity;
    }

    // ✅ Show order summary page
    @GetMapping("/order/summary")
    public String orderSummary(@RequestParam("productId") int productId,
                               @RequestParam("quantity") int quantity,
                               Model model) {
        Product product = productService.getProductById(productId);
        double subtotal = product.getProductPrice() * quantity;

        model.addAttribute("product", product);
        model.addAttribute("quantity", quantity);
        model.addAttribute("subtotal", subtotal);

        return "orderSummary"; // orderSummary.html
    }

    // ✅ Redirect after confirming → order confirmation
    @PostMapping("/checkout")
    public String checkoutRedirect(@RequestParam("productId") int productId,
                                   @RequestParam("quantity") int quantity) {
        return "redirect:/order/confirmation?productId=" + productId + "&quantity=" + quantity;
    }

    // ✅ Show order confirmation page
    @GetMapping("/order/confirmation")
    public String orderConfirmation(@RequestParam("productId") int productId,
                                    @RequestParam("quantity") int quantity,
                                    Model model) {
        Product product = productService.getProductById(productId);
        double total = product.getProductPrice() * quantity;

        model.addAttribute("product", product);
        model.addAttribute("quantity", quantity);
        model.addAttribute("total", total);

        return "orderConfirmation"; // orderConfirmation.html
    }

    @GetMapping("/products/filter")
    public String filterProductsByPrice(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            Model model) {

        List<Product> products = productService.findAll(); // get all products

        if (minPrice != null) {
            products.removeIf(p -> p.getProductPrice() < minPrice);
        }

        if (maxPrice != null) {
            products.removeIf(p -> p.getProductPrice() > maxPrice);
        }

        model.addAttribute("products", products);
        return "products"; // products.html
    }
    @GetMapping("/products/sort")
    public String sortProducts(@RequestParam String sortBy, Model model) {
        List<Product> products = productService.findAll();

        switch (sortBy) {
            case "priceAsc":
                products.sort((p1, p2) -> Double.compare(p1.getProductPrice(), p2.getProductPrice()));
                break;
            case "priceDesc":
                products.sort((p1, p2) -> Double.compare(p2.getProductPrice(), p1.getProductPrice()));
                break;
            case "nameAsc":
                products.sort((p1, p2) -> p1.getProductName().compareToIgnoreCase(p2.getProductName()));
                break;
            case "nameDesc":
                products.sort((p1, p2) -> p2.getProductName().compareToIgnoreCase(p1.getProductName()));
                break;
            default:
                break;
        }

        model.addAttribute("products", products);
        return "products"; // products.html
    }

}
