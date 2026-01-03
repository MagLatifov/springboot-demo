package com.example.springbootdemo.service;

import com.example.springbootdemo.model.Product;
import com.example.springbootdemo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAllProduct() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product product) {
        Product updProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Продукт не найден...."));
        updProduct.setName(product.getName());
        updProduct.setDescription(product.getDescription());
        updProduct.setPrice(product.getPrice());
        return productRepository.save(updProduct);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
