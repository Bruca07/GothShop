package com.generation.GSbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

 @NotBlank(message = "L'username è obbligatorio")
 @Column(unique = true, nullable = false) // cosi non ho due Adimn con lo stesso nome.
    private String username;

    @NotBlank(message = "La password è obbligatoria")
    private String password;


}
