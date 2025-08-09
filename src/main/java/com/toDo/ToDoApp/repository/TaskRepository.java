package com.toDo.ToDoApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toDo.ToDoApp.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
