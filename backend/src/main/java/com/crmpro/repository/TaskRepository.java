package com.crmpro.repository;

import com.crmpro.model.Task;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepository extends InMemoryRepository<Task> {
}
