package com.example.moduloAcademicoPI.modelos.dtos;

import com.example.moduloAcademicoPI.ayudas.RolesUsuario;

import java.time.LocalDate;

public class EstudianteDTO {

    private String nombre;
    private String contrasena;
    private RolesUsuario rol;
    private Double promedio;
    private LocalDate fechaNacimiento;

    public EstudianteDTO() {
    }

    public EstudianteDTO(String nombre, String contrasena, RolesUsuario rol, Double promedio, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.rol = rol;
        this.promedio = promedio;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public RolesUsuario getRol() {
        return rol;
    }

    public void setRol(RolesUsuario rol) {
        this.rol = rol;
    }

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}
