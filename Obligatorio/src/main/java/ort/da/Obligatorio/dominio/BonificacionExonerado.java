package ort.da.Obligatorio.dominio;

public class BonificacionExonerado implements EstrategiaBonificacion {
    
    @Override
    public double calcularMonto(double montoTarifa, Propietario propietario, Vehiculo vehiculo, PuestoPeaje puesto) {
        return 0; // exonerado paga 0
    }
}
