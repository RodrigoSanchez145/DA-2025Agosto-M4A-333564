package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Tarifa;

public class TarifaDto {
    @Getter @Setter
    private int id;
    @Getter @Setter
    private double monto;
    @Getter @Setter
    private String tipoVehiculo;

    public TarifaDto(Tarifa t) {
        this.id = t.getId();
        this.monto = t.getMonto();
        this.tipoVehiculo = t.getTipo().getNombre();
    }
}
