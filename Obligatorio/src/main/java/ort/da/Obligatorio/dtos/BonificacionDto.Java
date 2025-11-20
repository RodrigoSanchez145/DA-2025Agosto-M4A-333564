package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Bonificacion;

public class BonificacionDto {
    @Getter @Setter
    private int id;
    @Getter @Setter
    private String nombre;

    public BonificacionDto(Bonificacion b) {
        this.id = b.getId();
        this.nombre = b.getNombre();
    }
}
