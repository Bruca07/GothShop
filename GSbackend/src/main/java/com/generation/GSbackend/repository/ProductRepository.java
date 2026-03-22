package com.generation.GSbackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.GSbackend.model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer> {

    public List<Product> findTop10ByOrderByDateDesc();

    public List<Product> findByInStock(boolean stockStatus);

    
}
