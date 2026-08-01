package com.personnel_finance.domains.asset.domain.repository;

import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.platform.persistence.repository.BaseRepository;

import java.util.Optional;
import java.util.UUID;

public interface AssetRepository extends BaseRepository<Asset> {

    Optional<Asset> findByUuid(UUID uuid);

    boolean existsByNameIgnoreCase(String name);

}