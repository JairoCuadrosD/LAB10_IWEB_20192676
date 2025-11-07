package org.example.laboratorio10.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.laboratorio10.dto.EventoListDTO;
import org.example.laboratorio10.entity.Evento;
import org.example.laboratorio10.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

@Path("/eventos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EventoResource {

    @GET
    public Response listar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Evento> eventos = em.createQuery("SELECT e FROM Evento e ORDER BY e.fecha", Evento.class).getResultList();
            List<EventoListDTO> lista = new java.util.ArrayList<>();
            for (Evento e : eventos) {
                lista.add(new EventoListDTO(e.getTitulo(), e.getDescripcion(), e.getFecha(), e.getLugar()));
            }
            return Response.ok(lista).build();
        } finally {
            em.close();
        }
    }

    @POST
    public Response crear(Evento evento) {
        // validar fecha
        if (evento.getFecha() == null || evento.getFecha().isBefore(LocalDate.now())) {
            return Response.status(400).entity("La fecha debe ser mayor o igual a hoy").build();
        }
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(evento);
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
            Evento evento = em.find(Evento.class, id);
            if (evento != null) {
                em.remove(evento);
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

