package com.brand.voice.controller;

import com.brand.voice.dto.CuentaSocialRequest;
import com.brand.voice.dto.CuentaSocialResponse;
import com.brand.voice.service.CuentaSocialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cuentas-sociales")
@RequiredArgsConstructor
public class CuentaSocialController {

    private final CuentaSocialService cuentaSocialService;

    @PostMapping
    public ResponseEntity<CuentaSocialResponse> create(@RequestBody CuentaSocialRequest request) {
        return ResponseEntity.ok(cuentaSocialService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CuentaSocialResponse>> getAllActive() {
        return ResponseEntity.ok(cuentaSocialService.findAllActive());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaSocialResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(cuentaSocialService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuentaSocialResponse> update(@PathVariable UUID id, @RequestBody CuentaSocialRequest request) {
        return ResponseEntity.ok(cuentaSocialService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLogical(@PathVariable UUID id) {
        cuentaSocialService.deleteLogical(id);
        return ResponseEntity.noContent().build();
    }
}
