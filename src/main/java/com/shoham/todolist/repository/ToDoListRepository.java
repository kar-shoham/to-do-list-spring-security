package com.shoham.todolist.repository;

import com.shoham.todolist.model.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ToDoListRepository
    extends JpaRepository<ToDoList, Long>
{
    @Query("SELECT tdl from ToDoList tdl where tdl.belongsTo.id = :userId")
    List<ToDoList> getAllByUserId(@Param("userId") Long userId);
}
