package com.access.domain.model;

public class AccesoModel {

    private Long id;
    private String correo;
    private String contrasenia;
    private String rol;
    private boolean activo;

    public AccesoModel() {
    }

    public AccesoModel(Long id, String correo, String contrasenia, String rol, boolean activo) {
        this.id = id;
        this.correo = correo;
        this.contrasenia = contrasenia;
        this.rol = rol;
        this.activo = activo;
    }

    public String getCorreo(){
        return correo;
    }

    public void setCorreo(String correo){
        this.correo = correo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
