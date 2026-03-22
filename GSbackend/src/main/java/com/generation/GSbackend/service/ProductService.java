package com.generation.GSbackend.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.generation.GSbackend.dto.ProductDTO;
import com.generation.GSbackend.mapper.ProductMapper;
import com.generation.GSbackend.model.Product;
import com.generation.GSbackend.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository ProductRepo;

    @Autowired
    ProductMapper mapper;

  public List<ProductDTO> findAll() {
    List<Product> entities = ProductRepo.findAll(); // Prende i dati dal DB
    return mapper.toDTOS(entities); // Li trasforma in DTO
}
    public ProductDTO findById(int id) {
        return mapper.toDTO(ProductRepo.findById(id).get());
    }

    public ProductDTO save(ProductDTO dto) {
        return mapper.toDTO(ProductRepo.save(mapper.toEntity(dto)));
    }

    public ProductDTO update(ProductDTO dto) {
        return mapper.toDTO(ProductRepo.save(mapper.toEntity(dto)));
    }

    public void delete(int id) {
        ProductRepo.deleteById(id);
    }

    public List<ProductDTO> findTop10ByOrderByDateDesc(){
        return mapper.toDTOS(ProductRepo.findTop10ByOrderByDateDesc());
    
    }

    public List<ProductDTO> findInStock(boolean stockStatus){
        return mapper.toDTOS(ProductRepo.findByInStock(stockStatus));
    
    }

}