package com.techstore.toll;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.techstore.model.Product;
import com.techstore.service.ProductService;

@Component
public class ProductTools {

    private final ProductService productService;

    public ProductTools(ProductService productService) {
        this.productService = productService;
    }

    @Tool(description = "Search TechStore products by product name, category, or description. Use this tool whenever a customer asks about available products.")
    public List<Product> searchProducts(String keyword) {
        return productService.searchProducts(keyword);
    }
}


//- @Component registers this class with Spring.
//- @Tool exposes the Java method as a tool that the AI can call.
//- searchProducts() searches your actual TechStore product catalog.
