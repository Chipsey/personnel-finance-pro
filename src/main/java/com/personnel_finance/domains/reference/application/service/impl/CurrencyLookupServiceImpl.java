package com.personnel_finance.domains.reference.application.service.impl;

import com.personnel_finance.domains.reference.application.service.CurrencyLookupService;
import com.personnel_finance.domains.reference.domain.entity.Currency;
import com.personnel_finance.domains.reference.domain.repository.CurrencyRepository;
import com.personnel_finance.platform.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CurrencyLookupServiceImpl implements CurrencyLookupService {

    private final CurrencyRepository repository;

    @Override
    public Currency get(UUID uuid) {

        return repository.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("Currency", uuid.toString()));
    }

}