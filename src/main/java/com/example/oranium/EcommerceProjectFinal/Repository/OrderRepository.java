package com.example.oranium.EcommerceProjectFinal.Repository;

import com.example.oranium.EcommerceProjectFinal.Model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders,Integer> {
}
