package com.crmpro.repository;

import com.crmpro.model.Contact;
import org.springframework.stereotype.Repository;

@Repository
public class ContactRepository extends InMemoryRepository<Contact> {
}
