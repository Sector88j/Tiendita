package com.example.login_proyecto.entity.dto.productoDto;

public class ProductoCreate {

    private String name;
    private String sku;
    private Double price;
    private String description;
    private String marca;

    public ProductoCreate() {
    }

    public ProductoCreate(String name, Double price, String description, String marca, String sku) {
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.description = description;
        this.marca = marca;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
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
