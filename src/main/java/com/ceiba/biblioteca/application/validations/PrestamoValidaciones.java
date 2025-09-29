package com.ceiba.biblioteca.application.validations;

import org.springframework.stereotype.Component;


@Component
public class PrestamoValidaciones {

    private final ValidadorTipoUsuario validadorTipoUsuario;
    private final VerificadorPrestamoExistente verificadorPrestamoExistente;

    public PrestamoValidaciones(ValidadorTipoUsuario validadorTipoUsuario,
                                VerificadorPrestamoExistente verificadorPrestamoExistente) {
        this.validadorTipoUsuario = validadorTipoUsuario;
        this.verificadorPrestamoExistente = verificadorPrestamoExistente;
    }

    //Ejecuta todas las validaciones necesarias para crear un préstamo
    public void validarCreacionPrestamo(String identificacionUsuario, Integer tipoUsuario) {
        validadorTipoUsuario.validar(tipoUsuario);
        verificadorPrestamoExistente.verificar(identificacionUsuario, tipoUsuario);
    }
}
