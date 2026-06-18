package org.LAAG.controller;

import org.LAAG.dto.SegMateriaDTO;
import org.LAAG.service.ISegMateriaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

@Path("/api/seg-materias")
public class SegMateriaController {

    @Inject
    ISegMateriaService segMateriaService;

    @GET
    @Path("/usuario/{idUsuario}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMateriasByUserId(@PathParam("idUsuario") Integer idUsuario) {
        List<SegMateriaDTO> lista = segMateriaService.getMateriasByUserId(idUsuario);
        
        if (lista == null || lista.isEmpty()) {
            return Response.status(Response.Status.OK)
                    .entity(Map.of("mensaje", "No hay materias asignadas para este usuario."))
                    .build();
        }
        
        return Response.ok(lista).build();
    }
}
