package ort.da.Obligatorio.dominio;

public class BonificacionTrabajador implements EstrategiaBonificacion {

    @Override
    public double calcularMonto(double montoTarifa, Propietario propietario, Vehiculo vehiculo, PuestoPeaje puesto) {
        return montoTarifa * 0.8; // 80% de descuento
    }
}
