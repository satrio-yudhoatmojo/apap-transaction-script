package com.example.transaction_script.service;

import org.springframework.stereotype.Service;
import com.example.transaction_script.model.Product;
import com.example.transaction_script.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    // Service ini tergantung dengan interface ProductRepository
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createNewProduct(String name, double price) {
        // Business logic berada dalam blok method ini
        if (price <= 0) {
            throw new IllegalArgumentException("Harga produk harus lebih besar dari nol.");
        }

        Product newProduct = new Product(null, name, price);

        // Akses data didelegasikan ke repository
        return productRepository.save(newProduct);
    }

    public Product changeProductPrice(String id, double price) {

        // Langkah 1: Cari dulu produk dengan id di argument
        // menggunakan method findById dari Repository
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Produk dengan ID " + id + " tidak ditemukan."));

        // Langkah 2: Sesuai aturan bisnis (business logic) bahwa tidak boleh ada harga lebih kecil sama dengan 0.
        if (price <= 0) {
            throw new IllegalArgumentException("Harga baru produk harus lebih besar dari nol.");
        }

        // Langkah 3: Pasang harga baru
        product.setPrice(price);

        // Langkah 4: Simpan perubahan harga ke database
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(String id) {
        // Akses data didelegasikan ke repository
        return productRepository.findById(id);
    }
    
}
