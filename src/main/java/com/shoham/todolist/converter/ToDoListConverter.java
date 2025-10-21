package com.shoham.todolist.converter;

import com.shoham.todolist.dto.ToDoListDto;
import com.shoham.todolist.model.ToDoList;

public class ToDoListConverter
{
    public static ToDoList getEntity(ToDoListDto dto)
    {
        return ToDoList.builder()
                .id(dto.getId())
                .name(dto.getName())
                .completed(dto.isCompleted())
                .build();
    }

    public static ToDoListDto getDto(ToDoList entity)
    {
        return ToDoListDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .completed(entity.isCompleted())
                .build();
    }
}
