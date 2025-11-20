package ort.da.Obligatorio.dominio;

public interface EstadoPropietario {
    boolean puedeIngresar();
    boolean puedeTransitar();
    boolean aplicaBonificaciones();
    boolean recibeNotificaciones();
    String getNombre();
}
