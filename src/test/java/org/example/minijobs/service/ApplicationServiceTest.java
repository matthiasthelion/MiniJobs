package org.example.minijobs.service;

import org.example.minijobs.dto.ApplicationRequest;
import org.example.minijobs.dto.ApplicationResponse;
import org.example.minijobs.entity.Application;
import org.example.minijobs.entity.Job;
import org.example.minijobs.entity.JobStatus;
import org.example.minijobs.exception.BadRequestException;
import org.example.minijobs.exception.DuplicateResourceException;
import org.example.minijobs.exception.ResourceNotFoundException;
import org.example.minijobs.repository.ApplicationRepository;
import org.example.minijobs.repository.JobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {

    @Mock
    private ApplicationRepository applicationRepository;

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private ApplicationService applicationService;

    private Job openJob;
    private Job closedJob;
    private ApplicationRequest validRequest;

    @BeforeEach
    void setUp() {
        openJob = Job.builder()
                .id(1L)
                .title("Backend Java Developer")
                .status(JobStatus.OPEN)
                .build();

        closedJob = Job.builder()
                .id(2L)
                .title("Frontend React Developer")
                .status(JobStatus.CLOSED)
                .build();

        validRequest = new ApplicationRequest(
                "Nguyen Van A",
                "vana@example.com",
                "https://google.com"
        );
    }

    @Test
    @DisplayName("Test 1: Nộp hồ sơ thành công khi Job đang OPEN và email chưa từng nộp")
    void applyForJob_Success() {
        when(jobRepository.findById(1L)).thenReturn(Optional.of(openJob));
        when(applicationRepository.existsByJobIdAndEmailIgnoreCase(1L, "vana@example.com")).thenReturn(false);

        Application savedApp = Application.builder()
                .id(100L)
                .job(openJob)
                .fullName("Nguyen Van A")
                .email("vana@example.com")
                .cvUrl("https://google.com")
                .appliedAt(LocalDateTime.now())
                .build();
        when(applicationRepository.save(any(Application.class))).thenReturn(savedApp);

        ApplicationResponse response = applicationService.applyForJob(1L, validRequest);

        assertNotNull(response);
        assertEquals(100L, response.id());
        assertEquals("vana@example.com", response.email());
        verify(applicationRepository, times(1)).save(any(Application.class));
    }

    @Test
    @DisplayName("Test 2: Ném lỗi 404 ResourceNotFoundException khi Job ID không tồn tại")
    void applyForJob_JobNotFound_ThrowsException() {
        when(jobRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                applicationService.applyForJob(99L, validRequest)
        );
        verify(applicationRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 3: Ném lỗi 400 BadRequestException khi Job đang ở trạng thái CLOSED")
    void applyForJob_JobClosed_ThrowsException() {
        when(jobRepository.findById(2L)).thenReturn(Optional.of(closedJob));

        assertThrows(BadRequestException.class, () ->
                applicationService.applyForJob(2L, validRequest)
        );
        verify(applicationRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 4: Ném lỗi 409 DuplicateResourceException khi email đã nộp vào Job này")
    void applyForJob_DuplicateEmail_ThrowsException() {
        when(jobRepository.findById(1L)).thenReturn(Optional.of(openJob));
        when(applicationRepository.existsByJobIdAndEmailIgnoreCase(1L, "vana@example.com")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () ->
                applicationService.applyForJob(1L, validRequest)
        );
        verify(applicationRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 5: Chuẩn hóa dữ liệu đầu vào (trim khoảng trắng, email viết thường) trước khi lưu")
    void applyForJob_NormalizesInputData() {
        ApplicationRequest messyRequest = new ApplicationRequest(
                "  Tran Thi B  ",
                "  TRANB@Example.COM  ",
                "  https://cv.com  "
        );
        when(jobRepository.findById(1L)).thenReturn(Optional.of(openJob));
        when(applicationRepository.existsByJobIdAndEmailIgnoreCase(1L, "  TRANB@Example.COM  ")).thenReturn(false);
        when(applicationRepository.save(any(Application.class))).thenAnswer(invocation -> {
            Application arg = invocation.getArgument(0);
            arg.setId(101L);
            return arg;
        });

        ApplicationResponse response = applicationService.applyForJob(1L, messyRequest);

        assertEquals("Tran Thi B", response.fullName());
        assertEquals("tranb@example.com", response.email());
        assertEquals("https://cv.com", response.cvUrl());
    }
}
