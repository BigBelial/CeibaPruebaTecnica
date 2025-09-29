package com.ceiba.biblioteca.infraestructure.repository;

import com.ceiba.biblioteca.domain.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByIdentificacionUsuario(String numeroIdentificacionUsuario);
}
