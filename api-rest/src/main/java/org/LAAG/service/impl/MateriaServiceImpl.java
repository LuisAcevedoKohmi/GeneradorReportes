package org.LAAG.service.impl;

import org.LAAG.entity.Materia;
import org.LAAG.dao.MateriaRepository;
import org.LAAG.service.IMateriaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import io.quarkus.panache.common.Sort;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MateriaServiceImpl implements IMateriaService {
    //trae los datos de la tabla materias getter y setter
    @Inject
    MateriaRepository materiaRepository;

    //metodo que devuelve una lista de materias ordenada por id
    @Override
    public List<Materia> getAllByID() {
        return materiaRepository.listAll(Sort.by("id"));
    }

    @Override
    //Se agrega transactional para que el metodo sea transaccional y se pueda persistir en la base de datos
    @Transactional
    public Materia addMateria(Materia materia) {
        // Implementation for adding a new materia
        materiaRepository.persist(materia);
        return materia;
    }
}
