package com.personnel_finance.platform.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseLookupEntity extends SoftDeleteEntity {

    @Column(name = "code", nullable = false, unique = true)
    protected String code;

    @Column(name = "name", nullable = false)
    protected String name;

    @Column(name = "active", nullable = false)
    protected Boolean active = true;

    @Column(name = "system_defined", nullable = false)
    protected Boolean systemDefined = true;
}