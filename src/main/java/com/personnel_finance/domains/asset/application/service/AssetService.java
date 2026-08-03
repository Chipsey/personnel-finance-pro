package com.personnel_finance.domains.asset.application.service;

import com.personnel_finance.domains.asset.api.request.AssetSearchRequest;
import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.platform.pagination.response.PagedResponse;

import java.util.UUID;

public interface AssetService {

    AssetResponse create(CreateAssetRequest request);

    AssetResponse update(UUID uuid, UpdateAssetRequest request);

    void delete(UUID uuid);

    AssetResponse get(UUID uuid);

    PagedResponse<AssetResponse> search(AssetSearchRequest request);

    Asset getEntity(UUID uuid);

}