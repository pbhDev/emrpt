package com.patls.emrpt.repositories;



import com.patls.emrpt.entities.Contact;
import com.patls.emrpt.entities.Contact.ContactType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContactRepository extends JpaRepository<Contact, UUID> {
    Page<Contact> findByContactType(ContactType contactType, Pageable pageable);
    Page<Contact> findByIsActiveTrue(Pageable pageable);
    boolean existsByEmail(String email);

    Optional<Contact> findByJobTitleAndFirstNameAndLastName(
            String jobTitle,
            String firstName,
            String lastName
    );
}

