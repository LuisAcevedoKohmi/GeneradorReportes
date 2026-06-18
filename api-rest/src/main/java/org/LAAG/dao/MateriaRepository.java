package org.LAAG.dao;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import org.LAAG.entity.Materia;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MateriaRepository implements PanacheRepositoryBase<Materia, Integer> {
}
