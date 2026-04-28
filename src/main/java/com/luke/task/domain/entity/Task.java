package com.luke.task.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="tasks")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private UUID id;

    @Column(name = "title", nullable = false)
    @ToString.Include
    private String title;

    @Column(name="description",length = 1000)
    @ToString.Include
    private String description;

    @Column(name = "due_date")
    @ToString.Include
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name="priority",nullable = false)
    private TaskPriority priority;

    @Column(name = "created", updatable = false, nullable = false)
    @ToString.Include
    private Instant created;

    @Column(name = "updated", nullable = false)
    @ToString.Include
    private Instant updated;

}
