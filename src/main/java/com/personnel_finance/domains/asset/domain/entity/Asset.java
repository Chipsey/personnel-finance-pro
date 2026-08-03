package com.personnel_finance.domains.asset.domain.entity;

import com.personnel_finance.domains.reference.domain.entity.AssetType;
import com.personnel_finance.domains.reference.domain.entity.Currency;
import com.personnel_finance.platform.persistence.entity.SoftDeleteEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "pf_asset",
        indexes = {
                @Index(name = "idx_pf_asset_uuid", columnList = "uuid"),
                @Index(name = "idx_pf_asset_asset_type", columnList = "asset_type_id"),
                @Index(name = "idx_pf_asset_currency", columnList = "currency_id"),
                @Index(name = "idx_pf_asset_active", columnList = "active")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Asset extends SoftDeleteEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_type_id", nullable = false)
    private AssetType assetType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "currency_id", nullable = false)
    private Currency currency;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "institution", length = 150)
    private String institution;

    @Column(name = "account_number", length = 100)
    private String accountNumber;

    @Column(name = "notes")
    private String notes;

    @Column(name = "active", nullable = false)
    private Boolean active = true;
}