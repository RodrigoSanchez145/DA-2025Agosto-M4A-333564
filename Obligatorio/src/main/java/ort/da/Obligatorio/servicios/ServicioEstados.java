package ort.da.Obligatorio.servicios;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.Obligatorio.dominio.*;

public class ServicioEstados {

    @Getter
    private List<EstadoPropietario> estados = new ArrayList<>();

    public void agregarEstado(EstadoPropietario estado) {
        estados.add(estado);
    }

    public EstadoPropietario buscarPorNombre(String nombre) {
        EstadoPropietario estadoEncontrado = null;
        for (EstadoPropietario e : estados) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                estadoEncontrado = e;
            }
        }
        return estadoEncontrado;
    }
}
