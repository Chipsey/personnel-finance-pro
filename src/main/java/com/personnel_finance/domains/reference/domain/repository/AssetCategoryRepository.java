package com.personnel_finance.domains.reference.domain.repository;

import com.personnel_finance.domains.reference.domain.entity.AssetCategory;
import com.personnel_finance.platform.persistence.repository.BaseRepository;

import java.util.Optional;
import java.util.UUID;

public interface AssetCategoryRepository extends BaseRepository<AssetCategory> {

    Optional<AssetCategory> findByUuid(UUID uuid);

    Optional<AssetCategory> findByCode(String code);

    boolean existsByCode(String code);

}