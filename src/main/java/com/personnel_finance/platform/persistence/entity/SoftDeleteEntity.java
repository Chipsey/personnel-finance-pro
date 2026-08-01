package com.personnel_finance.platform.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * Base entity supporting soft deletion.
 */
@Getter
@Setter
@MappedSuperclass
public abstract class SoftDeleteEntity extends AuditableEntity {

    @Column(nullable = false)
    private boolean deleted = false;

    @Column
    private Instant deletedAt;

    @Column(length = 100)
    private String deletedBy;

}