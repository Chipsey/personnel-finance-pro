package com.personnel_finance.domains.reference.domain.entity;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "pf_asset_type")
public class AssetType extends BaseLookupEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_category_id", nullable = false)
    private AssetCategory assetCategory;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "icon", length = 100)
    private String icon;

    @Column(name = "color", length = 20)
    private String color;

    @Column(name = "supports_snapshot", nullable = false)
    private Boolean supportsSnapshot = true;

    @Column(name = "supports_transactions", nullable = false)
    private Boolean supportsTransactions = false;

    @Column(name = "supports_interest", nullable = false)
    private Boolean supportsInterest = false;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

}