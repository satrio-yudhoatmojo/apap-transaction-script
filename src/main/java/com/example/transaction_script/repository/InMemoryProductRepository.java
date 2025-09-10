package com.example.transaction_script.repository;

import org.springframework.stereotype.Repository;

import com.example.transaction_script.model.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    
    // Fake Database by using a HashMap
    private final HashMap<String, Product> database = new HashMap<>();

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(UUID.randomUUID().toString());
        }

        System.out.println(product.getId());
        
        database.put(product.getId(), product);
        
        return product;
    }

    /*
     * Optional merupakan container yang digunakan untuk
     * merepresentasikan nilai yang mungkin ada atau tidak ada.
     */
    @Override
    public Optional<Product> findById(String id) {
        /*
         * Optional.ofNullable digunakan ketika nilainya bisa null.
         * Jika tidak null maka akan mengembalikan nilai yang di dalam kurung.
         */
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<Product> findAll () {
        return database.values().stream().collect(Collectors.toList());
    }
}
