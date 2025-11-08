package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Contact;
import com.example.demo.repository.ContactRepository;

@RestController 
@RequestMapping("/api/contacts") 
@CrossOrigin 
public class ContactController {

    @Autowired 
    private ContactRepository contactRepository;


    @GetMapping
    public List<Contact> getAllContacts() {
        return contactRepository.findAll(); 
    }

   
    @PostMapping
    public Contact createContact(@RequestBody Contact contact) {
        return contactRepository.save(contact); 
    }

    
    @PutMapping("/{id}") 
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact contactDetails) {
        
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with id " + id));

       
        contact.setName(contactDetails.getName());
        contact.setPhone(contactDetails.getPhone());

     
        return contactRepository.save(contact);
    }

    
    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id); 
    }
}