package com.ceiba.biblioteca.application.prestamo;

import com.ceiba.biblioteca.domain.Prestamo;
import com.ceiba.biblioteca.domain.dto.PrestamoResponse;
import com.ceiba.biblioteca.infraestructure.repository.PrestamoRepository;
import org.springframework.stereotype.Service;

@Service
public class ObtenerPrestamoImpl implements ObtenerPrestamo {

    private final PrestamoRepository prestamoRepository;

    public ObtenerPrestamoImpl(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    @Override
    public PrestamoResponse obtenerPrestamo(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        return PrestamoResponse.builder()
                .id(prestamo.getId())
                .isbn(prestamo.getIsbn())
                .identificacionUsuario(prestamo.getIdentificacionUsuario())
                .tipoUsuario(prestamo.getTipoUsuario())
                .fechaMaximaDevolucion(prestamo.getFechaMaximaDevolucion())
                .build();
    }

}
