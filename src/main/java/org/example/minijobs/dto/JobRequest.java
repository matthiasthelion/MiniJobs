package org.example.minijobs.dto;

import jakarta.validation.constraints.*;
import org.example.minijobs.entity.JobStatus;

import java.math.BigDecimal;

public record JobRequest(
        @NotNull(message = "ID công ty không được để trống")
        Long companyId,

        @NotBlank(message = "Tiêu đề công việc không được để trống")
        @Size(max = 255, message = "Tiêu đề tối đa 255 ký tự")
        String title,

        String description,

        @DecimalMin(value = "0.0", message = "Lương tối thiểu phải >= 0")
        BigDecimal salaryMin,

        @DecimalMin(value = "0.0", message = "Lương tối đa phải >= 0")
        BigDecimal salaryMax,

        @NotBlank(message = "Địa điểm không được để trống")
        @Size(max = 255, message = "Địa điểm tối đa 255 ký tự")
        String location,

        JobStatus status
) {
    @AssertTrue(message = "Lương tối đa phải lớn hơn hoặc bằng lương tối thiểu")
    public boolean isSalaryRangeValid() {
        if (salaryMin == null || salaryMax == null) return true;
        return salaryMax.compareTo(salaryMin) >= 0;
    }
}
