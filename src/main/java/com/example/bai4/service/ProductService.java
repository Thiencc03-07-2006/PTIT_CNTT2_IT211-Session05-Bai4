package com.example.bai4.service;

import com.example.bai4.model.Product;
import com.example.bai4.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public Product updateFull(Long id, Product product) {
        if (!repository.existsById(id)) {
            return null;
        }
        product.setId(id);
        return repository.save(product);
    }

    public Product updatePartial(Long id, Map<String, Object> updates) {
        Product product = repository.findById(id).orElse(null);
        if (product == null) {
            return null;
        }
        updates.forEach((key, value) -> {
            switch (key) {
                case "name":
                    product.setName((String) value);
                    break;
                case "price":
                    product.setPrice(Double.parseDouble(value.toString()));
                    break;
            }
        });
        return repository.save(product);
    }

    public boolean deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}