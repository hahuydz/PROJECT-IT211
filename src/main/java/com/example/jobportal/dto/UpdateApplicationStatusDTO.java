package com.example.jobportal.dto;

import com.example.jobportal.entity.ApplicationStatusEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateApplicationStatusDTO {
    @NotNull(message = "Status is required")
    private ApplicationStatusEnum status;
}