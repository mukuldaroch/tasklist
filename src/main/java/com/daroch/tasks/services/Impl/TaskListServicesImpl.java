package com.daroch.tasks.services.Impl;

import com.daroch.tasks.domain.entities.TaskList;
import com.daroch.tasks.repositories.TaskListRepository;
import com.daroch.tasks.services.TaskListService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class TaskListServicesImpl implements TaskListService {
  private TaskListRepository taskListRepository;

  private TaskListServicesImpl(TaskListRepository taskListRepository) {
    this.taskListRepository = taskListRepository;
  }

  @Override
  public List<TaskList> listTaskLists() {
    return taskListRepository.findAll();
    // it is gonna return every single tasklist in the database
  }
  ;

  @Override
  public TaskList createTaskList(TaskList taskList) {
    if (taskList.getId() != null) {
      throw new IllegalArgumentException("TaskList already has an ID");
    }
    if (taskList.getTitle() == null || taskList.getTitle().isBlank()) {
      throw new IllegalArgumentException("Task list title must be present");
    }
    LocalDateTime now = LocalDateTime.now();
    return taskListRepository.save(
        new TaskList(null, taskList.getTitle(), taskList.getDescription(), null, now, now));
  }
  ;

  @Override
  public Optional<TaskList> getTaskList(UUID id) {
    return taskListRepository.findById(id);
  }
  ;

  @Override
  public TaskList updateTaskList(UUID id, TaskList taskList) {

    if (null == taskList.getId()) {
      throw new IllegalArgumentException("Task list must have and ID");
    }
    if (!Objects.equals(taskList.getId(), id)) {
      throw new IllegalArgumentException("Attempting to change tasklist ID, this is not permitted");
    }

    TaskList existingTaskList =
        taskListRepository
            .findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Task list not found"));

    existingTaskList.setTitle(taskList.getTitle());
    existingTaskList.setDescription(taskList.getDescription());
    existingTaskList.setUpdated(LocalDateTime.now());
    return taskListRepository.save(existingTaskList);
  }
  ;

  @Override
  public void deleteTaskList(UUID id) {
    taskListRepository
        .findById(id)
        .orElseThrow(
            () -> new IllegalArgumentException("the tasklist is not present in the database"));
    taskListRepository.deleteById(id);
  }
  ;
}
