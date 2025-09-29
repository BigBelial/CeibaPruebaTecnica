package com.ceiba.biblioteca.infraestructure.controller;

import com.ceiba.biblioteca.application.exceptions.ErrorResponseDto;
import com.ceiba.biblioteca.application.exceptions.TipoUsuarioNoPermitidoException;
import com.ceiba.biblioteca.application.exceptions.UsuarioYaTienePrestamoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ManejadorExcepciones {

    //Maneja la excepción cuando un usuario invitado ya tiene un préstamo
    @ExceptionHandler(UsuarioYaTienePrestamoException.class)
    public ResponseEntity<ErrorResponseDto> manejarUsuarioYaTienePrestamo(UsuarioYaTienePrestamoException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                "El usuario con identificación " + ex.getIdentificacionUsuario() +
                        " ya tiene un libro prestado por lo cual no se le puede realizar otro préstamo"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    //Maneja la excepción cuando el tipo de usuario no es permitido
    @ExceptionHandler(TipoUsuarioNoPermitidoException.class)
    public ResponseEntity<ErrorResponseDto> manejarTipoUsuarioNoPermitido(TipoUsuarioNoPermitidoException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto("Tipo de usuario no permitido en la biblioteca");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

}
