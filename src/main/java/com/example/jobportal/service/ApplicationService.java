package com.example.jobportal.service;

import com.example.jobportal.dto.ApplicationRequestDTO;
import com.example.jobportal.dto.ApplicationResponseDTO;
import com.example.jobportal.dto.UpdateApplicationStatusDTO;
import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.ApplicationStatusEnum;
import com.example.jobportal.entity.JobPosting;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobPostingRepository;
import com.example.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobPostingRepository jobPostingRepository;

    @Transactional
    public ApplicationResponseDTO applyForJob(String candidateEmail, ApplicationRequestDTO request) {
        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        JobPosting job = jobPostingRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // Check if already applied
        if (applicationRepository.findByCandidateAndJob(candidate, job).isPresent()) {
            throw new RuntimeException("You have already applied for this job");
        }

        Application application = new Application();
        application.setCandidate(candidate);
        application.setJob(job);
        application.setCoverLetter(request.getCoverLetter());
        application.setCvUrl(candidate.getCvUrl());
        application.setStatus(ApplicationStatusEnum.PENDING);

        Application saved = applicationRepository.save(application);
        return mapToDTO(saved);
    }

    @Transactional
    public ApplicationResponseDTO updateApplicationStatus(Long applicationId, UpdateApplicationStatusDTO request) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setStatus(request.getStatus());
        return mapToDTO(applicationRepository.save(application));
    }

    public Page<ApplicationResponseDTO> getMyApplications(String candidateEmail, Pageable pageable) {
        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
        return applicationRepository.findByCandidate(candidate, pageable)
                .map(this::mapToDTO);
    }

    public Page<ApplicationResponseDTO> getApplicationsForEmployer(String employerEmail, Pageable pageable) {
        User employer = userRepository.findByEmail(employerEmail)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        return applicationRepository.findByJob_Employer(employer, pageable)
                .map(this::mapToDTO);
    }

    private ApplicationResponseDTO mapToDTO(Application application) {
        return ApplicationResponseDTO.builder()
                .id(application.getId())
                .coverLetter(application.getCoverLetter())
                .cvUrl(application.getCvUrl())
                .appliedAt(application.getAppliedAt())
                .status(application.getStatus())
                .jobId(application.getJob().getId())
                .jobTitle(application.getJob().getTitle())
                .candidateId(application.getCandidate().getId())
                .candidateEmail(application.getCandidate().getEmail())
                .build();
    }
}