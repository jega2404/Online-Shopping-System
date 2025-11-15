package com.example.oranium.EcommerceProjectFinal.Repository;

import com.example.oranium.EcommerceProjectFinal.Model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact,Integer> {
}
