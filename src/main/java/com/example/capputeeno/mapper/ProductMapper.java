package com.example.capputeeno.mapper;

import com.example.capputeeno.dto.ProductDto;
import com.example.capputeeno.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductDto toDto(Product p) {
        return ProductDto.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .imageUrl(p.getImageUrl())
                .category(p.getCategory().toApi())
                .priceInCents(p.getPriceInCents())
                .build();
    }
}
