package com.ceiba.biblioteca.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrearPrestamoRequest {
    private String isbn;
    private String identificacionUsuario;
    private Integer tipoUsuario;
}
