package com.brand.voice.repository;

import com.brand.voice.entity.ScrapingJob;
import com.brand.voice.entity.ScrapingJobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ScrapingJobRepository extends JpaRepository<ScrapingJob, UUID> {
    List<ScrapingJob> findByEmpresaIdEmpresaOrderByCreatedAtDesc(UUID empresaId);
    List<ScrapingJob> findByEstado(ScrapingJobStatus estado);
}
