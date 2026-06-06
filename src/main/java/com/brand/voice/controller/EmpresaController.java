package com.brand.voice.controller;

import com.brand.voice.dto.EmpresaRequest;
import com.brand.voice.entity.Empresa;
import com.brand.voice.service.EmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/empresas")
@RequiredArgsConstructor
public class EmpresaController {

    private final EmpresaService empresaService;

    @PostMapping
    public ResponseEntity<Empresa> createEmpresa(@RequestBody EmpresaRequest request, Principal principal) {
        String userEmail = principal != null ? principal.getName() : null;
        return ResponseEntity.ok(empresaService.createEmpresa(request, userEmail));
    }
}
