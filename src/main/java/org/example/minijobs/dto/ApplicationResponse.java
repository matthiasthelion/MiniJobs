package org.example.minijobs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.example.minijobs.entity.Application;

import java.time.LocalDateTime;

public record ApplicationResponse(
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Long id,
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Long jobId,
        String jobTitle,
        String fullName,
        String email,
        String cvUrl,
        LocalDateTime appliedAt
) {
    public static ApplicationResponse fromEntity(Application app) {
        return new ApplicationResponse(
                app.getId(),
                app.getJob().getId(),
                app.getJob().getTitle(),
                app.getFullName(),
                app.getEmail(),
                app.getCvUrl(),
                app.getAppliedAt()
        );
    }
}
