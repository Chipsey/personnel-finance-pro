package com.personnel_finance.domains.reference.application.validator;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.domain.repository.AssetCategoryRepository;
import com.personnel_finance.platform.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetCategoryValidator {

    private final AssetCategoryRepository repository;

    public void validateCreate(CreateAssetCategoryRequest request) {

        if (repository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Asset Category", request.getCode());
        }

    }

}