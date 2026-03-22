package com.generation.GSbackend.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generation.GSbackend.dto.ProductDTO;
import com.generation.GSbackend.service.ProductService;

import jakarta.validation.ConstraintViolationException;



@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/products")
public class ProductAPI {

    @Autowired
    ProductService productService;

    @GetMapping
    public List<ProductDTO> findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
   public ResponseEntity<Object> findById(@PathVariable int id) {
        ProductDTO dto = productService.findById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(404).body("Prodotto non trovato");
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody ProductDTO dto) {
        try {
            dto = productService.save(dto);
            return ResponseEntity.status(201).body(dto);
        } catch (ConstraintViolationException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        } 
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable int id, @RequestBody ProductDTO dto) {
        try {
            dto.setId((int) id);
            dto = productService.save(dto);
            return ResponseEntity.ok(dto);
        } catch (ConstraintViolationException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/recent")
    public List<ProductDTO> findRecent() {
        return productService.findTop10ByOrderByDateDesc();
    }

    @GetMapping("/stock")
    public List<ProductDTO> findInStock(boolean stockStatus) {
        return productService.findInStock(stockStatus);
    }


}
