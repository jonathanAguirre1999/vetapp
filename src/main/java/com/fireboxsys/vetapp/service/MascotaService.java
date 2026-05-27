package com.fireboxsys.vetapp.service;

import com.fireboxsys.vetapp.dto.RequestMascotaDTO;
import com.fireboxsys.vetapp.dto.ResponseMascotaDTO;
import com.fireboxsys.vetapp.model.Mascota;
import com.fireboxsys.vetapp.model.Propietario;
import com.fireboxsys.vetapp.repository.IMascotaRepository;
import com.fireboxsys.vetapp.repository.IPropietarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class MascotaService implements IMascotaService{

    private final IMascotaRepository mascotaRepository;
    private final IPropietarioRepository propietarioRepository;

    @Autowired
    public MascotaService(IMascotaRepository mascotaRepository, IPropietarioRepository propietarioRepository) {
        this.mascotaRepository = mascotaRepository;
        this.propietarioRepository = propietarioRepository;
    }


    @Override
    public ResponseMascotaDTO saveMascota(RequestMascotaDTO nuevaMascota) {
        Propietario p = propietarioRepository.findById(nuevaMascota.getIdPropietario()).orElse(null);
        if (p != null) {
            Mascota mascota = new Mascota();
            this.mapearDatosBase(nuevaMascota, mascota);
            mascota.setPropietario(p);
            mascotaRepository.save(mascota);
            return convertToResponseDTO(mascota);
        } else {
            log.warn("Error al guardar: Propietario con ID {} no encontrado", nuevaMascota.getIdPropietario());
            throw new IllegalArgumentException("Propietario no encontrado");
        }
    }

    @Override
    public ResponseMascotaDTO getMascotaById(Long id) {
        return convertToResponseDTO(findMascotaEntity(id));
    }

    @Override
    public List<ResponseMascotaDTO> getAllMascotas() {
        List<Mascota> mascotas = mascotaRepository.findAll();
        return mascotas.stream().map(this::convertToResponseDTO).toList();
    }

    @Override
    public List<ResponseMascotaDTO> getMascotasByEspecieAndRaza(String especie, String raza) {
        List<Mascota> mascotas = mascotaRepository.findByEspecieAndRazaAllIgnoreCase(especie, raza);
        return mascotas.stream().map(this::convertToResponseDTO).toList();
    }

    @Override
    public ResponseMascotaDTO updateMascota(Long id, RequestMascotaDTO mascotaActualizada) {
        Propietario p = propietarioRepository.findById(mascotaActualizada.getIdPropietario()).orElse(null);
        if (p != null) {
            Mascota mascota = this.findMascotaEntity(id);
            if (mascota != null){
                this.mapearDatosBase(mascotaActualizada, mascota);
                mascota.setPropietario(p);
                mascotaRepository.save(mascota);
                return convertToResponseDTO(mascota);
            } else {
                log.warn("Error al actualizar: Mascota con ID {} no encontrada", id);
                throw new IllegalArgumentException("Mascota no encontrada");
            }
        } else {
            log.warn("Error al actualizar: Propietario con ID {} no encontrado", mascotaActualizada.getIdPropietario());
            throw new IllegalArgumentException("Propietario no encontrado");
        }
    }

    @Override
    public void deleteMascota(Long id) {
        Mascota mascota = this.findMascotaEntity(id);
        if (mascota != null){
            mascotaRepository.delete(mascota);
        } else {
            log.warn("Error al eliminar: Mascota con ID {} no encontrada", id);
            throw new IllegalArgumentException("Mascota no encontrada");
        }
    }

    //--------------------------------------------------------------------------------------------------------------//
    private ResponseMascotaDTO convertToResponseDTO(Mascota mascota){
        ResponseMascotaDTO mascotaDTO = new ResponseMascotaDTO();
        mascotaDTO.setId(mascota.getId());
        mascotaDTO.setNombre(mascota.getNombre());
        mascotaDTO.setEspecie(mascota.getEspecie());
        mascotaDTO.setRaza(mascota.getRaza());
        mascotaDTO.setColor(mascota.getColor());
        mascotaDTO.setIdPropietario(mascota.getPropietario().getId());
        mascotaDTO.setNombrePropietario(mascota.getPropietario().getNombre() + " " + mascota.getPropietario().getApellido());
        return mascotaDTO;
    }

    private Mascota findMascotaEntity(Long id){
        return mascotaRepository.findById(id).orElse(null);
    }

    private void mapearDatosBase(RequestMascotaDTO mascotaDTO, Mascota m){
        m.setNombre(mascotaDTO.getNombre());
        m.setEspecie(mascotaDTO.getEspecie());
        m.setRaza(mascotaDTO.getRaza());
        m.setColor(mascotaDTO.getColor());
    }
}
