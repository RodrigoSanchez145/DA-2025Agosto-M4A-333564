package ort.da.Obligatorio.dominio;

public class BonificacionFrecuente implements EstrategiaBonificacion {
    
    @Override
    public double calcularMonto(double montoTarifa, Propietario propietario, Vehiculo vehiculo, PuestoPeaje puesto) {
        return montoTarifa * 0.5; // 50% de descuento
    }
    
}
