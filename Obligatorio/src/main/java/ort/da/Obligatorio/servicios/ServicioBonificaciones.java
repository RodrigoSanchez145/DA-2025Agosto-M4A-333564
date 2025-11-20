package ort.da.Obligatorio.servicios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.Obligatorio.dominio.AsignacionDeBonificacion;
import ort.da.Obligatorio.dominio.Bonificacion;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.PuestoPeaje;

public class ServicioBonificaciones {
    @Getter
    private List<Bonificacion> bonificaciones = new ArrayList<>();
    @Getter
    private List<AsignacionDeBonificacion> asignaciones = new ArrayList<>();

    public void agregarBonificacion(Bonificacion b) {
        bonificaciones.add(b);
    }

    public Bonificacion buscarPorNombre(String nombre) {
        for (Bonificacion b : bonificaciones) {
            if (b.getNombre().equalsIgnoreCase(nombre)) {
                return b;
            }
        }
        return null;
    }

    public Bonificacion buscarPorId(int id) {
        for (Bonificacion b : bonificaciones) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    private boolean propietarioTieneBonificacionParaPuesto(Propietario propietario, PuestoPeaje puesto) {
        for (AsignacionDeBonificacion a : asignaciones) {
            if (a.getPropietario().equals(propietario) && a.esParaPuesto(puesto)) {
                return true;
            }
        }
        return false;
    }

   
    public void asignarBonificacion(AsignacionDeBonificacion ab) throws Exception {
        if (ab.getPropietario() == null)
            throw new Exception("No existe el propietario");

        if (ab.getPropietario().getEstadoActual().getNombre().equals("Deshabilitado"))
            throw new Exception("El propietario está deshabilitado. No se pueden asignar bonificaciones");

        if (ab.getBonificacion() == null)
            throw new Exception("Debe especificar una bonificación");

        if (ab.getPuesto() == null)
            throw new Exception("Debe especificar un puesto");

        if (propietarioTieneBonificacionParaPuesto(ab.getPropietario(),ab.getPuesto()))
            throw new Exception("Ya tiene una bonificación asignada para ese puesto");    

        asignaciones.add(ab);
    }

    public Bonificacion obtenerBonificacionAplicable(Propietario propietario, PuestoPeaje puesto) {
        Bonificacion bonificacion = null;
        for (AsignacionDeBonificacion a : asignaciones) {
            if (a.getPropietario().equals(propietario) && a.getPuesto().equals(puesto)) {
                bonificacion = a.getBonificacion();
            }
        }
        return bonificacion;
    }

    public List<Bonificacion> obtenerBonificacionesDe(String ciPropietario) {
        List<Bonificacion> lista = new ArrayList<>();
        for (AsignacionDeBonificacion a : asignaciones) {
            if (a.getPropietario().getCi().equals(ciPropietario)) {
                lista.add(a.getBonificacion());
            }
        }
        return lista;
    }
}
