package com.example.backend.controller;
import com.example.backend.entity.Product;
import com.example.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173") // React dev server
public class ProductController {
    @Autowired
    private ProductService productService;
    // GET /api/products  → all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    // GET /api/products/{id}  → single product
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }
    // GET /api/products/category/{catId}  → by category
    @GetMapping("/category/{catId}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable Long catId) {
        return ResponseEntity.ok(productService.getProductsByCategory(catId));
    }
    // GET /api/products/search?name=apple
    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String name) {
        return ResponseEntity.ok(productService.searchProducts(name));
    }
// POST /api/products  → admin only
@PostMapping
public ResponseEntity<Product> createProduct(@RequestBody Product product) {
    return ResponseEntity.ok(productService.saveProduct(product));
}
    // PUT /api/products/{id}  → admin update
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return ResponseEntity.ok(productService.saveProduct(product));
    }
    // DELETE /api/products/{id}  → admin delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}