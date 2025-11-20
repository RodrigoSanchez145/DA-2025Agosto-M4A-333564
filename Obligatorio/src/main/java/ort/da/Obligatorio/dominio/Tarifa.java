package ort.da.Obligatorio.dominio;
import lombok.Getter;

public class Tarifa {
    @Getter
    private int id;
    @Getter
    private double monto;
    @Getter
    private TipoVehiculo tipo;
    @Getter
    private PuestoPeaje puesto;

    public Tarifa(int id, double monto, TipoVehiculo tipo, PuestoPeaje puesto) {
        this.id = id;
        this.monto = monto;
        this.tipo = tipo;
        this.puesto = puesto;
    }

    public boolean aplicaA(Vehiculo v) {
        return v.getTipo().getId() == this.tipo.getId();
    }

    public boolean esParaTipo(TipoVehiculo t) {
        return t.getId() == this.tipo.getId();
    }
}
