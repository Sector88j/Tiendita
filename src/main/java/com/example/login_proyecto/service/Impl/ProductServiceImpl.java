package com.example.login_proyecto.service.Impl;

import com.example.login_proyecto.entity.Product;
import com.example.login_proyecto.entity.dto.productoDto.ProductoCreate;
import com.example.login_proyecto.entity.dto.productoDto.ProductoMapper;
import com.example.login_proyecto.entity.dto.productoDto.ProductoUpdate;
import com.example.login_proyecto.entity.filtros.ProductFilter;
import com.example.login_proyecto.repository.ProductRepository;
import com.example.login_proyecto.service.ProductService;
import com.example.login_proyecto.specification.ProductsSpecification;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository repository;

    @Transactional(readOnly = true)
    @Override
    public Page<Product> findAll(Pageable pageable) {
        return  repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    @Override
    public Product save(ProductoCreate dto) {

        if(repository.existsBySku(dto.getSku())) {
            throw new IllegalArgumentException("El SKU ya existe");
        }
        if (dto.getSku() == null || dto.getSku().isEmpty()){
            dto.setSku(generarSku());
        }

        Product product = ProductoMapper.toEntity(dto);
        return repository.save(product);
    }

    @Override
    @Transactional
    public Optional<Product> update(Long id, @Valid ProductoUpdate update) {

        return repository.findById(id).map(productDb -> {

            if(update.getSku() != null &&
                    !update.getSku().equals(productDb.getSku()) &&
                    repository.existsBySku(update.getSku())) {

                throw new IllegalArgumentException("El SKU ya existe");
            }

            ProductoMapper.updateEntity(productDb, update);
            return repository.save(productDb);
        });
    }

    @Transactional
    @Override
    public Optional<Product> delete(Long id) {
        Optional<Product> productOptional = repository.findById(id);
        productOptional.ifPresent(productDb -> {
            repository.delete(productDb);
        });
        return productOptional;
    }

    @Override
    @Transactional
    public Optional<Product> patch(Long id, ProductoUpdate update) {
        return repository.findById(id)
                .map(productDb -> {

                    if(update.getSku() != null &&
                            !update.getSku().equals(productDb.getSku()) &&
                            repository.existsBySku(update.getSku())) {

                        throw new IllegalArgumentException("El SKU ya existe");
                    }

                    ProductoMapper.patchEntity(productDb, update);
                    return repository.save(productDb);
                });
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsBySku(String sku){
        return repository.existsBySku(sku);
    }

    public String generarSku() {

        Long total = repository.count();

        Long numero = total + 10001;

        return "A" + numero;
    }

    @Override
    public Page<Product> search(String name, Pageable pageable) {
        return repository.findByNameContainingIgnoreCase(name, pageable);
    }

    public Page<Product> filterProducts(ProductFilter filter, Pageable pageable) {
        return repository.findAll(ProductsSpecification.withFilters(filter), pageable);
    }
}
