package ort.da.Obligatorio.dominio;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class Vehiculo {
    @Getter
    private String matricula;
    @Getter
    private String modelo;
    @Getter
    private String color;
    @Getter
    private TipoVehiculo tipo;
    @Getter @Setter
    private Propietario propietario;
    private List<Transito> transitos = new ArrayList<>();            
    
    public Vehiculo(String matricula, String modelo, String color, TipoVehiculo tipo, Propietario propietario) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.tipo = tipo;
        this.propietario = propietario;
    }


     public void agregarTransito(Transito t) {
        transitos.add(t);
    }

    public int getCantidadTransitos() {
        return transitos.size();
    }

    public double getMontoTotalGastado() {
       double total = 0;

        for (Transito t : transitos) {
            total += t.getMontoPagado();
        }

        return total;
    }

}
