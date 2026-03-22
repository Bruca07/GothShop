package com.generation.GSbackend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ArtistDTO {

private int id;

    @NotNull(message = "Il nome dell'artista è obbligatorio")
    private String name;

    
}
