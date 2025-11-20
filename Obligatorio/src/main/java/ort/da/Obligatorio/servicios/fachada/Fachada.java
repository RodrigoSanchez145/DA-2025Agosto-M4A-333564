package ort.da.Obligatorio.servicios.fachada;

import java.time.LocalDateTime;
import java.util.List;

import ort.da.Obligatorio.dominio.*;
import ort.da.Obligatorio.servicios.*;
import ort.da.Obligatorio.dtos.*;

public class Fachada {

    private static Fachada instancia;

    private ServicioUsuarios servicioUsuarios;
    private ServicioVehiculos servicioVehiculos;
    private ServicioPuestos servicioPuestos;
    private ServicioBonificaciones servicioBonificaciones;
    private ServicioTransito servicioTransito;
    private ServicioEstados servicioEstados;


    private Fachada() {
        servicioUsuarios = new ServicioUsuarios();
        servicioVehiculos = new ServicioVehiculos();
        servicioPuestos = new ServicioPuestos();
        servicioBonificaciones = new ServicioBonificaciones();
        servicioEstados = new ServicioEstados();
        servicioTransito = new ServicioTransito(servicioPuestos,servicioUsuarios,servicioBonificaciones,servicioVehiculos);
    }

    public static Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public void agregarPropietario(Propietario p) {
        servicioUsuarios.agregarPropietario(p);
    }

    public void agregarAdministrador(Administrador a) {
        servicioUsuarios.agregarAdministrador(a);
    }

    public Sesion loginProp(String ci, String pwd) {
        return servicioUsuarios.loginPropietarios(ci, pwd);
    }

    public Sesion loginAdmin(String ci, String pwd) {
        return servicioUsuarios.loginAdministrador(ci, pwd);
    }

    public void logout(Sesion s) {
        servicioUsuarios.logout(s);
    }

    public List<Propietario> getPropietarios() {
        return servicioUsuarios.getPropietarios();
    }

    public void agregarVehiculo(Vehiculo v, Propietario propietario) {
        servicioVehiculos.agregarVehiculo(v, propietario);
    }

    public VehiculoDto obtenerVehiculo(String matricula) {
        Vehiculo v = servicioVehiculos.buscarPorMatricula(matricula);
        if (v == null) return null;
        return new VehiculoDto(v);
    }

    public List<VehiculoDto> obtenerVehiculosDe(String ciPropietario) {
        Propietario p = servicioUsuarios.buscarPropietarioPorCi(ciPropietario);
        return servicioVehiculos.obtenerVehiculosDe(p);
    }

    public void agregarPuesto(PuestoPeaje p) {
        servicioPuestos.agregarPuesto(p);
    }

    public List<PuestoPeajeDto> getPuestos() {
        return servicioPuestos.getPuestos();
    }

    public PuestoPeajeDto obtenerPuesto(int id) {
        PuestoPeaje p = servicioPuestos.buscarPorId(id);
        return p != null ? new PuestoPeajeDto(p) : null;
    }

    public void agregarTarifaATerminal(int idPuesto, Tarifa t) {
        PuestoPeaje p = servicioPuestos.buscarPorId(idPuesto);
        if (p != null) {
            p.agregarTarifa(t);
        }
    }

    public void asignarBonificacion(AsignacionDeBonificacion ab) throws Exception {
        servicioBonificaciones.asignarBonificacion(ab);
    }
    
    public void agregarBonificacion(Bonificacion b) {
        servicioBonificaciones.agregarBonificacion(b);
    }

    public List<Bonificacion> obtenerBonificacionesDe(String ciPropietario) {
        return servicioBonificaciones.obtenerBonificacionesDe(ciPropietario);
    }

    public TransitoDto registrarTransito(int idPuesto, String matricula, LocalDateTime fechaHora) {
        Transito t = servicioTransito.registrarTransito(idPuesto, matricula, fechaHora);
        return new TransitoDto(t);
    }

    public List<TransitoDto> obtenerTransitosDe(String ciPropietario) {
        Propietario p = servicioUsuarios.buscarPropietarioPorCi(ciPropietario);
        return servicioTransito.obtenerTransitosDtoDe(p);
    }

    public List<NotificacionDto> obtenerNotificaciones(String ciPropietario) {
        return servicioUsuarios.obtenerNotificacionesDto(ciPropietario);
    }

    public void borrarNotificaciones(String ciPropietario) {
        servicioUsuarios.borrarNotificaciones(ciPropietario);
    }

    public void agregarEstado(EstadoPropietario e) {
        servicioEstados.agregarEstado(e);
    }

    public List<EstadoPropietario> getEstados() {
        return servicioEstados.getEstados();
    }

    public EstadoPropietario buscarEstadoPorNombre(String nombre) {
        return servicioEstados.buscarPorNombre(nombre);
    }

    public void cambiarEstadoPropietario(String ci, EstadoPropietario estado) throws Exception {

        Propietario p = servicioUsuarios.buscarPropietarioPorCi(ci);
        if (p == null)
            throw new Exception("No existe el propietario");

        EstadoPropietario nuevo = buscarEstadoPorNombre(estado.getNombre());
        if (nuevo == null)
            throw new Exception("Estado inválido");

        if (p.getEstadoActual().getNombre().equalsIgnoreCase(nuevo.getNombre()))
            throw new Exception("El propietario ya está en estado " + nuevo.getNombre());

        p.cambiarEstado(nuevo);
        p.agregarNotificacion("Se ha cambiado tu estado en el sistema. Tu estado actual es " + nuevo.getNombre());
    }

    public Propietario buscarPropietario(String ci) {
        return servicioUsuarios.buscarPropietarioPorCi(ci);
    }

    public Bonificacion buscarBonificacion(int idBonificacion) {
        return servicioBonificaciones.buscarPorId(idBonificacion);
    }

    public PuestoPeaje buscarPuestoPorId(int idPuesto) {
        return servicioPuestos.buscarPorId(idPuesto);
    }

    public List<Bonificacion> getBonificaciones() {
        return servicioBonificaciones.getBonificaciones();
    }

    public List<TipoVehiculo> getTiposVehiculo() {
        return servicioVehiculos.getTiposVehiculo();
    }

    public void registrarVehiculo(String matricula, String modelo, String color, int idTipo, String ciPropietario) throws Exception {

        Propietario p = servicioUsuarios.buscarPropietarioPorCi(ciPropietario);
        if(p == null) throw new Exception("No existe el propietario");

        TipoVehiculo tipo = servicioVehiculos.buscarTipoPorId(idTipo);
        if(tipo == null) throw new Exception("Tipo de vehículo inválido");

        Vehiculo v = new Vehiculo(matricula, modelo, color, tipo, p);

        servicioVehiculos.agregarVehiculo(v, p);
    }

    public void agregarTipoVehiculo(TipoVehiculo tipo) {
        servicioVehiculos.agregarTipoVehiculo(tipo);
    }


}
