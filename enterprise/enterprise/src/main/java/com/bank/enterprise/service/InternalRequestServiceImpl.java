
package com.bank.enterprise.service;

import com.bank.enterprise.dto.InternalRequestRequestDTO;
import com.bank.enterprise.dto.InternalRequestResponseDTO;
import com.bank.enterprise.dto.RequestDecisionDTO;
import com.bank.enterprise.entity.Department;
import com.bank.enterprise.entity.Employee;
import com.bank.enterprise.entity.InternalRequest;
import com.bank.enterprise.repository.DepartmentRepository;
import com.bank.enterprise.repository.EmployeeRepository;
import com.bank.enterprise.repository.InternalRequestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InternalRequestServiceImpl implements InternalRequestService {

    private final InternalRequestRepository requestRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public InternalRequestServiceImpl(
            InternalRequestRepository requestRepository,
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {
        this.requestRepository = requestRepository;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public InternalRequestResponseDTO createRequest(InternalRequestRequestDTO dto) {
        Employee requester = employeeRepository.findById(dto.getRequesterId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Requester not found"));

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Department not found"));

        InternalRequest request = new InternalRequest();
        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setPriority(dto.getPriority());
        request.setRequester(requester);
        request.setDepartment(department);
        request.setRequestDate(LocalDateTime.now());
        request.setStatus("PENDING");

        return mapToResponseDTO(requestRepository.save(request));
    }

    @Override
    public List<InternalRequestResponseDTO> getAllRequests() {
        return requestRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public InternalRequestResponseDTO getRequestById(Long id) {
        InternalRequest request = requestRepository.findById(id).orElse(null);
        return request == null ? null : mapToResponseDTO(request);
    }

    @Override
    public InternalRequestResponseDTO updateRequest(
            Long id, InternalRequestRequestDTO dto) {

        InternalRequest request = requestRepository.findById(id).orElse(null);

        if (request == null) {
            return null;
        }

        if (!"PENDING".equalsIgnoreCase(request.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending requests can be edited");
        }

        Employee requester = employeeRepository.findById(dto.getRequesterId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Requester not found"));

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Department not found"));

        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setPriority(dto.getPriority());
        request.setRequester(requester);
        request.setDepartment(department);

        return mapToResponseDTO(requestRepository.save(request));
    }

    @Override
    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }

    @Override
    public InternalRequestResponseDTO approveRequest(
            Long id, RequestDecisionDTO dto) {
        return makeDecision(id, dto, "APPROVED");
    }

    @Override
    public InternalRequestResponseDTO rejectRequest(
            Long id, RequestDecisionDTO dto) {
        return makeDecision(id, dto, "REJECTED");
    }

    private InternalRequestResponseDTO makeDecision(
            Long id, RequestDecisionDTO dto, String decision) {

        InternalRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Request not found"));

        Employee manager = employeeRepository.findById(dto.getManagerId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Manager not found"));

        if (!"PENDING".equalsIgnoreCase(request.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Request already processed");
        }

        if (request.getRequester() == null ||
                request.getRequester().getEmployeeId().equals(manager.getEmployeeId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "You cannot decide your own request");
        }

        if (request.getDepartment() == null ||
                request.getDepartment().getManager() == null ||
                !request.getDepartment().getManager().getEmployeeId()
                        .equals(manager.getEmployeeId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only the department manager can decide");
        }

        request.setStatus(decision);
        request.setApprover(manager);
        request.setDecisionComment(dto.getDecisionComment());
        request.setDecisionDate(LocalDateTime.now());

        return mapToResponseDTO(requestRepository.save(request));
    }

    private InternalRequestResponseDTO mapToResponseDTO(InternalRequest request) {

        Long requesterId = null;
        Long departmentId = null;

        String requesterName = null;
        String departmentName = null;
        String approverName = null;

        if (request.getRequester() != null) {
            requesterId = request.getRequester().getEmployeeId();
            requesterName = request.getRequester().getFullName();
        }

        if (request.getDepartment() != null) {
            departmentId = request.getDepartment().getDepartmentId();
            departmentName = request.getDepartment().getName();
        }

        if (request.getApprover() != null) {
            approverName = request.getApprover().getFullName();
        }

        return new InternalRequestResponseDTO(
                request.getRequestId(),
                request.getTitle(),
                request.getDescription(),
                request.getRequestDate(),
                request.getStatus(),
                request.getPriority(),
                requesterId,
                departmentId,
                requesterName,
                departmentName,
                approverName,
                request.getDecisionComment(),
                request.getDecisionDate()
        );
    }
}
