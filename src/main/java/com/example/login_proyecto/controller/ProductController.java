package com.example.login_proyecto.controller;

import com.example.login_proyecto.entity.Product;
import com.example.login_proyecto.entity.dto.productoDto.ProductResponse;
import com.example.login_proyecto.entity.dto.productoDto.ProductoCreate;
import com.example.login_proyecto.entity.dto.productoDto.ProductoMapper;
import com.example.login_proyecto.entity.dto.productoDto.ProductoUpdate;
import com.example.login_proyecto.entity.filtros.ProductFilter;
import com.example.login_proyecto.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

//@CrossOrigin(origins = "http://localhost:5173", originPatterns = "*")
@RestController
@RequestMapping("/auth/productos")
public class ProductController {

    @Autowired
    private ProductService service;

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);//facil para errores
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLEADO', 'GERENTE')")
    @GetMapping
    public Page<ProductResponse> list(Pageable pageable) {

        Page<Product> productos = service.findAll(pageable);

        return productos.map(ProductoMapper::toDto);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLEADO', 'GERENTE')")
    @GetMapping("/{id}")
    public ResponseEntity<?> view(@Valid @PathVariable Long id){
        return service.findById(id)
                .map(p -> ResponseEntity.ok(ProductoMapper.toDto(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping                          //lo que hace requestBody es convertir json a producto
    public ResponseEntity<?> create(@Valid @RequestBody ProductoCreate dto, BindingResult result/*el bindig para errores*/){
        Product saved = service.save(dto);
        //conecta el dto con la entity
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductoMapper.toDto(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")//cuando es put y id es porque vamos a actualizar
    public ResponseEntity<?> update(@Valid @RequestBody ProductoUpdate update, BindingResult result, @PathVariable Long id){
        return service.update(id, update)
                .map(p -> ResponseEntity.ok(ProductoMapper.toDto(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id){
        Optional<Product> productOptional = service.delete(id);
        if(productOptional.isPresent()){
            return ResponseEntity.ok(productOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> patch(@PathVariable Long id, @RequestBody ProductoUpdate dto){
        return service.patch(id, dto)
                .map(p -> ResponseEntity.ok(ProductoMapper.toDto(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLEADO', 'GERENTE')")
    public Page<ProductResponse> search(
            @RequestParam String name,
            Pageable pageable){

        Page<Product> productos = service.search(name, pageable);

        return productos.map(ProductoMapper::toDto);
    }

    @GetMapping("/filter")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLEADO', 'GERENTE')")
    public Page<ProductResponse> filterProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String category,
            Pageable pageable
    ) {

        ProductFilter filter = new ProductFilter();
        filter.setSearch(search);
        filter.setMinPrice(minPrice);
        filter.setMaxPrice(maxPrice);
        filter.setCategory(category);

        Page<Product> productos = service.filterProducts(filter, pageable);

        return productos.map(ProductoMapper::toDto);
    }
}