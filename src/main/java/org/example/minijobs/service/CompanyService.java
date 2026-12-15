package org.example.minijobs.service;

import lombok.RequiredArgsConstructor;
import org.example.minijobs.dto.CompanyRequest;
import org.example.minijobs.dto.CompanyResponse;
import org.example.minijobs.entity.Company;
import org.example.minijobs.exception.ResourceNotFoundException;
import org.example.minijobs.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    @Transactional
    public CompanyResponse createCompany(CompanyRequest request) {
        Company company = new Company();
        company.setName(request.name());
        company.setAddress(request.address());
        company.setWebsite(request.website());
        return CompanyResponse.fromEntity(companyRepository.save(company));
    }

    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll().stream()
                .map(CompanyResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với ID: " + id));
        return CompanyResponse.fromEntity(company);
    }

    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyRequest request) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với ID: " + id));
        company.setName(request.name());
        company.setAddress(request.address());
        company.setWebsite(request.website());
        return CompanyResponse.fromEntity(companyRepository.save(company));
    }

    @Transactional
    public void deleteCompany(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy công ty với ID: " + id);
        }
        companyRepository.deleteById(id);
    }
}
