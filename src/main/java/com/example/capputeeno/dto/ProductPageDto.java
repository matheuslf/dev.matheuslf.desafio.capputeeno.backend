package com.example.capputeeno.dto;

import java.util.List;

public record ProductPageDto(
        List<ProductDto> items,
        long total
) {}
