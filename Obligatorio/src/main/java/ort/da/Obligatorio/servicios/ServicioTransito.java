package ort.da.Obligatorio.servicios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ort.da.Obligatorio.dominio.*;
import ort.da.Obligatorio.dtos.TransitoDto;

public class ServicioTransito {

    private ServicioPuestos servicioPuestos;
    private ServicioUsuarios servicioUsuarios;
    private ServicioVehiculos servicioVehiculos;
    private ServicioBonificaciones servicioBonificaciones;

    private List<Transito> listaTransitos = new ArrayList<>();
    private int ultimoId = 1;

    public ServicioTransito(ServicioPuestos sp, ServicioUsuarios su, ServicioBonificaciones sb, ServicioVehiculos sv) {
        this.servicioPuestos = sp;
        this.servicioUsuarios = su;
        this.servicioBonificaciones = sb;
        this.servicioVehiculos = sv;
    }

    public Transito registrarTransito(int idPuesto, String matricula, LocalDateTime fechaHora) {

        PuestoPeaje puesto = servicioPuestos.buscarPorId(idPuesto);
        if (puesto == null)
            throw new RuntimeException("No existe el puesto");

        Vehiculo vehiculo = servicioVehiculos.buscarPorMatricula(matricula);
        if (vehiculo == null)
            throw new RuntimeException("No existe el vehículo");

        Propietario propietario = vehiculo.getPropietario();

        
        if (propietario.getEstadoActual().getNombre().equals("Deshabilitado"))
            throw new RuntimeException("El propietario del vehículo está deshabilitado, no puede realizar tránsitos");

        if (propietario.getEstadoActual().getNombre().equals("Suspendido"))
            throw new RuntimeException("El propietario del vehículo está suspendido, no puede realizar tránsitos");

        Tarifa tarifa = puesto.obtenerTarifaParaVehiculo(vehiculo);
        if (tarifa == null)
            throw new RuntimeException("No hay tarifa para este vehículo");

        double montoTarifa = tarifa.getMonto();

        Bonificacion bonificacion = servicioBonificaciones.obtenerBonificacionAplicable(propietario, puesto);

        double montoBonificacion = 0;

        if (bonificacion != null && propietario.getEstadoActual().aplicaBonificaciones()){
            montoBonificacion = bonificacion.calcularMonto(montoTarifa, propietario, vehiculo, puesto);
        }
        double montoFinal = montoTarifa - montoBonificacion;

    
        if (propietario.getSaldoActual() < montoFinal){
            throw new RuntimeException("Saldo insuficiente: " + propietario.getSaldoActual());
        }
            

        
        propietario.cobrar(montoFinal);

        Transito transito = new Transito(ultimoId++, fechaHora, vehiculo, puesto, tarifa, bonificacion, montoFinal);
        listaTransitos.add(transito);
        vehiculo.agregarTransito(transito);


        if (propietario.getEstadoActual().recibeNotificaciones()) {
            propietario.agregarNotificacion("[ " + fechaHora + " ] Pasaste por el puesto " + puesto.getNombre() + " con el vehículo " + vehiculo.getMatricula());
        }

        if (propietario.getSaldoActual() < propietario.getSaldoMinimo()) {
            propietario.agregarNotificacion("Tu saldo actual es de $" + propietario.getSaldoActual() + ". Te recomendamos hacer una recarga");
        }

        return transito;
    }

    public List<TransitoDto> obtenerTransitosDtoDe(Propietario p) {
        List<TransitoDto> ret = new ArrayList<>();
        for (Transito t : listaTransitos) {
            if (t.getVehiculo().getPropietario() == p) {
                ret.add(new TransitoDto(t));
            }
        }
        return ret;
    }
}
