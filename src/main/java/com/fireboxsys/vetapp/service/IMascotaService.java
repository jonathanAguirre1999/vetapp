package com.fireboxsys.vetapp.service;

import com.fireboxsys.vetapp.dto.RequestMascotaDTO;
import com.fireboxsys.vetapp.dto.ResponseMascotaDTO;

import java.util.List;

public interface IMascotaService {

    //create
    ResponseMascotaDTO saveMascota(RequestMascotaDTO requestMascotaDTO);

    //read
    ResponseMascotaDTO getMascotaById(Long id);
    List<ResponseMascotaDTO> getAllMascotas();
    List<ResponseMascotaDTO> getMascotasByEspecieAndRaza(String especie, String raza);

    //update
    ResponseMascotaDTO updateMascota(Long id, RequestMascotaDTO requestMascotaDTO);

    //delete
    void deleteMascota(Long id);

}
