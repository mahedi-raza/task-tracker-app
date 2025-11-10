package com.app.task_tracker.repositories;

import com.app.task_tracker.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTaskListId(long taskListId);

    Optional<Task> findByTaskListIdAndId(long taskListId, long id);

    void deleteByTaskListIdAndId(Long taskListId, Long taskId);
}
