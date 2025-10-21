package com.shoham.todolist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@SuperBuilder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ToDoList
        extends BaseEntity
{
    private String name;

    private boolean completed = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User belongsTo;
}
