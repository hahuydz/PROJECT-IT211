package com.example.jobportal.dto;

import com.example.jobportal.entity.JobStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPostingResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String salaryRange;
    private JobStatusEnum status;
    private Long employerId;
    private String employerEmail;
    private LocalDateTime createdAt;
}