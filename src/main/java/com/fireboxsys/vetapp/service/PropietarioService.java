package com.fireboxsys.vetapp.service;

import com.fireboxsys.vetapp.dto.RequestPropietarioDTO;
import com.fireboxsys.vetapp.dto.ResponsePropietarioDTO;
import com.fireboxsys.vetapp.model.Mascota;
import com.fireboxsys.vetapp.model.Propietario;
import com.fireboxsys.vetapp.repository.IPropietarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PropietarioService implements IPropietarioService{

    private final IPropietarioRepository propietarioRepository;

    @Autowired
    public PropietarioService(IPropietarioRepository propietarioRepository) {
        this.propietarioRepository = propietarioRepository;
    }


    @Override
    public ResponsePropietarioDTO savePropietario(RequestPropietarioDTO nuevoPropietario) {
        Propietario propietario = new Propietario();
        propietario.setDni(nuevoPropietario.getDni());
        propietario.setNombre(nuevoPropietario.getNombre());
        propietario.setApellido(nuevoPropietario.getApellido());
        propietario.setCelular(nuevoPropietario.getCelular());
        propietarioRepository.save(propietario);
        return convertToResponseDTO(propietario);
    }

    @Override
    public ResponsePropietarioDTO getPropietarioById(Long id) {
        return convertToResponseDTO(findPropietarioEntity(id));
    }

    @Override
    public List<ResponsePropietarioDTO> getAllPropietarios() {
        List<Propietario> propietarios = propietarioRepository.findAll();
        return propietarios.stream().map(this::convertToResponseDTO).toList();
    }

    @Override
    public ResponsePropietarioDTO updatePropietario(Long id, RequestPropietarioDTO propietarioActualizado) {
        Propietario propietario = this.findPropietarioEntity(id);
        if (propietario != null) {
            propietario.setDni(propietarioActualizado.getDni());
            propietario.setNombre(propietarioActualizado.getNombre());
            propietario.setApellido(propietarioActualizado.getApellido());
            propietario.setCelular(propietarioActualizado.getCelular());
            propietarioRepository.save(propietario);
            return convertToResponseDTO(propietario);
        } else {
            log.warn("Error al actualizar: Propietario con ID {} no encontrado", id);
            throw new IllegalArgumentException("Propietario no encontrado");
        }
    }

    @Override
    public void deletePropietario(Long id) {
        Propietario propietario = this.findPropietarioEntity(id);
        if (propietario != null){
            propietarioRepository.delete(propietario);
        } else {
            log.warn("Error al eliminar: Propietario con ID {} no encontrado", id);
            throw new IllegalArgumentException("Propietario no encontrado");
        }

    }

    //-----------------------------------------------------------------------------------------------------------//
    private ResponsePropietarioDTO convertToResponseDTO(Propietario p){
        ResponsePropietarioDTO responsePropietarioDTO = new ResponsePropietarioDTO();
        responsePropietarioDTO.setId(p.getId());
        responsePropietarioDTO.setDni(p.getDni());
        responsePropietarioDTO.setNombre(p.getNombre());
        responsePropietarioDTO.setApellido(p.getApellido());
        responsePropietarioDTO.setCelular(p.getCelular());
        if (p.getListaMascotas() != null){
            responsePropietarioDTO.setListaMascotas(
                    p.getListaMascotas().stream().map(Mascota::getNombre).toList()
            );
        }
        return responsePropietarioDTO;
    }

    protected Propietario findPropietarioEntity(Long id){
        return propietarioRepository.findById(id).orElse(null);
    }
}
