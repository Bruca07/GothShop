package com.generation.GSbackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.GSbackend.dto.CommentDTO;
import com.generation.GSbackend.mapper.CommentMapper;
import com.generation.GSbackend.repository.CommentRepository;

@Service
public class CommentService {

    @Autowired
    CommentRepository commentRepo;

    @Autowired
    CommentMapper mapper;

    public List<CommentDTO> findAll() {
        return mapper.toDTOS(commentRepo.findAll());
    }

    public CommentDTO findById(int id) {
        return mapper.toDTO(commentRepo.findById(id).get());
    }

    public CommentDTO save(CommentDTO dto) {
        return mapper.toDTO(commentRepo.save(mapper.toEntity(dto)));
    }

    public CommentDTO update(CommentDTO dto) {
        return mapper.toDTO(commentRepo.save(mapper.toEntity(dto)));
    }

    public void delete(int id) {
        commentRepo.deleteById(id);
    }
    public List<CommentDTO> findByScore(int score){
        return mapper.toDTOS(commentRepo.findByScore(score));
    
    }
    public List<CommentDTO> findRecent(){
        return mapper.toDTOS(commentRepo.findAllByOrderByDateDesc());
    
    }
    public List<CommentDTO> findByProduct(int productId){
        return mapper.toDTOS(commentRepo.findByProductId(productId));
    
    }







}
