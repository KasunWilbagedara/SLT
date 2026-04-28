package com.example.backend.controller;
import com.example.backend.entity.CartItem;
import com.example.backend.service.CartService;
import com.example.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173")
public class CartController {
    @Autowired private CartService cartService;
    @Autowired private JwtUtil jwtUtil;
    // GET /api/cart  → get current user's cart
    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(
            @RequestHeader("Authorization") String authHeader) {
        Long userId = getUserIdFromToken(authHeader);
        return ResponseEntity.ok(cartService.getCartItems(userId));
    }
    // POST /api/cart/add  → add item
    @PostMapping("/add")
    public ResponseEntity<CartItem> addItem(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity) {
        Long userId = getUserIdFromToken(authHeader);
        return ResponseEntity.ok(cartService.addToCart(userId, productId, quantity));
    }
    // PUT /api/cart/{cartItemId}?quantity=3  → update qty
    @PutMapping("/{cartItemId}")
    public ResponseEntity<CartItem> updateItem(
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity) {
        return ResponseEntity.ok(cartService.updateQuantity(cartItemId, quantity));
    }
    // DELETE /api/cart/{cartItemId}  → remove item
    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<Void> removeItem(@PathVariable Long cartItemId) {
        cartService.removeFromCart(cartItemId);
        return ResponseEntity.noContent().build();
    }
    // DELETE /api/cart/clear  → empty entire cart
    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(
            @RequestHeader("Authorization") String authHeader) {
        Long userId = getUserIdFromToken(authHeader);
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
    private Long getUserIdFromToken(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return jwtUtil.extractUserId(token);
    }
}
