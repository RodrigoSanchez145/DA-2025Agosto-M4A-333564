package ort.da.Obligatorio.dominio;

public interface EstrategiaBonificacion {
    double calcularMonto(double montoTarifa, Propietario propietario, Vehiculo vehiculo, PuestoPeaje puesto);
}
