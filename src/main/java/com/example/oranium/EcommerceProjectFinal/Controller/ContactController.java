package com.example.oranium.EcommerceProjectFinal.Controller;

import com.example.oranium.EcommerceProjectFinal.Model.Contact;
import com.example.oranium.EcommerceProjectFinal.Service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @Autowired
    private ContactService contactService;

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "ContactUs";
    }

    @PostMapping("/contact")
    public String saveMessage(Contact contact,Model model)
    {
        contactService.Save(contact);
        model.addAttribute("contact", new Contact());
        model.addAttribute("confirmation","your message has been successfully sent");
        return "ContactUs";
    }
}
