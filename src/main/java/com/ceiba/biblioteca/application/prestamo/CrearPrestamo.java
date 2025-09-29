package com.ceiba.biblioteca.application.prestamo;

import com.ceiba.biblioteca.domain.dto.CrearPrestamoRequest;
import com.ceiba.biblioteca.domain.dto.PrestamoResponse;

public interface CrearPrestamo {

    public PrestamoResponse crearPrestamo(CrearPrestamoRequest request);

}
