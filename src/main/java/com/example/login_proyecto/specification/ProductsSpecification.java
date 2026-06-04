package com.example.login_proyecto.specification;

import com.example.login_proyecto.entity.Product;
import com.example.login_proyecto.entity.filtros.ProductFilter;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ProductsSpecification {
    public static Specification<Product> withFilters(ProductFilter filter) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (filter.getSearch() != null && !filter.getSearch().isEmpty()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + filter.getSearch().toLowerCase() + "%"
                        )
                );
            }

            if (filter.getMinPrice() != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(root.get("price"), filter.getMinPrice())
                );
            }

            if (filter.getMaxPrice() != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(root.get("price"), filter.getMaxPrice())
                );
            }

            if (filter.getCategory() != null && !filter.getCategory().isEmpty()) {
                predicates.add(
                        cb.equal(root.get("category"), filter.getCategory())
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
