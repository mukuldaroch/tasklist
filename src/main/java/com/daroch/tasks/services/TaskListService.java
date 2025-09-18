package com.daroch.tasks.services;

import com.daroch.tasks.domain.entities.TaskList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

// | GET     | /task-lists                                | List Task Lists   |
// | POST    | /task-lists                                | Create Task Lists |
public interface TaskListService {
  List<TaskList> listTaskLists();

  TaskList createTaskList(TaskList taskList);

  Optional<TaskList> getTaskList(UUID id);

  TaskList updateTaskList(UUID id, TaskList taskList);

  void deleteTaskList(UUID id);
}
