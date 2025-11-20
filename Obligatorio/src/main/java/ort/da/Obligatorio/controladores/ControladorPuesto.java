package ort.da.Obligatorio.controladores;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;

import ort.da.Obligatorio.dominio.*;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;
import ort.da.Obligatorio.dtos.PuestoPeajeDto;

@RestController
@RequestMapping("/puestos")
public class ControladorPuesto {

    @PostMapping("/listar")
    public List<Respuesta> listarPuestos(HttpSession sesionHttp) {
        List<PuestoPeajeDto> puestos = Fachada.getInstancia().getPuestos();
        return Respuesta.lista(
                new Respuesta("listaPuestos", puestos)
        );
    }

    @PostMapping("/detalle")
    public List<Respuesta> detallePuesto(@RequestParam int idPuesto) {

        PuestoPeajeDto dto = Fachada.getInstancia().obtenerPuesto(idPuesto);

        if (dto == null) {
            return Respuesta.lista(
                    new Respuesta("error", "No existe un puesto con ese ID")
            );
        }

        return Respuesta.lista(
                new Respuesta("detallePuesto", dto)
        );
    }

    @PostMapping("/agregarTarifa")
    public List<Respuesta> agregarTarifa(
            HttpSession sesionHttp,
            @RequestParam int idPuesto,
            @RequestParam double monto,
            @RequestParam int idTipoVehiculo
    ) {

        Administrador admin = (Administrador) sesionHttp.getAttribute("usuarioAdmin");
        if (admin == null) {
            return Respuesta.lista(new Respuesta("error", "Debe estar logueado como administrador"));
        }


        TipoVehiculo tipo = new TipoVehiculo(idTipoVehiculo, "tipo");

        Tarifa nueva = new Tarifa(0, monto, tipo, null);

        Fachada.getInstancia().agregarTarifaATerminal(idPuesto, nueva);

        return Respuesta.lista(
                new Respuesta("tarifaAgregada", "Tarifa agregada correctamente")
        );
    }
}
