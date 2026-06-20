package com.crmpro.model;

import com.crmpro.repository.Identifiable;

import java.time.LocalDateTime;

public class Activity implements Identifiable {
    private Long id;
    private String type;
    private String description;
    private LocalDateTime timestamp;

    public Activity() {
    }

    public Activity(Long id, String type, String description, LocalDateTime timestamp) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
