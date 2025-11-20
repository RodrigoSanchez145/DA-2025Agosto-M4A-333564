package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Notificacion;


public class NotificacionDto {    
    @Getter @Setter
    private String fechaHora;
    @Getter @Setter
    private String mensaje;

    public NotificacionDto(Notificacion n) {
        this.fechaHora = n.getFechaHora().toString();
        this.mensaje = n.getMensajeFormateado();
    }
}
