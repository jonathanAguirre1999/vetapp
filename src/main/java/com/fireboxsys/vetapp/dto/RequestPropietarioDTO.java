package com.fireboxsys.vetapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestPropietarioDTO {

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 1, max = 10, message = "El DNI debe contener entre 1 y 10 caracteres")
    private String dni;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 1, max = 30, message = "El nombre debe contener entre 1 y 30 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 1, max = 30, message = "El apellido debe contener entre 1 y 30 caracteres")
    private String apellido;

    @NotBlank(message = "El celular es obligatorio")
    @Size(min = 1, max = 10, message = "El celular debe contener entre 1 y 10 caracteres")
    private String celular;

}
