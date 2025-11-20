package ort.da.Obligatorio.dominio;

import java.util.Date;

public class Sesion {

    private Date fechaIngreso;
    private Usuario usuario;

    public Sesion(Usuario usuario) {
        this.usuario = usuario;
        this.fechaIngreso = new Date();
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}

