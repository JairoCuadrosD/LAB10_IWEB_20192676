package org.example.laboratorio10.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ticket_tipo", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"id_evento", "nombre"})
})
public class TicketTipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket_tipo")
    private Integer idTicketTipo;

    @ManyToOne
    @JoinColumn(name = "id_evento")
    private Evento evento;

    private String nombre;

    @Column(precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "cupo_total")
    private Integer cupoTotal;

    @Column(name = "cupo_disponible")
    private Integer cupoDisponible;

    public Integer getIdTicketTipo() { return idTicketTipo; }
    public void setIdTicketTipo(Integer idTicketTipo) { this.idTicketTipo = idTicketTipo; }
    public Evento getEvento() { return evento; }
    public void setEvento(Evento evento) { this.evento = evento; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getCupoTotal() { return cupoTotal; }
    public void setCupoTotal(Integer cupoTotal) { this.cupoTotal = cupoTotal; }
    public Integer getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(Integer cupoDisponible) { this.cupoDisponible = cupoDisponible; }
}

