package ort.da.Obligatorio.dominio;

import lombok.Getter;

public abstract class Usuario {
    @Getter
    private String ci;
    @Getter
    private String nombreCompleto;
    private String contrasenia;

    public Usuario(String ci, String nombreCompleto, String contrasenia) {
        this.ci = ci;
        this.nombreCompleto = nombreCompleto;
        this.contrasenia = contrasenia;
    }


    @Override
    public String toString() {
        return nombreCompleto;
    }

    public boolean coincideContrasenia(String pwd) {
        return this.contrasenia != null && this.contrasenia.equals(pwd);
    }
}
