package com.daroch.tasks.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "task_lists")
public class TaskList {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @Column(name = "title", nullable = false)
  private String title;

  @Column(name = "description")
  private String description;

  @OneToMany(
      mappedBy = "taskList",
      // “The relationship is already defined in the Task entity with the
      // field taskList. Don’t create a new foreign key column here.”
      cascade = {CascadeType.REMOVE, CascadeType.PERSIST})
  // CascadeType.PERSIST → When you save a TaskList, all its tasks will also
  // be saved automatically. CascadeType.REMOVE → When you delete a TaskList,
  // all its tasks will also be deleted automatically.
  private List<Task> tasks;

  @Column(name = "created", nullable = false)
  private LocalDateTime created;

  @Column(name = "updated", nullable = false)
  private LocalDateTime updated;

  // 🔹 Default constructor (JPA needs it)
  public TaskList() {}

  // 🔹 Custom constructor
  public TaskList(
      UUID id,
      String title,
      String description,
      List<Task> tasks,
      LocalDateTime created,
      LocalDateTime updated) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.tasks = tasks;
    this.created = created;
    this.updated = updated;
  }

  // 🔹 Getters & Setters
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

  public List<Task> getTasks() {
    return tasks;
  }

  public void setTasks(List<Task> tasks) {
    this.tasks = tasks;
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

  // 🔹 equals & hashCode (based on ID)
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof TaskList)) return false;
    TaskList taskList = (TaskList) o;
    return Objects.equals(id, taskList.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  // 🔹 toString → logs/debugging
  @Override
  public String toString() {
    return "TaskList{"
        + "id="
        + id
        + ", title='"
        + title
        + '\''
        + ", description='"
        + description
        + '\''
        + ", tasks="
        + (tasks != null ? tasks.size() : 0)
        + // avoids printing huge task objects
        ", created="
        + created
        + ", updated="
        + updated
        + '}';
  }
}
