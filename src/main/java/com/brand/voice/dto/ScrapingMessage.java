package com.brand.voice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ScrapingMessage {
    private UUID jobId;
    private UUID cuentaSocialId;
    private String tipoTarea;
    private String targetUrl;
    private String targetHandle;
}
