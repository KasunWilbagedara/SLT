package com.example.backend.repository;
import com.example.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Get all products by category
    List<Product> findByCategoryId(Long categoryId);
    // Search by name (case insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);
    // Get products with stock available
    List<Product> findByStockQuantityGreaterThan(Integer quantity);
}