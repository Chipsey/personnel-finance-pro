package com.personnel_finance.domains.reference.application.service;

import com.personnel_finance.domains.reference.domain.entity.AssetType;

import java.util.UUID;

public interface AssetTypeLookupService {

    AssetType get(UUID uuid);

}