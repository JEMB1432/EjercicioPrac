package com.example.demo.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDTO {
    @NotBlank(message = "Debe de Ingresar un nombre")
    @Size(min = 3, max = 200, message = "El nombre debe de tener entre 3 y 200 caracteres")
    private String name;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Ingrese un email valido")
    private String email;

    public UserDTO() {
    }

    public UserDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
