package com.example.oranium.EcommerceProjectFinal.Repository;

import com.example.oranium.EcommerceProjectFinal.Model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    Optional<Admin> findByEmailAndPassword(String email, String password);

    Optional<Admin> findByUsername(String username);

}
