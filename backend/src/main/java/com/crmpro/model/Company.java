package com.crmpro.model;

import com.crmpro.repository.Identifiable;

import java.time.LocalDate;

public class Company implements Identifiable {
    private Long id;
    private String name;
    private String industry;
    private String website;
    private int employees;
    private LocalDate createdAt;

    public Company() {
    }

    public Company(Long id, String name, String industry, String website, int employees, LocalDate createdAt) {
        this.id = id;
        this.name = name;
        this.industry = industry;
        this.website = website;
        this.employees = employees;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public int getEmployees() {
        return employees;
    }

    public void setEmployees(int employees) {
        this.employees = employees;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
}
