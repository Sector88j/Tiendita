package com.example.login_proyecto.entity.dto.productoDto;

public class ProductResponse {

    private Long id;
    private String name;
    private Double price;
    private String description;
    private String marca;

    private String sku;

    public ProductResponse() {
    }

    public ProductResponse(Long id, String name, Double price, String description, String marca, String sku) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.marca = marca;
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
}
