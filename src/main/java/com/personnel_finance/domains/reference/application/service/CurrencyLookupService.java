package com.personnel_finance.domains.reference.application.service;

import com.personnel_finance.domains.reference.domain.entity.Currency;

import java.util.UUID;

public interface CurrencyLookupService {

    Currency get(UUID uuid);

}