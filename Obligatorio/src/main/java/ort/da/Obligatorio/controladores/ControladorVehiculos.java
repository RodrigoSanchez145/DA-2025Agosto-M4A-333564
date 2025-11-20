package ort.da.Obligatorio.controladores;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.dominio.TipoVehiculo;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

@RestController
@RequestMapping("/vehiculos")
public class ControladorVehiculos {

    private Fachada f = Fachada.getInstancia();

    @GetMapping("/listarTipos")
    public List<Respuesta> listarTipos(HttpSession session){
        Sesion sesion = (Sesion) session.getAttribute("sesionProp");

        if(sesion == null)
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));

        List<TipoVehiculo> lista = f.getTiposVehiculo();

        return Respuesta.lista(
                new Respuesta("listaTipos", lista)
        );
    }
    
    @PostMapping("/registrar")
    public List<Respuesta> registrarVehiculo(
            HttpSession session,
            @RequestParam String matricula,
            @RequestParam String modelo,
            @RequestParam String color,
            @RequestParam int idTipoVehiculo
    ) {
        Sesion sesion = (Sesion) session.getAttribute("sesionProp");
        if (sesion == null) {
            return Respuesta.lista(new Respuesta("usuarioNoAutenticado", null));
        }

        Propietario p = (Propietario) sesion.getUsuario();

        try {
            f.registrarVehiculo(matricula, modelo, color, idTipoVehiculo, p.getCi());

            return Respuesta.lista(
                new Respuesta("registroExitoso", "Vehículo registrado correctamente")
            );

        } catch (Exception e) {
            return Respuesta.lista(
                new Respuesta("error", e.getMessage())
            );
        }
    }
}
