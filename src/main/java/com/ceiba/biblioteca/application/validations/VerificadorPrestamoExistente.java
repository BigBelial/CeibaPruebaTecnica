package com.ceiba.biblioteca.application.validations;

import com.ceiba.biblioteca.application.exceptions.UsuarioYaTienePrestamoException;
import com.ceiba.biblioteca.domain.Prestamo;
import com.ceiba.biblioteca.infraestructure.repository.PrestamoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VerificadorPrestamoExistente {

    private static final Integer TIPO_USUARIO_INVITADO = 3;

    private final PrestamoRepository prestamoRepository;

    public VerificadorPrestamoExistente(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    //Verifica que un usuario invitado no tenga ya un préstamo activo
    public void verificar(String identificacionUsuario, Integer tipoUsuario) {
        if (TIPO_USUARIO_INVITADO.equals(tipoUsuario)) {
            List<Prestamo> prestamosExistentes = prestamoRepository
                    .findByIdentificacionUsuario(identificacionUsuario);

            if (!prestamosExistentes.isEmpty()) {
                throw new UsuarioYaTienePrestamoException(identificacionUsuario);
            }
        }
    }

}
