package com.example.capputeeno.service;

import com.example.capputeeno.entity.Product;
import com.example.capputeeno.entity.ProductCategory;
import org.springframework.data.jpa.domain.Specification;

public final class ProductSpecs {
    private ProductSpecs() {}

    /** Spec neutra: não filtra nada (WHERE 1=1) */
    public static Specification<Product> tudo() {
        return (root, q, cb) -> cb.conjunction();
    }

    private static boolean blank(String s) {
        return s == null || s.isBlank();
    }

    public static Specification<Product> nameContains(String search) {
        if (blank(search)) return tudo();
        String like = "%" + search.trim().toLowerCase() + "%";
        return (root, q, cb) -> cb.like(cb.lower(root.get("name")), like);
    }

    public static Specification<Product> categoryEquals(ProductCategory category) {
        if (category == null) return tudo();
        return (root, q, cb) -> cb.equal(root.get("category"), category);
    }
}
