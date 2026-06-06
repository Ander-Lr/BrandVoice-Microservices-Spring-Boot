package com.brand.voice.controller;

import com.brand.voice.dto.ScrapingJobResponse;
import com.brand.voice.service.ScrapingJobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/scraping")
@RequiredArgsConstructor
public class ScrapingJobController {

    private final ScrapingJobService scrapingJobService;

    @PostMapping("/start/{cuentaSocialId}")
    public ResponseEntity<ScrapingJobResponse> startScraping(@PathVariable UUID cuentaSocialId) {
        return ResponseEntity.ok(scrapingJobService.startScraping(cuentaSocialId));
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<ScrapingJobResponse>> getMyJobs() {
        return ResponseEntity.ok(scrapingJobService.getJobsByEmpresa());
    }

    @GetMapping("/jobs/{jobId}")
    public ResponseEntity<ScrapingJobResponse> getJobStatus(@PathVariable UUID jobId) {
        return ResponseEntity.ok(scrapingJobService.getJobStatus(jobId));
    }
}
