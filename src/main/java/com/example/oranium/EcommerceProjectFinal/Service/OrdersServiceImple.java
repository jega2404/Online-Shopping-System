package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import com.example.oranium.EcommerceProjectFinal.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrdersServiceImple implements OrdersService {

    private final OrderRepository orderRepository;

    @Autowired
    public OrdersServiceImple(OrderRepository ordersRepository) {
        this.orderRepository = ordersRepository;
    }

    @Override
    public Optional<Orders> findById(int id) {
        return orderRepository.findById(id);
    }

    @Override
    public Orders save(Orders orders) {
        return orderRepository.save(orders);
    }

    @Override
    public void deleteById(int id) {
        orderRepository.deleteById(id);
    }

    @Override
    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }

}
