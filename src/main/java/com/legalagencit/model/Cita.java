package com.legalagencit.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

// Definimos esta clase como una Entidad de Hibernate para mapearla a la base de datos
@Entity
@Table(name = "citas")
public class Cita {

    // Definimos la llave primaria con generación automática de ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;

    // Mapeamos las variables a las columnas exactas de la tabla en MySQL
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "id_abogado")
    private Integer idAbogado;

    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    private String motivo;

    // Constructor vacío obligatorio para el funcionamiento de JPA
    public Cita() {
    }

    // --- GETTERS Y SETTERS (Las puertas para que los datos salgan al navegador) ---

    public Long getIdCita() {
        return idCita;
    }

    public void setIdCita(Long idCita) {
        this.idCita = idCita;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdAbogado() {
        return idAbogado;
    }

    public void setIdAbogado(Integer idAbogado) {
        this.idAbogado = idAbogado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}