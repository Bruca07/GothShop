package com.generation.GSbackend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Entity
@Data
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "La descrizione  è obbligatoria")
    private String description;

    @NotNull(message = "L'autore' è obbligatoria")
    private String author;


    @NotNull(message = "Il prodotto è obbligatorio")
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @NotNull(message = "La valutazione è obbligatoria")
    private int score;

    @NotNull(message = "La data è obbligatoria")
    private String date;







}
