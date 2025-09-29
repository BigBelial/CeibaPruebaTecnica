package com.ceiba.biblioteca.application.exceptions;

public class UsuarioYaTienePrestamoException extends RuntimeException {

    private final String identificacionUsuario;

    public UsuarioYaTienePrestamoException(String identificacionUsuario) {
        super("El usuario con identificación " + identificacionUsuario +
                " ya tiene un libro prestado por lo cual no se le puede realizar otro préstamo");
        this.identificacionUsuario = identificacionUsuario;
    }

    public String getIdentificacionUsuario() {
        return identificacionUsuario;
    }

}
