package com.personnel_finance.domains.reference.api.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AssetCategoryResponse {

    private UUID uuid;

    private String code;

    private String name;

    private String description;

    private String icon;

    private String color;

    private Integer sortOrder;

    private Boolean active;

}