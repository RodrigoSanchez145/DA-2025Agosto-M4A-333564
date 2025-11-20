package ort.da.Obligatorio.dominio;
import java.time.LocalDateTime;

import lombok.Getter;

public class Transito {
    private int id;
    @Getter
    private LocalDateTime fechaHora;
    @Getter
    private Vehiculo vehiculo;
    @Getter
    private PuestoPeaje puesto;
    @Getter
    private Tarifa tarifaAplicada;
    @Getter
    private Bonificacion bonificacionAplicada;
    @Getter
    private double montoPagado;
    
    public Transito(int id, LocalDateTime fechaHora, Vehiculo vehiculo, PuestoPeaje puesto, Tarifa tarifaAplicada, Bonificacion bonificacionAplicada, double montoPagado) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.vehiculo = vehiculo;
        this.puesto = puesto;
        this.tarifaAplicada = tarifaAplicada;
        this.bonificacionAplicada = bonificacionAplicada;
        this.montoPagado = montoPagado;
    }

    public double getMontoBonificacion(){
        double resultado;
        if (bonificacionAplicada == null) {
            resultado = 0;    
        }
        resultado = tarifaAplicada.getMonto() - montoPagado;

        return resultado;

    }
    
    public double getMontoFinal() {
        return montoPagado;
    }

    public String getNombreBonificacion() {
        if (bonificacionAplicada == null) {
            return "Sin bonificación";
        }
        return bonificacionAplicada.getNombre();
    }

}
