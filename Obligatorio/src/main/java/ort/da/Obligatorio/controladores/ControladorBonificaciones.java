package ort.da.Obligatorio.controladores;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import ort.da.Obligatorio.dominio.AsignacionDeBonificacion;
import ort.da.Obligatorio.dominio.Bonificacion;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.PuestoPeaje;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

@RestController
@RequestMapping("/bonificaciones")
public class ControladorBonificaciones {

    @GetMapping("/lista")
    public List<Respuesta> listarBonificaciones(HttpSession sesionHttp) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        List<Bonificacion> lista = Fachada.getInstancia().getBonificaciones();

        return Respuesta.lista(
                new Respuesta("listaBonificaciones", lista)
        );
    }

    @GetMapping("/puestos")
    public List<Respuesta> listarPuestos(HttpSession sesionHttp) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        return Respuesta.lista(
                new Respuesta("listaPuestos", Fachada.getInstancia().getPuestos())
        );
    }

    @PostMapping("/buscarPropietario")
    public List<Respuesta> buscarPropietario(
            HttpSession sesionHttp,
            @RequestParam String ciPropietario) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        Propietario p = Fachada.getInstancia().buscarPropietario(ciPropietario);
        if (p == null) {
            return Respuesta.lista(new Respuesta("error", "No existe el propietario"));
        }

        return Respuesta.lista(
                new Respuesta("propietarioEncontrado", p.getNombreCompleto()),
                new Respuesta("estadoActual", p.getEstadoActual().getNombre()),
                new Respuesta("bonificacionesAsignadas", Fachada.getInstancia().obtenerBonificacionesDe(ciPropietario))
        );
    }

    @PostMapping("/asignar")
    public List<Respuesta> asignarBonificacion(
            HttpSession sesionHttp,
            @RequestParam String ciPropietario,
            @RequestParam int idBonificacion,
            @RequestParam int idPuesto) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        try {

            Propietario propietario = Fachada.getInstancia().buscarPropietario(ciPropietario);
            if (propietario == null) {
                return Respuesta.lista(
                        new Respuesta("error", "No existe el propietario")
                );
            }

            Bonificacion bonificacion = Fachada.getInstancia().buscarBonificacion(idBonificacion);
            if (bonificacion == null) {
                return Respuesta.lista(
                        new Respuesta("error", "Debe especificar una bonificación")
                );
            }

            PuestoPeaje puesto = Fachada.getInstancia().buscarPuestoPorId(idPuesto);
            if (puesto == null) {
                return Respuesta.lista(
                        new Respuesta("error", "Debe especificar un puesto")
                );
            }

            AsignacionDeBonificacion ab = new AsignacionDeBonificacion(0,LocalDateTime.now(),propietario,bonificacion,puesto);

            Fachada.getInstancia().asignarBonificacion(ab);

            return Respuesta.lista(
                    new Respuesta("asignacionExitosa", "Bonificación asignada"),
                    new Respuesta("bonificacion", bonificacion.getNombre()),
                    new Respuesta("puesto", puesto.getNombre()),
                    new Respuesta("fecha", ab.getFechaAsignacion())
            );

        } catch (Exception e) {
            return Respuesta.lista(
                    new Respuesta("error", e.getMessage())
            );
        }
    }
}
