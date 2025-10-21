import axios, { AxiosInstance } from 'axios';
import { Todo, LoginRequest, LoginResponse } from '../types';

const API_BASE_URL = 'http://localhost:8081/api';

class ApiService {
  private api: AxiosInstance;

  constructor() {
    this.api = axios.create({
      baseURL: API_BASE_URL,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Add request interceptor to include JWT token
    this.api.interceptors.request.use(
      (config) => {
        const token = localStorage.getItem('token');
        if (token) {
          config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
      },
      (error) => {
        return Promise.reject(error);
      }
    );

    // Add response interceptor to handle authentication errors
    this.api.interceptors.response.use(
      (response) => response,
      (error) => {
        if (error.response?.status === 401) {
          localStorage.removeItem('token');
          localStorage.removeItem('userId');
          window.location.href = '/login';
        }
        return Promise.reject(error);
      }
    );
  }

  // Authentication endpoints
  async login(credentials: LoginRequest): Promise<LoginResponse> {
    const response = await this.api.post<LoginResponse>('/login', credentials);
    return response.data;
  }

  async signup(credentials: LoginRequest): Promise<LoginResponse> {
    const response = await this.api.post<LoginResponse>('/signup', credentials);
    return response.data;
  }

  // Todo endpoints
  async getTodos(): Promise<Todo[]> {
    const response = await this.api.get<Todo[]>('/todolist');
    return response.data;
  }

  async createTodo(todo: Todo): Promise<Todo> {
    const response = await this.api.post<Todo>('/todolist', todo);
    return response.data;
  }

  async updateTodo(todo: Todo): Promise<Todo> {
    const response = await this.api.patch<Todo>('/todolist', todo);
    return response.data;
  }

  async deleteTodo(todo: Todo): Promise<boolean> {
    const response = await this.api.delete<boolean>('/todolist', { data: todo });
    return response.data;
  }
}

export const apiService = new ApiService();
