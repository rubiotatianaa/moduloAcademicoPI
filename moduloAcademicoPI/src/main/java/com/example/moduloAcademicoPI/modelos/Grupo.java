package com.example.moduloAcademicoPI.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "grupos")
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombreGrupo", nullable = false, unique = false)
    private String nombreGrupo;

    @Column(name = "semestre", nullable = false, unique = false)
    private Integer semestre;

    @OneToMany(mappedBy = "grupo")
    @JsonManagedReference(value = "relacionentrentrematriculaygrupo")
    private List<Matricula> matriculas;

    @OneToMany(mappedBy = "grupo")
    @JsonManagedReference(value = "relacionentregrupoymateria")
    private List<Materia> materias;

    public Grupo() {
    }

    public Grupo(Integer id, String nombreGrupo, Integer semestre) {
        this.id = id;
        this.nombreGrupo = nombreGrupo;
        this.semestre = semestre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(List<Matricula> matriculas) {
        this.matriculas = matriculas;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }
}
