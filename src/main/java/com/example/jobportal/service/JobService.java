package com.example.jobportal.service;

import com.example.jobportal.dto.JobPostingRequestDTO;
import com.example.jobportal.dto.JobPostingResponseDTO;
import com.example.jobportal.entity.JobPosting;
import com.example.jobportal.entity.JobStatusEnum;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.JobPostingRepository;
import com.example.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobPostingRepository jobPostingRepository;
    private final UserRepository userRepository;

    @Transactional
    public JobPostingResponseDTO createJob(String employerEmail, JobPostingRequestDTO request) {
        User employer = userRepository.findByEmail(employerEmail)
                .orElseThrow(() -> new RuntimeException("Employer not found"));

        JobPosting job = new JobPosting();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setSalaryRange(request.getSalaryRange());
        job.setStatus(JobStatusEnum.PENDING_APPROVAL);
        job.setEmployer(employer);

        JobPosting saved = jobPostingRepository.save(job);

        return mapToDTO(saved);
    }

    @Transactional
    public JobPostingResponseDTO updateJobStatus(Long jobId, JobStatusEnum status) {
        JobPosting job = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        job.setStatus(status);
        return mapToDTO(jobPostingRepository.save(job));
    }

    public Page<JobPostingResponseDTO> getAllJobs(Pageable pageable) {
        return jobPostingRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<JobPostingResponseDTO> getJobsByEmployer(String employerEmail, Pageable pageable) {
        User employer = userRepository.findByEmail(employerEmail)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        return jobPostingRepository.findByEmployer(employer, pageable)
                .map(this::mapToDTO);
    }

    public Page<JobPostingResponseDTO> getApprovedJobs(Pageable pageable) {
        return jobPostingRepository.findByStatus(JobStatusEnum.APPROVED, pageable)
                .map(this::mapToDTO);
    }

    private JobPostingResponseDTO mapToDTO(JobPosting job) {
        return JobPostingResponseDTO.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .salaryRange(job.getSalaryRange())
                .status(job.getStatus())
                .employerId(job.getEmployer().getId())
                .employerEmail(job.getEmployer().getEmail())
                .createdAt(job.getCreatedAt())
                .build();
    }
}