package org.example.controller;

import org.example.model.Contact;
import org.example.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Contact> create(@Valid @RequestBody Contact contact) {
        return new ResponseEntity<>(service.createContact(contact), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getContactById(id));
    }

    @GetMapping
    public ResponseEntity<List<Contact>> getAll() {
        return ResponseEntity.ok(service.getAllContacts());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Long id, @Valid @RequestBody Contact contact) {
        return ResponseEntity.ok(service.updateContact(id, contact));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Contact> partialUpdate(
            @PathVariable Long id,
            @org.jetbrains.annotations.NotNull @RequestBody Map<String, Object> updates) {

        Contact contact = service.getContactById(id);

        if (updates.containsKey("name")) {
            contact.setName((String) updates.get("name"));
        }
        if (updates.containsKey("email")) {
            contact.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("phone")) {
            contact.setPhone((String) updates.get("phone"));
        }
        if (updates.containsKey("address")) {
            contact.setAddress((String) updates.get("address"));
        }

        Contact updated = service.updateContact(id, contact); // Reuse PUT logic for saving
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteContact(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Contact>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(service.searchContacts(keyword));
    }
}
