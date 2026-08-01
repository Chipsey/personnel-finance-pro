package com.personnel_finance.domains.reference.domain.entity;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pf_currency")
public class Currency extends BaseLookupEntity {

    @Column(name = "symbol")
    private String symbol;

    @Column(name = "decimal_places")
    private Integer decimalPlaces;

}