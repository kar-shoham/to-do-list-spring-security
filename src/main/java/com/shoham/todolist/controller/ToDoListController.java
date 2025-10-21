package com.shoham.todolist.controller;

import com.shoham.todolist.converter.ToDoListConverter;
import com.shoham.todolist.dto.ToDoListDto;
import com.shoham.todolist.model.ToDoList;
import com.shoham.todolist.model.User;
import com.shoham.todolist.service.ToDoListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/todolist")
public class ToDoListController
{
    @Autowired
    private ToDoListService toDoListService;

    @GetMapping
    ResponseEntity<List<ToDoListDto>> list()
    {
        List<ToDoList> toDoLists = toDoListService.list();
        return ResponseEntity.ok(toDoLists.stream().map(ToDoListConverter::getDto).collect(Collectors.toList()));
    }

    @PostMapping
    ResponseEntity<ToDoListDto> create(@RequestBody ToDoListDto toDoListDto)
    {
        ToDoList toDoList = ToDoListConverter.getEntity(toDoListDto);
        return ResponseEntity.ok(ToDoListConverter.getDto(toDoListService.create(toDoList)));
    }

    @PatchMapping
    ResponseEntity<ToDoListDto> update(@RequestBody ToDoListDto toDoListDto)
    {
        ToDoList toDoList = ToDoListConverter.getEntity(toDoListDto);
        return ResponseEntity.ok(ToDoListConverter.getDto(toDoListService.update(toDoList)));
    }

    @DeleteMapping
    ResponseEntity<Boolean> delete(@RequestBody ToDoListDto toDoListDto)
    {
        ToDoList toDoList = ToDoListConverter.getEntity(toDoListDto);
        toDoListService.delete(toDoList);
        return ResponseEntity.ok(true);
    }
}
