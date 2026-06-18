package org.LAAG.service;

import org.LAAG.dto.SegMateriaDTO;
import java.util.List;

public interface ISegMateriaService {
    List<SegMateriaDTO> getMateriasByUserId(Integer idUsuario);
}
