package ort.da.Obligatorio.dominio;

public class EstadoHabilitado implements EstadoPropietario {
    @Override
    public boolean puedeIngresar() { return true; }

    @Override
    public boolean puedeTransitar() { return true; }

    @Override
    public boolean aplicaBonificaciones() { return true; }

    @Override
    public boolean recibeNotificaciones() { return true; }
    @Override
    public String getNombre() { return "Habilitado"; }
    
}
