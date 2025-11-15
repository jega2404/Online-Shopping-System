package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {

    public List<Contact> findAll();

    public Optional<Contact> findById(int id);

    public  Contact Save(Contact contact);

    public void deleteById(int id);
}
