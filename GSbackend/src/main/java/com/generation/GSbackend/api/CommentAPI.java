package com.generation.GSbackend.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generation.GSbackend.dto.CommentDTO;
import com.generation.GSbackend.service.CommentService;

import jakarta.validation.ConstraintViolationException;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/comments")
public class CommentAPI {

    @Autowired
    private CommentService commentService;

    @GetMapping
    public List<CommentDTO> findAll() {
        return commentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable int id) {
        CommentDTO dto = commentService.findById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(404).body("Commento non trovato");
    }
        @GetMapping("/product/{productId}")
        public List<CommentDTO> findByProduct(@PathVariable int productId) {
        return commentService.findByProduct(productId);
}

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody com.generation.GSbackend.dto.CommentDTO dto) {
        try {
            dto = commentService.save(dto);
            return ResponseEntity.status(201).body(dto);
        } catch (ConstraintViolationException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recent")
    public List<CommentDTO> findRecent() {
        return commentService.findRecent();
    }

    @GetMapping("/score/{score}")
    public List<CommentDTO> findByScore(@PathVariable int score) {
        return commentService.findByScore(score);
    }

}
