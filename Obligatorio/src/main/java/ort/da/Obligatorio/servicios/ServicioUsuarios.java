package ort.da.Obligatorio.servicios;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.Obligatorio.dominio.Administrador;
import ort.da.Obligatorio.dominio.EstadoPropietario;
import ort.da.Obligatorio.dominio.Notificacion;
import ort.da.Obligatorio.dominio.Propietario;
import ort.da.Obligatorio.dominio.Sesion;
import ort.da.Obligatorio.dominio.Usuario;
import ort.da.Obligatorio.dtos.NotificacionDto;

public class ServicioUsuarios {
    @Getter
    private List<Propietario> propietarios = new ArrayList<>();
    private List<Administrador> administradores = new ArrayList<>();
    private ArrayList<Sesion> sesiones = new ArrayList<>();


    public void agregarPropietario(Propietario propietario) {
        propietarios.add(propietario);
    }

    public void agregarAdministrador(Administrador admin) {
        administradores.add(admin);
    }


 
    private Usuario login(String ci, String pwd, List lista){
        Usuario usuario;
        for(Object o:lista){
            usuario = (Usuario)o;
            if(usuario.getCi().equals(ci) && usuario.coincideContrasenia(pwd)){
                return usuario;
            }
        }
        return null;
    }

    public Sesion loginPropietarios(String ci, String contrasenia){
        Sesion sesion = null;
        Propietario propietario = (Propietario) login(ci, contrasenia, propietarios);
        if(propietario!=null){
            sesion = new Sesion(propietario);
            sesiones.add(sesion);
            return sesion;          
        }
        return null;
    }

    public Sesion loginAdministrador(String ci, String contrasenia){
        Sesion sesion = null;
        Administrador administador = (Administrador) login(ci, contrasenia, administradores);
        if(administador!=null){
            sesion = new Sesion(administador);
            sesiones.add(sesion);
            return sesion;          
        }
        return null;
    }

    
    public void logout(Sesion s){
        sesiones.remove(s);   
    }

    public Propietario buscarPropietarioPorCi(String ci) {
        for (Propietario p : propietarios) {
            if (p.getCi().equals(ci)) return p;
        }
        return null;
    }

    public Administrador buscarAdministradorPorCi(String ci) {
        for (Administrador a : administradores) {
            if (a.getCi().equals(ci)) return a;
        }
        return null;
    }

    public List<NotificacionDto> obtenerNotificacionesDto(String ciPropietario) {
        Propietario p = buscarPropietarioPorCi(ciPropietario);
        List<NotificacionDto> res = new ArrayList<>();
        if (p != null){
            for (Notificacion n : p.getNotificaciones()) {
                res.add(new NotificacionDto(n));
            }
        }
        return res;
    }

    public void borrarNotificaciones(String ciPropietario) {
        Propietario p = buscarPropietarioPorCi(ciPropietario);
        if (p != null){
            p.borrarNotificaciones();
        } 
    }

    public void cambiarEstadoPropietario(String ci, EstadoPropietario nuevoEstado) throws Exception {
        Propietario propietario = buscarPropietarioPorCi(ci);
        if (propietario == null) {
            throw new Exception("No existe el propietario");
        }
        if (propietario.getEstadoActual().getNombre().equals(nuevoEstado.getNombre())) {
            throw new Exception("El propietario ya está en estado " + nuevoEstado.getNombre());
        }        
        propietario.cambiarEstado(nuevoEstado);    
        propietario.agregarNotificacion(
            "Se ha cambiado tu estado en el sistema. Tu estado actual es " + nuevoEstado.getNombre()
        );
    }
}
