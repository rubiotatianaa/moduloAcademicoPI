package com.example.moduloAcademicoPI.modelos.dtos;

public class GrupoDTO {

    private String nombreGrupo;
    private Integer semestre;

    public GrupoDTO() {
    }

    public GrupoDTO(String nombreGrupo, Integer semestre) {
        this.nombreGrupo = nombreGrupo;
        this.semestre = semestre;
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
}
