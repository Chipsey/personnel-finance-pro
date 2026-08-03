package com.personnel_finance.domains.asset.application.usecase;

import com.personnel_finance.domains.asset.api.request.AssetSearchRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.service.AssetService;
import com.personnel_finance.platform.pagination.response.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SearchAssetsUseCase {

    private final AssetService assetService;

    public PagedResponse<AssetResponse> execute(AssetSearchRequest request) {

        return assetService.search(request);

    }

}