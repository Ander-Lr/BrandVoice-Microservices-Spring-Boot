package com.brand.voice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.Map;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CuentaSocialResponse {
    private UUID idCuentaSocial;
    private String nombreCuenta;
    private String usuarioHandle;
    private String imgUsuario;
    private String enlace;
    private String descripcion;
    private Map<String, Object> summary;
    private Boolean estadoActivo;
    private ZonedDateTime fechaCreacion;
    private UUID empresaId;
    
    private boolean hasCredencialesRedSocial;
    private boolean hasCredencialesCorreoRecuperacion;
}
