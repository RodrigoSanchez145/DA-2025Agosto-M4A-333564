package ort.da.Obligatorio.dtos;

import lombok.Getter;
import lombok.Setter;
import ort.da.Obligatorio.dominio.Administrador;


public class AdministradorDto {
    @Getter @Setter
    private String ci;
    @Getter @Setter
    private String nombreCompleto;
    @Getter @Setter
    private boolean logueado;

    public AdministradorDto(Administrador a) {
        this.ci = a.getCi();
        this.nombreCompleto = a.getNombreCompleto();
        this.logueado = a.isLogueado();
    }
}
