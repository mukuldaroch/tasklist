// DTOs = Data Transfer Objects
package com.daroch.tasks.domain.dto;

import com.daroch.tasks.domain.entities.TaskPriority;
import com.daroch.tasks.domain.entities.TaskStatus;
import java.time.LocalDateTime;
import java.util.UUID;

// DTO for a single Task
// Instead of sending the full Task entity (with taskList, created, updated,
// etc.), we create a lightweight "view" of just the fields we want to expose.
public record TaskDto(
    UUID id, // Task ID (unique identifier)
    String title, // Task title
    String description, // Task description
    LocalDateTime dueDate, // Task deadline
    TaskPriority priority, // Priority (HIGH, MEDIUM, LOW)
    TaskStatus status // Status (OPEN, CLOSED)
    ) {}
// Entities (Task) are tied to the database, with relationships and internal
// details.
// DTOs (TaskDto) are simpler snapshots for the outside world (API responses,
// frontend, etc.).
// Saves you from accidentally exposing sensitive/internal fields (created,
// updated, taskList).
//
// WHY? (Problems if you send Entities);
// Entities may contain sensitive fields (password, tokens, etc.) → you don’t
// want to leak that to the frontend.
// Entities may contain complex relationships (TaskList → Tasks → Subtasks →
// Users) → when converted to JSON, it can blow up in circular references or
// huge payloads.
// Entities are tightly bound to your database schema. If your DB changes, your
// API breaks.
// DTO solves all that by being a clean, safe, trimmed-down copy of only what
// you want to expose.
