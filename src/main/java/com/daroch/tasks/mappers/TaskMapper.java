package com.daroch.tasks.mappers;

import com.daroch.tasks.domain.dto.TaskDto;
import com.daroch.tasks.domain.entities.Task;

public interface TaskMapper {

  Task fromDto(TaskDto taskDto);

  TaskDto toDto(Task task);
}
