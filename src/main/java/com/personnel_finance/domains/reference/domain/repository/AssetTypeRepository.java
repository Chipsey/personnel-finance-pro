package com.personnel_finance.domains.reference.domain.repository;

import com.personnel_finance.domains.reference.domain.entity.AssetType;
import com.personnel_finance.platform.persistence.repository.BaseRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AssetTypeRepository extends BaseRepository<AssetType> {

    Optional<AssetType> findByUuid(UUID uuid);

    boolean existsByCode(String code);

    List<AssetType> findByAssetCategoryUuid(UUID uuid);

}