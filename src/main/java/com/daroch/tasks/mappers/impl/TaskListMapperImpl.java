package com.daroch.tasks.mappers.impl;

import com.daroch.tasks.domain.dto.TaskListDto;
import com.daroch.tasks.domain.entities.Task;
import com.daroch.tasks.domain.entities.TaskList;
import com.daroch.tasks.domain.entities.TaskStatus;
import com.daroch.tasks.mappers.TaskListMapper;
import com.daroch.tasks.mappers.TaskMapper;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class TaskListMapperImpl implements TaskListMapper {
  private final TaskMapper taskMapper;

  public TaskListMapperImpl(TaskMapper taskMapper) {
    this.taskMapper = taskMapper;
  }

  @Override
  public TaskList fromDto(TaskListDto taskListDto) {
    return new TaskList(
        taskListDto.id(),
        taskListDto.title(),
        taskListDto.description(),
        // Optional is like a container that may or may not hold a value.
        // ofNullable(x) means:
        // If x is not null, wrap it in an Optional.
        // If x is null, wrap an empty Optional.
        Optional.ofNullable(taskListDto.tasks())

            // .map(tasks ->
            // tasks.stream().map(taskMapper::fromDto).toList())
            //
            // tasks.stream() → convert the list into a Java Stream
            // .map(taskMapper::fromDto) → for each TaskDto,
            // convert it into a Task entity using your TaskMapper.
            // .toList() → collect the results back into a List<Task>.
            .map(task -> task.stream().map(dto -> taskMapper.fromDto(dto)).toList())

            // If the original taskListDto.tasks() was null, instead of
            // throwing an error, return null.
            .orElse(null),

        // List<Task> taskEntities = null;
        //
        // if (taskListDto.tasks() != null) {
        // _____taskEntities = new ArrayList<>();
        // _____for (TaskDto dto : taskListDto.tasks()) {
        //
        // // Convert TaskDto -> Task entity
        // _________Task entity = taskMapper.fromDto(dto);
        //
        // // Add converted Task to the list
        // _________taskEntities.add(entity);
        // _____}
        // } else {
        // // If the tasks list was null, taskEntities stays null
        // }

        null,
        null);
  }
  ;

  public Double taskListprogress(List<Task> tasks) {
    if (tasks == null || tasks.isEmpty()) {
      return 0.0;
    }

    long closedTaskCount = tasks.stream().filter(t -> t.getStatus() == TaskStatus.CLOSED).count();

    return (double) closedTaskCount / tasks.size();
  }

  @Override
  public TaskListDto toDto(TaskList taskList) {

    return new TaskListDto(
        taskList.getId(),
        taskList.getTitle(),
        taskList.getDescription(),

        // taskList.getTasks().size(),
        //
        // int count = (taskList.getTasks() != null) ?
        // taskList.getTasks().size() : 0;
        //
        Optional.ofNullable(taskList.getTasks()).map(List::size).orElse(0),
        taskListprogress(taskList.getTasks()),
        // null,
        // taskList.getTasks().map(task
        // ->task.stream().map(toDto(dto)).toList()
        //
        // taskList.getTasks().stream() .map(taskMapper::toDto) .toList()
        Optional.ofNullable(taskList.getTasks())
            .map(list -> list.stream().map(task -> taskMapper.toDto(task)).toList())
            .orElse(null)
        // we need taskMapper to run.toDto function without it we cant run
        // .toDto
        );
  }
  ;
}
