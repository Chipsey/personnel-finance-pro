package com.personnel_finance.domains.reference.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAssetCategoryRequest {

    @NotBlank
    @Size(max = 50)
    private String code;

    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 500)
    private String description;

    @Size(max = 100)
    private String icon;

    @Size(max = 20)
    private String color;

    @NotNull
    private Integer sortOrder;

    @NotNull
    private Boolean active;

}