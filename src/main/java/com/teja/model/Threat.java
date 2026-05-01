package com.teja.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Threat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String sourceIp;
    private String severity;
    private String status;
    private String description;
    private LocalDateTime timestamp;

    // Constructors
    public Threat() {}

    public Threat(Long id, String type, String sourceIp, String severity,
                  String status, String description, LocalDateTime timestamp) {
        this.id = id;
        this.type = type;
        this.sourceIp = sourceIp;
        this.severity = severity;
        this.status = status;
        this.description = description;
        this.timestamp = timestamp;
    }

    // Getters & Setters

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

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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