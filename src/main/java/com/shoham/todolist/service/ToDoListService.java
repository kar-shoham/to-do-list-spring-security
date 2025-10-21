package com.shoham.todolist.service;

import com.shoham.todolist.model.ToDoList;
import com.shoham.todolist.model.User;

import java.util.List;

public interface ToDoListService
{
    List<ToDoList> list();

    ToDoList create(ToDoList toDoList);

    ToDoList update(ToDoList toDoList);

    void delete(ToDoList toDoList);
}
