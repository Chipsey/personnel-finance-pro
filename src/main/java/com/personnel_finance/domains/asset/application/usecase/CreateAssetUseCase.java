package com.personnel_finance.domains.asset.application.usecase;

import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateAssetUseCase {

    private final AssetService assetService;

    public AssetResponse execute(CreateAssetRequest request) {
        return assetService.create(request);
    }

}