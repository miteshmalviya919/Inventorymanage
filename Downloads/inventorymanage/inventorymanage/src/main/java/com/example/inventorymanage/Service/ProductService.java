package com.example.inventorymanage.Service;

import  com.example.inventorymanage.Model.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import com.example.inventorymanage.Repository.ProductRepository;

import java.util.List;

@Service

public class ProductService {

    @Autowired
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    public Product addProduct(Product product) {
        return repository.save(product);
    }


    public Product updateQuantity(Long id, int quantity) {
        Product  product =  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setQuantity(quantity);
        return repository.save(product);
    }


    public void deleteProduct(Long id) {
        if (!repository.findById(id).isPresent()) {
            throw new RuntimeException("Product not found");
        }
        repository.deleteById(id);
    }


    public List<Product> getAllProducts() {
        return repository.findAll();
    }
}

