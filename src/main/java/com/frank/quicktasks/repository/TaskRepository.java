package com.frank.quicktasks.repository;

import com.frank.quicktasks.model.Task;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
