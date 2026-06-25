package com.jaisrie.marketing.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents one customer enquiry submitted through the
 * "Send Us a Message" form on jaisriemarketing.shop
 */
@Entity
@Table(name = "customers")
@Data                 // Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor     // Required by JPA
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "mobile_number", nullable = false, length = 15)
    private String mobileNumber;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "service_required", length = 50)
    private String serviceRequired; // Residential Solar, Commercial Solar, Industrial Solar, Water Purifier, AMC / Service

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
