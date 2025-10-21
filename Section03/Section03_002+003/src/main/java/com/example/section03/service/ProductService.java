package com.example.section03.service;

import com.example.section03.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    boolean add(Product product);
    List<Product> delete(int id);
    boolean updateProduct(Product product);

}
