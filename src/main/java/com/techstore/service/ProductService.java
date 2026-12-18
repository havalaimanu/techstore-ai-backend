package com.techstore.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.techstore.model.Product;

@Service
public class ProductService {

    private final List<Product> products = List.of(

        new Product(1, "Premium Laptop", "premium-laptop",
            "Computers", 55000,
            "/images/premium-laptop.webp",
            "Premium laptop for work and entertainment",
            "Powerful laptop for work, study and entertainment.",
            "TechStore"),

        new Product(2, "Smartphone", "smartphone",
            "Mobiles", 25000,
            "/images/smartphone.webp",
            "Modern smartphone with advanced features",
            "Modern smartphone with excellent performance.",
            "TechStore"),

        new Product(3, "Wireless Headphones", "wireless-headphones",
            "Accessories", 3000,
            "/images/wireless-headphones.webp",
            "Wireless headphones for music and calls",
            "Comfortable wireless headphones with clear sound.",
            "TechStore"),

        new Product(4, "Smart Watch", "smart-watch",
            "Accessories", 5000,
            "/images/smart-watch.webp",
            "Smart watch with fitness tracking features",
            "Smart watch with fitness and health tracking features.",
            "TechStore"),

        new Product(5, "Tablet", "tablet",
            "Computers", 18000,
            "/images/tablet.webp",
            "Tablet for entertainment and productivity",
            "Lightweight tablet for entertainment and productivity.",
            "TechStore"),

        new Product(6, "Bluetooth Speaker", "bluetooth-speaker",
            "Accessories", 2500,
            "/images/bluetooth-speaker.webp",
            "Portable Bluetooth speaker for music",
            "Portable speaker with powerful audio.",
            "TechStore")
    );

    public List<Product> getAllProducts() {
        return products;
    }
    public List<Product> searchProducts(String keyword) {

        String search = keyword.toLowerCase(Locale.ROOT);

        return products.stream()
                .filter(product ->
                        product.name().toLowerCase(Locale.ROOT).contains(search)
                        || product.category().toLowerCase(Locale.ROOT).contains(search)
                        || product.description().toLowerCase(Locale.ROOT).contains(search)
                )
                .toList();
    }
}
//- @Service tells Spring this is a service class.
//- List.of() stores our six products.
//- getAllProducts() returns the complete product list.