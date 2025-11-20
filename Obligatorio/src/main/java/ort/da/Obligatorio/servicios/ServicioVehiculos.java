package ort.da.Obligatorio.servicios;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.TipoVehiculo;
import ort.da.Obligatorio.dominio.Vehiculo;
import ort.da.Obligatorio.dtos.VehiculoDto;

public class ServicioVehiculos {
    @Getter
    private List<Vehiculo> vehiculos = new ArrayList<>();
    @Getter
    private List<TipoVehiculo> tiposVehiculo = new ArrayList<>();


    public void agregarTipoVehiculo(TipoVehiculo tipo) {
        tiposVehiculo.add(tipo);
    }

    public void agregarVehiculo(Vehiculo v, Propietario propietario) {
        if (buscarPorMatricula(v.getMatricula()) != null) {
            throw new RuntimeException("Ya existe un vehículo con esa matrícula");
        }

        v.setPropietario(propietario);
        vehiculos.add(v);
        propietario.agregarVehiculo(v);
    }
    

    public Vehiculo buscarPorMatricula(String matricula) {
        Vehiculo vehiculo = null;
        for (Vehiculo v : vehiculos) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                vehiculo = v;
            }
        }
        return vehiculo;
    }

    public List<VehiculoDto> obtenerVehiculosDe(Propietario propietario) {
        List<VehiculoDto> ret = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getPropietario() == propietario) {
                ret.add(new VehiculoDto(v));
            }
        }
        return ret;
    }


    public TipoVehiculo buscarTipoPorId(int id){
        for (TipoVehiculo t : tiposVehiculo){
            if(t.getId() == id) return t;
        }
        return null;
    }

}
