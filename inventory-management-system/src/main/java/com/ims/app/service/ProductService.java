package com.ims.app.service;

import com.ims.app.model.Product;
import com.ims.app.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // SAVE PRODUCT
    public Product saveProduct(Product p) {
        return productRepository.save(p);
    }

    // GET BY ID
    public Product getProductById(String id) {
        return productRepository.findById(id).orElse(null);
    }

    // DELETE
    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

    // SEARCH METHODS
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> searchByQuantity(int qty) {
        return productRepository.findByQuantity(qty);
    }

    public List<Product> searchByPrice(double price) {
        return productRepository.findByPrice(price);
    }

    // LOW STOCK (quantity < 5)
    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5);
    }
}
