package org.LAAG.dao;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import org.LAAG.entity.SegMateria;
import org.LAAG.dto.SegMateriaDTO;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class SegMateriaRepository implements PanacheRepositoryBase<SegMateria, Integer> {

    public List<SegMateriaDTO> obtenerPorIdUsuario(Integer idUsuario) {
        return getEntityManager().createQuery(
            "SELECT new org.LAAG.dto.SegMateriaDTO(s.id, m.nombre, s.tipo) " +
            "FROM SegMateria s " +
            "JOIN s.materia m " +
            "WHERE s.usuario.id = :idUsuario", SegMateriaDTO.class)
            .setParameter("idUsuario", idUsuario)
            .getResultList();
    }
}
