package ort.da.Obligatorio.dominio;

public class EstadoPenalizado implements EstadoPropietario {

    @Override
    public boolean puedeIngresar() { return true; }

    @Override
    public boolean puedeTransitar() { return true; }

    @Override
    public boolean aplicaBonificaciones() { return false; }

    @Override
    public boolean recibeNotificaciones() { return true; }
    @Override
    public String getNombre() { return "Penalizado"; }
    
}
