package com.generation.GSbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminDTO {

private int id;

    @NotBlank(message = "L'username è obbligatorio")
    private String username;

     @NotBlank(message = "La password è obbligatoria")
    private String password;  
}


