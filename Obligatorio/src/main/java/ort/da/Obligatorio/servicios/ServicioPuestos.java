package ort.da.Obligatorio.servicios;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

import ort.da.Obligatorio.dominio.PuestoPeaje;
import ort.da.Obligatorio.dominio.Tarifa;
import ort.da.Obligatorio.dominio.Vehiculo;
import ort.da.Obligatorio.dtos.PuestoPeajeDto;

public class ServicioPuestos {
    @Getter
    private List<PuestoPeaje> puestos = new ArrayList<>();


    public void agregarPuesto(PuestoPeaje puesto) {
        puestos.add(puesto);
    }

    public PuestoPeaje buscarPorId(int id) {
        for (PuestoPeaje p : puestos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public PuestoPeaje buscarPorNombre(String nombre) {
        for (PuestoPeaje p : puestos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    public List<Tarifa> obtenerTarifasDelPuesto(int idPuesto) {
        List<Tarifa> tarifas = new ArrayList<>();
        PuestoPeaje p = buscarPorId(idPuesto);
        if(p != null){
            tarifas = p.getTarifas();
        }
        return tarifas;
    }

    public Tarifa obtenerTarifaParaVehiculo(int idPuesto, Vehiculo v) {
        Tarifa ret = null;
        PuestoPeaje p = buscarPorId(idPuesto);
        if (p != null){
            ret = p.obtenerTarifaParaVehiculo(v);
        }else{
            ret = null;
        }
        return ret;
    }

    public List<PuestoPeajeDto> getPuestos() {
        List<PuestoPeajeDto> lista = new ArrayList<>();
        for (PuestoPeaje p : puestos) {
            lista.add(new PuestoPeajeDto(p));
        }
        return lista;
    }

}
