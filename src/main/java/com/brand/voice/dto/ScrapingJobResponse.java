package com.brand.voice.dto;

import com.brand.voice.entity.ScrapingJobStatus;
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
public class ScrapingJobResponse {
    private UUID id;
    private ScrapingJobStatus estado;
    private String tipoTarea;
    private Integer progreso;
    private Integer intentoActual;
    private Map<String, Object> resultadoResumen;
    private String mensajeError;
    private ZonedDateTime createdAt;
    private ZonedDateTime startedAt;
    private ZonedDateTime finishedAt;
}
