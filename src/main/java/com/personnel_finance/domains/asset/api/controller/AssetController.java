package com.personnel_finance.domains.asset.api.controller;

import com.personnel_finance.domains.asset.api.request.AssetSearchRequest;
import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.usecase.*;
import com.personnel_finance.platform.pagination.response.PagedResponse;
import com.personnel_finance.platform.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/assets")
@RequiredArgsConstructor
public class AssetController {

    private final CreateAssetUseCase createAssetUseCase;
    private final UpdateAssetUseCase updateAssetUseCase;
    private final DeleteAssetUseCase deleteAssetUseCase;
    private final GetAssetUseCase getAssetUseCase;
    private final SearchAssetsUseCase searchAssetsUseCase;

    @PostMapping
    public ApiResponse<AssetResponse> create(@Valid @RequestBody CreateAssetRequest request) {

        return ApiResponse.success("Asset created successfully.", createAssetUseCase.execute(request));
    }

    @PutMapping("/{uuid}")
    public ApiResponse<AssetResponse> update(@PathVariable UUID uuid, @Valid @RequestBody UpdateAssetRequest request) {

        return ApiResponse.success("Asset updated successfully.", updateAssetUseCase.execute(uuid, request));
    }

    @GetMapping("/{uuid}")
    public ApiResponse<AssetResponse> get(@PathVariable UUID uuid) {

        return ApiResponse.success("Asset retrieved successfully.", getAssetUseCase.execute(uuid));
    }

    @GetMapping
    public ApiResponse<PagedResponse<AssetResponse>> search(@Valid AssetSearchRequest request) {

        return ApiResponse.success("Assets retrieved successfully.", searchAssetsUseCase.execute(request));

    }

    @DeleteMapping("/{uuid}")
    public ApiResponse<Void> delete(@PathVariable UUID uuid) {

        deleteAssetUseCase.execute(uuid);

        return ApiResponse.success("Asset deleted successfully.");
    }

}