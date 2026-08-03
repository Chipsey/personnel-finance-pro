package com.personnel_finance.platform.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
public abstract class BaseLookupEntity extends SoftDeleteEntity {

    @Column(name = "code", nullable = false, unique = true, length = 50)
    protected String code;

    @Column(name = "name", nullable = false, length = 100)
    protected String name;

    @Column(name = "active", nullable = false)
    protected Boolean active = true;

    @Column(name = "system_defined", nullable = false)
    protected Boolean systemDefined = true;

}