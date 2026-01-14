package org.example.repository;


import org.example.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    Optional<Contact> findByEmailIgnoreCase(String email);
    List<Contact> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
}
