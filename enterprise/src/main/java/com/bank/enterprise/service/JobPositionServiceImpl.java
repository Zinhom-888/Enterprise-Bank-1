
package com.bank.enterprise.service;

import com.bank.enterprise.dto.JobPositionRequestDTO;
import com.bank.enterprise.dto.JobPositionResponseDTO;
import com.bank.enterprise.entity.JobPosition;
import com.bank.enterprise.repository.JobPositionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobPositionServiceImpl implements JobPositionService {

    private final JobPositionRepository jobPositionRepository;

    public JobPositionServiceImpl(JobPositionRepository jobPositionRepository) {
        this.jobPositionRepository = jobPositionRepository;
    }

    @Override
    public JobPositionResponseDTO createJobPosition(JobPositionRequestDTO dto) {

        JobPosition jobPosition = new JobPosition(
                dto.getTitle(),
                dto.getDescription()
        );

        JobPosition saved = jobPositionRepository.save(jobPosition);

        return mapToResponseDTO(saved);
    }

    @Override
    public List<JobPositionResponseDTO> getAllJobPositions() {

        return jobPositionRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public JobPositionResponseDTO getJobPositionById(Long id) {

        JobPosition jobPosition = jobPositionRepository.findById(id).orElse(null);

        if (jobPosition == null) {
            return null;
        }

        return mapToResponseDTO(jobPosition);
    }

    @Override
    public JobPositionResponseDTO updateJobPosition(Long id, JobPositionRequestDTO dto) {

        JobPosition existing = jobPositionRepository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());

        JobPosition updated = jobPositionRepository.save(existing);

        return mapToResponseDTO(updated);
    }

    @Override
    public void deleteJobPosition(Long id) {
        jobPositionRepository.deleteById(id);
    }

    private JobPositionResponseDTO mapToResponseDTO(JobPosition jobPosition) {

        return new JobPositionResponseDTO(
                jobPosition.getJobPositionId(),
                jobPosition.getTitle(),
                jobPosition.getDescription()
        );
    }
}
