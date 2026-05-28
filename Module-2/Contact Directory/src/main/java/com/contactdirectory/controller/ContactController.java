package com.contactdirectory.controller;

import com.contactdirectory.model.Contact;
import com.contactdirectory.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
@CrossOrigin(origins = "*") // Allow frontend to communicate
public class ContactController {

    @Autowired
    private ContactService service;

    // Create (POST /contacts)
    @PostMapping
    public ResponseEntity<Contact> createContact(@Valid @RequestBody Contact contact) {
        return new ResponseEntity<>(service.createContact(contact), HttpStatus.CREATED);
    }

    // Read All (GET /contacts)
    @GetMapping
    public List<Contact> getAllContacts() {
        return service.getAllContacts();
    }

    // Read by ID (GET /contacts/{id})
    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getContactById(id));
    }

    // Update (PUT /contacts/{id})
    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(@PathVariable Long id, @Valid @RequestBody Contact contactDetails) {
        return ResponseEntity.ok(service.updateContact(id, contactDetails));
    }

    // Delete (DELETE /contacts/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        service.deleteContact(id);
        return ResponseEntity.noContent().build();
    }
}
