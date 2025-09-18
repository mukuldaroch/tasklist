package com.daroch.tasks.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

// Marks this class as a JPA entity → means it maps to a table in the
// database
@Entity
// Says: "This entity is stored in a table called tasks"
@Table(name = "tasks")
///////// Here we’re telling Spring + Hibernate: “Hey, this isn’t just a normal
/// Java class. Treat it as a database table called tasks.”

public class Task {

  // Primary key column (unique identifier)
  @Id
  @GeneratedValue(strategy = GenerationType.UUID) // Auto-generate UUID values
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  // Title of the task (cannot be null)
  @Column(name = "title", nullable = false)
  private String title;

  // Description (optional → nullable = true by default, so we can omit it)
  @Column(name = "description")
  private String description;

  // Due date of the task
  @Column(name = "due_date")
  private LocalDateTime dueDate;

  // Status of the task (like _TODO, IN_PROGRESS, DONE)
  @Column(name = "status", nullable = false)
  private TaskStatus status;

  // Priority of the task (like HIGH, MEDIUM, LOW)
  @Column(name = "priority", nullable = false)
  private TaskPriority priority;

  // When was the task created
  @Column(name = "created", nullable = false)
  private LocalDateTime created;

  // When was the task last updated
  @Column(name = "updated", nullable = false)
  private LocalDateTime updated;

  // Many tasks can belong to ONE TaskList
  @ManyToOne(fetch = FetchType.LAZY) // Lazy = load taskList only when needed
  @JoinColumn(name = "task_list_id") // Foreign key column
  private TaskList taskList;

  // Default constructor → JPA needs it to create objects via reflection
  public Task() {}

  // Custom constructor for easier object creation
  public Task(
      UUID id,
      String title,
      String description,
      LocalDateTime dueDate,
      TaskStatus status,
      TaskPriority priority,
      TaskList taskList,
      LocalDateTime created,
      LocalDateTime updated
      ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.dueDate = dueDate;
    this.status = status;
    this.priority = priority;
    this.created = created;
    this.updated = updated;
    this.taskList = taskList;
  }

  // Getters & Setters → allow controlled access to private fields
  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public LocalDateTime getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDateTime dueDate) {
    this.dueDate = dueDate;
  }

  public TaskStatus getStatus() {
    return status;
  }

  public void setStatus(TaskStatus status) {
    this.status = status;
  }

  public TaskPriority getPriority() {
    return priority;
  }

  public void setPriority(TaskPriority priority) {
    this.priority = priority;
  }

  public TaskList getTaskList() {
    return taskList;
  }

  public void setTaskList(TaskList taskList) {
    this.taskList = taskList;
  }

  public LocalDateTime getCreated() {
    return created;
  }

  public void setCreated(LocalDateTime created) {
    this.created = created;
  }

  public LocalDateTime getUpdated() {
    return updated;
  }

  public void setUpdated(LocalDateTime updated) {
    this.updated = updated;
  }

  // equals & hashCode → based only on ID (define how tasks are compared)
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Task task = (Task) o;
    return Objects.equals(id, task.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id); // Hash bucket based on ID
  }

  // toString → for logs/debugging
  @Override
  public String toString() {
    return "Task{"
        + "id="
        + id
        + ", title='"
        + title
        + '\''
        + ", description='"
        + description
        + '\''
        + ", dueDate="
        + dueDate
        + ", status="
        + status
        + ", priority="
        + priority
        + ", taskList="
        + taskList
        + ", created="
        + created
        + ", updated="
        + updated
        + '}';
  }
}
