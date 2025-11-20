package ort.da.Obligatorio.controladores;

import jakarta.servlet.http.HttpSession;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.Obligatorio.dominio.Administrador;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.servicios.fachada.Fachada;
import ort.da.Obligatorio.utils.Respuesta;

@RestController
@RequestMapping("/acceso")
public class ControladorLogin {

    @PostMapping("/loginPropietario")
    public List<Respuesta> loginPropietario(
            HttpSession sesionHttp,
            @RequestParam String ci,
            @RequestParam String contrasenia) {

        Sesion sesionActual = (Sesion) sesionHttp.getAttribute("sesionProp");
        if (sesionActual != null) {
            return Respuesta.lista(
                    new Respuesta("error", "Ud. ya está logueado"),
                    new Respuesta("pantalla", "menuPropietario.html"));
        }

        Sesion sesion = Fachada.getInstancia().loginProp(ci, contrasenia);

        if (sesion == null) {
            return Respuesta.lista(
                    new Respuesta("error", "Acceso denegado"));
        }

        Propietario p = (Propietario) sesion.getUsuario();

        if (p.getEstadoActual().getNombre().equals("Deshabilitado")) {
            return Respuesta.lista(
                    new Respuesta("error", "Usuario deshabilitado, no puede ingresar al sistema"));
        }

        sesionHttp.setAttribute("sesionProp", sesion);

        return Respuesta.lista(
                new Respuesta("loginExitoso", "menuPropietario.html"));
    }

    @PostMapping("/logoutPropietario")
    public List<Respuesta> logoutPropietario(HttpSession sesionHttp) {
        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesionProp");

        if (sesion != null) {
            Fachada.getInstancia().logout(sesion);
            sesionHttp.removeAttribute("sesionProp");
        }

        return Respuesta.lista(
                new Respuesta("usuarioNoAutenticado", "index.html"));
    }

    @PostMapping("/loginAdmin")
    public List<Respuesta> loginAdmin(
            HttpSession sesionHttp,
            @RequestParam String ci,
            @RequestParam String contrasenia) {

        Administrador adminActual = (Administrador) sesionHttp.getAttribute("sesionAdmin");

        if (adminActual != null && adminActual.isLogueado()) {
            return Respuesta.lista(
                    new Respuesta("error", "Ud. ya está logueado"),
                    new Respuesta("pantalla", "menuAdmin.html"));
        }

        Sesion sesion = Fachada.getInstancia().loginAdmin(ci, contrasenia);

        if (sesion == null) {
            return Respuesta.lista(
                    new Respuesta("error", "Acceso denegado"));
        }

        Administrador admin = (Administrador) sesion.getUsuario();
        admin.setLogueado(true);

        sesionHttp.setAttribute("sesionAdmin", admin);

        return Respuesta.lista(
                new Respuesta("loginExitoso", "menuAdmin.html"));
    }

    @PostMapping("/logoutAdmin")
    public List<Respuesta> logoutAdmin(HttpSession sesionHttp) {
        Administrador admin = (Administrador) sesionHttp.getAttribute("sesionAdmin");

        if (admin != null) {
            admin.setLogueado(false);
            sesionHttp.removeAttribute("sesionAdmin");
        }

        return Respuesta.lista(
                new Respuesta("usuarioNoAutenticado", "index.html"));
    }
}
