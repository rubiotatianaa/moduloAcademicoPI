package com.example.moduloAcademicoPI.modelos.dtos;

public class MatriculaDTO {

    private Integer id;
    private String periodo;
    private Double promedio;

    public MatriculaDTO() {
    }

    public MatriculaDTO(Integer id, String periodo, Double promedio) {
        this.id = id;
        this.periodo = periodo;
        this.promedio = promedio;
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

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }
}
