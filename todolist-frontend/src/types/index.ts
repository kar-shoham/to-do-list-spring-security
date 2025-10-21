export interface Todo {
  id?: number;
  name: string;
  completed: boolean;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  userId: string;
  jwt: string;
}

export interface User {
  userId: string;
  token: string;
}
