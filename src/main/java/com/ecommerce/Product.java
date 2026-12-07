package com.ecommerce;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank
    public String name;

    @NotBlank
    public String category;

    @NotNull
    @DecimalMin("0.0")
    public BigDecimal price;

    @Min(0)
    public int quantity;
}
