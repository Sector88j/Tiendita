package com.example.login_proyecto.service;

import com.example.login_proyecto.entity.Product;
import com.example.login_proyecto.entity.dto.productoDto.ProductoCreate;
import com.example.login_proyecto.entity.dto.productoDto.ProductoUpdate;
import com.example.login_proyecto.entity.filtros.ProductFilter;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;


public interface ProductService {
    Page<Product> findAll(Pageable pageable);

    Optional<Product> findById(Long id);

    Product save(ProductoCreate dto /*Product product*/);

    Optional<Product> delete(Long id);

    Optional<Product> update(Long id,  @Valid ProductoUpdate update);

    boolean existsBySku(String sku);

    Optional<Product> patch(Long id, ProductoUpdate update);

    Page<Product> search(String name, Pageable pageable);

    Page<Product> filterProducts(ProductFilter filter, Pageable pageable);
}
