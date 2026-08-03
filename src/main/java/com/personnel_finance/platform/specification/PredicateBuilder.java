package com.personnel_finance.platform.specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PredicateBuilder {

    public static Predicate equal(CriteriaBuilder cb, Path<?> path, Object value) {

        return cb.equal(path, value);
    }

    public static Predicate like(CriteriaBuilder cb, Path<String> path, String value) {

        return cb.like(cb.lower(path), "%" + value.toLowerCase() + "%");
    }

}