package com.personnel_finance.domains.reference.infrastructure.mapper;

import com.personnel_finance.domains.reference.api.request.CreateCurrencyRequest;
import com.personnel_finance.domains.reference.api.response.CurrencyResponse;
import com.personnel_finance.domains.reference.domain.entity.Currency;
import com.personnel_finance.platform.config.CentralMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface CurrencyMapper {

    Currency toEntity(CreateCurrencyRequest request);

    CurrencyResponse toResponse(Currency entity);

}

