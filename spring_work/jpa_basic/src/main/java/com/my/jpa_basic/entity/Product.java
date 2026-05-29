package com.my.jpa_basic.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String name;
    @Column(length = 10000)
    private String description;
    private int price;
    @Column(length = 20)
    private String brand;
    private boolean status;
    @CreationTimestamp
    private LocalDateTime createAt;
}
