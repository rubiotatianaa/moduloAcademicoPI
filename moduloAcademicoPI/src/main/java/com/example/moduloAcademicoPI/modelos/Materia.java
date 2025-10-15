package com.example.moduloAcademicoPI.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="materias")
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombreMateria", nullable = false, length = 100)
    private String nombreMateria;

    @Column(name = "codigoMateria", nullable = false, length = 100)
    private String codigoMateria;

    @OneToMany(mappedBy = "materia")
    @JsonManagedReference(value = "relacionentrenotasymateria")
    private List<Nota> notas;

    @ManyToOne
    @JoinColumn(name = "fk_grupo", referencedColumnName = "id")
    @JsonBackReference(value = "relacionentregrupoymateria")
    private Grupo grupo;

    public Materia() {
    }

    public Materia(Integer id, String nombreMateria, String codigoMateria) {
        this.id = id;
        this.nombreMateria = nombreMateria;
        this.codigoMateria = codigoMateria;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public String getCodigoMateria() {
        return codigoMateria;
    }

    public void setCodigoMateria(String codigoMateria) {
        this.codigoMateria = codigoMateria;
    }

    public List<Nota> getNotas() {
        return notas;
    }

    public void setNotas(List<Nota> notas) {
        this.notas = notas;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }
}
