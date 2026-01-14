package com.chromat.EApp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="product")
public class Product {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Product name cannot be blank.")
    @Size(min=3, max=50,
            message = "products name should contain more than 3 and less than 20 characters.")
    private String name;
    @Size(min=10, max= 250)
    private String description;
    private double price;
    private double discount;
    private double discountedPrice;
    private int quantity;
    private String image;

    //relationship
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;
}
