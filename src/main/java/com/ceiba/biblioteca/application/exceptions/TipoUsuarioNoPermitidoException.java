package com.ceiba.biblioteca.application.exceptions;

public class TipoUsuarioNoPermitidoException extends RuntimeException{

    public TipoUsuarioNoPermitidoException() {
        super("Tipo de usuario no permitido en la biblioteca");
    }

}
