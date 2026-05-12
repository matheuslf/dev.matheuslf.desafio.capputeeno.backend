package com.example.capputeeno.config;

import com.example.capputeeno.entity.Product;
import com.example.capputeeno.entity.ProductCategory;
import com.example.capputeeno.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final ProductRepository repo;

    @Bean
    CommandLineRunner seedProducts() {
        return args -> {
            if (repo.count() > 0) return;

            var now = Instant.now();

            List<Product> products = List.of(
                    Product.builder()
                            .id(UUID.randomUUID())
                            .name("Caneca Java")
                            .description("Caneca clássica para dev Java.")
                            .imageUrl("https://img.elo7.com.br/product/zoom/24999C0/caneca-linguagem-java-namorada.jpg")
                            .category(ProductCategory.MUGS)
                            .priceInCents(4990)
                            .createdAt(now.minusSeconds(20000))
                            .build(),
                    Product.builder()
                            .id(UUID.randomUUID())
                            .name("Camiseta Spring Boot")
                            .description("Camiseta confortável com estampa Spring Boot.")
                            .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSJsZ31xCzG8ZP4r_BJTHXUnceFdIY1bdRDIQ&s")
                            .category(ProductCategory.T_SHIRTS)
                            .priceInCents(7990)
                            .createdAt(now.minusSeconds(10000))
                            .build(),
                    Product.builder()
                            .id(UUID.randomUUID())
                            .name("Red Bull Lata")
                            .description("Energético Red Bull Lata 473ml.")
                            .imageUrl("https://rocky-v3-1fa5fca18f3119c0333e35a28671df45.s3.sa-east-1.amazonaws.com/product_images/7cc72654b10ec873ed620cd5e54d2676.webp")
                            .category(ProductCategory.T_SHIRTS)
                            .priceInCents(890)
                            .createdAt(now.minusSeconds(10000))
                            .build()
                    ,
                    Product.builder()
                            .id(UUID.randomUUID())
                            .name("Microfone Dinâmico Fifine")
                            .description("Microfone Dinâmico Fifine AM8W")
                            .imageUrl("https://benchpromos.com.br/_next/image?url=https%3A%2F%2Fi.imgur.com%2FSqUk2Kv.png&w=3840&q=75")
                            .category(ProductCategory.T_SHIRTS)
                            .priceInCents(7990)
                            .createdAt(now.minusSeconds(10000))
                            .build()
                    ,
                    Product.builder()
                            .id(UUID.randomUUID())
                            .name("IPhone 17 Pro Max")
                            .description("IPhone 17 Pro Max A19 Pro 6.9” Super Retina XDR 120Hz 48MP")
                            .imageUrl("https://reidocelular.com.br/wp-content/uploads/2025/12/iphone-17-pro-max-1.png")
                            .category(ProductCategory.T_SHIRTS)
                            .priceInCents(7990)
                            .createdAt(now.minusSeconds(10000))
                            .build()
            );

            repo.saveAll(products);
        };
    }
}
