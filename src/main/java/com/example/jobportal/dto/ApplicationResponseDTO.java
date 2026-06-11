package com.example.jobportal.dto;

import com.example.jobportal.entity.ApplicationStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponseDTO {
    private Long id;
    private String coverLetter;
    private String cvUrl;
    private LocalDateTime appliedAt;
    private ApplicationStatusEnum status;
    private Long jobId;
    private String jobTitle;
    private Long candidateId;
    private String candidateEmail;
}