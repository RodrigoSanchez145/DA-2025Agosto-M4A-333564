package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

import ort.da.Obligatorio.dominio.PuestoPeaje;

public class PuestoPeajeDto {

    @Getter @Setter
    private int id;

    @Getter @Setter
    private String nombre;

    @Getter @Setter
    private String direccion;

    @Getter @Setter
    private List<TarifaDto> tarifas = new ArrayList<>();

    public PuestoPeajeDto(PuestoPeaje p) {
        this.id = p.getId();
        this.nombre = p.getNombre();
        this.direccion = p.getDireccion();
        for (var t : p.getTarifas()) {
            this.tarifas.add(new TarifaDto(t));
        }
    }
}