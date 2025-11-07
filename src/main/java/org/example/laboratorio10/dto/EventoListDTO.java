package org.example.laboratorio10.dto;

import java.time.LocalDate;

public class EventoListDTO {
    private String titulo;
    private String descripcion;
    private LocalDate fecha;
    private String lugar;

    public EventoListDTO() {}

    public EventoListDTO(String titulo, String descripcion, LocalDate fecha, String lugar) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.lugar = lugar;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
}

