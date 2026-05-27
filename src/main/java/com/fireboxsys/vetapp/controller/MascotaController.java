package com.fireboxsys.vetapp.controller;

import com.fireboxsys.vetapp.dto.RequestMascotaDTO;
import com.fireboxsys.vetapp.dto.ResponseMascotaDTO;
import com.fireboxsys.vetapp.service.IMascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
@Tag(name = "Mascotas", description = "Endpoints para gestionar mascotas")
public class MascotaController {

    private final IMascotaService mascotaService;

    @Autowired
    public MascotaController(IMascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @Operation(summary = "Listar todas las mascotas")
    @ApiResponse(responseCode = "200", description = "Mascotas encontradas")
    @GetMapping("/listar")
    public ResponseEntity<List<ResponseMascotaDTO>> listarMascotas(){
        List<ResponseMascotaDTO> mascotas = mascotaService.getAllMascotas();
        return ResponseEntity.ok(mascotas);
    }

    @Operation(summary = "Buscar mascota por ID")
    @ApiResponse(responseCode = "200", description = "Mascota encontrada")
    @GetMapping("/buscar/{id}")
    public ResponseEntity<ResponseMascotaDTO> buscarMascotaPorId(@PathVariable Long id){
        ResponseMascotaDTO mascota = mascotaService.getMascotaById(id);
        return ResponseEntity.ok(mascota);
    }

    @Operation(summary = "Filtrar mascotas por especie y raza")
    @ApiResponse(responseCode = "200", description = "Mascotas encontradas")
    @GetMapping("/filtrar")
    public ResponseEntity<List<ResponseMascotaDTO>> filtrarMascotasPorEspecieYRaza(@RequestParam String especie, @RequestParam String raza){
        List<ResponseMascotaDTO> mascotas = mascotaService.getMascotasByEspecieAndRaza(especie, raza);
        return ResponseEntity.ok(mascotas);
    }

    @Operation(summary = "Crear una nueva mascota")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Mascota creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error en la validacion de datos")
    })
    @PostMapping("/crear")
    public ResponseEntity<ResponseMascotaDTO> crearMascota(@Valid @RequestBody RequestMascotaDTO nuevaMascota){
        ResponseMascotaDTO mascota = mascotaService.saveMascota(nuevaMascota);
        return new ResponseEntity<>(mascota, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar una mascota existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description ="Mascota actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada")
    })
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ResponseMascotaDTO> actualizarMascota(@PathVariable Long id,
                                                                @Valid @RequestBody RequestMascotaDTO mascotaActualizada){
        ResponseMascotaDTO mascota = mascotaService.updateMascota(id, mascotaActualizada);
        return ResponseEntity.ok(mascota);
    }

    @Operation(summary = "Eliminar una mascota existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Mascota eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada")
    })
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarMascota(@PathVariable Long id){
        mascotaService.deleteMascota(id);
        return ResponseEntity.noContent().build();
    }


}
