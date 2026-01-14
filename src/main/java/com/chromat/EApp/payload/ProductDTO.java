package com.chromat.EApp.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    @NotBlank(message = "Product name cannot be blank.")
    @Size(min=3, max=50,
            message = "products name should contain more than 3 and less than 20 characters.")
    private String name;
    @Size(min=10, max= 250)
    private String description;
    private Double price;
    private Double discount;
    private Double discountedPrice;
    private int quantity;
    private String image;


}
