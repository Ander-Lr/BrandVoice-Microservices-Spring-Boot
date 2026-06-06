package com.brand.voice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmpresaRequest {
    private String nombreEmpresa;
    private String razonSocial;
    private String ruc;
    private String ciudad;
    private String pais;
    private String direccion;
    private String correoContacto;
    private String logoUrl;
    private String sector;
    private String sitioWeb;
    private String telefono;
}
