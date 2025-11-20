package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;

import ort.da.Obligatorio.dominio.Propietario;


public class PropietarioDto {
    @Getter @Setter
    private String ci;
    @Getter @Setter
    private String nombreCompleto;
    @Getter @Setter
    private double saldoActual;
    @Getter @Setter
    private double saldoMinimo;
    @Getter @Setter
    private String estado;

    public PropietarioDto(Propietario p) {
        this.ci = p.getCi();
        this.nombreCompleto = p.getNombreCompleto();
        this.saldoActual = p.getSaldoActual();
        this.saldoMinimo = p.getSaldoMinimo();
        this.estado = p.getEstadoActual().getNombre();
    }
}
