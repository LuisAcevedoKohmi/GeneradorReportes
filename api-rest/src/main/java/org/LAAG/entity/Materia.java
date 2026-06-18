package org.LAAG.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "materias")
public class Materia {
    //id de la materia, se genera automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //nombre de la materia, se guarda como texto en la base de datos
    @Column(name = "nombre", columnDefinition = "TEXT")
    private String nombre;

    //getters y setters para id y nombre
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
