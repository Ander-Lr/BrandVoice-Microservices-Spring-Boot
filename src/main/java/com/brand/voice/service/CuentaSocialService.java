package com.brand.voice.service;

import com.brand.voice.dto.CuentaSocialRequest;
import com.brand.voice.dto.CuentaSocialResponse;
import com.brand.voice.entity.CuentaSocial;
import com.brand.voice.entity.Empresa;
import com.brand.voice.repository.CuentaSocialRepository;
import com.brand.voice.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuentaSocialService {

    private final CuentaSocialRepository cuentaSocialRepository;
    private final EmpresaRepository empresaRepository;
    private final EncryptionService encryptionService;

    @Transactional
    public CuentaSocialResponse create(CuentaSocialRequest request) {
        com.brand.voice.entity.User authUser = (com.brand.voice.entity.User) org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Empresa empresa = authUser.getEmpresa();

        CuentaSocial cuenta = CuentaSocial.builder()
                .nombreCuenta(request.getNombreCuenta())
                .usuarioHandle(request.getUsuarioHandle())
                .imgUsuario(request.getImgUsuario())
                .enlace(request.getEnlace())
                .descripcion(request.getDescripcion())
                .summary(request.getSummary())
                .empresa(empresa)
                .estadoActivo(true)
                .credencialesRedSocial(encryptionService.encrypt(request.getCredencialesRedSocial()))
                .credencialesCorreoRecuperacion(encryptionService.encrypt(request.getCredencialesCorreoRecuperacion()))
                .build();

        cuenta = cuentaSocialRepository.save(cuenta);
        return mapToResponse(cuenta);
    }

    public List<CuentaSocialResponse> findAllActive() {
        return cuentaSocialRepository.findAllByEstadoActivoTrue().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CuentaSocialResponse findById(UUID id) {
        CuentaSocial cuenta = cuentaSocialRepository.findByIdCuentaSocialAndEstadoActivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Cuenta social no encontrada o inactiva"));
        return mapToResponse(cuenta);
    }

    @Transactional
    public CuentaSocialResponse update(UUID id, CuentaSocialRequest request) {
        CuentaSocial cuenta = cuentaSocialRepository.findByIdCuentaSocialAndEstadoActivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Cuenta social no encontrada o inactiva"));

        if (request.getNombreCuenta() != null) cuenta.setNombreCuenta(request.getNombreCuenta());
        if (request.getUsuarioHandle() != null) cuenta.setUsuarioHandle(request.getUsuarioHandle());
        if (request.getImgUsuario() != null) cuenta.setImgUsuario(request.getImgUsuario());
        if (request.getEnlace() != null) cuenta.setEnlace(request.getEnlace());
        if (request.getDescripcion() != null) cuenta.setDescripcion(request.getDescripcion());
        if (request.getSummary() != null) cuenta.setSummary(request.getSummary());

        if (request.getCredencialesRedSocial() != null && !request.getCredencialesRedSocial().isEmpty()) {
            cuenta.setCredencialesRedSocial(encryptionService.encrypt(request.getCredencialesRedSocial()));
        }
        
        if (request.getCredencialesCorreoRecuperacion() != null && !request.getCredencialesCorreoRecuperacion().isEmpty()) {
            cuenta.setCredencialesCorreoRecuperacion(encryptionService.encrypt(request.getCredencialesCorreoRecuperacion()));
        }

        cuenta = cuentaSocialRepository.save(cuenta);
        return mapToResponse(cuenta);
    }

    @Transactional
    public void deleteLogical(UUID id) {
        CuentaSocial cuenta = cuentaSocialRepository.findByIdCuentaSocialAndEstadoActivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Cuenta social no encontrada o ya está inactiva"));
        
        // Borrado lógico
        cuenta.setEstadoActivo(false);
        cuentaSocialRepository.save(cuenta);
    }

    private CuentaSocialResponse mapToResponse(CuentaSocial cuenta) {
        return CuentaSocialResponse.builder()
                .idCuentaSocial(cuenta.getIdCuentaSocial())
                .nombreCuenta(cuenta.getNombreCuenta())
                .usuarioHandle(cuenta.getUsuarioHandle())
                .imgUsuario(cuenta.getImgUsuario())
                .enlace(cuenta.getEnlace())
                .descripcion(cuenta.getDescripcion())
                .summary(cuenta.getSummary())
                .estadoActivo(cuenta.getEstadoActivo())
                .fechaCreacion(cuenta.getFechaCreacion())
                .empresaId(cuenta.getEmpresa().getIdEmpresa())
                .hasCredencialesRedSocial(cuenta.getCredencialesRedSocial() != null && cuenta.getCredencialesRedSocial().length > 0)
                .hasCredencialesCorreoRecuperacion(cuenta.getCredencialesCorreoRecuperacion() != null && cuenta.getCredencialesCorreoRecuperacion().length > 0)
                .build();
    }
}
