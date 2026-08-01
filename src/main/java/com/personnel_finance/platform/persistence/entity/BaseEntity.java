package com.personnel_finance.platform.persistence.entity;

import com.personnel_finance.platform.persistence.listener.UuidEntityListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * Base entity for all persistent objects.
 *
 * <p>
 * Every entity has:
 * - Internal numeric identifier (database performance)
 * - Public UUID (API/business identifier)
 * </p>
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(UuidEntityListener.class)
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            unique = true,
            updatable = false,
            length = 36
    )
    private UUID uuid;

    @Version
    private Long version;

    @Override
    public final boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof BaseEntity other)) {
            return false;
        }

        return uuid != null && uuid.equals(other.uuid);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(uuid);
    }

}