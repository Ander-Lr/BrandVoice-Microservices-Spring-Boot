package com.brand.voice.service;

import com.brand.voice.dto.EmpresaRequest;
import com.brand.voice.entity.Empresa;
import com.brand.voice.entity.User;
import com.brand.voice.repository.EmpresaRepository;
import com.brand.voice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmpresaService {

    private final EmpresaRepository empresaRepository;
    private final UserRepository userRepository;

    @Transactional
    public Empresa createEmpresa(EmpresaRequest request, String userEmail) {
        Empresa empresa = Empresa.builder()
                .nombreEmpresa(request.getNombreEmpresa())
                .razonSocial(request.getRazonSocial())
                .ruc(request.getRuc())
                .ciudad(request.getCiudad())
                .pais(request.getPais())
                .direccion(request.getDireccion())
                .correoContacto(request.getCorreoContacto())
                .logoUrl(request.getLogoUrl())
                .sector(request.getSector())
                .sitioWeb(request.getSitioWeb())
                .telefono(request.getTelefono())
                .estadoActivo(true)
                .build();
        
        empresa = empresaRepository.save(empresa);

        if (userEmail != null) {
            User user = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            user.setEmpresa(empresa);
            userRepository.save(user);
        }

        return empresa;
    }
}
