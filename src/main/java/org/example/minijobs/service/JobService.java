package org.example.minijobs.service;

import lombok.RequiredArgsConstructor;
import org.example.minijobs.dto.JobRequest;
import org.example.minijobs.dto.JobResponse;
import org.example.minijobs.entity.Company;
import org.example.minijobs.entity.Job;
import org.example.minijobs.entity.JobStatus;
import org.example.minijobs.exception.ResourceNotFoundException;
import org.example.minijobs.repository.CompanyRepository;
import org.example.minijobs.repository.JobRepository;
import org.example.minijobs.specification.JobSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    @Transactional
    public JobResponse createJob(JobRequest request) {
        Company company = companyRepository.findById(request.companyId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với ID: " + request.companyId()));

        Job job = new Job();
        job.setCompany(company);
        mapRequestToJob(request, job);
        return JobResponse.fromEntity(jobRepository.save(job));
    }

    @Transactional(readOnly = true)
    public Page<JobResponse> searchJobs(String keyword, String location, JobStatus status, Pageable pageable) {
        return jobRepository.findAll(JobSpecification.filterJobs(keyword, location, status), pageable)
                .map(JobResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công việc với ID: " + id));
        return JobResponse.fromEntity(job);
    }

    @Transactional
    public JobResponse updateJob(Long id, JobRequest request) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công việc với ID: " + id));

        if (!job.getCompany().getId().equals(request.companyId())) {
            Company company = companyRepository.findById(request.companyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với ID: " + request.companyId()));
            job.setCompany(company);
        }

        mapRequestToJob(request, job);
        return JobResponse.fromEntity(jobRepository.save(job));
    }

    @Transactional
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy công việc với ID: " + id);
        }
        jobRepository.deleteById(id);
    }

    private void mapRequestToJob(JobRequest request, Job job) {
        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setSalaryMin(request.salaryMin());
        job.setSalaryMax(request.salaryMax());
        job.setLocation(request.location());
        job.setStatus(request.status() != null ? request.status() : JobStatus.OPEN);
    }
}
