package com.personnel_finance.domains.reference.application.service;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.request.UpdateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface AssetCategoryService {

    AssetCategoryResponse create(CreateAssetCategoryRequest request);

    AssetCategoryResponse update(UUID uuid, UpdateAssetCategoryRequest request);

    AssetCategoryResponse get(UUID uuid);

    List<AssetCategoryResponse> getAll();

    void delete(UUID uuid);

}