package com.generation.GSbackend.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "Il nome non può essere nullo")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "L'URL dell'immagine è obbligatorio")
    @Column(nullable = false)
    private String img;

    @NotNull(message = "La data è obbligatoria")
    @Column(nullable = false)
    private LocalDate date; 

    @NotNull(message = "Il costo è obbligatorio")
    @Column(nullable = false)
    private String cost; 
    @NotNull
    @Column(nullable = false)
    private boolean inStock;

    @NotNull(message = "L'artista deve essere specificato")
    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

     @NotNull
    @Column(nullable = false)
    private boolean available = true;

    @NotNull(message = "Il materiale del prodotto è obbligatorio")
    private String material;

    @NotNull(message = "La taglia del prodotto è obbligatoria")
    private String size;



    
   

}
