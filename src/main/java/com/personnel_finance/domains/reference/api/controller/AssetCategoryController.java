package com.personnel_finance.domains.reference.api.controller;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.request.UpdateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.application.service.AssetCategoryService;
import com.personnel_finance.domains.reference.application.usecase.CreateAssetCategoryUseCase;
import com.personnel_finance.platform.constants.ResponseMessages;
import com.personnel_finance.platform.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reference/asset-categories")
@RequiredArgsConstructor
public class AssetCategoryController {

    private final CreateAssetCategoryUseCase createAssetCategoryUseCase;
    private final AssetCategoryService assetCategoryService;

    @PostMapping
    public ApiResponse<AssetCategoryResponse> create(@Valid @RequestBody CreateAssetCategoryRequest request) {

        return ApiResponse.success(ResponseMessages.CREATED, createAssetCategoryUseCase.execute(request));

    }

    @PutMapping("/{uuid}")
    public ApiResponse<AssetCategoryResponse> update(@PathVariable UUID uuid, @Valid @RequestBody UpdateAssetCategoryRequest request) {

        return ApiResponse.success("Asset category updated successfully.", assetCategoryService.update(uuid, request));

    }

    @GetMapping("/{uuid}")
    public ApiResponse<AssetCategoryResponse> get(@PathVariable UUID uuid) {

        return ApiResponse.success("Success", assetCategoryService.get(uuid));

    }

    @GetMapping
    public ApiResponse<List<AssetCategoryResponse>> getAll() {

        return ApiResponse.success("Success", assetCategoryService.getAll());

    }

    @DeleteMapping("/{uuid}")
    public ApiResponse<Void> delete(@PathVariable UUID uuid) {

        assetCategoryService.delete(uuid);

        return ApiResponse.success("Deleted");

    }

}