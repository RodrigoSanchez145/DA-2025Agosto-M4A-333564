package ort.da.Obligatorio.dominio;

import java.time.LocalDateTime;

import lombok.Getter;

public class AsignacionDeBonificacion {
    private int id;
    @Getter
    private LocalDateTime fechaAsignacion;
    @Getter
    private Propietario propietario;
    @Getter
    private Bonificacion bonificacion;
    @Getter
    private PuestoPeaje puesto;
    
    public AsignacionDeBonificacion(int id, LocalDateTime fechaAsignacion, Propietario propietario, Bonificacion bonificacion, PuestoPeaje puesto) {
        this.id = id;
        this.fechaAsignacion = fechaAsignacion;
        this.propietario = propietario;
        this.bonificacion = bonificacion;
        this.puesto = puesto;
    }

     public boolean esParaPuesto(PuestoPeaje p) {
        return this.puesto != null && this.puesto.equals(p);
    }

}
