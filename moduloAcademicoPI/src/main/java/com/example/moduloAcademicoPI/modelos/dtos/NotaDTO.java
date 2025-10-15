package com.example.moduloAcademicoPI.modelos.dtos;

import com.example.moduloAcademicoPI.ayudas.TipoEvaluacion;

import java.time.LocalDate;

public class NotaDTO {

    private Double valor;
    private TipoEvaluacion tipoEvaluacion;
    private LocalDate fecha;

    public NotaDTO() {
    }

    public NotaDTO(Double valor, TipoEvaluacion tipoEvaluacion, LocalDate fecha) {
        this.valor = valor;
        this.tipoEvaluacion = tipoEvaluacion;
        this.fecha = fecha;
    }


    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public TipoEvaluacion getTipoEvaluacion() {
        return tipoEvaluacion;
    }

    public void setTipoEvaluacion(TipoEvaluacion tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
