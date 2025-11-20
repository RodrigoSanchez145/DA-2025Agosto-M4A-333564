package ort.da.Obligatorio.dominio;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class PuestoPeaje {
    @Getter
    private int id;
    @Getter
    private String nombre;
    @Getter
    private String direccion;
    @Getter
    private List<Tarifa> tarifas = new ArrayList<>();
    
    public PuestoPeaje(int id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public Tarifa obtenerTarifaParaVehiculo(Vehiculo vehiculo) {
        Tarifa ret = null;
        if (vehiculo == null || vehiculo.getTipo() == null){
            ret = null;
        }

        for (Tarifa t : tarifas) {
            if (t.getTipo().equals(vehiculo.getTipo())) {
                ret = t;
            }
        }
        return ret;
    }


    public void agregarTarifa(Tarifa t) {
        if (t == null) return;

        for (Tarifa existente : tarifas) {
            if (existente.getTipo().equals(t.getTipo())) {
                throw new IllegalArgumentException(
                    "Ya existe una tarifa para la categoría: " + t.getTipo().getNombre()
                );
            }
        }

        tarifas.add(t);
    }

    
}
