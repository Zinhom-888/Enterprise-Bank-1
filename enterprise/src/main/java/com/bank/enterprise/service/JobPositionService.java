package com.bank.enterprise.service;

import com.bank.enterprise.dto.JobPositionRequestDTO;
import com.bank.enterprise.dto.JobPositionResponseDTO;

import java.util.List;

public interface JobPositionService {

    JobPositionResponseDTO createJobPosition(JobPositionRequestDTO jobPositionDTO);

    List<JobPositionResponseDTO> getAllJobPositions();

    JobPositionResponseDTO getJobPositionById(Long id);

    JobPositionResponseDTO updateJobPosition(Long id, JobPositionRequestDTO jobPositionDTO);

    void deleteJobPosition(Long id);
}