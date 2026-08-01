package com.personnel_finance.domains.reference.api.controller;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.request.UpdateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.application.service.AssetCategoryService;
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

    private final AssetCategoryService service;

    @PostMapping
    public ApiResponse<AssetCategoryResponse> create(@Valid @RequestBody CreateAssetCategoryRequest request) {

        return ApiResponse.success("Asset category created successfully.", service.create(request));

    }

    @PutMapping("/{uuid}")
    public ApiResponse<AssetCategoryResponse> update(@PathVariable UUID uuid, @Valid @RequestBody UpdateAssetCategoryRequest request) {

        return ApiResponse.success("Asset category updated successfully.", service.update(uuid, request));

    }

    @GetMapping("/{uuid}")
    public ApiResponse<AssetCategoryResponse> get(@PathVariable UUID uuid) {

        return ApiResponse.success("Success", service.get(uuid));

    }

    @GetMapping
    public ApiResponse<List<AssetCategoryResponse>> getAll() {

        return ApiResponse.success("Success", service.getAll());

    }

    @DeleteMapping("/{uuid}")
    public ApiResponse<Void> delete(@PathVariable UUID uuid) {

        service.delete(uuid);

        return ApiResponse.success("Deleted");

    }

}