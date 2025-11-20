package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;

import ort.da.Obligatorio.dominio.Transito;

public class TransitoDto {
    @Getter @Setter
    private String fechaHora;
    @Getter @Setter
    private String puesto;
    @Getter @Setter
    private String matricula;
    @Getter @Setter
    private String categoria;
    @Getter @Setter
    private double montoTarifa;
    @Getter @Setter
    private String nombreBonificacion;
    @Getter @Setter
    private double montoBonificacion;
    @Getter @Setter
    private double montoPagado;

    public TransitoDto(Transito t) {
        this.fechaHora = t.getFechaHora().toString();
        this.puesto = t.getPuesto().getNombre();
        this.matricula = t.getVehiculo().getMatricula();
        this.categoria = t.getVehiculo().getTipo().getNombre();
        this.montoTarifa = t.getTarifaAplicada().getMonto();
        this.nombreBonificacion = t.getNombreBonificacion();
        this.montoBonificacion = t.getMontoBonificacion();
        this.montoPagado = t.getMontoPagado();
    }
}
