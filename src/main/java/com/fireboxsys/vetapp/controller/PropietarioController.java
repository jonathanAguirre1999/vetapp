package com.fireboxsys.vetapp.controller;

import com.fireboxsys.vetapp.dto.RequestPropietarioDTO;
import com.fireboxsys.vetapp.dto.ResponsePropietarioDTO;
import com.fireboxsys.vetapp.service.IPropietarioService;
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
@RequestMapping("/propietarios")
@Tag(name = "Propietarios", description = "Endpoints para gestionar propietarios")
public class PropietarioController {

    private final IPropietarioService propietarioService;

    @Autowired
    public PropietarioController(IPropietarioService propietarioService) {
        this.propietarioService = propietarioService;
    }

    @Operation(summary = "Listar todos los propietarios")
    @ApiResponse(responseCode = "200", description = "Lista de propietarios encontrados")
    @GetMapping("/listar")
    public ResponseEntity<List<ResponsePropietarioDTO>> listarPropietarios(){
        List<ResponsePropietarioDTO> propietarios = propietarioService.getAllPropietarios();
        return ResponseEntity.ok(propietarios);
    }

    @Operation(summary = "Buscar propietario por ID")
    @ApiResponse(responseCode = "200", description = "Propietario encontrado")
    @GetMapping("/buscar/{id}")
    public ResponseEntity<ResponsePropietarioDTO> buscarPropietarioPorId(@PathVariable Long id){
        ResponsePropietarioDTO propietario = propietarioService.getPropietarioById(id);
        return ResponseEntity.ok(propietario);
    }

    @Operation(summary = "Crear un nuevo propietario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Propietario creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error en la validacion de datos")
    })
    @PostMapping("/crear")
    public ResponseEntity<ResponsePropietarioDTO> crearPropietario(@Valid @RequestBody RequestPropietarioDTO nuevoPropietario){
        ResponsePropietarioDTO propietario = propietarioService.savePropietario(nuevoPropietario);
        return new ResponseEntity<>(propietario, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar un propietario existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Propietario actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Propietario no encontrado")
    })
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ResponsePropietarioDTO> actualizarPropietario(@PathVariable Long id,
                                                                        @Valid @RequestBody RequestPropietarioDTO propietarioActualizado){
        ResponsePropietarioDTO propietario = propietarioService.updatePropietario(id, propietarioActualizado);
        return ResponseEntity.ok(propietario);
    }

    @Operation(summary = "Eliminar un propietario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Propietario eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Propietario no encontrado")
    })
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPropietario(@PathVariable Long id){
        propietarioService.deletePropietario(id);
        return ResponseEntity.noContent().build();
    }
}
