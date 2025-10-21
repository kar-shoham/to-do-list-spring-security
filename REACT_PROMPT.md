# React Frontend Development Prompt

## Context
You need to create a React TypeScript frontend for a Spring Boot application with JWT authentication. The backend has the following API structure:

### Authentication Endpoints
- `POST /api/login` - Login with `{username: string, password: string}`
- `POST /api/signup` - Register with `{username: string, password: string}`
- Both return `{userId: string, jwt: string}`

### Protected API Endpoints (require JWT Bearer token)
- `GET /api/todolist` - Get all todos
- `POST /api/todolist` - Create new todo with `{name: string, completed: boolean}`
- `PATCH /api/todolist` - Update todo with `{id: number, name: string, completed: boolean}`
- `DELETE /api/todolist` - Delete todo with `{id: number, name: string, completed: boolean}`

### Backend Configuration
- Server runs on `http://localhost:8081`
- Uses Spring Security with JWT
- CORS should be configured to allow `http://localhost:3000`

## Requirements

Create a modern React TypeScript application with the following features:

### 1. Project Setup
- Use Create React App with TypeScript template
- Install required dependencies: `axios`, `react-router-dom`, `@types/react-router-dom`
- Configure proxy in package.json to `http://localhost:8081`

### 2. TypeScript Interfaces
Create `src/types/index.ts` with:
```typescript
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
```

### 3. API Service Layer
Create `src/services/api.ts` with:
- Axios instance with base URL configuration
- Request interceptor to include JWT token in Authorization header
- Response interceptor to handle 401 errors (logout user)
- Methods for all API endpoints (login, signup, CRUD operations)

### 4. Authentication Context
Create `src/context/AuthContext.tsx` with:
- User state management
- Login/logout functions
- Token persistence in localStorage
- Authentication status checking

### 5. Components Structure
- `Login.tsx` - Login form with username/password
- `Signup.tsx` - Registration form with password confirmation
- `TodoList.tsx` - Main todo management interface
- `TodoItem.tsx` - Individual todo item with checkbox and delete
- `PrivateRoute.tsx` - Route protection component

### 6. Routing
- `/login` - Login page (redirect to /todos if authenticated)
- `/signup` - Registration page (redirect to /todos if authenticated)
- `/todos` - Main todo list (protected route)
- `/` - Redirect to /todos if authenticated, else /login

### 7. Features
- **Authentication**: Login/signup with error handling
- **Todo Management**: Add, toggle, delete todos
- **Protected Routes**: Automatic redirection for unauthenticated users
- **Persistent Sessions**: Login state persists across browser sessions
- **Error Handling**: User-friendly error messages
- **Loading States**: Loading indicators for async operations
- **Responsive Design**: Works on desktop and mobile

### 8. Styling
- Modern, clean design with gradients and shadows
- Smooth animations and transitions
- Responsive layout
- Consistent color scheme
- Hover effects and visual feedback

### 9. Security Features
- JWT token storage in localStorage
- Automatic token inclusion in API requests
- Automatic logout on authentication errors
- Protected routes for authenticated users only

### 10. User Experience
- Form validation
- Loading states during API calls
- Error messages with dismiss functionality
- Empty states for no todos
- Progress indicators (completed/total todos)
- Smooth navigation between pages

## Implementation Guidelines

### File Structure
```
src/
├── components/
│   ├── Login.tsx
│   ├── Signup.tsx
│   ├── TodoList.tsx
│   ├── TodoItem.tsx
│   ├── PrivateRoute.tsx
│   └── *.css
├── context/
│   └── AuthContext.tsx
├── services/
│   └── api.ts
├── types/
│   └── index.ts
└── App.tsx
```

### Key Implementation Points
1. **State Management**: Use React Context for authentication state
2. **API Communication**: Centralized API service with interceptors
3. **Error Handling**: Comprehensive error handling with user feedback
4. **Security**: Proper JWT token management and route protection
5. **UX**: Loading states, form validation, and responsive design
6. **Code Organization**: Clean separation of concerns and reusable components

### Testing Considerations
- Test authentication flow (login/logout)
- Test todo CRUD operations
- Test protected route access
- Test error handling scenarios
- Test responsive design on different screen sizes

### Deployment Notes
- Configure environment variables for API URLs
- Ensure CORS is properly configured on backend
- Consider token refresh mechanisms for production
- Implement proper error boundaries
- Add loading and error states for better UX

This prompt provides a comprehensive guide for creating a React frontend that integrates seamlessly with a Spring Boot backend using JWT authentication.
