package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Contact;
import com.example.oranium.EcommerceProjectFinal.Repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactServiceImple implements ContactService{

    @Autowired
    private ContactRepository contactRepository;

    @Override
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    public Optional<Contact> findById(int id) {
        return contactRepository.findById(id);
    }

    @Override
    public Contact Save(Contact contact) {
        return contactRepository.save(contact);
    }

    @Override
    public void deleteById(int id) {

        contactRepository.deleteById(id);
    }
}
