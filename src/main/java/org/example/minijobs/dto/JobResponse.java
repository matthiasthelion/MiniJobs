package org.example.minijobs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.example.minijobs.entity.Job;
import org.example.minijobs.entity.JobStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record JobResponse(
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Long id,
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Long companyId,
        String companyName,
        String title,
        String description,
        BigDecimal salaryMin,
        BigDecimal salaryMax,
        String location,
        JobStatus status,
        LocalDateTime createdAt
) {
    public static JobResponse fromEntity(Job job) {
        return new JobResponse(
                job.getId(),
                job.getCompany().getId(),
                job.getCompany().getName(),
                job.getTitle(),
                job.getDescription(),
                job.getSalaryMin(),
                job.getSalaryMax(),
                job.getLocation(),
                job.getStatus(),
                job.getCreatedAt()
        );
    }
}
