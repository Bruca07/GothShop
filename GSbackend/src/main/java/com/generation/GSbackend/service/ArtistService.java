package com.generation.GSbackend.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.generation.GSbackend.dto.ArtistDTO;
import com.generation.GSbackend.mapper.ArtistMapper;
import com.generation.GSbackend.repository.ArtistRepository;

@Service
public class ArtistService {


    @Autowired
    ArtistRepository ArtistRepo;

    @Autowired
    ArtistMapper mapper;

    public List<ArtistDTO> findAll() {
        return mapper.toDTO(ArtistRepo.findAll());
    }

    public ArtistDTO findById(int id) {
        return mapper.toDTO(ArtistRepo.findById(id).get());
    }

    public ArtistDTO save(ArtistDTO dto) {
        return mapper.toDTO(ArtistRepo.save(mapper.toEntity(dto)));
    }

    public ArtistDTO update(ArtistDTO dto) {
        return mapper.toDTO(ArtistRepo.save(mapper.toEntity(dto)));
    }

    public void delete(int id) {
        ArtistRepo.deleteById(id);
    }

    public List<ArtistDTO> findByName(String name){
        return mapper.toDTO(ArtistRepo.findByName(name));
    
    }




}
