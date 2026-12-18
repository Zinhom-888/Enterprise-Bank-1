
package com.bank.enterprise.service;

import com.bank.enterprise.dto.TaskRequestDTO;
import com.bank.enterprise.dto.TaskResponseDTO;
import com.bank.enterprise.entity.Employee;
import com.bank.enterprise.entity.InternalRequest;
import com.bank.enterprise.entity.Task;
import com.bank.enterprise.repository.EmployeeRepository;
import com.bank.enterprise.repository.InternalRequestRepository;
import com.bank.enterprise.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final InternalRequestRepository requestRepository;
    private final EmployeeRepository employeeRepository;

    public TaskServiceImpl(
            TaskRepository taskRepository,
            InternalRequestRepository requestRepository,
            EmployeeRepository employeeRepository) {

        this.taskRepository = taskRepository;
        this.requestRepository = requestRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {

        InternalRequest request = requestRepository.findById(dto.getRequestId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Request not found"));

        Employee assignedTo = employeeRepository.findById(dto.getAssignedToId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        validateTaskAssignment(request, assignedTo);

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setRequest(request);
        task.setAssignedTo(assignedTo);
        task.setStatus("PENDING");

        return mapToResponseDTO(taskRepository.save(task));
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElse(null);
        return task == null ? null : mapToResponseDTO(task);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {

        Task existing = taskRepository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        InternalRequest request = requestRepository.findById(dto.getRequestId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Request not found"));

        Employee assignedTo = employeeRepository.findById(dto.getAssignedToId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        validateTaskAssignment(request, assignedTo);

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setDueDate(dto.getDueDate());
        existing.setRequest(request);
        existing.setAssignedTo(assignedTo);

        return mapToResponseDTO(taskRepository.save(existing));
    }

    private void validateTaskAssignment(
            InternalRequest request, Employee assignedTo) {

        if (!"APPROVED".equalsIgnoreCase(request.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tasks can only be created for approved requests");
        }

        if (request.getDepartment() == null ||
                assignedTo.getDepartment() == null ||
                !request.getDepartment().getDepartmentId()
                        .equals(assignedTo.getDepartment().getDepartmentId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Assigned employee must belong to the request department");
        }
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    private TaskResponseDTO mapToResponseDTO(Task task) {

        Long requestId = null;
        Long assignedToId = null;
        String requestTitle = null;
        String assignedToName = null;

        if (task.getRequest() != null) {
            requestId = task.getRequest().getRequestId();
            requestTitle = task.getRequest().getTitle();
        }

        if (task.getAssignedTo() != null) {
            assignedToId = task.getAssignedTo().getEmployeeId();
            assignedToName = task.getAssignedTo().getFullName();
        }

        return new TaskResponseDTO(
                task.getTaskId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                requestId,
                assignedToId,
                requestTitle,
                assignedToName
        );
    }
}
