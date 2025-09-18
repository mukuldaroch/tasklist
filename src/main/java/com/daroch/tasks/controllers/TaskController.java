package com.daroch.tasks.controllers;

import com.daroch.tasks.domain.dto.TaskDto;
import com.daroch.tasks.domain.entities.Task;
import com.daroch.tasks.mappers.TaskMapper;
import com.daroch.tasks.services.TaskService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/tasks-lists/{task_list_id}/tasks")
public class TaskController {
  private final TaskService taskService;
  private final TaskMapper taskMapper;

  TaskController(TaskService taskService, TaskMapper taskMapper) {
    this.taskService = taskService;
    this.taskMapper = taskMapper;
  }

  @GetMapping
  public List<TaskDto> listTasks(@PathVariable("task_list_id") UUID id) {
    return taskService.listTasks(id).stream().map(taskMapper::toDto).toList();
  }

  @PostMapping
  public TaskDto createTask(
      @PathVariable("task_list_id") UUID taskListId, @RequestBody TaskDto taskDto) {

    Task createdTask = taskService.createTask(taskListId, taskMapper.fromDto(taskDto));
    return taskMapper.toDto(createdTask);
  }

  @GetMapping(path = "/{task_id}")
  public Optional<TaskDto> getTask(
      @PathVariable("task_list_id") UUID task_list_id, @PathVariable("task_id") UUID task_id) {
    return taskService.getTask(task_list_id, task_id).map(taskMapper::toDto);
  }

  @PutMapping(path = "/{task_id}")
  public TaskDto updateTask(
      @PathVariable("task_list_id") UUID task_list_id,
      @PathVariable("task_id") UUID task_id,
      @RequestBody TaskDto taskDto) {

    Task task = taskMapper.fromDto(taskDto);

    Task updatedTask = taskService.updateTask(task_list_id, task_id, task);

    return taskMapper.toDto(updatedTask);
  }
}
