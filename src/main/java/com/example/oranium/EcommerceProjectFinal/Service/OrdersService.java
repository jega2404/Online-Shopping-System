package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Orders;

import java.util.List;
import java.util.Optional;

public interface OrdersService {
    List<Orders> getAllOrders();
    Optional<Orders> findById(int id);
    Orders save(Orders orders);
    void deleteById(int id);


}
