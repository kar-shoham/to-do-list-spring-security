import React from 'react';
import { Todo } from '../types';
import './TodoItem.css';

interface TodoItemProps {
  todo: Todo;
  onToggle: (todo: Todo) => void;
  onDelete: (todo: Todo) => void;
}

const TodoItem: React.FC<TodoItemProps> = ({ todo, onToggle, onDelete }) => {
  return (
    <div className={`todo-item ${todo.completed ? 'completed' : ''}`}>
      <div className="todo-content">
        <input
          type="checkbox"
          checked={todo.completed}
          onChange={() => onToggle(todo)}
          className="todo-checkbox"
        />
        <span className="todo-text">{todo.name}</span>
      </div>
      <button
        onClick={() => onDelete(todo)}
        className="delete-button"
        title="Delete todo"
      >
        ×
      </button>
    </div>
  );
};

export default TodoItem;
