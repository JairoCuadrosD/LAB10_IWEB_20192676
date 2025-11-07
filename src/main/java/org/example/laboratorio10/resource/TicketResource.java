package org.example.laboratorio10.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.laboratorio10.dto.TicketListDTO;
import org.example.laboratorio10.entity.Evento;
import org.example.laboratorio10.entity.TicketTipo;
import org.example.laboratorio10.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TicketResource {

    @GET
    public Response listar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<TicketTipo> tickets = em.createQuery("SELECT t FROM TicketTipo t JOIN FETCH t.evento ORDER BY t.evento.fecha, t.nombre", TicketTipo.class).getResultList();
            List<TicketListDTO> lista = new java.util.ArrayList<>();
            for (TicketTipo t : tickets) {
                TicketListDTO dto = new TicketListDTO();
                dto.setTituloEvento(t.getEvento().getTitulo());
                dto.setDescripcionEvento(t.getEvento().getDescripcion());
                dto.setFechaEvento(t.getEvento().getFecha());
                dto.setLugarEvento(t.getEvento().getLugar());
                dto.setNombreTicket(t.getNombre());
                dto.setPrecio(t.getPrecio());
                dto.setCupoDisponible(t.getCupoDisponible());
                lista.add(dto);
            }
            return Response.ok(lista).build();
        } finally {
            em.close();
        }
    }

    @POST
    public Response crear(TicketTipo ticket) {
        // validaciones
        if (ticket.getPrecio() == null || ticket.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
            return Response.status(400).entity("Precio debe ser >= 0").build();
        }
        if (ticket.getCupoTotal() == null || ticket.getCupoTotal() < 0) {
            return Response.status(400).entity("Cupo total debe ser >= 0").build();
        }
        if (ticket.getCupoDisponible() == null || ticket.getCupoDisponible() < 0) {
            return Response.status(400).entity("Cupo disponible debe ser >= 0").build();
        }
        if (ticket.getCupoDisponible() > ticket.getCupoTotal()) {
            return Response.status(400).entity("Cupo disponible no puede ser mayor al total").build();
        }
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Evento evento = em.find(Evento.class, ticket.getEvento().getIdEvento());
            if (evento == null) {
                return Response.status(404).entity("Evento no encontrado").build();
            }
            ticket.setEvento(evento);
            em.persist(ticket);
            em.getTransaction().commit();
            return Response.status(201).build();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return Response.status(500).entity(e.getMessage()).build();
        } finally {
            em.close();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            TicketTipo ticket = em.find(TicketTipo.class, id);
            if (ticket != null) em.remove(ticket);
            em.getTransaction().commit();
            return Response.noContent().build();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return Response.status(500).entity(e.getMessage()).build();
        } finally {
            em.close();
        }
    }
}

