package com.brand.voice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.ZonedDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "scraping_jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScrapingJob {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuenta_social_id")
    private CuentaSocial cuentaSocial;

    @Column(name = "tipo_tarea", length = 50, nullable = false)
    private String tipoTarea;

    @Column(name = "target_url", columnDefinition = "TEXT")
    private String targetUrl;

    @Column(name = "target_handle", length = 120)
    private String targetHandle;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> parametros;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private ScrapingJobStatus estado;

    @Builder.Default
    private Integer prioridad = 5;

    @Builder.Default
    private Integer progreso = 0;

    @Column(name = "intento_actual")
    @Builder.Default
    private Integer intentoActual = 0;

    @Column(name = "max_intentos")
    @Builder.Default
    private Integer maxIntentos = 3;

    @Column(name = "mensaje_error", columnDefinition = "TEXT")
    private String mensajeError;

    @Column(name = "codigo_error", length = 50)
    private String codigoError;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "resultado_resumen", columnDefinition = "jsonb")
    private Map<String, Object> resultadoResumen;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "queued_at")
    private ZonedDateTime queuedAt;

    @Column(name = "started_at")
    private ZonedDateTime startedAt;

    @Column(name = "finished_at")
    private ZonedDateTime finishedAt;

    @Column(name = "worker_id", length = 100)
    private String workerId;
}
