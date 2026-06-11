package com.example.jobportal.repository;

import com.example.jobportal.entity.JobPosting;
import com.example.jobportal.entity.JobStatusEnum;
import com.example.jobportal.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {
    Page<JobPosting> findByEmployer(User employer, Pageable pageable);
    Page<JobPosting> findByStatus(JobStatusEnum status, Pageable pageable);
    List<JobPosting> findByEmployerAndStatus(User employer, JobStatusEnum status);
}