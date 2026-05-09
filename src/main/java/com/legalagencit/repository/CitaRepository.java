package com.legalagencit.repository;

import com.legalagencit.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

// Esta interfaz hereda de JpaRepository para obtener todos los métodos CRUD 
// (Guardar, Buscar, Eliminar) automáticamente sin escribir código SQL.
public interface CitaRepository extends JpaRepository<Cita, Long> {
}