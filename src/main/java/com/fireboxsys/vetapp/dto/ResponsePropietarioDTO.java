package com.fireboxsys.vetapp.dto;

import lombok.Data;

import java.util.List;

@Data
public class ResponsePropietarioDTO {

    private Long id;
    private String dni;
    private String nombre;
    private String apellido;
    private String celular;
    private List<String> listaMascotas;


}
