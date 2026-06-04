package com.example.login_proyecto.entity;

import com.example.login_proyecto.validation.IsRequired;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @IsRequired
    @Column(unique = true)
    //@IsExistsDb
    private String sku;

    @IsRequired(message = "{IsRequired.product.name}")
    @Size(min = 3,  max = 20)
    private String name;

    @Min(value = 1, message = "{Min.product.price}")
    @NotNull(message = "{NotBlank.product.description}")
    private Double price;

    //@NotBlank(message = "{NotNull.product.price}")
    @IsRequired
    private String description;

    private String marca;

    public Product() {
    }

    public Product(String sku, String name, Double price, String description, String marca) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.description = description;
        this.marca = marca;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
