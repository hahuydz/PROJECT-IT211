package com.example.jobportal.controller;

import com.example.jobportal.dto.ApplicationResponseDTO;
import com.example.jobportal.dto.JobPostingRequestDTO;
import com.example.jobportal.dto.JobPostingResponseDTO;
import com.example.jobportal.dto.UpdateApplicationStatusDTO;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employer")
@RequiredArgsConstructor
public class EmployerController {

    private final JobService jobService;
    private final ApplicationService applicationService;

    @PostMapping("/jobs")
    public ResponseEntity<JobPostingResponseDTO> createJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody JobPostingRequestDTO request) {
        return ResponseEntity.ok(jobService.createJob(userDetails.getUsername(), request));
    }

    @GetMapping("/jobs")
    public ResponseEntity<Page<JobPostingResponseDTO>> getMyJobs(
            @AuthenticationPrincipal UserDetails userDetails,
            Pageable pageable) {
        return ResponseEntity.ok(jobService.getJobsByEmployer(userDetails.getUsername(), pageable));
    }

    @GetMapping("/applications")
    public ResponseEntity<Page<ApplicationResponseDTO>> getApplications(
            @AuthenticationPrincipal UserDetails userDetails,
            Pageable pageable) {
        return ResponseEntity.ok(applicationService.getApplicationsForEmployer(userDetails.getUsername(), pageable));
    }

    @PutMapping("/applications/{applicationId}/status")
    public ResponseEntity<ApplicationResponseDTO> updateApplicationStatus(
            @PathVariable Long applicationId,
            @Valid @RequestBody UpdateApplicationStatusDTO request) {
        return ResponseEntity.ok(applicationService.updateApplicationStatus(applicationId, request));
    }
}