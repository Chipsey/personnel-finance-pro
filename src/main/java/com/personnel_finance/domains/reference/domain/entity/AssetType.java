package com.personnel_finance.domains.reference.domain.entity;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pf_asset_type")
@Getter
@Setter
@NoArgsConstructor
public class AssetType extends BaseLookupEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_category_id")
    private AssetCategory assetCategory;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;
}