package ort.da.Obligatorio.dominio;

import lombok.Getter;
import java.time.LocalDateTime;

public class Notificacion {
    private int id;
    @Getter
    private LocalDateTime fechaHora;
    @Getter
    private String mensaje;

    public Notificacion(int id, String mensaje) {
        this.id = id;
        this.mensaje = mensaje;
        this.fechaHora = LocalDateTime.now();
    }

    public Notificacion(String mensaje) {
        this.mensaje = mensaje;
        this.fechaHora = LocalDateTime.now();
        this.id = 0; // se asigna después si corresponde
    }

    public String getMensajeFormateado() {
        return "[" + fechaHora + "] " + mensaje;
    }

    
}
