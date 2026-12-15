package org.example.minijobs.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.minijobs.dto.ApplicationRequest;
import org.example.minijobs.dto.ApplicationResponse;
import org.example.minijobs.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs/{id}/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<ApplicationResponse> apply(
            @PathVariable("id") Long jobId,
            @Valid @RequestBody ApplicationRequest request) {
        ApplicationResponse response = applicationService.applyForJob(jobId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
