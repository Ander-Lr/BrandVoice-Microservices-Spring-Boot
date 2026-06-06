package com.brand.voice.repository;

import com.brand.voice.entity.CuentaSocial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CuentaSocialRepository extends JpaRepository<CuentaSocial, UUID> {
    List<CuentaSocial> findAllByEstadoActivoTrue();
    Optional<CuentaSocial> findByIdCuentaSocialAndEstadoActivoTrue(UUID id);
}
