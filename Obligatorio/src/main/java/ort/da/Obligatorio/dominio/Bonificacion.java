package ort.da.Obligatorio.dominio;
import lombok.Getter;

public class Bonificacion {
    @Getter
    private int id;
    @Getter
    private String nombre;
    private EstrategiaBonificacion estrategia;
    
    public Bonificacion(int id, String nombre, EstrategiaBonificacion estrategia) {
        this.id = id;
        this.nombre = nombre;
        this.estrategia = estrategia;
    }

    public double calcularMonto(double tarifa, Propietario propietario, Vehiculo vehiculo, PuestoPeaje puesto) {
        return estrategia.calcularMonto(tarifa, propietario, vehiculo, puesto);
    }

    public boolean aplicaEn(PuestoPeaje puesto) {
        return true;
    }
}
