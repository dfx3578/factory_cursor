package com.crmpro.web;

import com.crmpro.model.Company;
import com.crmpro.model.Contact;
import com.crmpro.repository.CompanyRepository;
import com.crmpro.repository.ContactRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactRepository contactRepository;
    private final CompanyRepository companyRepository;

    public ContactController(ContactRepository contactRepository, CompanyRepository companyRepository) {
        this.contactRepository = contactRepository;
        this.companyRepository = companyRepository;
    }

    @GetMapping
    public List<Contact> all() {
        return contactRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> byId(@PathVariable Long id) {
        return contactRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contact create(@RequestBody Contact contact) {
        contact.setId(null);
        if (contact.getCreatedAt() == null) {
            contact.setCreatedAt(LocalDate.now());
        }
        resolveCompanyName(contact);
        return contactRepository.save(contact);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Long id, @RequestBody Contact contact) {
        return contactRepository.findById(id).map(existing -> {
            contact.setId(id);
            if (contact.getCreatedAt() == null) {
                contact.setCreatedAt(existing.getCreatedAt());
            }
            resolveCompanyName(contact);
            return ResponseEntity.ok(contactRepository.save(contact));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return contactRepository.deleteById(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private void resolveCompanyName(Contact contact) {
        if (contact.getCompanyId() != null) {
            companyRepository.findById(contact.getCompanyId())
                    .map(Company::getName)
                    .ifPresent(contact::setCompanyName);
        }
    }
}
