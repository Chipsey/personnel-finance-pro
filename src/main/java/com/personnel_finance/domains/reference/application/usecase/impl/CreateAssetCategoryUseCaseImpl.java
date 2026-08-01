package com.personnel_finance.domains.reference.application.usecase.impl;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.application.service.AssetCategoryService;
import com.personnel_finance.domains.reference.application.usecase.CreateAssetCategoryUseCase;
import com.personnel_finance.domains.reference.application.validator.AssetCategoryValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateAssetCategoryUseCaseImpl
        implements CreateAssetCategoryUseCase {

    private final AssetCategoryValidator validator;
    private final AssetCategoryService service;

    @Override
    public AssetCategoryResponse execute(CreateAssetCategoryRequest request) {

        validator.validateCreate(request);

        return service.create(request);

    }

}