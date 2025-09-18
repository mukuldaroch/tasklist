package com.daroch.tasks.mappers;

import com.daroch.tasks.domain.dto.TaskListDto;
import com.daroch.tasks.domain.entities.TaskList;

public interface TaskListMapper {
  TaskList fromDto(TaskListDto taskListDto);

  TaskListDto toDto(TaskList taskList);
}
