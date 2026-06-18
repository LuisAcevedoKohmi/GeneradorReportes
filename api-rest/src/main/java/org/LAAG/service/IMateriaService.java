package org.LAAG.service;

import org.LAAG.entity.Materia;
import java.util.List;

public interface IMateriaService {
    //metodo para obtener todas las materias ordenadas por id que vienen del implementacion del servicio
    List<Materia> getAllByID();

    Materia addMateria(Materia materia);
}
