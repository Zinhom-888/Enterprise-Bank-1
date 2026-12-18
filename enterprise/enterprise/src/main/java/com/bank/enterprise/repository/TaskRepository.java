
package com.bank.enterprise.repository;

import com.bank.enterprise.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
