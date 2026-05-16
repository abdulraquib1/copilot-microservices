// Entity Template for Spring Boot Microservice
// Replace {{ENTITY_NAME}} and {{TABLE_NAME}} with actual values

package com.microservice.{{service}}.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * {{ENTITY_NAME}} Entity Model
 */
@Entity
@Table(name = "{{TABLE_NAME}}")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class {{ENTITY_NAME}} {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
