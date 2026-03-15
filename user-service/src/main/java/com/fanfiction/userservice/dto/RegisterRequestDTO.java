package com.fanfiction.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDTO {

    @NotBlank(message = "Username es requerido")
    @Size(min = 3, max = 20)
    private String username;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email es requerido")
    private String email;

    @NotBlank(message = "Password es requerido")
    @Size(min = 6, message = "Mínimo 6 caracteres")
    private String password;
}