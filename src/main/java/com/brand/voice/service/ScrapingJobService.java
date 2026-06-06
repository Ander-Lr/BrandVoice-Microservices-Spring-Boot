package com.brand.voice.service;

import com.brand.voice.dto.ScrapingJobResponse;
import com.brand.voice.dto.ScrapingMessage;
import com.brand.voice.entity.CuentaSocial;
import com.brand.voice.entity.Empresa;
import com.brand.voice.entity.ScrapingJob;
import com.brand.voice.entity.ScrapingJobStatus;
import com.brand.voice.entity.User;
import com.brand.voice.repository.CuentaSocialRepository;
import com.brand.voice.repository.ScrapingJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScrapingJobService {

    private final ScrapingJobRepository scrapingJobRepository;
    private final CuentaSocialRepository cuentaSocialRepository;
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name:scraping_exchange}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key:scraping.process}")
    private String routingKey;

    @Transactional
    public ScrapingJobResponse startScraping(UUID cuentaSocialId) {
        User authUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Empresa empresa = authUser.getEmpresa();

        CuentaSocial cuenta = cuentaSocialRepository.findByIdCuentaSocialAndEstadoActivoTrue(cuentaSocialId)
                .orElseThrow(() -> new RuntimeException("Cuenta social no encontrada o inactiva"));

        // Asegurar que la cuenta pertenece a la empresa del usuario
        if (!cuenta.getEmpresa().getIdEmpresa().equals(empresa.getIdEmpresa())) {
            throw new RuntimeException("No tienes permisos para acceder a esta cuenta social");
        }

        // Crear el registro del trabajo
        ScrapingJob job = ScrapingJob.builder()
                .empresa(empresa)
                .user(authUser)
                .cuentaSocial(cuenta)
                .tipoTarea("FULL_SCRAPING") // o lo que corresponda según la lógica de negocio
                .targetUrl(cuenta.getEnlace())
                .targetHandle(cuenta.getUsuarioHandle())
                .estado(ScrapingJobStatus.PENDING)
                .queuedAt(ZonedDateTime.now())
                .build();

        job = scrapingJobRepository.save(job);

        // Crear el mensaje para RabbitMQ
        ScrapingMessage message = ScrapingMessage.builder()
                .jobId(job.getId())
                .cuentaSocialId(cuenta.getIdCuentaSocial())
                .tipoTarea(job.getTipoTarea())
                .targetUrl(job.getTargetUrl())
                .targetHandle(job.getTargetHandle())
                .build();

        // Enviar a la cola
        rabbitTemplate.convertAndSend(exchangeName, routingKey, message);
        
        log.info("ScrapingJob {} enviado a la cola para la cuenta {}", job.getId(), cuenta.getIdCuentaSocial());

        return mapToResponse(job);
    }

    public List<ScrapingJobResponse> getJobsByEmpresa() {
        User authUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return scrapingJobRepository.findByEmpresaIdEmpresaOrderByCreatedAtDesc(authUser.getEmpresa().getIdEmpresa())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ScrapingJobResponse getJobStatus(UUID jobId) {
        User authUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        ScrapingJob job = scrapingJobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job no encontrado"));

        if (!job.getEmpresa().getIdEmpresa().equals(authUser.getEmpresa().getIdEmpresa())) {
            throw new RuntimeException("No tienes permisos para ver este job");
        }

        return mapToResponse(job);
    }

    private ScrapingJobResponse mapToResponse(ScrapingJob job) {
        return ScrapingJobResponse.builder()
                .id(job.getId())
                .estado(job.getEstado())
                .tipoTarea(job.getTipoTarea())
                .progreso(job.getProgreso())
                .intentoActual(job.getIntentoActual())
                .resultadoResumen(job.getResultadoResumen())
                .mensajeError(job.getMensajeError())
                .createdAt(job.getCreatedAt())
                .startedAt(job.getStartedAt())
                .finishedAt(job.getFinishedAt())
                .build();
    }
}
