//package com.personnel_finance.domains.asset_snapshot.domain.repository;
//
//import com.personnel_finance.domains.asset_snapshot.domain.entity.AssetSnapshot;
//import com.personnel_finance.platform.persistence.repository.BaseRepository;
//
//import java.time.LocalDate;
//import java.util.Optional;
//import java.util.UUID;
//
//public interface AssetSnapshotRepository
//        extends BaseRepository<AssetSnapshot> {
//
//    Optional<AssetSnapshot> findByUuidAndDeletedFalse(UUID uuid);
//
//    Optional<AssetSnapshot> findByAssetUuidAndSnapshotDateAndDeletedFalse(
//            UUID assetUuid,
//            LocalDate snapshotDate);
//
//}