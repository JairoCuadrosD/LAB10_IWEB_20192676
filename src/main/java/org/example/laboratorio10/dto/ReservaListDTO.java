package org.example.laboratorio10.dto;

import java.time.LocalDate;

public class ReservaListDTO {
    private String tituloEvento;
    private LocalDate fechaEvento;
    private String nombresUsuario;
    private String apellidosUsuario;
    private String email;
    private String nombreTicket;
    private Integer cantidad;

    public ReservaListDTO() {}

    public String getTituloEvento() { return tituloEvento; }
    public void setTituloEvento(String tituloEvento) { this.tituloEvento = tituloEvento; }
    public LocalDate getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(LocalDate fechaEvento) { this.fechaEvento = fechaEvento; }
    public String getNombresUsuario() { return nombresUsuario; }
    public void setNombresUsuario(String nombresUsuario) { this.nombresUsuario = nombresUsuario; }
    public String getApellidosUsuario() { return apellidosUsuario; }
    public void setApellidosUsuario(String apellidosUsuario) { this.apellidosUsuario = apellidosUsuario; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNombreTicket() { return nombreTicket; }
    public void setNombreTicket(String nombreTicket) { this.nombreTicket = nombreTicket; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}

