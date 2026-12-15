package org.example.minijobs.repository;

import org.example.minijobs.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByJobIdAndEmailIgnoreCase(Long jobId, String email);
    List<Application> findByJobId(Long jobId);
}
