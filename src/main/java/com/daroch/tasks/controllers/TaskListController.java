package com.daroch.tasks.controllers;

import com.daroch.tasks.domain.dto.*;
import com.daroch.tasks.domain.entities.TaskList;
import com.daroch.tasks.mappers.TaskListMapper;
import com.daroch.tasks.services.TaskListService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/tasks-lists")
public class TaskListController {
  private final TaskListService taskListService;
  private final TaskListMapper taskListMapper;

  // @Value("${server.name}")
  // private String serverport;
  //
  // @GetMapping(path = "/name")
  // public String returnpath() {
  // return serverport;
  // }

  TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
    this.taskListMapper = taskListMapper;
    this.taskListService = taskListService;
  }

  @GetMapping
  public List<TaskListDto> listTaskLists() {
    return taskListService.listTaskLists().stream().map(taskListMapper::toDto).toList();
  }

  @PostMapping
  public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
    TaskList createdTasklist = taskListService.createTaskList(taskListMapper.fromDto(taskListDto));
    return taskListMapper.toDto(createdTasklist);
  }

  @GetMapping(path = "/{task_list_id}")
  public Optional<TaskListDto> getTaskList(@PathVariable("task_list_id") UUID taskListId) {
    return taskListService.getTaskList(taskListId).map(taskListMapper::toDto);
  }

  @PutMapping(path = "/{task_list_id}")
  public TaskListDto updateTaskList(
      @PathVariable("task_list_id") UUID id, @RequestBody TaskListDto taskListDto) {
    TaskList updateTaskList =
        taskListService.updateTaskList(id, taskListMapper.fromDto(taskListDto));
    return taskListMapper.toDto(updateTaskList);
  }

  @DeleteMapping(path = "/{task_list_id}")
  public void deleteTaskList(@PathVariable("task_list_id") UUID id) {
    taskListService.deleteTaskList(id);
  }
}
