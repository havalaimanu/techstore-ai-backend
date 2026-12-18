package com.techstore.model;

public record Product(
        int id,
        String name,
        String slug,
        String category,
        double price,
        String image,
        String alt,
        String description,
        String brand
) {
}

