package com.brand.voice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CuentaSocialRequest {
    private String nombreCuenta;
    private String usuarioHandle;
    private String imgUsuario;
    private String enlace;
    private String descripcion;
    private Map<String, Object> summary;
    private UUID empresaId;
    
    // Estos campos vendrán como JSON plano (String) desde el frontend
    // y el backend los encriptará antes de guardarlos.
    private String credencialesRedSocial;
    private String credencialesCorreoRecuperacion;
}
