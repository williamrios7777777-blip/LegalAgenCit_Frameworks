package com.legalagencit.controller;

import com.legalagencit.model.Cita;
import com.legalagencit.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Definimos esta clase como un controlador REST para manejar peticiones HTTP
@RestController
@RequestMapping("/api/citas")
public class CitaController {

    // Inyectamos el repositorio para acceder a la lógica de la base de datos
    @Autowired
    private CitaRepository repository;

    // Método para consultar todas las citas mediante una petición GET
    @GetMapping
    public List<Cita> obtenerTodas() {
        return repository.findAll();
    }

    // Método para recibir y guardar una nueva cita mediante una petición POST
    @PostMapping
    public Cita guardar(@RequestBody Cita cita) {
        return repository.save(cita);
    }
}