
package com.bank.enterprise.service;

import com.bank.enterprise.dto.TaskRequestDTO;
import com.bank.enterprise.dto.TaskResponseDTO;

import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(TaskRequestDTO taskDTO);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Long id);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO taskDTO);

    void deleteTask(Long id);
}
