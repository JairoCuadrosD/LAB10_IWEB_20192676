package org.example.laboratorio10.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reserva_item", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"id_usuario", "id_ticket_tipo"})
})
public class ReservaItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    private Integer idItem;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_ticket_tipo")
    private TicketTipo ticketTipo;

    private Integer cantidad;

    @Column(name = "agregado_en", updatable = false)
    private LocalDateTime agregadoEn;

    @PrePersist
    protected void onCreate() {
        agregadoEn = LocalDateTime.now();
    }

    public Integer getIdItem() { return idItem; }
    public void setIdItem(Integer idItem) { this.idItem = idItem; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public TicketTipo getTicketTipo() { return ticketTipo; }
    public void setTicketTipo(TicketTipo ticketTipo) { this.ticketTipo = ticketTipo; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public LocalDateTime getAgregadoEn() { return agregadoEn; }
    public void setAgregadoEn(LocalDateTime agregadoEn) { this.agregadoEn = agregadoEn; }
}

