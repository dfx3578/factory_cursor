package com.crmpro.web;

import com.crmpro.model.Company;
import com.crmpro.model.Deal;
import com.crmpro.repository.CompanyRepository;
import com.crmpro.repository.DealRepository;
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
@RequestMapping("/api/deals")
public class DealController {

    private final DealRepository dealRepository;
    private final CompanyRepository companyRepository;

    public DealController(DealRepository dealRepository, CompanyRepository companyRepository) {
        this.dealRepository = dealRepository;
        this.companyRepository = companyRepository;
    }

    @GetMapping
    public List<Deal> all() {
        return dealRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Deal> byId(@PathVariable Long id) {
        return dealRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Deal create(@RequestBody Deal deal) {
        deal.setId(null);
        if (deal.getCreatedAt() == null) {
            deal.setCreatedAt(LocalDate.now());
        }
        resolveCompanyName(deal);
        return dealRepository.save(deal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Deal> update(@PathVariable Long id, @RequestBody Deal deal) {
        return dealRepository.findById(id).map(existing -> {
            deal.setId(id);
            if (deal.getCreatedAt() == null) {
                deal.setCreatedAt(existing.getCreatedAt());
            }
            resolveCompanyName(deal);
            return ResponseEntity.ok(dealRepository.save(deal));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return dealRepository.deleteById(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private void resolveCompanyName(Deal deal) {
        if (deal.getCompanyId() != null) {
            companyRepository.findById(deal.getCompanyId())
                    .map(Company::getName)
                    .ifPresent(deal::setCompanyName);
        }
    }
}
