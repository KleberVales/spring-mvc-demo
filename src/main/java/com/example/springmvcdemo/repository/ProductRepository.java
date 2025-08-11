package com.example.springmvcdemo.repository;

import com.example.springmvcdemo.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        // Dados iniciais
        products.add(new Product(1L, "Notebook", 3500.0));
        products.add(new Product(2L, "Mouse", 150.0));
    }

    public List<Product> findAll() {
        return products;
    }

    public Product save(Product product) {
        products.add(product);
        return product;
    }
}
