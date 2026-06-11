package com.example.jobportal.controller;

import com.example.jobportal.dto.ApplicationRequestDTO;
import com.example.jobportal.dto.ApplicationResponseDTO;
import com.example.jobportal.dto.JobPostingResponseDTO;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.CloudinaryService;
import com.example.jobportal.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
@RequiredArgsConstructor
public class CandidateController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final CloudinaryService cloudinaryService;
    private final UserRepository userRepository;

    @GetMapping("/jobs")
    public ResponseEntity<Page<JobPostingResponseDTO>> getApprovedJobs(Pageable pageable) {
        return ResponseEntity.ok(jobService.getApprovedJobs(pageable));
    }

    @PostMapping("/applications")
    public ResponseEntity<ApplicationResponseDTO> applyForJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ApplicationRequestDTO request) {
        return ResponseEntity.ok(applicationService.applyForJob(userDetails.getUsername(), request));
    }

    @GetMapping("/applications")
    public ResponseEntity<Page<ApplicationResponseDTO>> getMyApplications(
            @AuthenticationPrincipal UserDetails userDetails,
            Pageable pageable) {
        return ResponseEntity.ok(applicationService.getMyApplications(userDetails.getUsername(), pageable));
    }

    @PostMapping("/cv/upload")
    public ResponseEntity<Map<String, String>> uploadCV(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam("file") MultipartFile file) throws IOException {

        String cvUrl = cloudinaryService.uploadFile(file);

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setCvUrl(cvUrl);
        userRepository.save(user);

        Map<String, String> response = new HashMap<>();
        response.put("message", "CV uploaded successfully");
        response.put("cvUrl", cvUrl);
        return ResponseEntity.ok(response);
    }
}