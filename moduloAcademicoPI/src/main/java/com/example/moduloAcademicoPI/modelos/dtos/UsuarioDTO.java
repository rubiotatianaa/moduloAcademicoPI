package com.example.moduloAcademicoPI.modelos.dtos;

import com.example.moduloAcademicoPI.ayudas.RolesUsuario;

public class UsuarioDTO {

    private String nombre;
    private String contrasena;
    private String correo;
    private RolesUsuario rol;

    public UsuarioDTO() {
    }

    public UsuarioDTO(String nombre, String contrasena, String correo, RolesUsuario rol) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.correo = correo;
        this.rol = rol;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public RolesUsuario getRol() {
        return rol;
    }

    public void setRol(RolesUsuario rol) {
        this.rol = rol;
    }
}
