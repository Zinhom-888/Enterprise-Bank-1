
package com.bank.enterprise.controller;

import com.bank.enterprise.dto.JobPositionRequestDTO;
import com.bank.enterprise.dto.JobPositionResponseDTO;
import com.bank.enterprise.service.JobPositionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {

    private final JobPositionService jobPositionService;

    public JobPositionController(JobPositionService jobPositionService) {
        this.jobPositionService = jobPositionService;
    }

    @PostMapping
    public JobPositionResponseDTO createJobPosition(
            @Valid @RequestBody JobPositionRequestDTO dto) {
        return jobPositionService.createJobPosition(dto);
    }

    @GetMapping
    public List<JobPositionResponseDTO> getAllJobPositions() {
        return jobPositionService.getAllJobPositions();
    }

    @GetMapping("/{id}")
    public JobPositionResponseDTO getJobPositionById(@PathVariable Long id) {
        return jobPositionService.getJobPositionById(id);
    }

    @PutMapping("/{id}")
    public JobPositionResponseDTO updateJobPosition(
            @PathVariable Long id,
            @Valid @RequestBody JobPositionRequestDTO dto) {
        return jobPositionService.updateJobPosition(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteJobPosition(@PathVariable Long id) {
        jobPositionService.deleteJobPosition(id);
    }
}
