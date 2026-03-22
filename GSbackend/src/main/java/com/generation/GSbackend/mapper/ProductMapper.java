package com.generation.GSbackend.mapper;

import java.util.List;

import org.mapstruct.Mapper;


import com.generation.GSbackend.dto.ProductDTO;
import com.generation.GSbackend.model.Product;


@Mapper(componentModel = "spring", uses = { ArtistMapper.class })
public interface ProductMapper {

    
    ProductDTO toDTO(Product product);
    List<ProductDTO> toDTOS(List<Product> products);

 
    Product toEntity(ProductDTO productDTO);
    List<Product> toEntities(List<ProductDTO> productDTOs);
}
