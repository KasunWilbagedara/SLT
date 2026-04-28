package com.example.backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name = "users")
@Data                    // Lombok: auto creates getters, setters, toString
@NoArgsConstructor       // Lombok: creates no-args constructor
@AllArgsConstructor      // Lombok: creates all-args constructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(unique = true, nullable = false, length = 150)
    private String email;
    @Column(length = 255)
    private String password;   // null for Google/Facebook users
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Role role = Role.USER;
    @Column(length = 50)
    private String provider = "LOCAL";  // LOCAL, GOOGLE, FACEBOOK
    @Column(name = "provider_id")
    private String providerId;
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    public enum Role { USER, ADMIN }
}