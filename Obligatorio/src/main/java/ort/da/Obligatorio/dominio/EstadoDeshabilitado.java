package ort.da.Obligatorio.dominio;

public class EstadoDeshabilitado implements EstadoPropietario {

    @Override
    public boolean puedeIngresar() { return false; }

    @Override
    public boolean puedeTransitar() { return false; }

    @Override
    public boolean aplicaBonificaciones() { return false; }

    @Override
    public boolean recibeNotificaciones() { return true; }
    @Override
    public String getNombre() { return "Deshabilitado"; }
    
}
