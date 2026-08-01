package com.personnel_finance.platform.persistence.listener;

import com.personnel_finance.platform.persistence.entity.BaseEntity;
import jakarta.persistence.PrePersist;

import java.util.UUID;

/**
 * Automatically assigns UUID values
 * before the entity is persisted.
 */
public class UuidEntityListener {

    @PrePersist
    public void assignUuid(BaseEntity entity) {

        if (entity.getUuid() == null) {
            entity.setUuid(UUID.randomUUID());
        }

    }

}