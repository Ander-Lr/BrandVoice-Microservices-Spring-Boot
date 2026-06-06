package com.brand.voice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "empresas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_empresa", updatable = false, nullable = false)
    private UUID idEmpresa;

    @Column(length = 80)
    private String ciudad;

    @Column(name = "correo_contacto", length = 120)
    private String correoContacto;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private ZonedDateTime createdAt;

    @Column(columnDefinition = "TEXT")
    private String direccion;

    @Column(name = "estado_activo")
    @Builder.Default
    private Boolean estadoActivo = true;

    @Column(name = "logo_url", columnDefinition = "TEXT")
    private String logoUrl;

    @Column(name = "nombre_empresa", length = 120, nullable = false)
    private String nombreEmpresa;

    @Column(length = 80)
    private String pais;

    @Column(name = "razon_social", length = 150)
    private String razonSocial;

    @Column(length = 20)
    private String ruc;

    @Column(length = 80)
    private String sector;

    @Column(name = "sitio_web", columnDefinition = "TEXT")
    private String sitioWeb;

    @Column(length = 30)
    private String telefono;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;
}
