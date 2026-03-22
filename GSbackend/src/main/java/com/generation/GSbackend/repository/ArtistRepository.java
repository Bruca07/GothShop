package com.generation.GSbackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.GSbackend.model.Artist;

public interface ArtistRepository extends JpaRepository<Artist, Integer>{

    public List<Artist> findByName(String name);

}
