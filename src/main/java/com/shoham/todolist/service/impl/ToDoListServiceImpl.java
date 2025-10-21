package com.shoham.todolist.service.impl;

import com.shoham.todolist.dto.ToDoListDto;
import com.shoham.todolist.model.ToDoList;
import com.shoham.todolist.model.User;
import com.shoham.todolist.repository.ToDoListRepository;
import com.shoham.todolist.service.ToDoListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ToDoListServiceImpl
        implements ToDoListService
{
    @Autowired
    ToDoListRepository repository;

    @Override
    public List<ToDoList> list()
    {
        User user = getLoggedInUser();
        if(user.getId().equals(0L)) {
            return repository.findAll();
        }
        return repository.getAllByUserId(user.getId());
    }

    @Override
    public ToDoList create(ToDoList toDoList)
    {

        User user = getLoggedInUser();
        toDoList.setBelongsTo(user);
        return repository.save(toDoList);
    }

    @Override
    public ToDoList update(ToDoList toDoList)
    {
        User user = getLoggedInUser();
        ToDoList dbTDL = repository.findById(toDoList.getId()).orElseThrow(() -> new RuntimeException("ToDoList Not Present"));
        if(! dbTDL.getBelongsTo().getId().equals(user.getId())) {
            throw new RuntimeException("Can't update other's ToDoLists");
        }
        toDoList.setBelongsTo(user);
        return repository.save(toDoList);
    }

    @Override
    public void delete(ToDoList toDoList)
    {
        User user = getLoggedInUser();
        ToDoList dbTDL = repository.findById(toDoList.getId()).orElseThrow(() -> new RuntimeException("ToDoList Not Present"));
        if(! dbTDL.getBelongsTo().getId().equals(user.getId())) {
            throw new RuntimeException("Can't update other's ToDoLists");
        }
        repository.delete(toDoList);
    }

    private User getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedInUser = User.builder()
                .id(0L)
                .build();

        if (Objects.nonNull(authentication)) {
            loggedInUser = (User) authentication.getPrincipal();
        }

        return loggedInUser;
    }
}
