package com.personnel_finance.domains.reference.infrastructure.mapper;

import com.personnel_finance.domains.reference.api.request.CreateCurrencyRequest;
import com.personnel_finance.domains.reference.api.response.CurrencyResponse;
import com.personnel_finance.domains.reference.domain.entity.Currency;
import com.personnel_finance.platform.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CurrencyMapper extends BaseMapper<
        Currency,
        CreateCurrencyRequest,
        CurrencyResponse> {
}


