package org.LAAG.service.impl;

import org.LAAG.dao.SegMateriaRepository;
import org.LAAG.dto.SegMateriaDTO;
import org.LAAG.service.ISegMateriaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class SegMateriaServiceImpl implements ISegMateriaService {

    @Inject
    SegMateriaRepository segMateriaRepository;

    @Override
    public List<SegMateriaDTO> getMateriasByUserId(Integer idUsuario) {
        return segMateriaRepository.obtenerPorIdUsuario(idUsuario);
    }
}
