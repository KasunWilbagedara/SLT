package com.example.backend.service;
import com.shoppingcart.backend.entity.Product;
import com.shoppingcart.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    // Get products by category
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    // Search products
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    // Get single product
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }
    // Admin: save product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    // Admin: delete product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}