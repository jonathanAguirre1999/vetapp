package com.fireboxsys.vetapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestMascotaDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 1, max = 30, message = "El nombre debe contener entre 1 y 30 caracteres")
    private String nombre;

    @NotBlank(message = "La especie es obligatoria")
    @Size(min = 1, max = 30, message = "La especie debe contener entre 1 y 30 caracteres")
    private String especie;

    @NotBlank(message = "La raza es obligatoria")
    @Size(min = 1, max = 30, message = "La raza debe contener entre 1 y 30 caracteres")
    private String raza;

    @NotBlank(message = "El color es obligatorio")
    @Size(min = 1, max = 30, message = "El color debe contener entre 1 y 30 caracteres")
    private String color;

    @NotNull(message = "El ID del propietario es obligatorio")
    private Long idPropietario;

}
