package com.generation.GSbackend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentDTO {

    private int id;

    @NotNull(message = "La descrizione  è obbligatoria")
    private String description;

    @NotNull(message = "L'autore' è obbligatoria")
    private String author;

     @NotNull(message = "La valutazione è obbligatoria")
    private int score;

    @NotNull(message = "Il prodotto è obbligatorio")
    private ProductDTO product;

     @NotNull(message = "La data è obbligatoria")
    private String date;



}
