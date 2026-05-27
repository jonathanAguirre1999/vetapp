package com.fireboxsys.vetapp.service;

import com.fireboxsys.vetapp.dto.RequestPropietarioDTO;
import com.fireboxsys.vetapp.dto.ResponsePropietarioDTO;

import java.util.List;

public interface IPropietarioService {

    //create
    ResponsePropietarioDTO savePropietario(RequestPropietarioDTO requestPropietarioDTO);

    //read
    ResponsePropietarioDTO getPropietarioById(Long id);
    List<ResponsePropietarioDTO> getAllPropietarios();

    //update
    ResponsePropietarioDTO updatePropietario(Long id, RequestPropietarioDTO requestPropietarioDTO);

    //delete
    void deletePropietario(Long id);

}
