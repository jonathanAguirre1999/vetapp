package com.fireboxsys.vetapp.dto;

import lombok.Data;

@Data
public class ResponseMascotaDTO {

    private Long id;
    private String nombre;
    private String especie;
    private String raza;
    private String color;
    private Long idPropietario;
    private String nombrePropietario;

}
