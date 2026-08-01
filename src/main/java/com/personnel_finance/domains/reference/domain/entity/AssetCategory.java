package com.personnel_finance.domains.reference.domain.entity;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pf_asset_category")
public class AssetCategory extends BaseLookupEntity {

    @Column(length = 500)
    private String description;

    @Column(length = 100)
    private String icon;

    @Column(length = 20)
    private String color;

    @Column(nullable = false)
    private Integer sortOrder = 0;

}