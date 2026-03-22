package com.generation.GSbackend.dto;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductDTO {

private int id;

    @NotNull(message = "Il nome non può essere nullo")
    private String name;

    @NotNull(message = "L'URL dell'immagine è obbligatorio")
    private String img;

    @NotNull(message = "La data è obbligatoria")
    private LocalDate date; 

    @NotNull(message = "Il costo è obbligatorio")
    private String cost; 

    @NotNull
    private boolean inStock;

    @NotNull(message = "L'artista deve essere specificato")
    private ArtistDTO artist;

     @NotNull
    @Column(nullable = false)
    private boolean available = true;

     @NotNull(message = "Il materiale del prodotto è obbligatorio")
    private String material;

    @NotNull(message = "La taglia del prodotto è obbligatoria")
    private String size;
}
