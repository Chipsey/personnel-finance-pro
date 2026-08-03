package com.personnel_finance.platform.specification;

import jakarta.persistence.criteria.From;
import jakarta.persistence.criteria.Path;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SpecificationBuilder<T> {

    private final List<Specification<T>> specifications = new ArrayList<>();

    public static <T> SpecificationBuilder<T> builder() {
        return new SpecificationBuilder<>();
    }

    public SpecificationBuilder<T> equal(String field, Object value) {

        if (value != null) {
            specifications.add((root, query, cb) -> PredicateBuilder.equal(cb, getPath(root, field), value));
        }

        return this;
    }

    public SpecificationBuilder<T> like(String field, String value) {

        if (value != null && !value.isBlank()) {
            specifications.add((root, query, cb) -> PredicateBuilder.like(cb, getPath(root, field), value));
        }

        return this;
    }

    public SpecificationBuilder<T> notDeleted() {

        specifications.add((root, query, cb) -> cb.isFalse(root.get("deleted")));

        return this;
    }

    public Specification<T> build() {

        Specification<T> specification = Specification.where(null);

        for (Specification<T> spec : specifications) {
            specification = specification.and(spec);
        }

        return specification;
    }

    @SuppressWarnings("unchecked")
    private Path<String> getPath(From<?, ?> root, String field) {

        String[] paths = field.split("\\.");

        Path<?> path = root;

        for (String p : paths) {
            path = path.get(p);
        }

        return (Path<String>) path;
    }

}