package org.example.service;

import org.example.model.Contact;

import java.util.List;

public interface ContactService {
    Contact createContact(Contact contact);
    Contact getContactById(Long id);
    List<Contact> getAllContacts();
    Contact updateContact(Long id, Contact contact);
    void deleteContact(Long id);
    List<Contact> searchContacts(String keyword);
}
