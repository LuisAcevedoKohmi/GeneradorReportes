package org.LAAG.controller;

import org.LAAG.entity.Materia;
import org.LAAG.service.IMateriaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
//path para acceder al endpoint de materias
@Path("/api/materias")
public class MateriaController {
    //inyectamos el servicio de materias para poder usar sus metodos
    @Inject
    IMateriaService materiaService;

    //metodo get 
    @GET
    //se agrega esto al path
    @Path("/getAllByID")
    //se indica que el metodo devuelve un json
    @Produces(MediaType.APPLICATION_JSON)
    //metodo que devuelve una lista de materias ordenada por id
    public List<Materia> getAllMaterias() {
        return materiaService.getAllByID();
    }

    @POST
    @Path("/addMateria")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Materia addMateria(Materia materia) {
        // Implementation for adding a new materia
        return materiaService.addMateria(materia);
    }
}
