package com.personnel_finance.domains.reference.application.usecase;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;

public interface CreateAssetCategoryUseCase {

    AssetCategoryResponse execute(CreateAssetCategoryRequest request);

}