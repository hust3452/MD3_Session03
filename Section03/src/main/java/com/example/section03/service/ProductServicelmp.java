package com.example.section03.service;

import com.example.section03.model.Product;
import com.example.section03.repository.ProductRepository;
import com.example.section03.repository.ProductRepositoryImp;

import java.util.List;

public class ProductServicelmp implements ProductService {
    private ProductRepository productRepository;
    public ProductServicelmp() {
        productRepository = new ProductRepositoryImp();
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public boolean add(Product product) {
        return productRepository.addProduct(product);
    }

    @Override
    public void delete(int productID) {
    }


}
