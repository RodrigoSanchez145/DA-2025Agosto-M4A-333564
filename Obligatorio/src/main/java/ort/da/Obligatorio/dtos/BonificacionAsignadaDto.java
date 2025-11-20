package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;

import ort.da.Obligatorio.dominio.AsignacionDeBonificacion;


public class BonificacionAsignadaDto {
    @Getter @Setter
    private String nombreBonificacion;
    @Getter @Setter
    private String puesto;
    @Getter @Setter
    private String fechaAsignacion;

    public BonificacionAsignadaDto(AsignacionDeBonificacion a) {
        this.nombreBonificacion = a.getBonificacion().getNombre();
        this.puesto = a.getPuesto().getNombre();
        this.fechaAsignacion = a.getFechaAsignacion().toString();
    }
}
