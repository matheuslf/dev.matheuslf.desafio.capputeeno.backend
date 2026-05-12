package com.example.capputeeno.service;

import com.example.capputeeno.dto.ProductDto;
import com.example.capputeeno.dto.ProductPageDto;
import com.example.capputeeno.entity.Product;
import com.example.capputeeno.entity.ProductCategory;
import com.example.capputeeno.mapper.ProductMapper;
import com.example.capputeeno.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static com.example.capputeeno.service.ProductSpecs.categoryEquals;
import static com.example.capputeeno.service.ProductSpecs.nameContains;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductPageDto list(int page, int perPage, String search, String category, String sort) {
        int safePage = Math.max(1, page);
        int safePerPage = Math.min(60, Math.max(1, perPage)); // evita abuso
        ProductCategory cat = (category == null || category.isBlank() || "all".equals(category))
                ? null
                : ProductCategory.fromApi(category);

        ProductSort sortEnum = ProductSort.fromApi(sort);

        Sort springSort = switch (sortEnum) {
            case NEWEST -> Sort.by(Sort.Direction.DESC, "createdAt");
            case PRICE_ASC -> Sort.by(Sort.Direction.ASC, "priceInCents");
            case PRICE_DESC -> Sort.by(Sort.Direction.DESC, "priceInCents");
        };

        Pageable pageable = PageRequest.of(safePage - 1, safePerPage, springSort);

        Specification<Product> spec = Specification.where(nameContains(search))
                .and(categoryEquals(cat));

        Page<Product> result = repo.findAll(spec, pageable);

        return new ProductPageDto(
                result.getContent().stream().map(mapper::toDto).toList(),
                result.getTotalElements()
        );
    }

    public ProductDto getById(UUID id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        return mapper.toDto(p);
    }
}
