package com.example.moduloAcademicoPI.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "periodo", nullable = false, length = 20)
    private String periodo;

    @OneToOne
    @JoinColumn(name = "fk_estudiante")
    @JsonBackReference(value = "relacionentrentrematriculayestudiante")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "fk_grupo")
    @JsonBackReference(value = "relacionentrentrematriculaygrupo")
    private Grupo grupo;

    public Matricula() {
    }

    public Matricula(Integer id, String periodo) {
        this.id = id;
        this.periodo = periodo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }
}
