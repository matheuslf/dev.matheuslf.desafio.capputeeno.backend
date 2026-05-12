package com.example.capputeeno.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ProductDto(
        UUID id,
        String name,
        String description,
        String imageUrl,
        String category,      // "mugs" | "t-shirts"
        long priceInCents
) {}
