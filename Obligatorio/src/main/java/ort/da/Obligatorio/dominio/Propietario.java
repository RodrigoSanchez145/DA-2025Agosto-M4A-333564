package ort.da.Obligatorio.dominio;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

public class Propietario extends Usuario {
    @Getter
    private double saldoActual;
    @Getter
    private double saldoMinimo;
    @Getter
    private EstadoPropietario estadoActual;
    @Getter
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private List<Transito> transitos = new ArrayList<>();
    @Getter
    private List<Notificacion> notificaciones = new ArrayList<>();
    private List<AsignacionDeBonificacion> bonificacionesAsignadas = new ArrayList<>();

    public Propietario(String ci, String nombreCompleto, String contrasenia, double saldoActual, double saldoMinimo, EstadoPropietario estadoActual) {
        super(ci, nombreCompleto, contrasenia);
        this.saldoActual = saldoActual;
        this.saldoMinimo = saldoMinimo;
        this.estadoActual = estadoActual;
    }

    public void cambiarEstado(EstadoPropietario nuevo) {
        this.estadoActual = nuevo;
    }

    // **** Saldo **** //
    public boolean tieneSaldoPara(double monto) {
        return saldoActual >= monto;
    }

    public void cobrar(double monto) {
        saldoActual -= monto;
    }

    public boolean tieneSaldoMinimoAlcanzado() {
        return saldoActual < saldoMinimo;
    }


    // **** Notificaciones **** //
    public void agregarNotificacion(String mensaje) {
        if (estadoActual.recibeNotificaciones()) {
            Notificacion notificacion = new Notificacion(mensaje);
            notificaciones.add(notificacion);
        }
    }

    public void borrarNotificaciones() {
        notificaciones.clear();
    }

    // **** Transito **** //
    public void registrarTransito(Transito t) {
        transitos.add(t);
    }

    // **** Vehiculo **** //
    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }
    
    // **** Bonificaciones **** //
    public void asignarBonificacion(AsignacionDeBonificacion ab) {
        bonificacionesAsignadas.add(ab);
    }


    // **** Delegados de Estado **** //
    public boolean puedeTransitar() {
        return estadoActual.puedeTransitar();
    }

    public boolean puedeIngresar() {
        return estadoActual.puedeIngresar();
    }

    public boolean aplicaBonificaciones() {
        return estadoActual.aplicaBonificaciones();
    }

    public boolean recibeNotificaciones() {
        return estadoActual.recibeNotificaciones();
    }

}

