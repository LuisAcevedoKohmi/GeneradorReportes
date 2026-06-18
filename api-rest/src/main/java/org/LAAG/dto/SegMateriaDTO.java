package org.LAAG.dto;

public class SegMateriaDTO {
    private Integer idSegMateria;
    private String nombreMateria;
    private Integer tipo;

    public SegMateriaDTO() {
    }

    public SegMateriaDTO(Integer idSegMateria, String nombreMateria, Integer tipo) {
        this.idSegMateria = idSegMateria;
        this.nombreMateria = nombreMateria;
        this.tipo = tipo;
    }

    public Integer getIdSegMateria() {
        return idSegMateria;
    }

    public void setIdSegMateria(Integer idSegMateria) {
        this.idSegMateria = idSegMateria;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }
}
