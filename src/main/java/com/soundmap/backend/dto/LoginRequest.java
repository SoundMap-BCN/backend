package com.soundmap.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato valido")
    private String email;

    @NotBlank(message = "La password es obligatoria")
    @Size(min = 1, max = 100, message = "La password debe tener entre 1 y 100 caracteres")
    private String password;
}
