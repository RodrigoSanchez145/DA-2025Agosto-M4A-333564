package ort.da.Obligatorio.dominio;

public class Administrador extends Usuario {
    private boolean logueado = false;

    public Administrador(String ci, String contraseña, String nombreCompleto) {
        super(ci, nombreCompleto, contraseña);
    }

    public boolean isLogueado() {
        return logueado;
    }

    public void setLogueado(boolean logueado) {
        this.logueado = logueado;
    }
}

