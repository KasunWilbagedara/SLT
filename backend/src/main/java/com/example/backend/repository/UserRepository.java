package com.example.backend.repository;
import com.example.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring auto-generates: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);
    // Check if email already registered
    boolean existsByEmail(String email);
    // Find Google/Facebook user
    Optional<User> findByProviderAndProviderId(String provider, String providerId);
}