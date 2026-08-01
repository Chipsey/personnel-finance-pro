package com.personnel_finance.domains.reference.domain.repository;

import com.personnel_finance.domains.reference.domain.entity.Currency;
import com.personnel_finance.platform.persistence.repository.BaseRepository;

import java.util.Optional;
import java.util.UUID;

public interface CurrencyRepository extends BaseRepository<Currency> {

    Optional<Currency> findByUuid(UUID uuid);

    Optional<Currency> findByCode(String code);

    boolean existsByCode(String code);

}