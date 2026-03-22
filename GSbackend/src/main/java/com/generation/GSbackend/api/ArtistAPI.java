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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.generation.GSbackend.dto.ArtistDTO;
import com.generation.GSbackend.service.ArtistService;

import jakarta.validation.ConstraintViolationException;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/artists")
public class ArtistAPI {


    @Autowired
    ArtistService artistService;

    @GetMapping
    public List<ArtistDTO> findAll() {
        return artistService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable int id) {
        ArtistDTO dto = artistService.findById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(404).body("Artista non trovato");
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody ArtistDTO dto) {
        try {
            dto = artistService.save(dto);
            return ResponseEntity.status(201).body(dto);
        } catch (ConstraintViolationException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Errore nel salvataggio dell'artista");
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable int id, @RequestBody ArtistDTO dto) {
        try {
            dto.setId((int) id);
            dto = artistService.update(dto);
            return ResponseEntity.ok(dto);
        } catch (ConstraintViolationException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Errore durante l'aggiornamento");
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        artistService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<ArtistDTO> findByName( @RequestParam String name) {
        return artistService.findByName(name);
    }


}
