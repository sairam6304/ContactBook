package org.example.service;


import org.example.exception.DuplicateEmailException;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Contact;
import org.example.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;

    public ContactServiceImpl(ContactRepository repository) {
        this.repository = repository;
    }

    @Override
    public Contact createContact(Contact contact) {
        repository.findByEmailIgnoreCase(contact.getEmail())
                .ifPresent(c -> { throw new DuplicateEmailException("Email already exists"); });
        return repository.save(contact);
    }


    @Override
    public Contact getContactById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found"));
    }

    @Override
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    @Override
    public Contact updateContact(Long id, Contact updated) {
        Contact existing = getContactById(id);

        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail())) {
            repository.findByEmailIgnoreCase(updated.getEmail())
                    .ifPresent(c -> { throw new DuplicateEmailException("Email already exists"); });
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());

        return repository.save(existing);
    }

    @Override
    public void deleteContact(Long id) {
        Contact contact = getContactById(id);
        repository.delete(contact);
    }

    @Override
    public List<Contact> searchContacts(String keyword) {
        return repository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
    }
}
