package com.daroch.tasks.services.Impl;

import com.daroch.tasks.domain.entities.Task;
import com.daroch.tasks.domain.entities.TaskList;
import com.daroch.tasks.domain.entities.TaskPriority;
import com.daroch.tasks.domain.entities.TaskStatus;
import com.daroch.tasks.mappers.TaskMapper;
import com.daroch.tasks.repositories.TaskListRepository;
import com.daroch.tasks.repositories.TaskRepository;
import com.daroch.tasks.services.TaskService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements TaskService {
  private final TaskMapper taskMapper;
  private final TaskListRepository taskListRepository;
  private final TaskRepository taskRepository;

  public TaskServiceImpl(
      TaskMapper taskMapper, TaskListRepository TaskListRepository, TaskRepository taskRepository) {
    this.taskMapper = taskMapper;
    this.taskListRepository = TaskListRepository;
    this.taskRepository = taskRepository;
  }

  @Override
  public List<Task> listTasks(UUID taskListId) {
    return taskRepository.findByTaskListId(taskListId);
  }
  ;

  @Override
  public Task createTask(UUID taskListId, Task task) {
    if (taskListId == null) {
      throw new IllegalArgumentException("bro the taskList Id is null");
    }
    TaskList taskList =
        taskListRepository
            .findById(taskListId)
            .orElseThrow(() -> new IllegalArgumentException("fukc you bitch"));
    TaskPriority taskPriority = task.getPriority() != null ? task.getPriority() : TaskPriority.LOW;
    TaskStatus taskStatus = TaskStatus.OPEN;
    LocalDateTime now = LocalDateTime.now();
    Task taskToSave =
        new Task(
            null,
            task.getTitle(),
            task.getDescription(),
            task.getDueDate(),
            taskStatus,
            taskPriority,
            taskList,
            now,
            now);

    return taskRepository.save(taskToSave);
  }
  ;

  @Override
  public Optional<Task> getTask(UUID taskListId, UUID taskId) {
    return taskRepository.findByTaskListIdAndId(taskListId, taskId);
  }
  ;

  @Override
  public Task updateTask(UUID taskListId, UUID taskId, Task task) {
    if (null == task.getId()) {
      throw new IllegalArgumentException("Task must have an id");
    }
    if (!Objects.equals(taskId, task.getId())) {
      throw new IllegalArgumentException("Task id do not matich");
    }
    if (null == task.getPriority()) {
      throw new IllegalArgumentException("task must have a priority");
    }
    if (null == task.getStatus()) {
      throw new IllegalArgumentException("task must have a status");
    }
    Task taskToUpdate =
        taskRepository
            .findByTaskListIdAndId(taskListId, taskId)
            .orElseThrow(
                () -> new IllegalArgumentException("the task does not exixt in the database"));
    taskToUpdate.setTitle(task.getTitle());
    taskToUpdate.setDescription(task.getDescription());
    taskToUpdate.setDueDate(task.getDueDate());
    taskToUpdate.setStatus(task.getStatus());
    taskToUpdate.setPriority(task.getPriority());
    taskToUpdate.setUpdated(LocalDateTime.now());

    return taskRepository.save(taskToUpdate);
  }
  ;

  @Override
  public void deleteTask(UUID taskListId, UUID taskId) {
    taskRepository.deleteById(taskId);
  }
  ;
}
