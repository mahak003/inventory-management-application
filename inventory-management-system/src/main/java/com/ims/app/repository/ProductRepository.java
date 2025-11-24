package com.ims.app.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.ims.app.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByQuantity(int quantity);

    List<Product> findByPrice(double price);

    List<Product> findByQuantityLessThan(int qty);
}
