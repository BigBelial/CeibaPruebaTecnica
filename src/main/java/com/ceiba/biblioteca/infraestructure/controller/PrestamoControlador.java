package com.ceiba.biblioteca.infraestructure.controller;

import com.ceiba.biblioteca.application.prestamo.CrearPrestamo;
import com.ceiba.biblioteca.application.prestamo.ObtenerPrestamo;
import com.ceiba.biblioteca.domain.dto.CrearPrestamoRequest;
import com.ceiba.biblioteca.domain.dto.PrestamoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prestamo")
public class PrestamoControlador {

    private final CrearPrestamo crearPrestamo;
    private final ObtenerPrestamo obtenerPrestamo;

    public PrestamoControlador(CrearPrestamo crearPrestamo, ObtenerPrestamo obtenerPrestamo) {
        this.crearPrestamo = crearPrestamo;
        this.obtenerPrestamo = obtenerPrestamo;
    }

    //Endpoint POST /prestamo - Crear un nuevo préstamo
    @PostMapping
    public ResponseEntity<PrestamoResponse> crearPrestamo(@RequestBody CrearPrestamoRequest request) {
        PrestamoResponse response = crearPrestamo.crearPrestamo(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //Endpoint GET /prestamo/{id} - Consultar un préstamo por ID
    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponse> obtenerPrestamo(@PathVariable Long id) {
        PrestamoResponse response = obtenerPrestamo.obtenerPrestamo(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
