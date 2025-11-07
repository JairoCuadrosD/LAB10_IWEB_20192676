package org.example.laboratorio10.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TicketListDTO {
    private String tituloEvento;
    private String descripcionEvento;
    private LocalDate fechaEvento;
    private String lugarEvento;
    private String nombreTicket;
    private BigDecimal precio;
    private Integer cupoDisponible;

    public TicketListDTO() {}

    public String getTituloEvento() { return tituloEvento; }
    public void setTituloEvento(String tituloEvento) { this.tituloEvento = tituloEvento; }
    public String getDescripcionEvento() { return descripcionEvento; }
    public void setDescripcionEvento(String descripcionEvento) { this.descripcionEvento = descripcionEvento; }
    public LocalDate getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(LocalDate fechaEvento) { this.fechaEvento = fechaEvento; }
    public String getLugarEvento() { return lugarEvento; }
    public void setLugarEvento(String lugarEvento) { this.lugarEvento = lugarEvento; }
    public String getNombreTicket() { return nombreTicket; }
    public void setNombreTicket(String nombreTicket) { this.nombreTicket = nombreTicket; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(Integer cupoDisponible) { this.cupoDisponible = cupoDisponible; }
}

