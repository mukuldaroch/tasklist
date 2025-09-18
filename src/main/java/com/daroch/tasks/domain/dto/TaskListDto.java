package com.daroch.tasks.domain.dto;

import java.util.List;
import java.util.UUID;

// DTO for a TaskList
// Contains high-level details + tasks inside it
public record TaskListDto(
    UUID id, // TaskList ID
    String title, // List title
    String description, // List description
    Integer count, // Number of tasks in this list
    Double progress, // Progress (e.g., 0.5 = 50% done)
    List<TaskDto> tasks // All tasks belonging to this list
    ) {}
