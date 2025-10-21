import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { apiService } from '../services/api';
import { Todo } from '../types';
import TodoItem from './TodoItem';
import './TodoList.css';

const TodoList: React.FC = () => {
  const [todos, setTodos] = useState<Todo[]>([]);
  const [newTodoName, setNewTodoName] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const { logout } = useAuth();

  useEffect(() => {
    fetchTodos();
  }, []);

  const fetchTodos = async () => {
    try {
      const fetchedTodos = await apiService.getTodos();
      setTodos(fetchedTodos);
    } catch (err: any) {
      setError('Failed to fetch todos');
      console.error('Error fetching todos:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleAddTodo = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newTodoName.trim()) return;

    try {
      const newTodo = await apiService.createTodo({
        name: newTodoName.trim(),
        completed: false,
      });
      setTodos([...todos, newTodo]);
      setNewTodoName('');
    } catch (err: any) {
      setError('Failed to add todo');
      console.error('Error adding todo:', err);
    }
  };

  const handleToggleTodo = async (todo: Todo) => {
    try {
      const updatedTodo = await apiService.updateTodo({
        ...todo,
        completed: !todo.completed,
      });
      setTodos(todos.map(t => t.id === todo.id ? updatedTodo : t));
    } catch (err: any) {
      setError('Failed to update todo');
      console.error('Error updating todo:', err);
    }
  };

  const handleDeleteTodo = async (todo: Todo) => {
    try {
      await apiService.deleteTodo(todo);
      setTodos(todos.filter(t => t.id !== todo.id));
    } catch (err: any) {
      setError('Failed to delete todo');
      console.error('Error deleting todo:', err);
    }
  };

  const handleLogout = () => {
    logout();
  };

  if (loading) {
    return (
      <div className="todo-container">
        <div className="loading">Loading your todos...</div>
      </div>
    );
  }

  return (
    <div className="todo-container">
      <div className="todo-header">
        <h1>My Todo List</h1>
        <button onClick={handleLogout} className="logout-button">
          Logout
        </button>
      </div>

      {error && (
        <div className="error-message" onClick={() => setError('')}>
          {error} (click to dismiss)
        </div>
      )}

      <form onSubmit={handleAddTodo} className="add-todo-form">
        <input
          type="text"
          value={newTodoName}
          onChange={(e) => setNewTodoName(e.target.value)}
          placeholder="Add a new todo..."
          className="todo-input"
        />
        <button type="submit" className="add-button">
          Add
        </button>
      </form>

      <div className="todo-list">
        {todos.length === 0 ? (
          <div className="empty-state">
            <p>No todos yet. Add one above to get started!</p>
          </div>
        ) : (
          todos.map((todo) => (
            <TodoItem
              key={todo.id}
              todo={todo}
              onToggle={handleToggleTodo}
              onDelete={handleDeleteTodo}
            />
          ))
        )}
      </div>

      {todos.length > 0 && (
        <div className="todo-stats">
          <span>
            {todos.filter(t => t.completed).length} of {todos.length} completed
          </span>
        </div>
      )}
    </div>
  );
};

export default TodoList;
