package ort.da.Obligatorio.controladores;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;

import ort.da.Obligatorio.dominio.EstadoPropietario;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

@RestController
@RequestMapping("/estados")
public class ControladorEstado {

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
            return Respuesta.lista(
                    new Respuesta("error", "No existe el propietario")
            );
        }

        return Respuesta.lista(
                new Respuesta("propietarioEncontrado", p.getNombreCompleto()),
                new Respuesta("estadoActual", p.getEstadoActual().getNombre())
        );
    }



    @GetMapping("/listaEstados")
    public List<Respuesta> listarEstados(HttpSession sesionHttp) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        List<EstadoPropietario> estados = Fachada.getInstancia().getEstados();

        return Respuesta.lista(
                new Respuesta("listaEstados", estados)
        );
    }



    @PostMapping("/cambiarEstado")
    public List<Respuesta> cambiarEstado(
            HttpSession sesionHttp,
            @RequestParam String ciPropietario,
            @RequestParam String nuevoEstado) {

        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionAdmin");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        try {
            Propietario p = Fachada.getInstancia().buscarPropietario(ciPropietario);

            if (p == null) {
                return Respuesta.lista(
                        new Respuesta("error", "No existe el propietario")
                );
            }

            EstadoPropietario estado = Fachada.getInstancia().buscarEstadoPorNombre(nuevoEstado);
            if (estado == null) {
                return Respuesta.lista(
                        new Respuesta("error", "Estado inválido")
                );
            }


            Fachada.getInstancia().cambiarEstadoPropietario(ciPropietario, estado);

            return Respuesta.lista(
                    new Respuesta("cambioExitoso", "Estado actualizado correctamente"),
                    new Respuesta("estadoNuevo", estado.getNombre())
            );

        } catch (Exception e) {
            return Respuesta.lista(new Respuesta("error", e.getMessage()));
        }
    }
}
