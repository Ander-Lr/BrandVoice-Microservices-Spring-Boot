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
@Table(name = "cuentas_sociales")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaSocial {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cuenta_social", updatable = false, nullable = false)
    private UUID idCuentaSocial;

    @Column(name = "nombre_cuenta", length = 120, nullable = false)
    private String nombreCuenta;

    @Column(name = "usuario_handle", length = 120)
    private String usuarioHandle;

    @Column(name = "img_usuario", columnDefinition = "TEXT")
    private String imgUsuario;

    @Column(columnDefinition = "TEXT")
    private String enlace;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> summary;

    @Column(name = "credenciales_red_social")
    private byte[] credencialesRedSocial;

    @Column(name = "credenciales_correo_recuperacion")
    private byte[] credencialesCorreoRecuperacion;

    @Column(name = "estado_activo")
    @Builder.Default
    private Boolean estadoActivo = true;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private ZonedDateTime fechaCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;
}
