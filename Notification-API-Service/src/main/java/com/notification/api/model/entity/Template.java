package com.notification.api.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.lang.annotation.Documented;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Data
@Entity
@Table(name = "template")
public class Template {

    @Id
    private String id;

    private String name;

    private String templateVariable;

    private String messageTemplate;

    private String tenantId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    public void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
