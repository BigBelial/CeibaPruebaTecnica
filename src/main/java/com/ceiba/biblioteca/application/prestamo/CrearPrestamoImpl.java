package com.ceiba.biblioteca.application.prestamo;

import com.ceiba.biblioteca.application.validations.CalculadorFechaMaximaDevolucion;
import com.ceiba.biblioteca.application.validations.PrestamoValidaciones;
import com.ceiba.biblioteca.domain.Prestamo;
import com.ceiba.biblioteca.domain.dto.CrearPrestamoRequest;
import com.ceiba.biblioteca.domain.dto.PrestamoResponse;
import com.ceiba.biblioteca.infraestructure.repository.PrestamoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class CrearPrestamoImpl implements CrearPrestamo {

    private final PrestamoRepository prestamoRepository;
    private final PrestamoValidaciones prestamoValidaciones;
    private final CalculadorFechaMaximaDevolucion calculadorFecha;  // ← Nueva dependencia

    public CrearPrestamoImpl(PrestamoRepository prestamoRepository,
                                         PrestamoValidaciones prestamoValidaciones,
                                         CalculadorFechaMaximaDevolucion calculadorFecha) {
        this.prestamoRepository = prestamoRepository;
        this.prestamoValidaciones = prestamoValidaciones;
        this.calculadorFecha = calculadorFecha;
    }

    @Override
    public PrestamoResponse crearPrestamo(CrearPrestamoRequest request) {
        // Realizar validaciones
        prestamoValidaciones.validarCreacionPrestamo(
                request.getIdentificacionUsuario(),
                request.getTipoUsuario()
        );

        // Calcular fecha máxima usando el calculador específico
        LocalDate fechaMaxima = calculadorFecha.calcular(request.getTipoUsuario());

        // Crear y guardar el préstamo
        Prestamo prestamo = Prestamo.builder()
                .isbn(request.getIsbn())
                .identificacionUsuario(request.getIdentificacionUsuario())
                .tipoUsuario(request.getTipoUsuario())
                .fechaMaximaDevolucion(fechaMaxima)
                .build();

        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);

        // Convertir a DTO de respuesta
        return PrestamoResponse.builder()
                .id(prestamoGuardado.getId())
                .isbn(prestamoGuardado.getIsbn())
                .identificacionUsuario(prestamoGuardado.getIdentificacionUsuario())
                .tipoUsuario(prestamoGuardado.getTipoUsuario())
                .fechaMaximaDevolucion(prestamoGuardado.getFechaMaximaDevolucion())
                .build();
    }

}

