package com.example.capputeeno.controller;

import com.example.capputeeno.dto.ProductDto;
import com.example.capputeeno.dto.ProductPageDto;
import com.example.capputeeno.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // em prod, restrinja
public class ProductController {

    private final ProductService service;

    @GetMapping
    public ProductPageDto list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "12") int perPage,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String sort
    ) {
        return service.list(page, perPage, search, category, sort);
    }

    @GetMapping("/{id}")
    public ProductDto get(@PathVariable UUID id) {
        return service.getById(id);
    }
}
