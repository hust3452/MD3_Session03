package com.example.section03.repository;

import com.example.section03.model.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll();
    boolean addProduct(Product product);
    void deleteProduct(int productID);
}