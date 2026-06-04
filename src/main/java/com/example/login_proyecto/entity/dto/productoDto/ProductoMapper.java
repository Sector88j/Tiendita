package com.example.login_proyecto.entity.dto.productoDto;

import com.example.login_proyecto.entity.Product;

public class ProductoMapper {
    public static ProductResponse toDto(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getPrice(),
                p.getDescription(),
                p.getMarca(),
                p.getSku()
        );
    }

    public static Product toEntity(ProductoCreate dto) {
        Product p = new Product();
        p.setSku(dto.getSku());
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setDescription(dto.getDescription());
        p.setMarca(dto.getMarca());
        return p;
    }

    public static void updateEntity(Product p, ProductoUpdate dto){
        p.setName(dto.getName());
        p.setSku(dto.getSku());
        p.setPrice(dto.getPrice());
        p.setDescription(dto.getDescription());
        p.setMarca(dto.getMarca());
    }

    public static void patchEntity(Product product, ProductoUpdate dto) {

        if (dto.getName() != null) {
            product.setName(dto.getName());
        }

        if (dto.getPrice() != null) {
            product.setPrice(dto.getPrice());
        }

        if (dto.getDescription() != null) {
            product.setDescription(dto.getDescription());
        }

        if (dto.getMarca() != null) {
            product.setMarca(dto.getMarca());
        }
    }

}
