package org.example.minijobs.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.example.minijobs.dto.ApplicationRequest;
import org.example.minijobs.dto.ApplicationResponse;
import org.example.minijobs.entity.Application;
import org.example.minijobs.entity.Job;
import org.example.minijobs.entity.JobStatus;
import org.example.minijobs.exception.DuplicateResourceException;
import org.example.minijobs.exception.ResourceNotFoundException;
import org.example.minijobs.repository.ApplicationRepository;
import org.example.minijobs.repository.JobRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    @Transactional
    public ApplicationResponse applyForJob(Long jobId, ApplicationRequest request) {
        // 1. Kiểm tra Job tồn tại -> 404 Not Found
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công việc với ID: " + jobId));

        // 2. Kiểm tra trạng thái Job -> từ chối nếu CLOSED (400 Bad Request)
        if (job.getStatus() == JobStatus.CLOSED) {
            try {
                throw new BadRequestException("Công việc này đã đóng, không thể nộp hồ sơ.");
            } catch (BadRequestException e) {
                throw new RuntimeException(e);
            }
        }

        // 3. Kiểm tra trùng email trong cùng 1 Job -> 409 Conflict
        if (applicationRepository.existsByJobIdAndEmailIgnoreCase(jobId, request.email())) {
            throw new DuplicateResourceException("Email này đã ứng tuyển vào vị trí này trước đó.");
        }

        // 4. Lưu hồ sơ
        Application application = Application.builder()
                .job(job)
                .fullName(request.fullName().trim())
                .email(request.email().trim().toLowerCase())
                .cvUrl(request.cvUrl().trim())
                .build();

        Application saved = applicationRepository.save(application);

        return new ApplicationResponse(
                saved.getId(),
                job.getId(),
                job.getTitle(),
                saved.getFullName(),
                saved.getEmail(),
                saved.getCvUrl(),
                saved.getAppliedAt()
        );
    }
}
