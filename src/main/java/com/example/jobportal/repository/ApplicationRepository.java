package com.example.jobportal.repository;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.ApplicationStatusEnum;
import com.example.jobportal.entity.JobPosting;
import com.example.jobportal.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    Page<Application> findByCandidate(User candidate, Pageable pageable);
    Page<Application> findByJob(JobPosting job, Pageable pageable);
    Page<Application> findByJob_Employer(User employer, Pageable pageable);
    Optional<Application> findByCandidateAndJob(User candidate, JobPosting job);
    List<Application> findByJobAndStatus(JobPosting job, ApplicationStatusEnum status);
    long countByJobAndStatus(JobPosting job, ApplicationStatusEnum status);
}