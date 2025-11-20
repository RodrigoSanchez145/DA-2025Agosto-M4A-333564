package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Sesion;
import java.text.SimpleDateFormat;


public class SesionDto {
    @Getter @Setter
    private String fechaIngreso;
    @Getter @Setter
    private String usuario;
    @Getter @Setter
    private String nombreCompleto;

    public SesionDto(Sesion sesion) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        this.fechaIngreso = sdf.format(sesion.getFechaIngreso());
        this.usuario = sesion.getUsuario().getCi();
        this.nombreCompleto = sesion.getUsuario().getNombreCompleto();
    }
}
