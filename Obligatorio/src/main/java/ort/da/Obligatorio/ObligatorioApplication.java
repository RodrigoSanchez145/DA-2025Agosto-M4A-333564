package ort.da.Obligatorio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

import ort.da.Obligatorio.dominio.*;
import ort.da.Obligatorio.servicios.fachada.Fachada;

@SpringBootApplication
public class ObligatorioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ObligatorioApplication.class, args);
        cargarDatosDePrueba();
    }

    private static void cargarDatosDePrueba() {

        Fachada f = Fachada.getInstancia();

        EstadoPropietario habilitado = new EstadoHabilitado();
        EstadoPropietario deshabilitado = new EstadoDeshabilitado();
        EstadoPropietario suspendido = new EstadoSuspendido();
        EstadoPropietario penalizado = new EstadoPenalizado();

        f.agregarEstado(habilitado);
        f.agregarEstado(deshabilitado);
        f.agregarEstado(suspendido);
        f.agregarEstado(penalizado);

        f.agregarAdministrador(new Administrador("12345678", "admin.123", "Usuario Administrador"));
        f.agregarAdministrador(new Administrador("87654321", "admin.456", "Admin Secundario"));
		f.agregarAdministrador(new Administrador("41234567", "admin.lucia", "Lucía Fernández"));
		f.agregarAdministrador(new Administrador("38991234", "admin.mateo", "Mateo Cabrera"));
		f.agregarAdministrador(new Administrador("53345678", "admin.sofia", "Sofía Bentancor"));
		f.agregarAdministrador(new Administrador("47881234", "admin.juan",  "Juan Pereyra"));
		f.agregarAdministrador(new Administrador("45671239", "admin.marina", "Marina Valdez"));


        Propietario prop1 = new Propietario( "23456789", "Usuario Propietario", "prop.123", 2000, 500, habilitado );
        Propietario prop2 = new Propietario("34567890", "Propietario Secundario", "prop.456", 1500, 400,habilitado);
		Propietario prop3 = new Propietario( "32569874", "Carolina Núñez", "caro.2025", 1500, 400, habilitado);
		Propietario prop4 = new Propietario("40551234", "Gonzalo Techera", "gtech.88", 2200, 500, penalizado);
		Propietario prop5 = new Propietario("38996745", "Mariana Acosta", "mariana.55", 900, 300, suspendido);
		Propietario prop6 = new Propietario("53349812", "Rodrigo Duarte", "rduarte.19", 3000, 600, penalizado);
		Propietario prop7 = new Propietario("48771236", "Paula Machado", "pau_m.123", 1250, 350, deshabilitado);


        f.agregarPropietario(prop1);
        f.agregarPropietario(prop2);
		f.agregarPropietario(prop3);
		f.agregarPropietario(prop4);
		f.agregarPropietario(prop5);
		f.agregarPropietario(prop6);
		f.agregarPropietario(prop7);

        TipoVehiculo auto   = new TipoVehiculo(1, "Auto");
        TipoVehiculo camion = new TipoVehiculo(2, "Camión");
        TipoVehiculo moto   = new TipoVehiculo(3, "Moto");

        f.agregarTipoVehiculo(auto);
        f.agregarTipoVehiculo(camion);
        f.agregarTipoVehiculo(moto);

        PuestoPeaje p1 = new PuestoPeaje(1, "Peaje Este", "Ruta Interbalnearia km 34");
        PuestoPeaje p2 = new PuestoPeaje(2, "Peaje Norte", "Ruta 5 km 52");

        f.agregarPuesto(p1);
        f.agregarPuesto(p2);


        p1.agregarTarifa(new Tarifa(1, 120, auto, p1));
        p1.agregarTarifa(new Tarifa(2, 180, camion, p1));
        p1.agregarTarifa(new Tarifa(3, 60, moto, p1));


        p2.agregarTarifa(new Tarifa(4, 140, auto, p2));
        p2.agregarTarifa(new Tarifa(5, 200, camion, p2));
        p2.agregarTarifa(new Tarifa(6, 70, moto, p2));


        Vehiculo v1 = new Vehiculo("SAB1234", "Toyota Corolla", "Gris", auto, prop1);
        Vehiculo v2 = new Vehiculo("SCB5678", "Volkswagen Gol", "Rojo", auto, prop1);
        Vehiculo v3 = new Vehiculo("TTX9988", "Honda CG125", "Negro", moto, prop2);
		Vehiculo v4 = new Vehiculo("SBA1234", "Toyota Corolla", "Gris", auto, prop3);
		Vehiculo v5 = new Vehiculo("SBM4578", "Hyundai Tucson", "Blanco", moto, prop4);
		Vehiculo v6 = new Vehiculo("SCB8923", "Volkswagen Gol", "Rojo", auto, prop6);
		Vehiculo v7 = new Vehiculo("SDF6721", "Chevrolet S10", "Negro", camion, prop3);
		Vehiculo v8 = new Vehiculo("SAR5567", "Honda Civic", "Azul", auto, prop7);
		Vehiculo v9 = new Vehiculo("SDH3344", "Fiat Fiorino", "Blanco", moto, prop4);
		Vehiculo v10 = new Vehiculo("SBQ2281", "Nissan Kicks", "Plateado", camion, prop5);


        f.agregarVehiculo(v1, prop1);
        f.agregarVehiculo(v2, prop1);
        f.agregarVehiculo(v3, prop2);
		f.agregarVehiculo(v4, prop3);
		f.agregarVehiculo(v5, prop4);
		f.agregarVehiculo(v6, prop6);
		f.agregarVehiculo(v7, prop3);
		f.agregarVehiculo(v8, prop7);
		f.agregarVehiculo(v9, prop4);
		f.agregarVehiculo(v10, prop5);


        Bonificacion exonerado = new Bonificacion(1, "Exonerado", new BonificacionExonerado());
        Bonificacion frecuente = new Bonificacion(2, "Frecuente", new BonificacionFrecuente());
        Bonificacion trabajador = new Bonificacion(3, "Trabajador", new BonificacionTrabajador());

        f.agregarBonificacion(exonerado);
		f.agregarBonificacion(frecuente);
		f.agregarBonificacion(trabajador);


        try {
            f.asignarBonificacion(new AsignacionDeBonificacion( 1, LocalDateTime.now(), prop1, frecuente, p1 ));

            f.asignarBonificacion(new AsignacionDeBonificacion(2,LocalDateTime.now(),prop2,trabajador,p2));
        } catch (Exception e) {
            System.out.println("[Error asignando bonificaciones] " + e.getMessage());
        }
    }
}
