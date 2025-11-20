package ort.da.Obligatorio.controladores;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.dominio.Bonificacion;
import ort.da.Obligatorio.dtos.*;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

@RestController
@RequestMapping("/propietarios")
public class ControladorPropietario {

    private Fachada f = Fachada.getInstancia();

    @GetMapping("/tablero")
    public List<Respuesta> tablero(HttpSession session) {

        Sesion sesion = (Sesion) session.getAttribute("sesionProp");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        Propietario p = (Propietario) sesion.getUsuario();

        PropietarioDto propietario = new PropietarioDto(p);
        List<Bonificacion> bonificaciones = f.obtenerBonificacionesDe(p.getCi());
        List<VehiculoDto> vehiculos = f.obtenerVehiculosDe(p.getCi());
        List<TransitoDto> transitos = f.obtenerTransitosDe(p.getCi());
        List<NotificacionDto> notificaciones = f.obtenerNotificaciones(p.getCi());

        return Respuesta.lista(
            new Respuesta("propietario", propietario),
            new Respuesta("bonificaciones", bonificaciones),
            new Respuesta("vehiculos", vehiculos),
            new Respuesta("transitos", transitos),
            new Respuesta("notificaciones", notificaciones)
        );
    }

    @PostMapping("/borrarNotificaciones")
    public List<Respuesta> borrarNotificaciones(HttpSession session) {

        Sesion sesion = (Sesion) session.getAttribute("sesionProp");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        Propietario p = (Propietario) sesion.getUsuario();
        f.borrarNotificaciones(p.getCi());

        return Respuesta.lista(
            new Respuesta("notificacionesBorradas", true)
        );
    }
}
