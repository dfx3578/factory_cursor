package com.crmpro.model;

import com.crmpro.repository.Identifiable;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Deal implements Identifiable {
    private Long id;
    private String name;
    private String stage;
    private BigDecimal amount;
    private String owner;
    private Long companyId;
    private String companyName;
    private String contactName;
    private LocalDate closeDate;
    private LocalDate createdAt;

    public Deal() {
    }

    public Deal(Long id, String name, String stage, BigDecimal amount, String owner,
                Long companyId, String companyName, String contactName,
                LocalDate closeDate, LocalDate createdAt) {
        this.id = id;
        this.name = name;
        this.stage = stage;
        this.amount = amount;
        this.owner = owner;
        this.companyId = companyId;
        this.companyName = companyName;
        this.contactName = contactName;
        this.closeDate = closeDate;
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

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public LocalDate getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDate closeDate) {
        this.closeDate = closeDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
}
