package org.example.basicauth.audit;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import org.example.basicauth.entity.BaseEntity;

import java.time.LocalDateTime;

public class AuditListener {

    @PrePersist
    public void prePersist(BaseEntity entity) {

        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
    }

    @PreUpdate
    public void preUpdate(BaseEntity entity) {

        entity.setUpdatedAt(LocalDateTime.now());
    }
}