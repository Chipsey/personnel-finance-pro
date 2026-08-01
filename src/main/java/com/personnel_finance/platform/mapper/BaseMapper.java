package com.personnel_finance.platform.mapper;

public interface BaseMapper<E, REQ, RES> {

    E toEntity(REQ request);

    RES toResponse(E entity);

}