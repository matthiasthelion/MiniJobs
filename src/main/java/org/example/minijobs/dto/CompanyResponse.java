package org.example.minijobs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.example.minijobs.entity.Company;
import java.time.LocalDateTime;

public record CompanyResponse(
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Long id,
        String name,
        String address,
        String website,
        LocalDateTime createdAt
) {
    public static CompanyResponse fromEntity(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getAddress(),
                company.getWebsite(),
                company.getCreatedAt()
        );
    }
}
