package com.ceiba.biblioteca.application.prestamo;

import com.ceiba.biblioteca.domain.dto.PrestamoResponse;

public interface ObtenerPrestamo {
    public PrestamoResponse obtenerPrestamo(Long id);
}
