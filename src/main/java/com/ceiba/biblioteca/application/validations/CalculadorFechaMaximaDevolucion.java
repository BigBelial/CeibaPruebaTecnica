package com.ceiba.biblioteca.application.validations;

import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class CalculadorFechaMaximaDevolucion {

    private static final int DIAS_PRESTAMO_AFILIADO = 10;
    private static final int DIAS_PRESTAMO_EMPLEADO = 8;
    private static final int DIAS_PRESTAMO_INVITADO = 7;

    //Calcula la fecha máxima de devolución según el tipo de usuario
    public LocalDate calcular(Integer tipoUsuario) {
        LocalDate fechaActual = LocalDate.now();
        int diasAPrestamo = obtenerDiasPorTipoUsuario(tipoUsuario);
        return calcularFechaSinFinesDeSemana(fechaActual, diasAPrestamo);
    }

    //Obtiene la cantidad de días de préstamo según el tipo de usuario
    private int obtenerDiasPorTipoUsuario(Integer tipoUsuario) {
        switch (tipoUsuario) {
            case 1: // Usuario afiliado
                return DIAS_PRESTAMO_AFILIADO;
            case 2: // Usuario empleado
                return DIAS_PRESTAMO_EMPLEADO;
            case 3: // Usuario invitado
                return DIAS_PRESTAMO_INVITADO;
            default:
                throw new IllegalArgumentException("Tipo de usuario no válido");
        }
    }

    //Calcula una fecha agregando días hábiles (sin contar sábados y domingos)
    private LocalDate calcularFechaSinFinesDeSemana(LocalDate fechaInicial, int diasHabiles) {
        LocalDate fechaCalculada = fechaInicial;
        int diasAgregados = 0;

        while (diasAgregados < diasHabiles) {
            fechaCalculada = fechaCalculada.plusDays(1);

            // Si no es sábado (6) ni domingo (7), contar el día
            if (fechaCalculada.getDayOfWeek().getValue() < 6) {
                diasAgregados++;
            }
        }

        return fechaCalculada;
    }
}
