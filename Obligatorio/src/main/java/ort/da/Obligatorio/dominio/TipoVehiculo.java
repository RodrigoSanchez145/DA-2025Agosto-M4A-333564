package ort.da.Obligatorio.dominio;

import lombok.Getter;

public class TipoVehiculo {
    @Getter
    private int id;
    @Getter
    private String nombre;

    public TipoVehiculo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

}
