package com.personnel_finance.domains.asset.application.usecase;

import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UpdateAssetUseCase {

    private final AssetService assetService;

    public AssetResponse execute(UUID uuid, UpdateAssetRequest request) {

        return assetService.update(uuid, request);
    }

}