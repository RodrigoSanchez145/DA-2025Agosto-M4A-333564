package ort.da.Obligatorio.controladores;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import ort.da.Obligatorio.dominio.*;
import ort.da.Obligatorio.dtos.PuestoPeajeDto;
import ort.da.Obligatorio.dtos.TransitoDto;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transitos")
public class ControladorTransito {

    @PostMapping("/listarPuestos")
    public List<Respuesta> listarPuestos(HttpSession sesionHttp) {

        Administrador admin = (Administrador) sesionHttp.getAttribute("usuarioAdmin");

        if (admin == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));
        }

        return Respuesta.lista(
            new Respuesta("listarPuestos", Fachada.getInstancia().getPuestos())
        );
    }


    @PostMapping("/listarTarifas")
    public List<Respuesta> listarTarifas(HttpSession sesionHttp, @RequestParam int idPuesto) {

        Administrador admin = (Administrador) sesionHttp.getAttribute("usuarioAdmin");

        if (admin == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));
        }

        PuestoPeajeDto puesto = Fachada.getInstancia().obtenerPuesto(idPuesto);
        if (puesto == null) {
            return Respuesta.lista(new Respuesta("error", "No existe el puesto."));
        }

        return Respuesta.lista(
            new Respuesta("listarTarifas", puesto.getTarifas())
        );
    }


    @PostMapping("/emular")
    public List<Respuesta> emularTransito(
            HttpSession sesionHttp,
            @RequestParam int idPuesto,
            @RequestParam String matricula,
            @RequestParam String fecha
    ) {

        Administrador admin = (Administrador) sesionHttp.getAttribute("usuarioAdmin");

        if (admin == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));
        }

        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime fechaHora = LocalDateTime.parse(fecha, fmt);

            TransitoDto transito = Fachada.getInstancia()
                                          .registrarTransito(idPuesto, matricula, fechaHora);

            if (transito == null) {
                return Respuesta.lista(new Respuesta("error", "No se pudo registrar el tránsito"));
            }

            return Respuesta.lista(
                new Respuesta("transitoRegistrado", transito),
                new Respuesta("mostrarResultado", "transitoResultado.html")
            );

        } catch (Exception e) {
            return Respuesta.lista(
                new Respuesta("error", e.getMessage())
            );
        }
    }



    @PostMapping("/listarPropietario")
    public List<Respuesta> listarTransitosPorProp(HttpSession sesionHttp, @RequestParam String ci) {

        Propietario prop = (Propietario) sesionHttp.getAttribute("sesionPropietario");
        Administrador admin = (Administrador) sesionHttp.getAttribute("usuarioAdmin");

        if (prop == null && admin == null)
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));

        List<TransitoDto> lista = Fachada.getInstancia().obtenerTransitosDe(ci);

        return Respuesta.lista(new Respuesta("listarTransitos", lista));
    }

}

