package org.example.laboratorio10.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.laboratorio10.dto.ReservaListDTO;
import org.example.laboratorio10.entity.ReservaItem;
import org.example.laboratorio10.entity.TicketTipo;
import org.example.laboratorio10.entity.Usuario;
import org.example.laboratorio10.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

@Path("/reservas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReservaResource {

    @GET
    public Response listar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<ReservaItem> reservas = em.createQuery("SELECT r FROM ReservaItem r JOIN FETCH r.usuario JOIN FETCH r.ticketTipo t JOIN FETCH t.evento ORDER BY r.agregadoEn", ReservaItem.class).getResultList();
            List<ReservaListDTO> lista = new java.util.ArrayList<>();
            for (ReservaItem r : reservas) {
                ReservaListDTO dto = new ReservaListDTO();
                dto.setTituloEvento(r.getTicketTipo().getEvento().getTitulo());
                dto.setFechaEvento(r.getTicketTipo().getEvento().getFecha());
                dto.setNombresUsuario(r.getUsuario().getNombres());
                dto.setApellidosUsuario(r.getUsuario().getApellidos());
                dto.setEmail(r.getUsuario().getEmail());
                dto.setNombreTicket(r.getTicketTipo().getNombre());
                dto.setCantidad(r.getCantidad());
                lista.add(dto);
            }
            return Response.ok(lista).build();
        } finally {
            em.close();
        }
    }

    @POST
    public Response crear(ReservaItem reserva) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Usuario usuario = em.find(Usuario.class, reserva.getUsuario().getIdUsuario());
            if (usuario == null) return Response.status(404).entity("Usuario no encontrado").build();
            
            TicketTipo ticket = em.find(TicketTipo.class, reserva.getTicketTipo().getIdTicketTipo());
            if (ticket == null) return Response.status(404).entity("Ticket no encontrado").build();
            
            // validaciones
            if (reserva.getCantidad() == null || reserva.getCantidad() <= 0) {
                return Response.status(400).entity("Cantidad debe ser mayor a 0").build();
            }
            if (reserva.getCantidad() > ticket.getCupoDisponible()) {
                return Response.status(400).entity("No hay suficiente cupo disponible").build();
            }
            if (ticket.getEvento().getFecha().isBefore(LocalDate.now())) {
                return Response.status(400).entity("El evento ya pasó").build();
            }
            
            reserva.setUsuario(usuario);
            reserva.setTicketTipo(ticket);
            ticket.setCupoDisponible(ticket.getCupoDisponible() - reserva.getCantidad());
            em.persist(reserva);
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
            ReservaItem reserva = em.find(ReservaItem.class, id);
            if (reserva != null) {
                TicketTipo ticket = reserva.getTicketTipo();
                ticket.setCupoDisponible(ticket.getCupoDisponible() + reserva.getCantidad());
                em.remove(reserva);
            }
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

