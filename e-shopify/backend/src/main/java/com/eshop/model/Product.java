package com.eshop.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Product Entity Model
 * @author Aditya Malik
 * @email adityamalik2206950100018@gmail.com
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double price;
    private int quantity;
    private String imageUrl;
}
