package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Vehiculo;


public class VehiculoDto {    
    @Getter @Setter
    private String matricula;    
    @Getter @Setter
    private String modelo;    
    @Getter @Setter
    private String color;
    @Getter @Setter
    private String tipo;    
    @Getter @Setter
    private int cantidadTransitos;
    @Getter @Setter
    private double montoGastado;

    public VehiculoDto(Vehiculo v) {
        this.matricula = v.getMatricula();
        this.modelo = v.getModelo();
        this.color = v.getColor();
        this.tipo = v.getTipo().getNombre();
        this.cantidadTransitos = v.getCantidadTransitos();
        this.montoGastado = v.getMontoTotalGastado();
    }    
}






