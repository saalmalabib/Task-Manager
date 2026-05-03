package com.TaskManager.demo.TaskManager.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.TaskManager.demo.TaskManager.Entity.*;

public interface TaskRepo extends JpaRepository<Task, Long> {
}
