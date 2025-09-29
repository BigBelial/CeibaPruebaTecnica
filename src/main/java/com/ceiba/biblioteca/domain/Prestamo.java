package com.ceiba.biblioteca.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "prestamos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class    Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 10, nullable = false)
    private String isbn;

    @Column(name = "identificacion_usuario", length = 10, nullable = false)
    private String identificacionUsuario;

    @Column(name = "tipo_usuario", nullable = false)
    private Integer tipoUsuario;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    @Column(name = "fecha_maxima_devolucion", nullable = false)
    private LocalDate fechaMaximaDevolucion;
}
