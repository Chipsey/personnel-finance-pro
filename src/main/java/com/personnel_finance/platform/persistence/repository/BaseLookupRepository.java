package com.personnel_finance.platform.persistence.repository;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface BaseLookupRepository<T extends BaseLookupEntity> extends BaseRepository<T> {

    Optional<T> findByUuid(UUID uuid);

    Optional<T> findByCode(String code);

    boolean existsByCode(String code);

    List<T> findByActiveTrueOrderBySortOrder();

}