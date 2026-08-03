//package com.personnel_finance.domains.asset_snapshot.domain.entity;
//
//import com.personnel_finance.domains.asset.domain.entity.Asset;
//import com.personnel_finance.platform.persistence.entity.SoftDeleteEntity;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//
//@Entity
//@Table(
//        name = "pf_asset_snapshot",
//        uniqueConstraints = @UniqueConstraint(
//                name = "uk_pf_asset_snapshot",
//                columnNames = {"asset_id", "snapshot_date"}
//        )
//)
//@Getter
//@Setter
//@NoArgsConstructor
//public class AssetSnapshot extends SoftDeleteEntity {
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "asset_id", nullable = false)
//    private Asset asset;
//
//    @Column(name = "snapshot_date", nullable = false)
//    private LocalDate snapshotDate;
//
//    @Column(nullable = false, precision = 19, scale = 4)
//    private BigDecimal balance;
//
//    @Column(length = 500)
//    private String notes;
//
//}