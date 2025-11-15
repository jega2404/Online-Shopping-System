package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import com.example.oranium.EcommerceProjectFinal.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrdersController {

    private final OrdersService ordersService;

    @Autowired
    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @PostMapping("/place")
    public String placeOrder(@ModelAttribute("order") Orders order, Model model) {
        // ✅ Correct calculation: price × quantity
        double totalAmount = order.getProductPrice() * order.getQuantity();
        order.setAmount(totalAmount);

        // ⚠️ Ideally fetch logged-in user from session/security instead of creating new User()
        // order.setUser(userService.getLoggedInUser());

        ordersService.save(order);
        model.addAttribute("amount", totalAmount);
        return "orderStatus";
    }
}
